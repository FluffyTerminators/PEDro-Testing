package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.geometry.*;
import com.pedropathing.paths.*;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathChain;
import com.pedropathing.paths.PathBuilder;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous(name = "Example Auto", group = "Examples")
public class PedroPathingTestAuto extends OpMode {
    private Follower follower;
    private GeneratedPaths generatedPaths;
    private final Timer timer = new Timer();

    @Override
    public void init() {
        follower = Constants.createFollower(hardwareMap);
        generatedPaths = new GeneratedPaths(follower);
        follower.setStartingPose(new Pose(56.000, 8.000));
        timer.resetTimer();
    }

    @Override
    public void start() {
        follower.followPath(generatedPaths.path1);
        timer.resetTimer();
    }

    @Override
    public void loop() {
        follower.update();

        if (!follower.isBusy()) {
            follower.startTeleopDrive(true);
            follower.setTeleOpDrive(0, 0, 0, true);
        }

        telemetry.addData("Elapsed", timer.getElapsedTime());
        telemetry.update();
    }

    public static class GeneratedPaths {
        private final PathBuilder builder;
        public final PathChain path1;
        public final PathChain path2;
        public final PathChain path3;

        public GeneratedPaths(Follower follower) {
            builder = new PathBuilder(follower, Constants.pathConstraints);

            path1 = builder
                    .addPath(new BezierLine(new Pose(56.000, 8.000), new Pose(45.818, 84.298)))
                    .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(180))
                    .build();

            path2 = builder
                    .addPath(new BezierLine(new Pose(45.818, 84.298), new Pose(18.843, 83.702)))
                    .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                    .build();

            path3 = builder
                    .addPath(new BezierLine(new Pose(18.843, 83.702), new Pose(54.744, 121.388)))
                    .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(165))
                    .build();
        }
    }
}
