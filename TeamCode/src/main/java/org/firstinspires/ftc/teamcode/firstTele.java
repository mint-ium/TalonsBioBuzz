package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.basecode.limelightAim;
import org.firstinspires.ftc.teamcode.basecode.mecanumDrive;

@TeleOp
public class firstTele extends OpMode {
    mecanumDrive drive = new mecanumDrive();
    limelightAim aim = new limelightAim();

    public void init(){
        aim.init(hardwareMap);
        drive.init(hardwareMap);
    }

    public void loop(){

        double forward = -gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        double turn = gamepad1.right_stick_x;

        drive.drive(forward,strafe,turn);

        if(gamepad1.left_trigger > 0.05){
            double rotate = aim.getAimPower();
            drive.drive(forward,strafe,rotate);
            
        }

        if(gamepad2.right_trigger > 0.05){

        }
    }
}