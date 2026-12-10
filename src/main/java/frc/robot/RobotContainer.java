// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.Degrees;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Shoulder;
import frc.robot.subsystems.Wrist;
import frc.robot.utils.CommandXboxStyleController;
import frc.robot.utils.CommandXboxStyleController.OperatorsControllerType;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final Elevator elevator = new Elevator();
  private final Shoulder shoulder = new Shoulder();
  private final Wrist wrist = new Wrist();

  private final CommandXboxStyleController dctl = new CommandXboxStyleController(0, OperatorsControllerType.PlayStation);

  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }

  private void configureBindings() {
    dctl.dpadDown().onTrue(shoulder.shoulderSetAngle(Degrees.of(90)));
    dctl.dpadUp().onTrue(shoulder.shoulderSetAngle(Degrees.of(0)));
    dctl.dpadRight().onTrue(shoulder.shoulderStop());
  }

  public Command getAutonomousCommand() {
    return Autos.exampleAuto();
  }
}
