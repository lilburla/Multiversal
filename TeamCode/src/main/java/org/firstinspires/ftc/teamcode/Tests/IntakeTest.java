package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.mechanisms.Constants;

public class IntakeTest extends OpMode {
    private DcMotor intake;

    @Override
    public void init() {
        intake = hardwareMap.get(DcMotor.class, "intake_motor");
    }

    @Override
    public void loop() {
        intake.setPower(-1 * Constants.INTAKE_POWER);
    }
}
