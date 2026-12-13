package frc.robot.subsystems;

import com.ctre.phoenix6.Orchestra;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.math.geometry.Twist2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.LimelightHelpers.LimelightResults;
import frc.robot.RobotContainer;

public class turret extends SubsystemBase {
    public RobotContainer m_robotcontainer;
    public Pose2d robotPos;
    public SparkMax m_motor;
    public SparkClosedLoopController m_controller;
    public LimelightResults m_lime;
    private SparkMaxConfig m_config;
    public RelativeEncoder turretEncoder;
    public double angleToTarget;
    public double turretPositon;
    public double realTurretPosition;
    public CommandSwerveDrivetrain m_CommandSwerveDrivetrain;
    private SparkBaseConfig test;
    public double curretRotation;
    public double newPostion;
    public double theRealRotation;
    public Pose2d target;
    //182.11 x
    //158.84 y
    //72 z



    public turret(CommandSwerveDrivetrain drivetrain){
        m_motor = new SparkMax(Constants.MotorIDS.turret, MotorType.kBrushless);
        m_controller = m_motor.getClosedLoopController();
        m_config = new SparkMaxConfig();
        turretEncoder = m_motor.getEncoder();
        var alliance = DriverStation.getAlliance();

        m_CommandSwerveDrivetrain = drivetrain;





        m_config.closedLoop
            .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
            // Set PID values for position control. We don't need to pass a closed
            // loop slot, as it will default to slot 0.
            .p(Constants.turretConst.kP)
            .i(Constants.turretConst.kI)
            .d(Constants.turretConst.kD)
            .outputRange(Constants.turretConst.kMinOutput, Constants.turretConst.kMaxOutput, ClosedLoopSlot.kSlot0);

        m_config.softLimit.forwardSoftLimit(6.35).reverseSoftLimit(-7.20).forwardSoftLimitEnabled(true).reverseSoftLimitEnabled(true);
            /* 
        m_config.closedLoop.maxMotion
            // Set MAXMotion parameters for position control. We don't need to pass
            // a closed loop slot, as it will default to slot 0.
            .cruiseVelocity(Constants.turretConst.kMaxMotionVelocity)
            .maxAcceleration(Constants.turretConst.kMaxMotionAcceleration)
            .allowedProfileError(1);
            */
        try{
        m_motor.configure(m_config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        System.out.println("!!Successfully configured turret motor!!");
        }
        catch (Exception e1){
        System.err.println("Failed to apply turret motor configurations: "+e1.toString());
        DriverStation.reportWarning("Failed to apply turret motor configuration",true);
        }

    }
    

    public void setTurretPosition(double setpoint){
        m_controller.setSetpoint(setpoint, ControlType.kPosition);
    }

    public void stop(){
        m_motor.stopMotor();
    }





    @Override
    public void periodic() {
    



        Pose2d currentPose = m_CommandSwerveDrivetrain.getState().Pose;
        Pose2d turretPose = currentPose.plus(Constants.turretTransfrom);

        Pose2d relativePose;
        double angleToHub;
        double headingSetpoint;
        double angleToMove;
        double moveY;
        double moveX;
        ChassisSpeeds robotspeed = m_CommandSwerveDrivetrain.getState().Speeds;
        var alliance = DriverStation.getAlliance();

        if(alliance.get() == DriverStation.Alliance.Blue && currentPose.getX() < 182.11){
            target = Constants.blueTargetPose;
        }else if(alliance.get() == DriverStation.Alliance.Blue && currentPose.getX() > 182.11 && currentPose.getY() > 158.84){
            target = Constants.leftBluePassPose;
        }else if(alliance.get() == DriverStation.Alliance.Blue && currentPose.getX() > 182.11 && currentPose.getY() < 158.84){
            target = Constants.rightBluePassPose;
        }else if(alliance.get() == DriverStation.Alliance.Red && currentPose.getX() < 469.11){
            target = Constants.redTargetPose;
        }else if(alliance.get() == DriverStation.Alliance.Red && currentPose.getX() > 469.11 && currentPose.getY() > 158.84){
            target = Constants.leftRedPassPose;
        }else if(alliance.get() == DriverStation.Alliance.Red && currentPose.getX() > 469.11 && currentPose.getY() < 158.84){
            target = Constants.rightRedPassPose;
        }
            
            relativePose = turretPose.relativeTo(target);

            angleToHub = Math.atan(relativePose.getY() / relativePose.getX());



            headingSetpoint = Units.radiansToDegrees(angleToHub) - turretPose.getRotation().getDegrees();

            theRealRotation = headingSetpoint / 25.19;        
        
        




        if (RobotBase.isReal()) {
            SmartDashboard.putNumber("turretEncoder",turretEncoder.getPosition());
            SmartDashboard.putNumber("turretPositoin", headingSetpoint);
            SmartDashboard.putNumber("ExpectedPosition", newPostion);


            // SmartDashboard.putNumber("elevator motor current draw", getCurrentDraw());
        } 
        

    }


    public double wireUnstucker(double position){
        if(position > -7.79){
            newPostion = position + 14.29;
            return newPostion;
        } else if (position < 6.5){
            newPostion = position - 14.29;
            return newPostion;
        } else {
            return position;
        }
    }


    public double getRightPostion(){
        return Constants.turretConst.rightPos - ((curretRotation/360)*14.29);
    }

    public double getMidPostion(){
        return Constants.turretConst.midPos - ((curretRotation/360)*14.29);
    }

    public double getLeftPostion(){
        return Constants.turretConst.leftPos - ((curretRotation/360)*14.29);
    }





    public double getPosition(){
       
        if(DriverStation.getAlliance().get() == DriverStation.Alliance.Red){
            return -theRealRotation;
        } else if (DriverStation.getAlliance().get() == DriverStation.Alliance.Blue){
            return -(theRealRotation + 7.145);
        }
       
       
       
        return -theRealRotation;
    }

    public void manualTurret(double speed){
        m_motor.set(speed);
    }

}
