
package org.firstinspires.ftc.teamcode.basecode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class shooterDrive {

    DcMotorEx shooterMotor;
    CRServo crServo;

    boolean shooterOn;

    // RPM settings
    double targetRPM = 3000;
    final double RPM_CHANGE = 100;

    long lastRPMChange = 0;
    final long RPM_CHANGE_DELAY = 200;

    // Encoder ticks per revolution
    // CHANGE THIS to match your motor
    final double TICKS_PER_REV = 28.0;

    public void init(HardwareMap hwMap) {

        shooterMotor = hwMap.get(DcMotorEx.class, "shoot");

        crServo = hwMap.get(CRServo.class, "backServo");

        shooterMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooterMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        shooterMotor.setZeroPowerBehavior(
                DcMotor.ZeroPowerBehavior.FLOAT
        );

        shooterOn = false;

        crServo.setPower(0);

    }

    public void driveShooter(
            double trigL,
            double trigR,
            boolean up,
            boolean down
    ) {

        shooterOn = (trigR > 0.1) || (trigL > 0.1);

        // --------------------------------
        // RPM ADJUSTMENT
        // --------------------------------

        if (System.currentTimeMillis() - lastRPMChange >= RPM_CHANGE_DELAY) {

            if (up) {
                targetRPM += RPM_CHANGE;
                lastRPMChange = System.currentTimeMillis();
            } else if (down) {
                targetRPM -= RPM_CHANGE;
                lastRPMChange = System.currentTimeMillis();
            }
        }

        // Keep RPM in a reasonable range
        targetRPM = Math.max(0, Math.min(6000, targetRPM));

        // --------------------------------
        // SHOOTER MOTOR
        // --------------------------------

        if (shooterOn) {

            if (trigR > trigL) {

                shooterMotor.setVelocity(
                        rpmToTicksPerSecond(targetRPM)
                );

            } else if (trigL > trigR) {

                shooterMotor.setVelocity(
                        -rpmToTicksPerSecond(targetRPM)
                );

            }

        } else {

            shooterMotor.setVelocity(0);

        }
    }

    // Convert RPM to encoder ticks per second
    private double rpmToTicksPerSecond(double rpm) {

        return (rpm / 60.0) * TICKS_PER_REV;

    }

    // Get current shooter RPM
    public double getCurrentRPM() {

        return (shooterMotor.getVelocity() / TICKS_PER_REV) * 60.0;

    }

    // Get target RPM
    public double getTargetRPM() {

        return targetRPM;

    }

}
