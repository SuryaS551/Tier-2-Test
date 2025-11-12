package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;

public final class Constants {
  public static final Mode simMode = Mode.SIM;
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

  public static enum Mode {
    REAL,
    SIM,
    REPLAY
  }

  public static final class IDs {
    public static final int ELEVATOR_RIGHT = 22;
    public static final int ELEVATOR_LEFT = 21;

    public static final int ROLLER = 21;
    public static final int WRIST = 55;
  }
}