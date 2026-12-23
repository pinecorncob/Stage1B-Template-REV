/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot;

import first.robot.mechanisms.Drivetrain;
import first.robot.mechanisms.Feeder;
import first.robot.mechanisms.IntakeLauncher;
import first.robot.simulation.DrivetrainSim;
import first.robot.simulation.FuelSim;
import org.wpilib.command3.Scheduler;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.framework.RobotBase;

/**
 * The methods in this class are called automatically as described in the OpModeRobot documentation.
 * OpMode classes anywhere in the package (or sub-packages) where this class is located are
 * automatically registered to display in the Driver Station. If you change the name of this class
 * or the package after creating this project, you must also update the Main.java file in the
 * project.
 */
public class Robot extends OpModeRobot {

  /**
   * This function is run when the robot is first started up and should be used for any
   * initialization code.
   */
  public final Feeder feeder = new Feeder();

  public final IntakeLauncher intakeLauncher = new IntakeLauncher();
  public final Drivetrain drivetrain = new Drivetrain();

  private final DrivetrainSim drivetrainSim =
      new DrivetrainSim(drivetrain.leftLeader, drivetrain.rightLeader);

  public Robot() {}

  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
    intakeLauncher.simPeriodic();
    feeder.simPeriodic();

    if (RobotBase.isSimulation()) {
      drivetrainSim.periodic();
      FuelSim.periodic();
    }
  }
}
