package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {

    //initialize right and left motor (id  0 and 1) talonSRX
    TalonSRX rightMotor;
    TalonSRX leftMotor;

    public Shooter() {
        rightMotor = new TalonSRX(0);
        leftMotor = new TalonSRX(1);
    }




    //shoot method that takes in a double that is speed

    public void shoot(double speed) {
        rightMotor.set(TalonSRXControlMode.PercentOutput, speed);
        leftMotor.set(TalonSRXControlMode.PercentOutput, -speed);
    }
    


}
