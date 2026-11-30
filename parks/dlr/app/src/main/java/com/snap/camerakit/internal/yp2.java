package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class yp2 implements ImageProcessor.Input.Frame {
    public yp2(Consumer consumer) {
        vc0.j(consumer, "callback");
    }

    public final float[] b() {
        return ev4.a.b;
    }

    public final void c() {
    }

    public abstract Consumer e();
}
