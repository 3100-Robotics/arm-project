// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.Degrees;

import com.sbdc.loggerhead.core.CommandXboxStyleController;
import com.sbdc.loggerhead.core.CommandXboxStyleController.OperatorsControllerType;
import com.sbdc.loggerhead.logging.LogMode;
import com.sbdc.loggerhead.logging.Loggerhead;
import com.sbdc.loggerhead.logging.Table;
import com.sbdc.loggerhead.logging.compoundlogger.LogNetworkXboxStyleController;
import com.sbdc.loggerhead.logging.compoundlogger.LogSubsystemCommands;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.commands.Autos;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Shoulder;
import frc.robot.subsystems.Wrist;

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

  private final CommandXboxStyleController dctl =
      new CommandXboxStyleController(0, OperatorsControllerType.PlayStation);

  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
    Loggerhead.getInstance()
        .getConfigurator()
        .setConfigureCallback(this::setupLogging)
        .addHook(DriverStation::isFMSAttached);
    Loggerhead.getInstance().initializeLogging();
  }

  public void setupLogging() {
    boolean fmsPresent = DriverStation.isFMSAttached();

    LogMode mainnetlm = fmsPresent ? LogMode.Both : LogMode.NetworkOnly;
    LogMode mainfilelm = fmsPresent ? LogMode.FileOnly : LogMode.NetworkOnly;

    Table rt = Loggerhead.getInstance().getRootTable();

    Table st = rt.getSubTable("Subsystems");

    st.getSubTable("Wrist")
        .addCompoundLogger(new LogSubsystemCommands("WristCommands", mainnetlm, wrist))
        .addLoggable(wrist, mainnetlm);
    st.getSubTable("Elevator")
        .addCompoundLogger(new LogSubsystemCommands("ElevatorCommands", mainnetlm, elevator))
        .addLoggable(elevator, mainnetlm);
    st.getSubTable("Shoulder")
        .addCompoundLogger(new LogSubsystemCommands("ShoulderCommands", mainnetlm, shoulder))
        .addLoggable(shoulder, mainnetlm);

    Table ct = rt.getSubTable("Controllers");

    ct.addCompoundLogger(new LogNetworkXboxStyleController("DriverController", dctl));
  }

  public void setupPeriodics(Robot robot) {
    robot.addPeriodic(Loggerhead.getInstance()::update, 0.02);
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
