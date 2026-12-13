package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class hood extends SubsystemBase{
    SparkFlex m_motor;
    SparkClosedLoopController m_controller;
    SparkFlexConfig m_config;
    RelativeEncoder hoodEncoder;
    private CommandSwerveDrivetrain drivetrain;
    private Pose2d target;
    private double targetAngle;

    public hood(CommandSwerveDrivetrain m_drivetrain){
        m_motor = new SparkFlex(Constants.MotorIDS.tonge, MotorType.kBrushless);
        m_controller = m_motor.getClosedLoopController();
        m_config = new SparkFlexConfig();
        hoodEncoder = m_motor.getEncoder();
        
        var alliance = DriverStation.getAlliance();

        m_config.idleMode(IdleMode.kBrake);

        m_config.closedLoop
            .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
            // Set PID values for position control. We don't need to pass a closed
            // loop slot, as it will default to slot 0.
            .p(Constants.hoodConst.kP)
            .i(Constants.hoodConst.kI)
            .d(Constants.hoodConst.kD)
            .outputRange(Constants.hoodConst.kMinOutput, Constants.hoodConst.kMaxOutput, ClosedLoopSlot.kSlot0);

        m_config.softLimit.forwardSoftLimit(.35).forwardSoftLimitEnabled(true).reverseSoftLimitEnabled(false);

        try{
        m_motor.configure(m_config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        System.out.println("!!Successfully configured turret motor!!");
        }
        catch (Exception e1){
        System.err.println("Failed to apply turret motor configurations: "+e1.toString());
        DriverStation.reportWarning("Failed to apply turret motor configuration",true);
        }



        if(alliance.get() == DriverStation.Alliance.Red){
            target = Constants.redTargetPose;
        }else if (alliance.get() == DriverStation.Alliance.Blue){
            target = Constants.blueTargetPose;
        }

        drivetrain = m_drivetrain;
    }
    
    public void periodic(){

        Pose2d curretPose2d = drivetrain.getState().Pose;



        double distanceMeters = curretPose2d.getTranslation().getDistance(target.getTranslation());    // meters

        int distanceFeet = Math.round((float) Units.metersToFeet(distanceMeters));

        if(distanceFeet < 6){
            targetAngle = Constants.hoodConst.hoodAngle[0];
        } else if (distanceFeet == 6){
            targetAngle = Constants.hoodConst.hoodAngle[1];
        }else if (distanceFeet == 10){
            targetAngle = Constants.hoodConst.hoodAngle[2];
        } else if (distanceFeet == 15){
            targetAngle = Constants.hoodConst.hoodAngle[3];
        }

        double curretangle = hoodEncoder.getPosition();
        SmartDashboard.putNumber("DistanceToTarget", distanceFeet);
        SmartDashboard.putNumber("hoodEncoder", curretangle);
    }


    public double getHoodAngle(){
        return targetAngle;
    }


    public void setHood(double ange){
        m_controller.setSetpoint(ange, ControlType.kPosition);
    }

    public void stop(){
        m_motor.stopMotor();
    }

}
