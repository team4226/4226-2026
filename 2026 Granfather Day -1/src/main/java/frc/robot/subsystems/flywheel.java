package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.ctre.phoenix6.Orchestra;
import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfigurator;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DutyCycle;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants;

public class flywheel extends SubsystemBase {
    private TalonFX m_leftMotor;
    private TalonFX m_rightMotor;
    private TalonFXConfiguration m_controller;
    private SparkMaxConfig m_config;
    public CommandSwerveDrivetrain m_CommandSwerveDrivetrain;
    public double finalRPM;
    public double m_encoder;
    final DutyCycleOut m_request = new DutyCycleOut(0);
    final VelocityVoltage m_velocity = new VelocityVoltage(0);
    private Pose2d target;
    private double[] spedarray = Constants.flywheelConst.speeds;
    private double speed;
    private int distanceFeetRounded;
    private double distanceFeet;
    private double moveX;
    private Pose2d aahh;
    private ChassisSpeeds robotspeed;

    
    public flywheel(CommandSwerveDrivetrain drivetrain){
        
        var alliance = DriverStation.getAlliance();
        //m_rightMotor = new TalonFX(Constants.MotorIDS.rightFlywheel);
        m_leftMotor = new TalonFX(Constants.MotorIDS.leftFlywheel);
        //m_leftMotor.setControl(new Follower(m_rightMotor.getDeviceID(), MotorAlignmentValue.Aligned));

        m_controller = new TalonFXConfiguration()
            .withMotorOutput(
                new MotorOutputConfigs()
                    .withNeutralMode(NeutralModeValue.Coast)
            )
            .withCurrentLimits(
                new CurrentLimitsConfigs()
                    .withStatorCurrentLimit(120)
                    .withStatorCurrentLimitEnable(true)
            );

            /* create a copy with a different invert */
            final TalonFXConfiguration leaderConfigs = m_controller.clone()
            .withMotorOutput(
                m_controller.MotorOutput.clone()
                    .withInverted(InvertedValue.Clockwise_Positive)
            );



            // robot init, set slot 0 gains
            var slot0Configs = new Slot0Configs();
            slot0Configs.kS = Constants.flywheelConst.kS;
            slot0Configs.kV = Constants.flywheelConst.kV;
            slot0Configs.kP = Constants.flywheelConst.kP;
            slot0Configs.kI = Constants.flywheelConst.kI;
            slot0Configs.kD = Constants.flywheelConst.kD;
            m_leftMotor.getConfigurator().apply(slot0Configs, 0.050);
            //m_rightMotor.getConfigurator().apply(slot0Configs, 0.050);

            m_CommandSwerveDrivetrain = drivetrain;
            // periodic, run velocity control with slot 0 configs,
            // target velocity of 50 rps

            if (alliance.get() == DriverStation.Alliance.Red){
                target = Constants.redTargetPose;
            } else {
                target = Constants.blueTargetPose;
            }

    }


    @Override
    public void periodic(){

        Pose2d curretPose2d = m_CommandSwerveDrivetrain.getState().Pose;
        m_encoder = m_leftMotor.getVelocity().getValueAsDouble();





        double distanceMeters = curretPose2d.getTranslation().getDistance(target.getTranslation());    // meters

        distanceFeet = Units.metersToFeet(distanceMeters);



        distanceFeetRounded = (int) Units.metersToFeet(Math.round(distanceMeters));


        if(distanceFeet <= 22){
            speed = spedarray[distanceFeetRounded];
        } else {
            speed = 50;
        }





        SmartDashboard.putNumber("DistanceToTarget", distanceFeetRounded);
        SmartDashboard.putNumber("distnace", distanceFeet);
        SmartDashboard.putNumber("flywheelEncoder", m_encoder);
    }

    public double getRPM(){
        return speed;
    }

    public void flywheelSpeed(double sped){

        m_leftMotor.setControl(m_velocity.withVelocity(sped));
    }

    public void stop(){
        
        m_leftMotor.stopMotor();
    }

}