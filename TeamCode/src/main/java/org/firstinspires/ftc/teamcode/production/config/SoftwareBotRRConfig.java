package org.firstinspires.ftc.teamcode.production.config;

public class SoftwareBotRRConfig implements RoadRunnerConfig {
    private double parYTicks = -3430.951322958547; // y position of the parallel encoder (in tick units)
    private double perpXTicks = -3724.2068916947633; // x position of the perpendicular encoder (in tick units)
    //private double inPerTick = 0.00200803212;
    private double inPerTick = 0.0017068273;
    private double lateralInPerTick = 0.001673093977288535;
    private double trackWidthTicks = 7337.658736689008;

    // feedforward parameters (in tick units)
    private double kS = 1.0573411319568997;
    private double kV = 0.0003480840401829807;
    private double kA = 0.000001;

    public SoftwareBotRRConfig() {
    }

    @Override
    public double getParYTicks() {
        return parYTicks;
    }

    @Override
    public double getkA() {
        return kA;
    }

    @Override
    public double getkV() {
        return kV;
    }

    @Override
    public double getkS() {
        return kS;
    }

    @Override
    public double getTrackWidthTicks() {
        return trackWidthTicks;
    }

    @Override
    public double getLateralInPerTick() {
        return lateralInPerTick;
    }

    @Override
    public double getInPerTick() {
        return inPerTick;
    }

    @Override
    public double getPerpXTicks() {
        return perpXTicks;
    }

}
