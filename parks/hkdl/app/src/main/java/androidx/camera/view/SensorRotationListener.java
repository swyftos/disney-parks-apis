package androidx.camera.view;

import android.content.Context;
import android.view.OrientationEventListener;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class SensorRotationListener extends OrientationEventListener {
    public static final int INVALID_SURFACE_ROTATION = -1;
    private int mRotation;

    public SensorRotationListener(Context context) {
        super(context);
        this.mRotation = -1;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i6) {
        int i7;
        if (i6 == -1) {
            return;
        }
        if (i6 >= 315 || i6 < 45) {
            i7 = 0;
        } else if (i6 >= 225) {
            i7 = 1;
        } else {
            i7 = i6 >= 135 ? 2 : 3;
        }
        if (this.mRotation != i7) {
            this.mRotation = i7;
            onRotationChanged(i7);
        }
    }

    public abstract void onRotationChanged(int i6);
}
