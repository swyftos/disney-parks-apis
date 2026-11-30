package com.snap.camerakit.internal;

import android.view.Surface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class uq1 {
    public static void a(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            LogInstrumentation.e("VideoFrameReleaseHelper", bn5.a("Failed to call Surface.setFrameRate", e));
        }
    }
}
