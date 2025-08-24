package frc.robot.SubSystems.Shooter.IOs;

public interface ShooterIO {

   
    double getAverageRPM();
    void setRPM(double targetRPM);
    void setMotorVoltage(double volts);

  
    double getLeftVelocity();
    double getRightVelocity();
    void setLeftVoltage(double volts);
    void setRightVoltage(double volts);

    

   
    void updatePeriodic();
}

