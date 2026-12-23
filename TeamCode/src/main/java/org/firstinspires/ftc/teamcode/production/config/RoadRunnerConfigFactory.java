package org.firstinspires.ftc.teamcode.production.config;

import com.qualcomm.robotcore.util.Device;

public class RoadRunnerConfigFactory {
    public static RoadRunnerConfig getConfig(){
        String serialNumber = Device.getSerialNumberOrUnknown();
        return new SoftwareBotRRConfig();
    }
}
