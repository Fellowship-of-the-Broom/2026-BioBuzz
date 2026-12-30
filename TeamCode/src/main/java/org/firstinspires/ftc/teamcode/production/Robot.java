package org.firstinspires.ftc.teamcode.production;

//import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Localizer;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.PinpointLocalizer;
import org.firstinspires.ftc.teamcode.lib.mechanisms.AprilTag;
import org.firstinspires.ftc.teamcode.lib.mechanisms.Chassis;
import org.firstinspires.ftc.teamcode.lib.mechanisms.FakeIntakeImpl;
import org.firstinspires.ftc.teamcode.lib.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.lib.mechanisms.IntakeImpl;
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
    private final IntakeImpl intake;
    //private final TransferSystem transferSystem;
    private final Localizer localizer;
    private final MecanumDrive mecanumDrive;
    private final Pose2d beginPose;
    private boolean runChassis = true;
    public static MecanumDrive.Params PARAMS = new MecanumDrive.Params();
    private Pose2d pose = new Pose2d(0, 0, 0);



    public Robot(LinearOpMode opMode, boolean useReal, Pose2d beginPose, boolean runChassis){

        this.hardwareMap = opMode.hardwareMap;
        this.telemetry = opMode.telemetry;
        this.opMode = opMode;
        aprilTag = new AprilTag (opMode);
        this.mecanumDrive = new MecanumDrive(hardwareMap, beginPose);
        this.beginPose = beginPose;
        this.runChassis = runChassis;

        //TODO Variable starting positions here
        chassis = new Chassis (opMode, mecanumDrive);
        intake = new IntakeImpl(opMode, telemetry);

        if (useReal) {
            //launcher = new LauncherImpl(opMode, aprilTag);
            //transferSystem = new TransferSystemImpl(opMode);
        }
        else {
            //intake = new FakeIntakeImpl();
            //launcher = new FakeLauncherImpl();
            //transferSystem = new FakeTransferSystemImpl();
        }

        localizer = mecanumDrive.localizer;
        turret = new TurretImpl(opMode, localizer);



    }
    public void init(AllianceColor allianceColor){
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

        int i = 0;

        GoBildaPinpointDriver pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        pinpoint.resetPosAndIMU();

        while (this.opMode.opModeIsActive()){

//            drive.update();

            //       Pose2d pose = drive.getPoseEstimate();

            intake.run();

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

//            telemetry.addData("World X", localizer.getPose().position.x);
//            telemetry.addData("World Y", localizer.getPose().position.y);
//            telemetry.addData("Pinpoint X",
//                pinpoint.getPosX(DistanceUnit.INCH));
//            telemetry.addData("Pinpoint Y",
//                    pinpoint.getPosY(DistanceUnit.INCH));

//            telemetry.addData("x ticks", pinpoint.getEncoderX());
//            telemetry.addData("y ticks", pinpoint.getEncoderY());
//            telemetry.addData("heading (deg)", pinpoint.getHeading(AngleUnit.DEGREES));
//            telemetry.addData("i:", i);
//            telemetry.update();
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

    public void splineTest(){
        Actions.runBlocking(
                mecanumDrive.actionBuilder(beginPose)
                        .splineTo(new Vector2d(20, -50), 0)
                        .build());
        autoSleep(60000);
    }

    public void tipHive() {
        //go to cell
        Actions.runBlocking(
                mecanumDrive.actionBuilder(beginPose)
                        .splineTo(new Vector2d(20, -50), 0)
                        .build());

        //launch pollen
        autoSleep(5000);

        //
        Actions.runBlocking(
                mecanumDrive.actionBuilder(beginPose)
                        .splineTo(new Vector2d(20, -60), 0)
                        .build());
    }

    public void test(){
        //Drive to launch spot
        Actions.runBlocking(
                mecanumDrive.actionBuilder(beginPose)
                        // lunch at first  cell
                        .splineToConstantHeading(new Vector2d(20.0, -60.0), 0)
                        .waitSeconds(5)
                        //go to start position, turned 90
                        .splineToLinearHeading(new Pose2d((0 + 17.75 / 2), (-22.75 - 17.75 / 2), Math.toRadians(90)), 180)
                        .waitSeconds(1)
                        // go and collect pollen
                        .splineToConstantHeading(new Vector2d((0 + 17.75 / 2), (-9.5)), 90)
                        .waitSeconds(1)
                        // go back to start position
                        .splineToLinearHeading(new Pose2d((0 + 17.75 / 2), (-22.75 - 17.75 / 2), Math.toRadians(90)), -90)
                        .waitSeconds(1)
                        // move up a little
                        .splineToLinearHeading(new Pose2d(48, -24, Math.toRadians(90)), 0)
                        .waitSeconds(1)
                        // go up
                        .splineToLinearHeading(new Pose2d(120, -24, Math.toRadians(180)), 0)
                        .waitSeconds(1)
                        .build());

        Actions.runBlocking(
                mecanumDrive.actionBuilder(localizer.getPose())
                        // go to launch at second cell
                        .splineToLinearHeading(new Pose2d(120, -60, Math.toRadians(180)), -90)
                        .build());

//        Actions.runBlocking(
//                mecanumDrive.actionBuilder( new Pose2d(20, -60, 0))
//                        .splineToLinearHeading( new Pose2d((0 + 17.75 / 2), (-22.75 - 17.75 / 2), Math.toRadians(90)), 0)
//                        .build());
    autoSleep(60000);
    }

    @Override
    public void run() {
        try{
            start();
        }catch (Exception e){

        }
    }
}
