package org.firstinspires.ftc.teamcode.mechanisms;

public class Constants {
    //MechanumDrive
    public static final double TRIGGER_THRESHOLD = 0.8;
    public static final double REG_MODE = 0.6;
    public static final double SLOW_MODE = 0.15;

    //Intake
    public static final double INTAKE_POWER = 0.5;
    public static final double GATE_OPEN = 0;
    public static final double GATE_CLOSED = 1;

    //Flywheel
//TEMPORARILY NOT FINAL TO TEST FLYWHEEL SPEED FOR TELEOP
    public static double FLYWHEEL_VELOCITY = 225;
    //LEFT FLYWHEEL = LEFT FLYWHEEL TUNING (idk if thats left or right but whatever u get for tuning flywheel 1 put below)
    public static final double LEFT_FLYWHEEL_P = 83.5073;
    public static final double LEFT_FLYWHEEL_F = 12.2145;
    //RIGHT FLYWHEEL = RIGHT FLYWHEEL TUNING (same thing whatever u get for tuning flywheel 2 put below)

    public static final double RIGHT_FLYWHEEL_P = 94.3150;
    public static final double RIGHT_FLYWHEEL_F = 12.8601;
    public static final int SHOOT_TICKS = 400;


    //calculated myself using pic of coordinates of biobuzz field
    public static final double RED_HIVE_X = 58.9583333333;
    public static final double BLUE_HIVE_X = 82.5416666667;

}
