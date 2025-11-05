package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase{
    TalonSRX leftmotor;
    TalonSRX rightmotor;

    public void shooter(){
        leftmotor = new TalonSRX(0);
        rightmotor = new TalonSRX(1);
    }
    public void spin(double speed){
        leftmotor.set(TalonSRXControlMode.PercentOutput, speed);
        rightmotor.set(TalonSRXControlMode.PercentOutput, -speed);
    }

    }

