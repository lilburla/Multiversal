package org.firstinspires.ftc.teamcode.mechanisms;

public class Constants {
    //MechanumDrive
    public static final double TRIGGER_THRESHOLD = 0.8;
    public static final double REG_MODE = 0.4;
    public static final double SLOW_MODE = 0.1;

    //Intake
    public static final double INTAKE_POWER = 0.7;

    public static final double SLOW_INTAKE_POWER = 0.7;
    public static final double GATE_OPEN = 0;
    public static final double GATE_CLOSED = 1;

    //Flywheel
//TEMPORARILY NOT FINAL TO TEST FLYWHEEL SPEED FOR TELEOP
    public static double FLYWHEEL_VELOCITY = 725;

    public static double SLOW_FLYWHEEL_VELOCITY = 435;
    //Changing this value lower to account for overshooting - Sankalp

    //LEFT FLYWHEEL = LEFT FLYWHEEL TUNING (idk if thats left or right but whatever u get for tuning flywheel 1 put below)
    public static final double LEFT_FLYWHEEL_P = 82.1844;
    public static final double LEFT_FLYWHEEL_F = 14.2460;
    //RIGHT FLYWHEEL = RIGHT FLYWHEEL TUNING (same thing whatever u get for tuning flywheel 2 put below)

    public static final double RIGHT_FLYWHEEL_P = 89.2886;
    public static final double RIGHT_FLYWHEEL_F = 13.5361;
    public static final double READY_TOLERANCE = 40;
    public static final double BALL_DROP = 80;
    public static final double STEADY_SECONDS = 0.15;
    //calculated myself using pic of coordinates of biobuzz field - we proud of u ryan
    public static final double RED_HIVE_X = 58.9583333333;
    public static final double BLUE_HIVE_X = 82.5416666667;

}
