package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.flywheel;
import frc.robot.subsystems.hood;
import frc.robot.subsystems.turret;

public class mockjesus extends Command {
    
    private flywheel m_Flywheel;
    private hood m_hood;
    private turret m_turret;

    public mockjesus(flywheel flywheel, hood hood, turret turret){
        m_Flywheel = flywheel;
        m_hood = hood;
        m_turret = turret;
        addRequirements(m_Flywheel, m_hood, m_turret);
    }
    
    
    
    @Override
    public void execute() {
        m_hood.setHood(.3404); //.3404.0   .2269  .1134
        m_Flywheel.flywheelSpeed(80);//50
        m_turret.setTurretPosition(0);
    }

    @Override
    public void end(boolean interrupted) {
        m_Flywheel.stop();
    }

    public boolean isFinished(){
        return false;
    }
}
