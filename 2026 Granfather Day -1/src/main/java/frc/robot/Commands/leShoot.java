package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.flywheel;
import frc.robot.subsystems.hood;
import frc.robot.subsystems.intake;

public class leShoot extends Command {

    private flywheel m_Flywheel;
    private hood m_Hood;







    public leShoot(flywheel flywheel, hood hood){
        
        m_Flywheel = flywheel;
        m_Hood = hood;

        addRequirements(m_Flywheel, m_Hood);
    }





    @Override
    public void execute() {
        m_Hood.setHood(m_Hood.getHoodAngle()); //.3404.0   .2269  .1134
        m_Flywheel.flywheelSpeed(m_Flywheel.getRPM());//50
    }

    @Override
    public void end(boolean interrupted) {
        m_Flywheel.stop();
    }

    public boolean isFinished(){
        return false;
    }
}