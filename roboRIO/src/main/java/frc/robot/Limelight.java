package frc.robot;

import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import java.util.Optional;

public class Limelight {
  String name = Constants.kLimelightName;
  int[] validIDs = Constants.kValidLimelightIDs;
  Optional<Alliance> ally;

  Limelight() {
    LimelightHelpers.SetFiducialIDFiltersOverride("limelight", validIDs);
    ally = DriverStation.getAlliance();
  }

  public boolean setPosFromTag(SwerveDrivePoseEstimator m_poseEstimator, double gyroRate) {
    if (ally.isPresent()) {
      boolean doRejectUpdate = false;
      LimelightHelpers.SetRobotOrientation(
          name, m_poseEstimator.getEstimatedPosition().getRotation().getDegrees(), 0, 0, 0, 0, 0);
      LimelightHelpers.PoseEstimate mt2;

      // if our angular velocity is greater than 360 degrees per second, ignore vision updates
      if (ally.get() == Alliance.Blue) {
        mt2 = LimelightHelpers.getBotPoseEstimate_wpiBlue_MegaTag2(name);
      } else {
        mt2 = LimelightHelpers.getBotPoseEstimate_wpiRed_MegaTag2(name);
      }

      doRejectUpdate = Math.abs(gyroRate) > 360 || mt2.tagCount == 0;

      if (!doRejectUpdate) {
        // https://docs.limelightvision.io/docs/docs-limelight/pipeline-apriltag/apriltag-robot-localization-megatag2
        // numbers are from the Using WPILib's Pose Estimator section
        m_poseEstimator.setVisionMeasurementStdDevs(VecBuilder.fill(.7, .7, 9999999));
        m_poseEstimator.addVisionMeasurement(mt2.pose, mt2.timestampSeconds);
      }
      return true;
    } else {
      System.err.println("No alliance!");
      return false;
    }
  }
}
