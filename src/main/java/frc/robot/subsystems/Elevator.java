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

  private final yams.mechanisms.positional.Elevator elevator =
      new yams.mechanisms.positional.Elevator(SuperstructureConstants.elevatorConfig, motor);

  /** Go to a height and hold it. This command does not end on its own. */
  public Command run(Distance height) {
    return elevator.run(height);
  }

  /** Go to a height, and end once the carriage is within the tolerance of it. */
  public Command runTo(Distance height, Distance tolerance) {
    return elevator.runTo(height, tolerance);
  }

  /** Drive the elevator with a duty cycle from -1 to 1. The closed loop is not used. */
  public Command set(double dutyCycle) {
    return elevator.set(dutyCycle);
  }

  /** True while the carriage is within a tolerance of a height. */
  public Trigger near(Distance height, Distance tolerance) {
    return elevator.isNear(height, tolerance);
  }

  @Override
  public void periodic() {
    // Publishes the elevator's telemetry, and applies anything changed through live tuning.
    elevator.updateTelemetry();
  }

  @Override
  public void simulationPeriodic() {
    // Runs the elevator's physics simulation.
    elevator.simIterate();
  }
}
