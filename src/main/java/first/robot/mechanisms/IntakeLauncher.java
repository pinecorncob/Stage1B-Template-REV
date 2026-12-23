package first.robot.mechanisms;

import static org.wpilib.units.Units.Seconds;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import first.robot.simulation.SingleFlywheelSim;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.framework.RobotBase;
import org.wpilib.hardware.bus.CANPort;

public class IntakeLauncher implements Mechanism {

  private final SparkMax motor = new SparkMax(CANPort.CAN_S0, 5, MotorType.kBrushless);

  private final SingleFlywheelSim sim = SingleFlywheelSim.forIntakeLauncher(motor);

  public IntakeLauncher() {
    setDefaultCommand(idle());
  }

  public Command shoot() {
    return run(coroutine -> {
          coroutine.wait(Seconds.of(2));
          motor.setThrottle(0.9);
        })
        .named("shoot");
  }

  public Command intake() {
    return run(coroutine -> {
          motor.setThrottle(0.8);
        })
        .named("intake");
  }

  public Command outtake() {
    return run(coroutine -> {
          motor.setThrottle(-0.8);
        })
        .named("outtake");
  }

  public Command idle() {
    return run(coroutine -> {
          motor.setThrottle(0);
        })
        .named("idle");
  }

  public void simPeriodic() {
    if (RobotBase.isSimulation()) {
      sim.periodic();
    }
  }
}
