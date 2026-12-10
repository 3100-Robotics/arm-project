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
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.constants.SuperstructureConstants;
import yams.motorcontrollers.SmartMotorController;
import yams.motorcontrollers.remote.TalonFXWrapper;

public class Shoulder extends LightSubsystem implements Loggable {

  private final TalonFX rawMotor = new TalonFX(SuperstructureConstants.shoulderMotorCanID);
  private final CANcoder cancoder = new CANcoder(SuperstructureConstants.shoulderCancoderID);

  private final SmartMotorController motor =
      new TalonFXWrapper(
          rawMotor,
          SuperstructureConstants.shoulderMotorPhysical,
          SuperstructureConstants.shoulderMotorConfig
              .withSubsystem(this)
              .withExternalEncoder(cancoder));

  // private final Arm shoulder = new Arm(SuperstructureConstants.shoulderConfig, motor);

  public Command shoulderSetAngle(Angle angle) {
    return run(
        () -> {
          motor.setPosition(angle);
        });
  }

  public Command shoulderStop() {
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
        "Shoulder",
        parentTable,
        logMode,
        loggerhead,
        motor,
        LoggerheadUtils.DefaultSMCLoggingMode.PositionalAngular);
  }
}
