// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

public final class Autos {
  private final SendableChooser<Command> autoPicker = new SendableChooser<>();

  public Autos() {
    // 2. Add autonomous options
    autoPicker.setDefaultOption("Example Auto", exampleAuto());
    autoPicker.addOption("None", Commands.none());

    // 3. Publish the chooser to the dashboard
    SmartDashboard.putData("Auto Selector", autoPicker);
  }

  /** Example static factory for an autonomous command. */
  public static Command exampleAuto() {
    return Commands
        .none();
  }
}
