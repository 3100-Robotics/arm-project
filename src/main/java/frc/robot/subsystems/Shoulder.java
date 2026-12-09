package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.sbdc.loggerhead.util.LightSubsystem;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.constants.SuperstructureConstants;
import yams.mechanisms.positional.Arm;
import yams.motorcontrollers.SmartMotorController;
import yams.motorcontrollers.remote.TalonFXWrapper;


public class Shoulder extends LightSubsystem {

  private final TalonFX rawMotor = new TalonFX(SuperstructureConstants.shoulderMotorCanID);
  private final CANcoder cancoder = new CANcoder(SuperstructureConstants.shoulderCancoderID);

  private final SmartMotorController motor =
      new TalonFXWrapper(
          rawMotor,
          SuperstructureConstants.shoulderMotorPhysical,
          SuperstructureConstants.shoulderMotorConfig
              .withSubsystem(this)
              .withExternalEncoder(cancoder));

  private final Arm shoulder = new Arm(SuperstructureConstants.shoulderConfig, motor);

  public Command shoulderSetAngle(Angle angle) {
    return run(
        () -> {
          // shoulder.setMechanismPositionSetpoint(angle);
          motor.setPosition(angle);
          System.out.println("Bestie!");
        }
    );
  }

  public Command shoulderStop() {
    return run(
        () -> {
          shoulder.set(0);
        });
  }

  @Override
  public void periodic() {
    // Publishes the arm's telemetry, and applies anything changed through live tuning.
    shoulder.updateTelemetry();
  }

  @Override
  public void simulationPeriodic() {
    // Runs the arm's physics simulation.
    shoulder.simIterate();
  }
}
