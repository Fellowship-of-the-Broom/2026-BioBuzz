package org.firstinspires.ftc.teamcode.lib.mechanisms;

import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.MecanumDrive;

public class Chassis implements Runnable {

    private final LinearOpMode opMode;
    private final MecanumDrive mecanumDrive;

    public Chassis(LinearOpMode opMode, MecanumDrive mecanumDrive) {
        this.mecanumDrive = mecanumDrive;
        this.opMode = opMode;
    }

    public void init() {

//hi
        //i love malleus draconia
    }
    
    @Override
    public void run() {
        mecanumDrive.setDrivePowers(new PoseVelocity2d(
                new Vector2d(
                        -opMode.gamepad1.left_stick_y,
                        -opMode.gamepad1.left_stick_x
                ),
                -opMode.gamepad1.right_stick_x
        ));


    }

    public final void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
