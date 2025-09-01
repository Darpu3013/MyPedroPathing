package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Pose;
import com.pedropathing.pathgen.BezierCurve;
import com.pedropathing.pathgen.BezierLine;
import com.pedropathing.pathgen.PathChain;
import com.pedropathing.pathgen.Point;
import com.pedropathing.util.Constants;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.constants.FConstants;
import org.firstinspires.ftc.teamcode.pedroPathing.constants.LConstants;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "LetsGo")
public class AutoTest extends OpMode {

    private int pathState;
    private Follower follower;
    private Timer pathTimer;
    private Servo SpinServo;
    private CRServo armServo;

    private DcMotor armMotor;


    private final Pose startPose = new Pose(0.00, 0.0, Math.toRadians(0));
    private final Pose firstScore = new Pose(30.00, 0.0, Math.toRadians(0));

    private final Pose goBack = new Pose(-40, -50, Math.toRadians(180));

    private final Pose right = new Pose(30, -70, Math.toRadians(180));

    private int Target = 700;
    private PathChain goingToFirst, turningRight, goingBack;

    public void buildPaths() {

        goingToFirst = follower.pathBuilder()
                .addPath(new BezierLine(new Point(startPose), new Point(firstScore)))
                .setTangentHeadingInterpolation()
                .build();

        turningRight = follower.pathBuilder()
                .addPath(new BezierCurve(
                        new Point(firstScore),
                        new Point(-30, -50 )))
                .setTangentHeadingInterpolation()
                .build();

        goingBack = follower.pathBuilder()
                .addPath((new BezierCurve(
                        new Point(-30, -50),
                        new Point(goBack))))
                .setTangentHeadingInterpolation()
                .build();


    }

    public void autonomousPathUpdate() {

        switch (pathState) {
            case 0:
                follower.followPath(goingToFirst);
                setPathState(1);
                break;

            case 1:
                if (!follower.isBusy()) {
                    follower.followPath(turningRight);
                    setPathState(2);
                }
                break;

            case 2:
                if(follower.getCurrentTValue() > 0.1){
                    armMotor.setTargetPosition(Target);
                    armMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    armMotor.setPower(1);
                    setPathState(3);
                }
                break;

            case 3:
                if (armMotor.isBusy()) {
                    armMotor.setPower(1);
                } else{
                    armMotor.setPower(0.5);
                    setPathState(4);
                }
                break;

            case 4:
                if (follower.isBusy()){
                    follower.followPath(goingBack);
                    setPathState(5);
                }
                break;

        }
    }

    public void setPathState(int pState) {
        pathState = pState;
        pathTimer.resetTimer();
    }

    @Override
    public void init() {

        pathTimer = new Timer();
        Constants.setConstants(FConstants.class, LConstants.class);
        follower = new Follower(hardwareMap, FConstants.class, LConstants.class);

        SpinServo = hardwareMap.get(Servo.class, "SpinServo");
        armServo = hardwareMap.get(CRServo.class, "armServo");
        armMotor = hardwareMap.get(DcMotor.class, "armMotor");

        armMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        armMotor.setMode((DcMotor.RunMode.RUN_USING_ENCODER));

        follower.setStartingPose(startPose);
        buildPaths();
    }

    @Override
    public void loop() {
        follower.update();
        autonomousPathUpdate();

        double currentHeading = follower.getPose().getHeading();
        double currentHeadingDegrees = Math.toDegrees(currentHeading);

        telemetry.addData("Path State", pathState);
        telemetry.addData("Position", follower.getPose().toString());
        telemetry.addData("Robot Heading (deg)", currentHeadingDegrees);
        telemetry.update();
    }


}