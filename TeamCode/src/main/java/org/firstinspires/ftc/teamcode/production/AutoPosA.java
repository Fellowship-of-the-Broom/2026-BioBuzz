package org.firstinspires.ftc.teamcode.production;

import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name="Auto Position A", group = "Concept")
public class AutoPosA extends LinearOpMode
{
    // Adjust these numbers to suit your robot.

    //  Set the GAIN constants to control the relationship between the measured position error, and how much power is
    //  applied to the drive motors to correct the error.
    // Used to hold the data for a detected AprilTag
    //Place the robot at x y etc...

    @Override public void runOpMode() {
        //Robot robot = new Robot(this, true,
        //        new Pose2d((0 + 17.75 / 2), (-22.75 - 17.75 / 2), 0), false);
        Robot robot = new Robot(this, true,
                new Pose2d(0,0, 0), false);
        robot.init(AllianceColor.BLUE_ALLIANCE);
        waitForStart();

        Thread opModeLoop = new Thread(robot);

        //robot.run()
        opModeLoop.start();
        robot.test();
    }


    /**
     * Initialize the AprilTag processor.
     */


    /*
     Manually set the camera gain and exposure.
     This can only be called AFTER calling initAprilTag(), and only works for Webcams;
    */

}
