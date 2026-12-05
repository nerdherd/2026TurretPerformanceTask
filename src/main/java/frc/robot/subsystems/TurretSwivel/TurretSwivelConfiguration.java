package frc.robot.subsystems.TurretSwivel;

import org.wpilib.math.geometry.Pose2d;

public record TurretSwivelConfiguration(double lowerAngleBound, double upperAngleBound, Pose2d relaPose2d, double maxAngleTolerance, double maxVelocityTolerance) {
    public TurretSwivelConfiguration(){
        this(0, 0, Pose2d.ZERO, 0, 0);
    }

    public TurretSwivelConfiguration setLowerAngleBound(double lowerAngleBound){
        return new TurretSwivelConfiguration(lowerAngleBound, upperAngleBound, relaPose2d, maxAngleTolerance, maxVelocityTolerance);
    }

    public TurretSwivelConfiguration setUpperAngleBound(double upperAngleBound){
        return new TurretSwivelConfiguration(lowerAngleBound, upperAngleBound, relaPose2d, maxAngleTolerance, maxVelocityTolerance);
    }

    public TurretSwivelConfiguration setRelativePosition(Pose2d relaPose2d){
        return new TurretSwivelConfiguration(lowerAngleBound, upperAngleBound, relaPose2d, maxAngleTolerance, maxVelocityTolerance);
    }

    public TurretSwivelConfiguration setMaxAngleTollerance(double maxAngleTolerance){
        return new TurretSwivelConfiguration(lowerAngleBound, upperAngleBound, relaPose2d, maxAngleTolerance, maxVelocityTolerance);
    }

    public TurretSwivelConfiguration setMaxVelocityTolerance(double maxVelocityTolerance){
        return new TurretSwivelConfiguration(lowerAngleBound, upperAngleBound, relaPose2d, maxAngleTolerance, maxVelocityTolerance);
    }
}

