package frc.robot.subsystems;

import frc.robot.subsystems.template.TemplateSubsystem;
import frc.robot.Constants;


public class TurretSwivel extends TemplateSubsystem {

    public TurretSwivel() {
        super(
            "TurretSwivel",
            Constants.TurretSwivelConstant.kTurretSwivelMotorID,
            Constants.TurretSwivelConstant.kTurretSwivelMode,
            0,
            Constants.USE_SUBSYSTEMS);
    }

    
}
