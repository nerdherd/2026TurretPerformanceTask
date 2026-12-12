package frc.robot.subsystems;

import org.wpilib.command2.CommandScheduler;
import frc.robot.Constants.LoggingConstants;
import frc.robot.util.nerd_logging.NerdLog;

/**
 * Coordinates subsystems
 * <p>
 * Provides commands to be bound to controller buttons that run individual subsystems as needed
 */
public class SuperSystem {
    public NerdDrivetrain swerveDrivetrain;
    public TurretSwivel turretSwivel;

    public SuperSystem(NerdDrivetrain swerveDrivetrain, TurretSwivel turretSwivel) {
        this.swerveDrivetrain = swerveDrivetrain;
        this.turretSwivel = turretSwivel;   
    }

    public void goToAngle(double desiredAngle) {
        if (desiredAngle >= 0 && desiredAngle <= 270) {
            turretSwivel.setDesiredValue(desiredAngle);
        }
    }

    public boolean isReadyToShoot() {
        if (turretSwivel.getCurrentPosition() <= 1.03*turretSwivel.getDesiredValue() && turretSwivel.getCurrentPosition() >= .97*turretSwivel.getDesiredValue()) {
            if (turretSwivel.getCurrentVelocity() < 3 && swerveDrivetrain.getChassisVelocities().vx < 3) {
                if (swerveDrivetrain.getChassisVelocities().vy < 3 && swerveDrivetrain.getChassisVelocities().omega <3) {
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
        boolean inTolerance = 
    }





    // ------------------------------------ logging ------------------------------------ //
    
    // /**
    //  * {@inheritDoc}
    //  */
    // @Override
    // public void initializeLogging() {
    //     super.initializeLogging();
    //     NerdLog.logData(LoggingConstants.kSupersystemTab + "/Command Scheduler", CommandScheduler.getInstance(), LOG_LEVEL.ALL);
    // }
}
