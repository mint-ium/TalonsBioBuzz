package org.firstinspires.ftc.teamcode.basecode;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

@Config
public class limelightAim {
    public static double KP = 0.15; // TUNED AS OF 12/2/2026
    public static double KI = 0.0; // TUNED AS OF 12/2/2026
    public static double KD = 0.01; // TUNED AS OF 12/2/2026
    public static final double max_turn = 0.5;

    private Limelight3A limelight;
    private final ElapsedTime timer = new ElapsedTime();

    double tx = 0;

    //PID state
    double integralSum = 0;
    double lastError = 0;
    double lastTime = 0;
    boolean hasPreviousError = false;

    public void init(HardwareMap hardwareMap,int mode) {
        limelight = hardwareMap.get(Limelight3A.class,"limelight");
        limelight.setPollRateHz(100);
        //BLUE PIPELINE 4 ||  RED PIPELINE 5
        limelight.pipelineSwitch(mode);
        limelight.start();
    }

    public void resetAim(){
        integralSum = 0;
        lastError = 0;
        hasPreviousError = false;
    }
    boolean hasTarget = false;
    public boolean targetLock(){
        LLResult result = limelight.getLatestResult();

        if(result != null && result.isValid()){
            hasTarget = true;
            return(hasTarget);
        }else{
            hasTarget = false;
            return (hasTarget);
        }
    }

    public double getAimPower(){
        LLResult result = limelight.getLatestResult();

        if(result == null || !result.isValid()){
            resetAim();
            return 0;
        }

        tx = result.getTx();
        double error = tx;

        double now = timer.seconds();
        double derivative = 0;

        if(hasPreviousError){
            double dt = now - lastTime;
            if(dt>0){
                integralSum += error * dt;
                derivative = (error - lastError) / dt;
            }
        }

        lastError = error;
        lastTime = now;
        hasPreviousError = true;

        double output = KP * error + KI * integralSum + KD * derivative;
        return Math.max(-max_turn,Math.min(max_turn, output));
    }

}
