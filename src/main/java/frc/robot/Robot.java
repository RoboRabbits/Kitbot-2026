package frc.robot;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.event.EventLoop;
import edu.wpi.first.wpilibj.motorcontrol.MotorControllerGroup;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

public class Robot extends TimedRobot {

  // Drive Motors (CAN IDs must match your hardware)
  private final SparkMax m_leadleftMotor = new SparkMax(7, MotorType.kBrushed);
  private final SparkMax m_leadrightMotor = new SparkMax(6, MotorType.kBrushed);
  private final SparkMax m_leftMotor2 = new SparkMax(4,MotorType.kBrushed);
  private final SparkMax m_rightMotor2 = new SparkMax(3, MotorType.kBrushed);
  // Mechanism Motors
  private final SparkMax m_ballShooter = new SparkMax(5, MotorType.kBrushed);
  private final SparkMax m_ballKeeper = new SparkMax(2, MotorType.kBrushed);
  
  
  // Drive
  private final DifferentialDrive m_robotDrive =
      new DifferentialDrive(m_leadleftMotor::set, m_leadrightMotor::set);

  // Controller
  private final XboxController m_controller = new XboxController(0);

  // Timer
  private final Timer m_timer = new Timer();

  // Toggle variables
  private boolean motor3Inverted = false;
  private boolean lastBButton = false;


  @Override
  public void robotInit() {
    
  }

  @Override
  public void autonomousInit() {
    m_timer.restart();
  }

  @Override
  public void autonomousPeriodic() {
    if (m_timer.get() < 2.0) {
      m_robotDrive.arcadeDrive(0.5, 0.0);
    } else {
      m_robotDrive.stopMotor();
    }
  }

  @Override
  public void teleopPeriodic() {
    
    SparkMaxConfig followerConfigLeft = new SparkMaxConfig();
    SparkMaxConfig followerConfigRight = new SparkMaxConfig();

    followerConfigRight.follow(6);
    followerConfigLeft.follow(7);
    
    m_leftMotor2.configure(followerConfigLeft, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_rightMotor2.configure(followerConfigRight, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    
    m_robotDrive.arcadeDrive(
    // Set l/r motion to right thumbstick    
    //m_controller.getRightX(),
        // Set l/r and f/b motion to left thumbstick
        m_controller.getLeftX(),
        -m_controller.getLeftY()
        );
  
        
        
    
    if (m_controller.getLeftTriggerAxis() > 0.5) {

      // Set power to 60% when in intake mode, so we don't shoot at the same time
      double keeperOutput = -1;
      m_ballShooter.set(.6);
      m_ballKeeper.set(keeperOutput);
  
    } else {

      if (m_controller.getRightTriggerAxis() > 0.5) {

        // Set power to 100% when in shooter mode
        double keeperOutput = 1;
        m_ballShooter.set(1);
        m_ballKeeper.set(keeperOutput);
  
      } else {

        m_ballShooter.set(0.0);
        m_ballKeeper.set(0.0);

      }

    }


    // Shooter + Keeper control
    //if (m_controller.getAButton()) {

      //double keeperOutput = 1;

      //if (motor3Inverted) {
        //keeperOutput = -keeperOutput;
        // Set power to 60% when in intake mode, so we don't shoot at the same time
        //m_ballShooter.set(.6);
      //} else {
        // Set power to 100% when in shooter mode, because 60% is not enough to shoot     
        //m_ballShooter.set(1);
      //}
    
      //m_ballKeeper.set(keeperOutput);

    //} else {
      //m_ballShooter.set(0.0);
      //m_ballKeeper.set(0.0);
    //}
  }
}