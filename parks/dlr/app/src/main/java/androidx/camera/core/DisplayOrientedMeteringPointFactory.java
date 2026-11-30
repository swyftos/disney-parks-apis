package androidx.camera.core;

import android.graphics.PointF;
import android.view.Display;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class DisplayOrientedMeteringPointFactory extends MeteringPointFactory {
    private final CameraInfo mCameraInfo;
    private final Display mDisplay;
    private final float mHeight;
    private final float mWidth;

    public DisplayOrientedMeteringPointFactory(Display display, CameraInfo cameraInfo, float f6, float f7) {
        this.mWidth = f6;
        this.mHeight = f7;
        this.mDisplay = display;
        this.mCameraInfo = cameraInfo;
    }

    private int getRelativeCameraOrientation(boolean z5) {
        try {
            int sensorRotationDegrees = this.mCameraInfo.getSensorRotationDegrees(this.mDisplay.getRotation());
            return z5 ? (360 - sensorRotationDegrees) % 360 : sensorRotationDegrees;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // androidx.camera.core.MeteringPointFactory
    protected PointF convertPoint(float f6, float f7) {
        float f8 = this.mWidth;
        float f9 = this.mHeight;
        boolean z5 = this.mCameraInfo.getLensFacing() == 0;
        int relativeCameraOrientation = getRelativeCameraOrientation(z5);
        if (relativeCameraOrientation != 90 && relativeCameraOrientation != 270) {
            f7 = f6;
            f6 = f7;
            f9 = f8;
            f8 = f9;
        }
        if (relativeCameraOrientation == 90) {
            f6 = f8 - f6;
        } else if (relativeCameraOrientation == 180) {
            f7 = f9 - f7;
            f6 = f8 - f6;
        } else if (relativeCameraOrientation == 270) {
            f7 = f9 - f7;
        }
        if (z5) {
            f7 = f9 - f7;
        }
        return new PointF(f7 / f9, f6 / f8);
    }
}
