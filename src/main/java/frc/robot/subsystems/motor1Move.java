package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import frc.robot.Constants;

public class motor1Move extends Subsystem {

    //our motor
    private TalonFX motor;

    // Constructor
    public void MyFirstSubsystem () {
        motor = new TalonFX(Constants.OperatorConstants.RobotID, Constants.OperatorConstants.RobotCANbus);
    }
    // Simple power -1 to 1
    public void setPower(double power) {
    motor.set(power);
    }
    // stop
    public void stop() {
        setPower(0);
    }
    }


