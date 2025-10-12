package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.geometry.*;
import com.pedropathing.paths.*;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import  com.qualcomm.robotcore.eventloop.opmode.OpMode;

@Autonomous(name = "Example Auto", group = "Examples")
public class PedroPathingTestAuto extends OpMode {

    public void loop(){

    }
    public void init(){

    }
    public class GeneratedPaths {

        public PathBuilder builder = new follower.PathBuilder();

        public PathChain Path1 = builder
                .addPath(new BezierLine(new Pose(56.000, 8.000), new Pose(45.818, 84.298)))
                .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(180))
                .build();

        public PathChain Path2 = builder
                .addPath(new BezierLine(new Pose(45.818, 84.298), new Pose(18.843, 83.702)))
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build();

        public PathChain Path3 = builder
                .addPath(
                        new BezierLine(new Pose(18.843, 83.702), new Pose(54.744, 121.388))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(165))
                .build();
    }

}
