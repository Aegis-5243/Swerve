package frc.robot.commands;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveSubsystem;

public class TimedDriveForward extends Command {
    private double time;
    private DriveSubsystem subsystem;
    private Timer timer;

    public TimedDriveForward(DriveSubsystem subsystem, double time){
        this.time = time;
        this.subsystem = subsystem;
        this.timer = new Timer();
        addRequirements(subsystem);

    }
    @Override
    public void initialize(){
        timer.start();

    }
    @Override
    public void execute(){
        subsystem.drive(new ChassisSpeeds (0.3,0,0));
    }
    @Override
    public void end(boolean interrupted){

    }
    @Override
    public boolean isFinished(){
        return timer.hasElapsed(time);
    }
}