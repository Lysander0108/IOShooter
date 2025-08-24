package frc.robot.SubSystems.Shooter.IOs;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.controls.VelocityDutyCycle;
import frc.robot.SubSystems.Shooter.ShooterConstants;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Voltage;

public class ShooterIOReal implements ShooterIO {
    private final StatusSignal<Voltage> voltageSignalOne;
    private final StatusSignal<Voltage> voltageSignalTwo;

    private final StatusSignal<AngularVelocity> velocitySignalOne;
    private final StatusSignal<AngularVelocity> velocitySignalTwo;

    private final TalonFX shooterMotorOne;
    private final TalonFX shooterMotorTwo;

    public ShooterIOReal() {
        shooterMotorOne = new TalonFX(10);
        shooterMotorTwo = new TalonFX(12);

        TalonFXConfiguration motorOneConfig = new TalonFXConfiguration();
        TalonFXConfiguration motorTwoConfig = new TalonFXConfiguration();

        motorOneConfig.Feedback.SensorToMechanismRatio = ShooterConstants.GEAR;
        motorTwoConfig.Feedback.SensorToMechanismRatio = ShooterConstants.GEAR;

        motorOneConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        motorTwoConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        shooterMotorOne.getConfigurator().apply(motorOneConfig);
        shooterMotorTwo.getConfigurator().apply(motorTwoConfig);

        voltageSignalOne = shooterMotorOne.getMotorVoltage();
        voltageSignalTwo = shooterMotorTwo.getMotorVoltage();

        velocitySignalOne = shooterMotorOne.getVelocity();
        velocitySignalTwo = shooterMotorTwo.getVelocity();
    }

    @Override
    public double getAverageRPM() {
        double rpm1 = getLeftVelocity();
        double rpm2 = getRightVelocity();
        return (rpm1 + rpm2) / 2.0;
    }

    @Override
    public void setRPM(double targetRPM) {
        double targetVelocity = targetRPM * 2048 / 600.0; // convert RPM → sensor units
        shooterMotorOne.setControl(new VelocityDutyCycle(targetVelocity));
        shooterMotorTwo.setControl(new VelocityDutyCycle(targetVelocity));
    }

    @Override
    public void setMotorVoltage(double volts) {
        shooterMotorOne.setVoltage(volts);
        shooterMotorTwo.setVoltage(volts);
    }

    @Override
    public double getLeftVelocity() {
        return velocitySignalOne.getValueAsDouble() * 600.0 / 2048.0; // sensor units → RPM
    }

    @Override
    public double getRightVelocity() {
        return velocitySignalTwo.getValueAsDouble() * 600.0 / 2048.0; // sensor units → RPM
    }

    @Override
    public void setLeftVoltage(double volts) {
        shooterMotorOne.setVoltage(volts);
    }

    @Override
    public void setRightVoltage(double volts) {
        shooterMotorTwo.setVoltage(volts);
    }

    @Override
    public void updatePeriodic() {
        BaseStatusSignal.refreshAll(
                voltageSignalOne, voltageSignalTwo,
                velocitySignalOne, velocitySignalTwo);
    }
}
