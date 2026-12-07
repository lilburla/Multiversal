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
public class BlueTwoFlowerIntake extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(83.4895, 133.3281, 90);
    private final Pose point1 = poseFactory.of(129.3212, 94.204, 0);
    private final Pose point2 = poseFactory.of(72.7692, 20.4217, 0);
    private final Pose point2Control1 = poseFactory.of(119.9362, 89.91, 0);
    private final Pose point2Control2 = poseFactory.of(120.9092, 15.0276, 0);
    private final Pose point3 = poseFactory.of(94.3268, 11.5582, 270);
    private final Pose point4 = poseFactory.of(75.3145, 23.4902, 270);
    private final Pose point5 = poseFactory.of(134.4541, 30.8735, 270);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5())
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
        return Paths.line(start, point1).constant(point1);
    }

    public com.pedropathing.paths.Path path2() {
        return Paths.curve(point1, point2Control1, point2Control2, point2).constant(point2);
    }

    public com.pedropathing.paths.Path path3() {
        return Paths.line(point2, point3).constant(point3);
    }

    public com.pedropathing.paths.Path path4() {
        return Paths.line(point3, point4).constant(point4);
    }

    public com.pedropathing.paths.Path path5() {
        return Paths.line(point4, point5).constant(point5);
    }
}
*/
