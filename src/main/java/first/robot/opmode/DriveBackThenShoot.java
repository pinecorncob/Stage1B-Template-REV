package first.robot.opmode;

import static org.wpilib.units.Units.Seconds;

import first.robot.Robot;
import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;

public class DriveBackThenShoot {

  private final Robot robot;

  public DriveBackThenShoot(Robot robot) {
    this.robot = robot;
  }

  public Command autoCommand() {
    // check norequirements vs run
    return Command.noRequirements(
            coroutine -> {
              coroutine.await(
                  robot.drivetrain.arcadeDrive(() -> -0.2, () -> 0.0).withTimeout(Seconds.of(2.0)));
              coroutine.awaitAll(robot.intakeLauncher.shoot(), robot.feeder.feed());
              coroutine.yield();
            })
        .named("drive back then shoot");
  }

  public void start() {
    Scheduler.getDefault().schedule(autoCommand());
  }
}
