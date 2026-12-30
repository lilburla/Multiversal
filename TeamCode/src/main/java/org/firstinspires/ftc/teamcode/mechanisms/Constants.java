package org.firstinspires.ftc.teamcode.mechanisms;

public class Constants {
    //MechanumDrive
    public static final double TRIGGER_THRESHOLD = 0.8;
    public static final double REG_MODE = 0.5;
    public static final double SLOW_MODE = 0.15;

    //Intake
    public static final double INTAKE_POWER = 0.85;
    public static final double GATE_OPEN = 0;
    public static final double GATE_CLOSED = 1;

    //Flywheel
//TEMPORARILY NOT FINAL TO TEST FLYWHEEL SPEED FOR TELEOP
    public static double FLYWHEEL_VELOCITY = 750;

    //LEFT FLYWHEEL = LEFT FLYWHEEL TUNING (idk if thats left or right but whatever u get for tuning flywheel 1 put below)
    public static final double LEFT_FLYWHEEL_P = 42.4712;
    public static final double LEFT_FLYWHEEL_F = 14.4986;
    //RIGHT FLYWHEEL = RIGHT FLYWHEEL TUNING (same thing whatever u get for tuning flywheel 2 put below)

    public static final double RIGHT_FLYWHEEL_P = 53.1964;
    public static final double RIGHT_FLYWHEEL_F = 19.7357;
    public static final double READY_TOLERANCE = 40;
    public static final double BALL_DROP = 80;
    public static final double STEADY_SECONDS = 0.15;
    //calculated myself using pic of coordinates of biobuzz field
    public static final double RED_HIVE_X = 58.9583333333;
    public static final double BLUE_HIVE_X = 82.5416666667;

}
