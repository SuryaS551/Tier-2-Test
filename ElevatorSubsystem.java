package frc.robot.subsystems;
import static edu.wpi.first.units.Units.Meters;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ElevatorSubsystem extends SubsystemBase{
    private TalonFX leftMotor;
    private TalonFX rightMotor;
    private final ElevatorSim elevatorSim = new ElevatorSim(
        LinearSystemId.createElevatorSystem(
            DCMotor.getKrakenX60(2), 
            10, 
            0.0762, 
            10)
        ,
        DCMotor.getKrakenX60(2), 
        Units.inchesToMeters(15), 
        Units.inchesToMeters(90), 
        false, 
        Units.inchesToMeters(15));

    public <leftMotor> ElevatorSubsystem(){
        leftMotor = new TalonFX(Constants.IDs.ELEVATOR_LEFT,"MainCANivore");
        rightMotor = new TalonFX(Constants.IDs.ELEVATOR_RIGHT,"MainCANivore");

        var configuration = new TalonFXConfiguration()
                .withCurrentLimits(
                    new CurrentLimitsConfigs()
                        .withStatorCurrentLimit(60)
                ).withSlot0(
                    new Slot0Configs()
                );
        leftMotor.getConfigurator().apply(configuration);
        rightMotor.getConfigurator().apply(configuration);

        leftMotor.setControl(new Follower(Constants.IDs.ELEVATOR_RIGHT, true));

        leftMotor.setPosition(0);
        rightMotor.setPosition(0);
        SmartDashboard.putNumber("Elevator Encoder Reading", getEncoderMeasurement());
    }

    public void setPosition(double speed){
        rightMotor.set(speed);
        elevatorSim.setInputVoltage(speed*12);
    }

    public double getEncoderMeasurement(){
        return rightMotor.getPosition().getValueAsDouble();
    }

    public Distance getElevatorPosition(){
        return Meters.of(elevatorSim.getPositionMeters());
    }

    public void stopMotor(){
        rightMotor.stopMotor();
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Elevator Encoder", getEncoderMeasurement());
        SmartDashboard.putNumber("Elevator Current", rightMotor.getTorqueCurrent().getValueAsDouble());
    }
}