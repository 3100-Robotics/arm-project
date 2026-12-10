package frc.robot.commands;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Meters;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.EndEffector;
import frc.robot.subsystems.Shoulder;
import frc.robot.subsystems.Wrist;

public class ArmCommands {
    public static Command armCollect(EndEffector ee, Shoulder shoulder, Wrist wrist, Elevator elevator) {
        return Commands.parallel(
            elevator.elevatorSetHeight(Meters.of(0.2)),
            wrist.wristSetAngle(Degrees.of(30)),
            shoulder.shoulderSetAngle(Degrees.of(150)),
            ee.eeSetDuty(1)
        );
    }
}
