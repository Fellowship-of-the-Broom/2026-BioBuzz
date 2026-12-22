package org.firstinspires.ftc.teamcode.lib.mechanisms;

import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.PinpointLocalizer;
import org.firstinspires.ftc.teamcode.production.AllianceColor;

public class TurretImpl implements Turret {
    private final Telemetry telemetry;
    private final HardwareMap hardwareMap;
    private PinpointLocalizer pinpointLocalizer;
    //TODO Measure constants
    //encoderTicks: 1668
    //Turret error: 5.5847
    //desired turret heading: 60.1843
    //x in: -5.5807
    //y in: -28.588
    //heading: -5.454

    private CRServo turretServo;
    private DcMotorEx turretEncoder;

    private double startingTicks;
    private final double CELL1_X = 50;
    private final double CELL1_Y = 50;

    private final double CELL2_X = 70;
    private final double CELL2_Y = 50;

    double desiredCellX = CELL1_X;
    double desiredCellY = CELL1_Y;

    //https://docs.google.com/spreadsheets/d/1qeHnEyl2j9IfKC_JEqknQ4I9Vb4VnuOKanPlHKPBrFQ/edit?usp=sharing
    private final double TICKS_PER_DEGREE = 30.5487963;

    //TODO Add more fields because there are two turrets
    public TurretImpl(LinearOpMode opMode, PinpointLocalizer pinpointLocalizer) {
        this.hardwareMap = opMode.hardwareMap;
        this.telemetry = opMode.telemetry;
        this.pinpointLocalizer = pinpointLocalizer;

        turretServo = hardwareMap.get(CRServo.class, "turretServo");
        turretEncoder = hardwareMap.get(DcMotorEx.class, "motor3");

    }

    @Override
    public void init(){
        pinpointLocalizer.update();
        startingTicks = turretEncoder.getCurrentPosition();
    }

    @Override //hack into the mainframe
    public void run() {
        pinpointLocalizer.update();

        Pose2d robotPosition = pinpointLocalizer.getPose();
        double robotX = robotPosition.position.x;
        double robotY = -robotPosition.position.y;
        double robotHeading = Math.toDegrees(robotPosition.heading.toDouble());

        double cell1Distance = (
                Math.sqrt(
                        Math.pow(robotX - CELL1_X, 2) + Math.pow(robotY - CELL1_Y, 2)
                )
        );

        double cell2Distance = (
                Math.sqrt(
                        Math.pow(robotX - CELL2_X, 2) + Math.pow(robotY - CELL2_Y, 2)
                )
        );

        if(cell1Distance < cell2Distance){
            desiredCellX = CELL1_X;
            desiredCellY = CELL1_Y;
        }else if(cell2Distance < cell1Distance){
            desiredCellX = CELL2_X;
            desiredCellY = CELL2_Y;
        }

        CRServo turretServo = hardwareMap.get(CRServo.class, "turretServo");
        DcMotorEx turretEncoder = hardwareMap.get(DcMotorEx.class, "motor3");

        double desiredTurretHeading = Math.toDegrees(Math.atan2(desiredCellY - robotY, desiredCellX - robotX)) + robotHeading;
        //math.atan outputs in radians

        double encoderTicks = turretEncoder.getCurrentPosition();
        double turretDegrees = (encoderTicks - startingTicks) / TICKS_PER_DEGREE;
        double error = desiredTurretHeading - turretDegrees;
        telemetry.addData("encoder Ticks: ", encoderTicks);
        telemetry.addData("turret heading: ", turretDegrees);
        telemetry.addData("starting ticks: ", startingTicks);
        telemetry.addData("desired heading: ", desiredTurretHeading);
        telemetry.addData("UN-ADJUSTED FOR ROBOT HEADING desired heading: ", Math.toDegrees(Math.atan2(desiredCellY - robotY, desiredCellX - robotX)));
        telemetry.addData("turret error: ", error);
        telemetry.addData("robot x: ", robotX);
        telemetry.addData("robot y: ", robotY);
        telemetry.addData("robot heading: ", robotHeading);


        final double KP = 0.005;
        final double MIN_POWER = 0.015;
        final double MAX_POWER = 1;
        final double DEADZONE = 2;

        double power = Math.max(MIN_POWER, Math.min(Math.abs(error) * KP, MAX_POWER));

        power = -Math.copySign(power, error);

        if ((Math.abs(error) > DEADZONE)){
            turretServo.setPower(power);
        } else{
            turretServo.setPower(0);
        }

        telemetry.addData("power: ", power);
    }
}

