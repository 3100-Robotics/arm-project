package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.sbdc.loggerhead.core.LightSubsystem;
import com.sbdc.loggerhead.core.LoggerheadUtils;
import com.sbdc.loggerhead.logging.LogMode;
import com.sbdc.loggerhead.logging.Loggable;
import com.sbdc.loggerhead.logging.Loggerhead;
import com.sbdc.loggerhead.logging.Table;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.constants.SuperstructureConstants;
import yams.motorcontrollers.SmartMotorController;
import yams.motorcontrollers.remote.TalonFXWrapper;

public class EndEffector extends LightSubsystem implements Loggable {
    private final TalonFX rawMotor = new TalonFX(SuperstructureConstants.endEffectorMotorCanID);

  private final SmartMotorController motor =
      new TalonFXWrapper(
          rawMotor,
          SuperstructureConstants.endEffectorMotorPhysical,
          SuperstructureConstants.endEffectorMotorConfig
              .withSubsystem(this)
            );

  // private final Arm shoulder = new Arm(SuperstructureConstants.shoulderConfig, motor);

  public Command eeSetSpeed(AngularVelocity speed) {
    return run(
        () -> {
          motor.setVelocity(speed);
        });
  }

  public Command eeSetDuty(double dc) {
    return run(
        () -> {
          motor.setDutyCycle(dc);
        });
  }

  public Command eeStop() {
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
        "EndEffector",
        parentTable,
        logMode,
        loggerhead,
        motor,
        LoggerheadUtils.DefaultSMCLoggingMode.PositionalAngular);
  }
}
