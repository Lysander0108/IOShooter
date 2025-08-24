package frc.robot.SubSystems.Shooter.IOs;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import frc.robot.SubSystems.Shooter.ShooterConstants;

public class ShooterIOSim implements ShooterIO {

    private final DCMotorSim motorSimOne;
    private final DCMotorSim motorSimTwo;

    public ShooterIOSim() {
        motorSimOne = new DCMotorSim(
                LinearSystemId.createDCMotorSystem(DCMotor.getFalcon500(1), 0.05, ShooterConstants.GEAR),
                DCMotor.getFalcon500(1));
        motorSimTwo = new DCMotorSim(
                LinearSystemId.createDCMotorSystem(DCMotor.getFalcon500(1), 0.05, ShooterConstants.GEAR),
                DCMotor.getFalcon500(1));
    }

    
    public double getAverageRPM() {
        return (getLeftVelocity() + getRightVelocity()) / 2.0;
    }


    public void setRPM(double targetRPM) {
        double maxRPM = 6380.0;
        double voltage = (targetRPM / maxRPM) * 12.0;
        setLeftVoltage(voltage);
        setRightVoltage(voltage);
    }

   
    public void setMotorVoltage(double volts) {
        setLeftVoltage(volts);
        setRightVoltage(volts);
    }

    
    public double getLeftVelocity() {
        return motorSimOne.getAngularVelocityRadPerSec() * 60.0 / (2.0 * Math.PI);
    }

    public double getRightVelocity() {
        return motorSimTwo.getAngularVelocityRadPerSec() * 60.0 / (2.0 * Math.PI);
    }

   
    public void setLeftVoltage(double volts) {
        motorSimOne.setInputVoltage(volts);
    }

  
    public void setRightVoltage(double volts) {
        motorSimTwo.setInputVoltage(volts);
    }

    @Override
    public void updatePeriodic() {
        double dt = 0.02;
        motorSimOne.update(dt);
        motorSimTwo.update(dt);
    }
}
