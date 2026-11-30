package com.snap.camerakit.internal;

import android.content.Context;
import android.view.Display;
import com.looksery.sdk.DeviceMotionTracker;
import com.looksery.sdk.DisplayRotationProvider;
import com.looksery.sdk.Trackers;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vv0 implements hc {
    public final Context a;
    public final bd4 b;

    public vv0(Context context, bd4 bd4Var) {
        vc0.j(context, "context");
        vc0.j(bd4Var, "displayRotationDegreesObservable");
        this.a = context;
        this.b = bd4Var;
    }

    public static final Closeable c(vv0 vv0Var, DisplayRotationProvider.DisplayRotationListener displayRotationListener) {
        vc0.j(vv0Var, "this$0");
        d83 d83VarQ0 = vv0Var.b.q0(fb0.a);
        Display displayB = i20.b(vv0Var.a);
        final gc0 gc0VarI = d83VarQ0.a0(Integer.valueOf(displayB != null ? displayB.getRotation() : 0)).i(new dl0(displayRotationListener), oi4.e, oi4.c);
        return new Closeable() { // from class: com.snap.camerakit.internal.uv0
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                vv0.d(gc0VarI);
            }
        };
    }

    public static final void d(gc0 gc0Var) {
        vc0.j(gc0Var, "$subscription");
        gc0Var.c();
    }

    @Override // com.snap.camerakit.internal.hc
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final DeviceMotionTracker a() {
        if (Trackers.directChannelDeviceMotionSupported(this.a)) {
            try {
                DeviceMotionTracker deviceMotionTrackerDirectChannelDeviceMotionTracker = Trackers.directChannelDeviceMotionTracker(this.a);
                vc0.i(deviceMotionTrackerDirectChannelDeviceMotionTracker, "directChannelDeviceMotionTracker(context)");
                return deviceMotionTrackerDirectChannelDeviceMotionTracker;
            } catch (Exception e) {
                fu0.a.d("DeviceMotionTrackerProvider", e, "Can't create direct device motion tracker.", new Object[0]);
            }
        }
        DeviceMotionTracker deviceMotionTrackerDeviceMotionWithTimestampCorrection = Trackers.deviceMotionWithTimestampCorrection(this.a, new DisplayRotationProvider() { // from class: com.snap.camerakit.internal.tv0
            public final Closeable subscribeToRotationUpdates(DisplayRotationProvider.DisplayRotationListener displayRotationListener) {
                return vv0.c(this.a, displayRotationListener);
            }
        });
        vc0.i(deviceMotionTrackerDeviceMotionWithTimestampCorrection, "deviceMotionWithTimestam…ion.dispose() }\n        }");
        return deviceMotionTrackerDeviceMotionWithTimestampCorrection;
    }
}
