package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.basecode.adaptiveCurve;
import org.firstinspires.ftc.teamcode.basecode.limelightAim;
import org.firstinspires.ftc.teamcode.basecode.mecanumDrive;
import org.firstinspires.ftc.teamcode.basecode.shooterDrive;

@TeleOp
public class powhatanBlue extends OpMode {

    DcMotorEx intake;
    mecanumDrive drive = new mecanumDrive();
    limelightAim aim = new limelightAim();
    adaptiveCurve curve = new adaptiveCurve();
    shooterDrive shoot = new shooterDrive();

    double forward, strafe, turn, rotate;

    @Override
    public void init(){
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        aim.init(hardwareMap,4);

        //curve.init(hardwareMap);
        //curve.changeMode(false);

        drive.init(hardwareMap);

        shoot.init(hardwareMap);
    }

    @Override
    public void loop(){
        telemetry.addData("Target",aim.targetLock());

        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        turn = gamepad1.right_stick_x;

        drive.drive(forward,strafe,turn);

        //AUTOAIM
        if(gamepad1.left_trigger > 0.05){
            rotate = aim.getAimPower();
            drive.drive(forward,strafe,rotate);
        }

        //SHOOTER CODE
        if(gamepad2.right_trigger > 0.05){

        }

        //POLLEN MODE
        if(gamepad2.dpadLeftWasPressed()){
            curve.changeMode(true);
        }

        //NECTAR MODE
        if(gamepad2.dpadRightWasPressed()){
            curve.changeMode(false);
        }

        //INTAKE CODE
        if(gamepad1.right_bumper){
            //INTAKE
            intake.setPower(-100);
        }else if(gamepad1.left_bumper){
            //REVERSE INTAKE
            intake.setPower(100);
        }else{
            intake.setPower(0);
        }

        shoot.driveShooter(gamepad2.left_trigger, gamepad1.right_trigger, gamepad1.dpad_up, gamepad1.dpad_down);
    }
}