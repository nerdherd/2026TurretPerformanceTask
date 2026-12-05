package frc.robot.subsystems.TurretSwivel;

import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.command2.Subsystem;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Pose3d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Rotation3d;
import org.wpilib.math.geometry.Translation3d;

import com.ctre.phoenix6.configs.TalonFXConfiguration;

import frc.robot.subsystems.NerdDrivetrain;
import frc.robot.subsystems.template.TemplateSubsystem;
import frc.robot.util.nerd_logging.NerdLog;
import frc.robot.util.nerd_math.NerdyMath;


public class TurretSwivel extends TemplateSubsystem {

    double totalRotationalVelocity = this.getCurrentVelocity()*Math.TAU;

    private TurretSwivelConfiguration turretSwivelConfiguration;

    public TurretSwivel(String name, int motorID, Subsystem mode, double defaultValue, boolean useSubsystem){
        super(name, motorID, null, defaultValue, useSubsystem);
    }

    public TurretSwivel setTurretSwivelConfiguration(TurretSwivelConfiguration configuration){
        turretSwivelConfiguration = configuration;
        return this;
    }

    public static double getRobotRelativeAngle(double robotHeading, double desiredAngle){
        return (Math.TAU - desiredAngle) - robotHeading;
    }

    public boolean isReadyToShoot(NerdDrivetrain drivetrain){
        if(Math.abs(totalRotationalVelocity + drivetrain.getRotationalVelocity()) > turretSwivelConfiguration.maxVelocityTolerance())
            return false;
        if (isValueWithinTolerance(turretSwivelConfiguration.maxAngleTolerance()))
            return false;
        double angleDegrees = this.getCurrentPosition() * 360;
        if (angleDegrees < turretSwivelConfiguration.lowerAngleBound() || angleDegrees > turretSwivelConfiguration.upperAngleBound())
            return false;
        return true;
    }

    public void goToAngle(double desiredAngle){
        desiredAngle = NerdyMath.posMod(desiredAngle, 360);
        if(desiredAngle < turretSwivelConfiguration.lowerAngleBound() || desiredAngle > turretSwivelConfiguration.upperAngleBound())
            return;
        this.setDesiredValue(desiredAngle/360.0);
    }

    public Command goToAngleCommand(double desiredAngle) {
        return Commands.runOnce(() -> goToAngle(desiredAngle));
    }

    public Pose3d getRotatedPose3d(Pose3d oiriginalPose3d){
        return oiriginalPose3d.rotateAround(
            new Translation3d(turretSwivelConfiguration.relaPose2d().getTranslation()),
            new Rotation3d(Rotation2d.fromRotations(getCurrentPosition()))
        );
    }


    public Pose2d getRelativePose(){
        return turretSwivelConfiguration.relaPose2d();
    }

    public TurretSwivel configureMotors(TalonFXConfiguration configuration){
        this.configuration = configuration;
        // DogLog.log(kSubsystemTab + name + "/motor configs", configuration.toString());
        NerdLog.logData(name, primaryMotor, LOG_LEVEL.MEDIUM);
        applyMotorConfigs();
        return this;
    }
}