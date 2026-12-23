/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.opmode;

import first.robot.Robot;
import org.wpilib.command3.Trigger;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop
public class MyTeleop extends PeriodicOpMode {
  private final Robot robot;
  private final CommandXboxController xbox = new CommandXboxController(0);

  /** The Robot instance is passed into the opmode via the constructor. */
  public MyTeleop(Robot robot) {
    this.robot = robot;

    // setting the default command to arcade drive instead of idle while in teleop
    robot.drivetrain.setDefaultCommand(
        robot.drivetrain.arcadeDrive(() -> -xbox.getLeftY(), () -> xbox.getRightX() * 0.5));

    Trigger leftBumper = new Trigger(xbox.leftBumper());
    leftBumper.whileTrue(robot.intakeLauncher.intake());
    leftBumper.whileTrue(robot.feeder.intake());

    Trigger rightBumper = new Trigger(xbox.rightBumper());
    rightBumper.whileTrue(robot.intakeLauncher.shoot());
    rightBumper.whileTrue(robot.feeder.feed());

    Trigger aButton = new Trigger(xbox.a());
    aButton.whileTrue(robot.intakeLauncher.outtake());
    aButton.whileTrue(robot.feeder.outtake());
  }

  @Override
  public void periodic() {
    /* Called periodically (set time interval) while the robot is enabled. */

  }
}
