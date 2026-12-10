package frc.robot.constants;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.KilogramSquareMeters;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.MetersPerSecondPerSecond;

import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Distance;
import yams.gearing.GearBox;
import yams.gearing.MechanismGearing;
import yams.motorcontrollers.SmartMotorControllerConfig;
import yams.motorcontrollers.SmartMotorControllerConfig.ControlMode;
import yams.motorcontrollers.SmartMotorControllerConfig.MotorMode;
import yams.motorcontrollers.SmartMotorControllerConfig.TelemetryVerbosity;

public class SuperstructureConstants {
  // Wrist
  public static final int wristMotorCanID = 2;
  public static final DCMotor wristMotorPhysical = DCMotor.getKrakenX44(1);
  public static final Angle minWristAngle = Degrees.of(0);
  public static final Angle maxWristAngle = Degrees.of(25);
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

  // Elevator
  public static final int elevatorMotorCanID = 3;
  public static final DCMotor elevatorMotorPhysical = DCMotor.getKrakenX60(1);
  public static final Distance maxElevatorDistance = Meters.of(1);
  public static final SmartMotorControllerConfig elevatorMotorConfig =
      new SmartMotorControllerConfig()
          .withControlMode(ControlMode.CLOSED_LOOP)
          .withDrumRadius(Inches.of(0.25), 24)
          .withClosedLoopController(10.0, 0.0, 0.0)
          .withSimClosedLoopController(10.0, 0.0, 0.0)
          .withTrapezoidalProfile(MetersPerSecond.of(1.0), MetersPerSecondPerSecond.of(1.0))
          .withFeedforward(new ElevatorFeedforward(0.0, 0.0, 0.0, 0.0))
          .withSimFeedforward(new ElevatorFeedforward(0.0, 0.0, 0.0, 0.0))
          .withGearing(new MechanismGearing(28 / 10))
          .withMotorInverted(false)
          .withIdleMode(MotorMode.BRAKE)
          .withStatorCurrentLimit(Amps.of(80.0))
          .withSupplyCurrentLimit(Amps.of(40.0))
          .withStartingPosition(Meters.of(0.0))
          .withTelemetry("elevatorMotor", TelemetryVerbosity.HIGH);

  // public static final ElevatorConfig elevatorConfig =
  //     new ElevatorConfig()
  //         .withHardLimits(Meters.of(0.0), maxElevatorDistance)
  //         .withCarriageWeight(Pounds.of(4.145))
  //         .withTelemetry("Elevator", TelemetryVerbosity.HIGH);

  // Shoulder
  public static final int shoulderMotorCanID = 4;
  public static final int shoulderCancoderID = 5;
  public static final DCMotor shoulderMotorPhysical = DCMotor.getKrakenX60(1);
  public static final Angle maxShoulderAngle = Degrees.of(160);
  public static final SmartMotorControllerConfig shoulderMotorConfig =
      new SmartMotorControllerConfig()
          .withControlMode(ControlMode.CLOSED_LOOP)
          // Feedback Constants (PID Constants)
          .withClosedLoopController(70, 0, 0)
          .withSimClosedLoopController(10, 0, 0)
          // .withTrapezoidalProfile(DegreesPerSecond.of(90), DegreesPerSecondPerSecond.of(45))
          // Feedforward Constants
          .withFeedforward(new ArmFeedforward(0, 0, 0))
          .withSimFeedforward(new ArmFeedforward(0, 0, 0))
          // Telemetry name and verbosity level
          .withTelemetry("wristMotor", TelemetryVerbosity.LOW)
          // Gearing from the motor rotor to final shaft.
          .withGearing(new MechanismGearing(3 / 1, 4 / 1, 68 / 10))
          // Motor properties to prevent over currenting.
          .withMotorInverted(true)
          .withIdleMode(MotorMode.COAST)
          .withStatorCurrentLimit(Amps.of(80))
          .withSupplyCurrentLimit(Amps.of(40))
          //   .withClosedLoopRampRate(Seconds.of(0.25))
          //   .withOpenLoopRampRate(Seconds.of(0.25))
          // MOI
          .withMomentOfInertia(KilogramSquareMeters.of(0.0190245794))
          .withSimStartingPosition(Degrees.of(0.0))
          .withUseExternalFeedbackEncoder(true)
          .withExternalEncoderInverted(true)
          .withExternalEncoderZeroOffset(Degrees.of(0.0));

  // public static final ArmConfig shoulderConfig =
  //     new ArmConfig()
  //         // The hard stops, used by the simulation.
  //         .withHardLimits(Degrees.of(0), maxShoulderAngle)
  //         // The length of the arm, used by the simulation.
  //         .withLength(Meters.of(1.0))
  //         // Telemetry name and how much to publish.
  //         .withTelemetry("Shoulder", TelemetryVerbosity.HIGH);

  // End Effector
  public static final int endEffectorMotorCanID = 7;
  public static final DCMotor endEffectorMotorPhysical = DCMotor.getKrakenX44(1);
  public static final SmartMotorControllerConfig endEffectorMotorConfig =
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
          .withTelemetry("endEffectorMotor", TelemetryVerbosity.LOW)
          // Gearing from the motor rotor to final shaft.
          .withGearing(new MechanismGearing(GearBox.fromReductionStages(5 / 1, 32 / 12, 32 / 12))) // TODO FIXME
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
