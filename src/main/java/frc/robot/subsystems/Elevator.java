package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.sbdc.loggerhead.util.LightSubsystem;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.constants.SuperstructureConstants;
import yams.motorcontrollers.SmartMotorController;
import yams.motorcontrollers.remote.TalonFXWrapper;

public class Elevator extends LightSubsystem {

  private final TalonFX rawMotor = new TalonFX(SuperstructureConstants.elevatorMotorCanID);

  private final SmartMotorController motor =
      new TalonFXWrapper(
          rawMotor,
          SuperstructureConstants.elevatorMotorPhysical,
          SuperstructureConstants.elevatorMotorConfig.withSubsystem(this));

//   private final yams.mechanisms.positional.Elevator elevator =
//       new yams.mechanisms.positional.Elevator(SuperstructureConstants.elevatorConfig, motor);

    public Command elevatorSetHeight(Distance distance) {
        return run(() -> {
            motor.setPosition(distance);
        });
    }

    public Command elevatorStop() {
        return run(() -> {
            motor.setDutyCycle(0);
        });
    }

  @Override
  public void periodic() {
    // Publishes the elevator's telemetry, and applies anything changed through live tuning.
    motor.updateTelemetry();
  }

  @Override
  public void simulationPeriodic() {
    // Runs the elevator's physics simulation.
    motor.simIterate();
  }
}
