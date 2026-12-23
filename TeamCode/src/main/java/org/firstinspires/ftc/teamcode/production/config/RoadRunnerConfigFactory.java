package org.firstinspires.ftc.teamcode.production.config;

import com.qualcomm.robotcore.util.Device;

public class RoadRunnerConfigFactory {
    private static final String SOFTWARE_BOT_ID = "056f95950b2274f9";
    private static final String REGULAR_BOT_ID = "unknown";

    public static RoadRunnerConfig getConfig(){
        String serialNumber = Device.getSerialNumberOrUnknown();

        if (serialNumber.equals(SOFTWARE_BOT_ID)){
            return new SoftwareBotRRConfig();
        } else if (serialNumber.equals(REGULAR_BOT_ID)){
            return new RegularBotRRConfig();
        } else {
            return new RegularBotRRConfig();
        }
    }
}
