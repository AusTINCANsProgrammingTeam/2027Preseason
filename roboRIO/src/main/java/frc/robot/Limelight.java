package frc.robot;

import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator;

public class Limelight {
    String name = Constants.kLimelightName;
    int[] validIDs = Constants.kValidLimelightIDs;

    Limelight(){
        LimelightHelpers.SetFiducialIDFiltersOverride("limelight", validIDs);
    }

    public void setPosFromTag(SwerveDrivePoseEstimator m_poseEstimator, double gyroRate){
        boolean doRejectUpdate = false;
        LimelightHelpers.SetRobotOrientation(name, m_poseEstimator.getEstimatedPosition().getRotation().getDegrees(), 0, 0, 0, 0, 0);
        LimelightHelpers.PoseEstimate mt2 = LimelightHelpers.getBotPoseEstimate_wpiBlue_MegaTag2(name);
        
        // if our angular velocity is greater than 360 degrees per second, ignore vision updates
        if(Math.abs(gyroRate) > 360)
        {
            doRejectUpdate = true;
        }
        if(mt2.tagCount == 0)
        {
            doRejectUpdate = true;
        }
        if(!doRejectUpdate)
        {
            m_poseEstimator.setVisionMeasurementStdDevs(VecBuilder.fill(.7,.7,9999999));
            m_poseEstimator.addVisionMeasurement(
                mt2.pose,
                mt2.timestampSeconds);
        }
    }
}
