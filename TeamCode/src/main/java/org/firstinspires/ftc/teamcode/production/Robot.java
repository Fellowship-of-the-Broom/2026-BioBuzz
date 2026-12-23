package org.firstinspires.ftc.teamcode.production;

//import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Device;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.PinpointLocalizer;
import org.firstinspires.ftc.teamcode.lib.mechanisms.AprilTag;
import org.firstinspires.ftc.teamcode.lib.mechanisms.AutoGateState;
import org.firstinspires.ftc.teamcode.lib.mechanisms.Chassis;
import org.firstinspires.ftc.teamcode.lib.mechanisms.FakeIntakeImpl;
import org.firstinspires.ftc.teamcode.lib.mechanisms.FakeLauncherImpl;
import org.firstinspires.ftc.teamcode.lib.mechanisms.FakeTransferSystemImpl;
import org.firstinspires.ftc.teamcode.lib.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.lib.mechanisms.IntakeImpl;
import org.firstinspires.ftc.teamcode.lib.mechanisms.Launcher;
import org.firstinspires.ftc.teamcode.lib.mechanisms.LauncherImpl;
import org.firstinspires.ftc.teamcode.lib.mechanisms.TransferSystem;
import org.firstinspires.ftc.teamcode.lib.mechanisms.TransferSystemImpl;
import org.firstinspires.ftc.teamcode.lib.mechanisms.Turret;
import org.firstinspires.ftc.teamcode.lib.mechanisms.TurretImpl;
//import org.firstinspires.ftc.teamcode.roadrunner.drive.SampleMecanumDrive;

public class Robot implements Runnable{

    private final LinearOpMode opMode;
    private final Chassis chassis;

    private final AprilTag aprilTag;
    private final HardwareMap hardwareMap;
    private final Turret turret;
    private final Telemetry telemetry;
    //private final Launcher launcher;
    //private final Intake intake;
    //private final TransferSystem transferSystem;
    private final AllianceColor allianceColor;
    private final PinpointLocalizer localizer;
    private boolean runChassis = true;
    public static MecanumDrive.Params PARAMS = new MecanumDrive.Params();
    private Pose2d pose = new Pose2d(0, 0, 0);



    public Robot(LinearOpMode opMode, boolean useReal, AllianceColor allianceColor){
        this.hardwareMap = opMode.hardwareMap;
        this.telemetry = opMode.telemetry;
        this.opMode = opMode;
        this.allianceColor = allianceColor;

        aprilTag = new AprilTag (opMode);
        chassis = new Chassis (opMode, new MecanumDrive(hardwareMap, new Pose2d(0, 0, 0)));

        //TODO reverse intake to correct directions (not in this file tho)
        if (useReal) {
            //intake = new IntakeImpl(opMode);
            //launcher = new LauncherImpl(opMode, aprilTag);
            //transferSystem = new TransferSystemImpl(opMode);
        }
        else {
            //intake = new FakeIntakeImpl();
            //launcher = new FakeLauncherImpl();
            //transferSystem = new FakeTransferSystemImpl();
        }

        localizer = new PinpointLocalizer(hardwareMap, PARAMS.inPerTick, pose);
        turret = new TurretImpl(opMode, localizer);



    }
    public void init(AllianceColor allianceColor){
        telemetry.addData("serialNumber", Device.getSerialNumberOrUnknown());

        chassis.init();
        turret.init();
        //aprilTag.init(allianceColor);

    }

    public void start(){
//        launcher.start();
//        intake.start();
//       // aprilTag.start();
//        chassis.start():

//        SampleMecanumDrive drive = new SampleMecanumDrive(hardwareMap, telemetry);


        GoBildaPinpointDriver pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        pinpoint.resetPosAndIMU();



        int i = 0;


        if (allianceColor == AllianceColor.RED_ALLIANCE){
            strafeMultiplier = -1;
            turnMultiplier = -1;
        }

        while (this.opMode.opModeIsActive()){

//            drive.update();

     //       Pose2d pose = drive.getPoseEstimate();

            //intake.run();

            if(runChassis){
                chassis.run();
            }

            turret.run();

            //launcher.run();
            //transferSystem.run();




            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                //throw new RuntimeException(e);
            }

            i++;

            pinpoint.update();

        //    telemetry.addData("pinpoint x ticks", pose.getX());
        //    telemetry.addData("pinpoint y ticks", pose.getY());
        //    telemetry.addData("pinpoint heading (deg)", Math.toDegrees(pose.getHeading()));
//            telemetry.addData("x cm", (pose.getX()/1.9894));
//            telemetry.addData("y cm", (pose.getY()/1.9894));

            telemetry.addData("x in", pinpoint.getPosX(DistanceUnit.INCH));
            telemetry.addData("y in", pinpoint.getPosY(DistanceUnit.INCH));
            telemetry.addData("heading (deg)", pinpoint.getHeading(AngleUnit.DEGREES));
            telemetry.addData("i:", i);
            telemetry.update();
        }


    }


    public void autoSleep(long timeMS){
        try {
            Thread.sleep(timeMS);
        } catch (InterruptedException e) {
            //throw new RuntimeException(e);
        }
    }



    double strafeMultiplier = 1;
    double turnMultiplier = 1;


    @Override
    public void run() {
        try{
            start();
        }catch (Exception e){

        }
    }
}
