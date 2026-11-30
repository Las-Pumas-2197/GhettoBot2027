// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class robotdrive extends SubsystemBase {
    private SparkMax m_leftLeader = new SparkMax(2, MotorType.kBrushless);
    private SparkMax m_leftFollower = new SparkMax(5, MotorType.kBrushless);
    private SparkMax m_rightLeader = new SparkMax(4, MotorType.kBrushless);
    private SparkMax m_rightFollower = new SparkMax(8, MotorType.kBrushless);

  public robotdrive() {
    

  }
  public void driveRobot(double rightspeed, double leftspeed){
    double rightVolts = (rightspeed*-12);
    double leftVolts = (leftspeed*12);

    m_rightLeader.setVoltage(rightVolts);
    m_leftLeader.setVoltage(leftVolts);

    m_rightFollower.setVoltage(rightVolts);
    m_leftFollower.setVoltage(leftVolts);

  }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run

  }
}
