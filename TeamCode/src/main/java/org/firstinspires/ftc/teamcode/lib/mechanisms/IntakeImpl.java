package org.firstinspires.ftc.teamcode.lib.mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class IntakeImpl implements Runnable, Intake {
    private final Telemetry telemetry;
    private LinearOpMode opMode = null;
    private DcMotor motor = null;
    private final static double POWER = 0.75;
    private NormalizedColorSensor nectarColor;
    private NormalizedRGBA colors;
    public IntakeImpl(LinearOpMode OpMode, Telemetry telemetry) {
        opMode = OpMode;
        this.telemetry = telemetry;
        //DONT USE INTAKE UNTIL REVERTING IT TO intakeMotor
        this.motor = opMode.hardwareMap.get(DcMotor.class, "motor1");
        nectarColor = opMode.hardwareMap.get(NormalizedColorSensor.class, "colorSensor");
        colors = nectarColor.getNormalizedColors();
    }

//    public void start() {
//        Thread thread = new Thread(this);
//        thread.start();
//    }

    @Override
    public void run() {

       // while (this.opMode.opModeIsActive()) {
            //1. read inputs
            //2. process
            //3. set outputs
        //if (colors.blue > colors.red) {
            //this.motor.setPower(-POWER);

       // }
        nectarColor.setGain(10.0f);

        telemetry.addData("blue", "%.3f", colors.blue);
        telemetry.addData("red", "%.3f", colors.red);
        telemetry.addData("green", "%.3f", colors.green);
        telemetry.addData("normalizedColors", nectarColor.getNormalizedColors());


        this.motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
           if (this.opMode.gamepad2.x) {
                this.motor.setDirection(DcMotorSimple.Direction.FORWARD);
                this.motor.setPower(POWER);

            } else if(this.opMode.gamepad2.y) {
                this.motor.setDirection(DcMotorSimple.Direction.REVERSE);
                this.motor.setPower(POWER);

            } else {
                this.motor.setPower(0);
            }
            //try {
               // Thread.sleep(100);
            //} catch (InterruptedException e) {
               // throw new RuntimeException(e);
           // }
        telemetry.update();
        }
    }
//}


