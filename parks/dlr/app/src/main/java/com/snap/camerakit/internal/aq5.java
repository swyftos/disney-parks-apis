package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.extension.profiling.Profiler;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aq5 implements ImageProcessor.Input.Frame {
    public final ImageProcessor.Input.Frame a;
    public final long b;
    public final /* synthetic */ h06 c;

    public aq5(h06 h06Var, ImageProcessor.Input.Frame frame) {
        vc0.j(frame, "frame");
        this.c = h06Var;
        this.a = frame;
        this.b = h06Var.f.a(TimeUnit.MILLISECONDS);
    }

    public final float a() {
        return this.a.a();
    }

    public final float[] b() {
        return this.a.b();
    }

    public final void c() {
        String str;
        try {
            r8 r8Var = this.c.f;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long jA = r8Var.a(timeUnit) - this.b;
            if (!this.c.h) {
                this.c.h = true;
                fu0.a.a("MetricReportingImageProcessor", "First frame processing latency: " + jA + "ms", new Object[0]);
                cs1 cs1Var = this.c.d;
                r56 r56Var = new r56("first_frame_latency", this.c.g.a(timeUnit), jA);
                if (this.c.e.getAndSet(true)) {
                    jA = jA;
                    str = "warm";
                } else {
                    jA = jA;
                    str = "cold";
                }
                cs1Var.a(r56Var.a("start_type", str));
            }
            cs1 cs1Var2 = this.c.c;
            if (cs1Var2 != null) {
                cs1Var2.a(new Profiler.Event.ImageFrameProcessed.WithInputFrame(this.a, jA, this.c.g.a(timeUnit)));
            }
        } finally {
            this.a.c();
        }
    }

    public final float d() {
        return this.a.d();
    }

    public final long getTimestamp() {
        return this.a.getTimestamp();
    }
}
