package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
    TalonSRX rmotor;
    TalonSRX lmotor;

    public Shooter() {
        rmotor = new TalonSRX(0);
        lmotor = new TalonSRX(1);
    }

    public void spin(double speed) {
        rmotor.set(TalonSRXControlMode.PercentOutput, speed);
        lmotor.set(TalonSRXControlMode.PercentOutput, speed);
    }


    
}
