package frc.robot.constants;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.KilogramSquareMeters;

import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.units.measure.Angle;
import yams.gearing.GearBox;
import yams.gearing.MechanismGearing;
import yams.motorcontrollers.SmartMotorControllerConfig;
import yams.motorcontrollers.SmartMotorControllerConfig.ControlMode;
import yams.motorcontrollers.SmartMotorControllerConfig.MotorMode;
import yams.motorcontrollers.SmartMotorControllerConfig.TelemetryVerbosity;

public class SuperstructureConstants {
    public static final int wristMotorCanID = 2;
    public static final DCMotor wristMotorPhysical =  DCMotor.getKrakenX44(1);
    public static final Angle minWristAngle = Degrees.of(0);
    public static final SmartMotorControllerConfig wristMotorConfig =
      new SmartMotorControllerConfig()
          .withControlMode(ControlMode.CLOSED_LOOP)
          // Feedback Constants (PID Constants)
          .withClosedLoopController(70, 0, 0)
          .withSimClosedLoopController(10, 0, 0)
          // .withTrapezoidalProfile(DegreesPerSecond.of(90), DegreesPerSecondPerSecond.of(45))
          .withStartingPosition(minWristAngle)
          // Feedforward Constants
          .withFeedforward(new ArmFeedforward(0, 0, 0))
          .withSimFeedforward(new ArmFeedforward(0, 0, 0))
          // Telemetry name and verbosity level
          .withTelemetry("wristMotor", TelemetryVerbosity.LOW)
          // Gearing from the motor rotor to final shaft.
          .withGearing(new MechanismGearing(GearBox.fromReductionStages(5 / 1, 32 / 12, 32 / 12)))
          // Motor properties to prevent over currenting.
          .withMotorInverted(true)
          .withIdleMode(MotorMode.COAST)
          .withStatorCurrentLimit(Amps.of(80))
          .withSupplyCurrentLimit(Amps.of(40))
          //   .withClosedLoopRampRate(Seconds.of(0.25))
          //   .withOpenLoopRampRate(Seconds.of(0.25))
          // MOI
          .withMomentOfInertia(KilogramSquareMeters.of(0.0190245794));


}
