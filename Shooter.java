package frc.robot.SubSystems.Shooter;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.SubSystems.Shooter.IOs.ShooterIO;

public class Shooter extends SubsystemBase {

    private final ShooterIO shooterIO = ShooterConstants.getShooterIO();

    private double leftSetPoint;
    private double rightSetPoint;

    public Shooter() {
     }

    public double getAverageRPM() {
        return (shooterIO.getLeftVelocity() + shooterIO.getRightVelocity()) / 2.0;
    }

    public void setRPM(double targetRPM) {
        double maxRPM = 6380.0;
        double voltageFraction = (targetRPM / maxRPM) * 12.0;

        shooterIO.setLeftVoltage(voltageFraction);
        shooterIO.setRightVoltage(voltageFraction);

        leftSetPoint = targetRPM;
        rightSetPoint = targetRPM;
    }

    public void setMotorVoltage(double volts) {
        shooterIO.setLeftVoltage(volts);
        shooterIO.setRightVoltage(volts);
    }

    public double getLeftSpeed() {
        return shooterIO.getLeftVelocity();
    }

    public double getRightSpeed() {
        return shooterIO.getRightVelocity();
    }

    public double getLeftSetPoint() {
        return leftSetPoint;
    }

    public double getRightSetPoint() {
        return rightSetPoint;
    }

    @Override
    public void periodic() {
        shooterIO.updatePeriodic();
    }
}
