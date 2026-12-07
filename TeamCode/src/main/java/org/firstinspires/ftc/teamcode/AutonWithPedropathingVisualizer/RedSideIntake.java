/*
package org.firstinspires.ftc.teamcode.AutonWithPedropathingVisualizer;


import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class RedSideIntake extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.4961, 8.1981, 180);
    private final Pose path1 = poseFactory.of(6.1583, 5.0981, 180);
    private final Pose point2 = poseFactory.of(18.5333, 17.9622, 180);
    private final Pose point3Start = poseFactory.of(18.5333, 17.9622, 180);
    private final Pose point3 = poseFactory.of(57.8472, 116.6474, 0);
    private final Pose point3Control1 = poseFactory.of(9.7508, 113.533, 0);
    private final Pose point4Start = poseFactory.of(57.8472, 116.6474, 0);
    private final Pose point4 = poseFactory.of(45.6406, 128.0114, 90);
    private final Pose point5 = poseFactory.of(69.2334, 117.1601, 90);
    private final Pose point6 = poseFactory.of(6.6019, 108.6948, 7.6975);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, path6())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public com.pedropathing.paths.Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public com.pedropathing.paths.Path path2() {
        return Paths.line(path1, point2).constant(point2);
    }

    public com.pedropathing.paths.Path path3() {
        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public com.pedropathing.paths.Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public com.pedropathing.paths.Path path5() {
        return Paths.line(point4, point5).constant(point5);
    }

    public com.pedropathing.paths.Path path6() {
        return Paths.line(point5, point6).reverseTangent();
    }
}
*/


