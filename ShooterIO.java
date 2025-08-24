package frc.robot.SubSystems.Shooter.IOs;

public interface ShooterIO {

    // General shooter methods
    double getAverageRPM();
    void setRPM(double targetRPM);
    void setMotorVoltage(double volts);

    // Left/right specific methods
    double getLeftVelocity();
    double getRightVelocity();
    void setLeftVoltage(double volts);
    void setRightVoltage(double volts);

    

    // Periodic update for real or simulated motors
    void updatePeriodic();
}
