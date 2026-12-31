package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class TurretTrackerPedro {
    private static final double HIVE_Y = 70.75;

    private DcMotor turretMotor;
    private double hiveX;

    public void init(HardwareMap hwMap, boolean isRedAlliance) {
        hiveX = isRedAlliance ? Constants.RED_HIVE_X : Constants.BLUE_HIVE_X;
        turretMotor = hwMap.get(DcMotor.class, "turretMotor");
        turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setTargetPosition(0);
        turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void aim(Pose pose) {
        double h = pose.heading();
        double turretX = pose.x() + TurretTrackerV2.TURRET_OFFSET_X * Math.cos(h) - TurretTrackerV2.TURRET_OFFSET_Y * Math.sin(h);
        double turretY = pose.y() + TurretTrackerV2.TURRET_OFFSET_X * Math.sin(h) + TurretTrackerV2.TURRET_OFFSET_Y * Math.cos(h);

        // Angle from the turret to the hive, compared to the robot's front
        double fieldAngle = Math.atan2(HIVE_Y - turretY, hiveX - turretX);
        double wantedDegrees = Math.toDegrees(fieldAngle - h);

        // Turn the shortest way there, with no limit
        double currentDegrees = turretMotor.getCurrentPosition() / TurretTrackerV2.TICKS_PER_TURRET_DEGREE;
        double error = AngleUnit.normalizeDegrees(wantedDegrees - currentDegrees);
        double targetDegrees = currentDegrees + error;

        turretMotor.setTargetPosition((int) Math.round(targetDegrees * TurretTrackerV2.TICKS_PER_TURRET_DEGREE));
        turretMotor.setPower(TurretTrackerV2.TURRET_MAX_POWER);
    }
}