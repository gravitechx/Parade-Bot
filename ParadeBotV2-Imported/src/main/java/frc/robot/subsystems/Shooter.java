package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase{

    //initialize right and left motor BUT DO NOT GIVE IT IDS
    TalonSRX leftMotor;
    TalonSRX rightMotor;


    //make a constrctor that assigns motor ids to motors

    //constructor:
    public Shooter() {
        leftMotor = new TalonSRX(0);
        rightMotor = new TalonSRX(1);

    }


    //shoot method that takes in a double that is speed
    //method uses speed to spin motors
    public void spin(double speed){
        leftMotor.set(TalonSRXControlMode.PercentOutput, speed);
        rightMotor.set(TalonSRXControlMode.PercentOutput, -speed);

    
    }



}
