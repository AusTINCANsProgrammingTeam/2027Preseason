// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.FlywheelSim;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class spinnywheel extends SubsystemBase {
  /** Creates a new spinnywheel. */
  private SparkMax spinnyDaWheel;

  private final FlywheelSim  spinnyDaSim=
    new FlywheelSim(LinearSystemId.createFlywheelSystem(DCMotor.getNeo550(1), 5, 1), DCMotor.getNeo550(1));


  public spinnywheel() {
    spinnyDaWheel = new SparkMax(5, MotorType.kBrushless);
  }


  @Override
  public void periodic() {
    
  }
 
  @Override 
  public void simulationPeriodic() {
    double spinnyWheelVolts = spinnyDaWheel.getAppliedOutput() * spinnyDaWheel.getBusVoltage();
    spinnyDaSim.setInputVoltage(spinnyWheelVolts);
    spinnyDaSim.update(0.020);
  }
}
