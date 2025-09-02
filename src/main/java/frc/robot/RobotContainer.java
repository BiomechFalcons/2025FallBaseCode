// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.ArmConstants;
import frc.robot.Constants.DriverButtonBindings;
import frc.robot.Constants.OIConstants;
import frc.robot.subsystems.DriveSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.POVButton;
import com.pathplanner.lib.auto.NamedCommands;
import com.pathplanner.lib.commands.PathPlannerAuto;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import java.util.HashMap;

import com.ctre.phoenix.motorcontrol.can.VictorSPX;

/*
 * This class is where the bulk of the robot should be declared.  Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls).  Instead, the structure of the robot
 * (including subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems
  public final DriveSubsystem m_robotDrive = new DriveSubsystem();
  private final SendableChooser<int[]> driverChooser = new SendableChooser<>();
  public SparkMax armMotor = new SparkMax(14, MotorType.kBrushless);

  // The driver's controller
  CommandXboxController m_driverController = new CommandXboxController(OIConstants.kDriverControllerPort);
  XboxController m_emergencyController = new XboxController(1);  
  
  /**
   * The container for the robot. Contains subsystems, OI devices, and commands.
   */
  public RobotContainer() {
    m_driverController.povUp().onTrue(new InstantCommand(() -> armMotor.set(0.2))) 
                            .onFalse(new InstantCommand(()-> armMotor.set(0)));
    m_driverController.povDown().onTrue(new InstantCommand(() -> armMotor.set(-0.1)))
                              .onFalse(new InstantCommand(()-> armMotor.set(0)));                         

  }

  

  public void registerAutoCommands() {
    
  }


  /**
   * Autonomous Functions
   */
  public Command twoCoralAutoRight() {
    try {
      return new PathPlannerAuto("2 Coral Auto Right");
    } catch (Exception e) {
      System.out.println("Error " + e);
      return Commands.none();
    }
  }

  
  public Command runTestAuto(){
    try {
      return new PathPlannerAuto("test");
    } catch (Exception e) {
      System.out.println("Error " + e);
      return Commands.none();
    }
  }
  
  public Command twoCoralAutoLeft() {
    System.out.println("Two Coral Auto Left");
    try {
      return new PathPlannerAuto("2 Coral Auto Left");
    } catch (Exception e) {
      System.out.println("Error " + e);
      return Commands.none();
    }
  }

  public Command redTwoCoralAutoLeft() {
    System.out.println("2 Coral Auto Left Red");
    try {
      return new PathPlannerAuto("2 Coral Auto Left Red");
    } catch (Exception e) {
      System.out.println("Error " + e);
      return Commands.none();
    }
  }  

  public Command oneCoralAutoLeft() {
    try {
      return new PathPlannerAuto("1 Coral Auto Left");
    } catch (Exception e) {
      System.out.println("Error " + e);
      return Commands.none();
    }
  }

  public Command twoCoral() {
    return new SequentialCommandGroup(
      new PathPlannerAuto("1 Coral Auto Right"),
      new PathPlannerAuto("1 coral get coral")
    );
  }

  public Command oneCoralAutoRight() {
    try {
      return new PathPlannerAuto("1 Coral Auto Right");
    } catch (Exception e) {
      System.out.println("Error " + e);
      return Commands.none();
    }
  }
  // 1 Coral Auto Left

  public Command oneCoralAutoStraight() {
    try {
      return new PathPlannerAuto("1 Coral Auto Straight");
    } catch (Exception e) {
      System.out.println("Error " + e);
      return Commands.none();
    }
  }
  /**
   * End of Autonomous Functions
      * @return 
      */

}