package org.firstinspires.ftc.teamcode.production;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name="BLUE AprilTag Far Launch", group = "Concept")
public class AutoFarLaunchBlue extends LinearOpMode
{
    // Adjust these numbers to suit your robot.

    //  Set the GAIN constants to control the relationship between the measured position error, and how much power is
    //  applied to the drive motors to correct the error.
    // Used to hold the data for a detected AprilTag
    //Place the robot at x y etc...

    @Override public void runOpMode() {
        Robot robot = new Robot(this, true, AllianceColor.BLUE_ALLIANCE);
        robot.init(AllianceColor.BLUE_ALLIANCE);
        waitForStart();

        Thread opModeLoop = new Thread(robot);

        //robot.run()
        opModeLoop.start();
        robot.splineTest();
    }


    /**
     * Initialize the AprilTag processor.
     */


    /*
     Manually set the camera gain and exposure.
     This can only be called AFTER calling initAprilTag(), and only works for Webcams;
    */

}
