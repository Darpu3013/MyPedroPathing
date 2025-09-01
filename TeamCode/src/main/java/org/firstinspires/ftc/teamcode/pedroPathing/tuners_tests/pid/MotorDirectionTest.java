package org.firstinspires.ftc.teamcode.pedroPathing.tuners_tests.pid;


import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "4 Motor Direction Test (Mapped 2 Motors)", group = "Testing")
public class MotorDirectionTest extends LinearOpMode {

    private DcMotor leftMotor;   // For leftFront and leftRear
    private DcMotor rightMotor;  // For rightFront and rightRear

    @Override
    public void runOpMode() {
        leftMotor = hardwareMap.get(DcMotor.class, "leftMotor");
        rightMotor = hardwareMap.get(DcMotor.class, "rightMotor");

        // Set motor directions here:
        leftMotor.setDirection(DcMotor.Direction.FORWARD);
        rightMotor.setDirection(DcMotor.Direction.REVERSE);

        telemetry.addLine("Use gamepad buttons to test each motor direction:");
        telemetry.addLine("Y: Left Front Forward");
        telemetry.addLine("A: Left Front Reverse");
        telemetry.addLine("X: Left Rear Forward");
        telemetry.addLine("B: Left Rear Reverse");
        telemetry.addLine("D-pad Up: Right Front Forward");
        telemetry.addLine("D-pad Down: Right Front Reverse");
        telemetry.addLine("D-pad Left: Right Rear Forward");
        telemetry.addLine("D-pad Right: Right Rear Reverse");
        telemetry.addLine("Back or Start: Stop all motors");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            boolean leftPowerSet = false;
            boolean rightPowerSet = false;

            // Left Front (Y/A) controls leftMotor forward/reverse
            if (gamepad1.triangle) {
                leftMotor.setPower(0.5);
                telemetry.addData("Left Front Motor", "FORWARD (0.5 power)");
                leftPowerSet = true;
            } else if (gamepad1.circle) {
                leftMotor.setPower(-0.5);
                telemetry.addData("Left Front Motor", "REVERSE (-0.5 power)");
                leftPowerSet = true;
            }

            // Left Rear (X/B) controls leftMotor forward/reverse too
            if (gamepad1.square) {
                leftMotor.setPower(0.5);
                telemetry.addData("Left Rear Motor", "FORWARD (0.5 power)");
                leftPowerSet = true;
            } else if (gamepad1.cross) {
                leftMotor.setPower(-0.5);
                telemetry.addData("Left Rear Motor", "REVERSE (-0.5 power)");
                leftPowerSet = true;
            }

            if (!leftPowerSet) {
                leftMotor.setPower(0);
            }

            // Right Front (D-pad Up/Down) controls rightMotor forward/reverse
            if (gamepad1.dpad_up) {
                rightMotor.setPower(0.5);
                telemetry.addData("Right Front Motor", "FORWARD (0.5 power)");
                rightPowerSet = true;
            } else if (gamepad1.dpad_down) {
                rightMotor.setPower(-0.5);
                telemetry.addData("Right Front Motor", "REVERSE (-0.5 power)");
                rightPowerSet = true;
            }

            // Right Rear (D-pad Left/Right) controls rightMotor forward/reverse too
            if (gamepad1.dpad_left) {
                rightMotor.setPower(0.5);
                telemetry.addData("Right Rear Motor", "FORWARD (0.5 power)");
                rightPowerSet = true;
            } else if (gamepad1.dpad_right) {
                rightMotor.setPower(-0.5);
                telemetry.addData("Right Rear Motor", "REVERSE (-0.5 power)");
                rightPowerSet = true;
            }

            if (!rightPowerSet) {
                rightMotor.setPower(0);
            }

            // Stop all motors
            if (gamepad1.back || gamepad1.start) {
                leftMotor.setPower(0);
                rightMotor.setPower(0);
                telemetry.addLine("All motors stopped");
            }

            telemetry.update();
        }
    }
}
