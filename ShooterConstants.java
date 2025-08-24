// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.SubSystems.Shooter;

import frc.robot.Robot;
import frc.robot.SubSystems.Shooter.IOs.ShooterIO;
import frc.robot.SubSystems.Shooter.IOs.ShooterIOReal;
import frc.robot.SubSystems.Shooter.IOs.ShooterIOSim;

/** Add your docs here. */
public class ShooterConstants {
    public static final double GEAR = 1;

     public static final ShooterIO getShooterIO() {
        if (Robot.isReal()) {
            return new ShooterIOReal();
        } else {
            return new ShooterIOSim();
        }
}
}
