package frc.robot;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.util.Units;

public class Constants {

    public static final Pose2d blueTargetPose = new Pose2d(Units.inchesToMeters(182.11),Units.inchesToMeters(158.84),new Rotation2d());
    public static final Pose2d redTargetPose = new Pose2d(Units.inchesToMeters(469.11),Units.inchesToMeters(158.84),new Rotation2d());
    public static final Pose2d leftBluePassPose = new Pose2d(Units.inchesToMeters(182.11),Units.inchesToMeters(233),new Rotation2d());
    public static final Pose2d rightBluePassPose = new Pose2d(Units.inchesToMeters(182.11),Units.inchesToMeters(82),new Rotation2d());
    public static final Pose2d leftRedPassPose = new Pose2d(Units.inchesToMeters(469.11),Units.inchesToMeters(233),new Rotation2d());
    public static final Pose2d rightRedPassPose = new Pose2d(Units.inchesToMeters(469.11),Units.inchesToMeters(82),new Rotation2d());



    public static final Transform2d turretTransfrom = new Transform2d(Units.inchesToMeters(-9.5),Units.inchesToMeters(27),new Rotation2d());

    public static class minMaxOutputConstants {
        public static final double kMinOutput = -0.1;
        public static final double kMaxOutput = 0.1;
    }

    public static final class MotorIDS{
        public static final int turret = 15;
        public static final int rightFlywheel = 99;
        public static final int leftFlywheel = 40;
        public static final int hopper = 12;
        public static final int intake = 10;
        public static final int hopperMover = 9;
        public static final int uptake = 13;
        public static final int uptake2 = 17;
        public static final int climber = 14;
        public static final int tonge = 20;
    }

    public static final class flywheelConst{
        public static final double angleDeg = 60.0;  // degrees
        public static final double g = 9.81;        //gravity
        public static final double radius = 0.051;  // wheel radius in meters

        public static final double kP = 0.04;
        public static final double kI = 0.0;
        public static final double kD = 0.000;
        public static final double kV = 0.118;
        public static final double kS = 0.013;
       

        public static final double kMaxMotionVelocity = 100000;
        public static final double kMaxMotionAcceleration = 1000000;

        public static final double kMinOutput = -1;
        public static final double kMaxOutput = 1;

        public static final double[] speeds = {
            38,
            38,
            39,//0
            38, //1
            38, //2
            38, //3
            40, //4
            42, //5
            44, //6 Change min^
            44, //7
            45, //8
            46, //9  Change .1135^
            46, //10
            47, //11
            48, //12
            49, //13
            50, //14
            51, //15 Change .2269^
            52, //16
            53, //17
            54, //18
            55, //19
            57 //20
        };
    }


    public static final class hopperConst{
        public static final double kP = 0;
        public static final double kI = 0;
        public static final double kD = 0;
        public static final double kFF = 0;

        public static final double kMaxMotionVelocity = 100000;
        public static final double kMaxMotionAcceleration = 1000000;
    }

    public static final class uptakeConst{
        public static final double kP = 0.03;
        public static final double kI = 0;
        public static final double kD = 0;
        public static final double kFF = 0;

        public static final double kMaxMotionVelocity = 100000;
        public static final double kMaxMotionAcceleration = 1000000;
    }

    public static final class intakeConst{
        public static final double kP = 1;
        public static final double kI = 0;
        public static final double kD = 0;
        public static final double kFF = 0;

        public static final double kMaxMotionVelocity = 1;
        public static final double kMaxMotionAcceleration = 1;
    }

    public static final class turretConst{

        public static final double kP = 0.3;
        public static final double kI = 0;
        public static final double kD = 0;
        public static final double kFF = 0;


        public static final double kMaxMotionVelocity = 1;
        public static final double kMaxMotionAcceleration = 1;

        public static final double kforwardSoftLimit = 0;
        public static final double kreverseSoftLimit = 0;

        public static final double kMinOutput = -0.3;
        public static final double kMaxOutput = 0.3;

        public static final double rightPos = 4.21;
        public static final double midPos = 0;
        public static final double leftPos = -4.5;
     
    }

        public static final class hoodConst{
        public static final double kP = 1;
        public static final double kI = 0.0001;
        public static final double kD = 0;
        public static final double kFF = 0.1;

        public static final double kMaxMotionVelocity = 1;
        public static final double kMaxMotionAcceleration = 1;

        public static final double kMinOutput = -.08;
        public static final double kMaxOutput = .08;

        public static final double[] hoodAngle = { 
            0,
            .1134,
            .2269,
            .3404
         };
        
    }







}
