package org.firstinspires.ftc.teamcode.config.subsystems;

import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.hardware.impl.ServoEx;

public class Intake implements Subsystem {
    public static final Intake INSTANCE = new Intake();
    private Intake() { }

    private ServoEx claw = new ServoEx("claw_servo");  //claw, clawRot, intakeRot1, intakeRot2;
    private ServoEx clawRot = new ServoEx("claw_servo");
    private ServoEx armLeft = new ServoEx("armL");
    private ServoEx armRight = new ServoEx("armR");

}