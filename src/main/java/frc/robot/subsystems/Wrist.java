// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.sbdc.loggerhead.core.LightSubsystem;
import com.sbdc.loggerhead.core.LoggerheadUtils;
import com.sbdc.loggerhead.logging.LogMode;
import com.sbdc.loggerhead.logging.Loggable;
import com.sbdc.loggerhead.logging.Loggerhead;
import com.sbdc.loggerhead.logging.Table;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.constants.SuperstructureConstants;
import yams.motorcontrollers.SmartMotorController;
import yams.motorcontrollers.remote.TalonFXWrapper;

public class Wrist extends LightSubsystem implements Loggable {

  private final TalonFX rawMotor = new TalonFX(SuperstructureConstants.wristMotorCanID);

  public final SmartMotorController motor =
      new TalonFXWrapper(
          rawMotor,
          SuperstructureConstants.wristMotorPhysical,
          SuperstructureConstants.wristMotorConfig.withSubsystem(this));

  public Wrist() {}

  public Command wristSetAngle(Angle angle) {
    return run(
        () -> {
          motor.setPosition(angle);
        });
  }

  public Command wristStop() {
    return run(
        () -> {
          motor.setDutyCycle(0);
        });
  }

  @Override
  public void periodic() {
    motor.updateTelemetry();
  }

  @Override
  public void simulationPeriodic() {
    motor.simIterate();
  }

  @Override
  public void setupLogging(Table parentTable, LogMode logMode, Loggerhead loggerhead) {
    LoggerheadUtils.setupBasicMotorLogging(
        "Wrist",
        parentTable,
        logMode,
        loggerhead,
        motor,
        LoggerheadUtils.DefaultSMCLoggingMode.PositionalAngular);
  }
}
