package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fg5 implements ImageProcessor.Input, oy1 {
    public final ImageProcessor.Input b;
    public final cs1 c;
    public final cs1 d;
    public final AtomicBoolean e;
    public final r8 f;
    public final r8 g;
    public final et4 h;

    public fg5(ImageProcessor.Input input, cs1 cs1Var, cs1 cs1Var2, AtomicBoolean atomicBoolean, r8 r8Var, r8 r8Var2) {
        vc0.j(input, "delegate");
        vc0.j(cs1Var2, "operationalMetricEventReporter");
        vc0.j(atomicBoolean, "warmState");
        vc0.j(r8Var, "wallClock");
        vc0.j(r8Var2, "systemClock");
        this.b = input;
        this.c = cs1Var;
        this.d = cs1Var2;
        this.e = atomicBoolean;
        this.f = r8Var;
        this.g = r8Var2;
        this.h = new et4(new g65(this));
    }

    public static final void d(Consumer consumer, fg5 fg5Var, ImageProcessor.Input input) {
        vc0.j(consumer, "$onFrameAvailable");
        vc0.j(fg5Var, "this$0");
        consumer.accept((h06) fg5Var.h.getValue());
    }

    public static final void e(Closeable closeable) throws IOException {
        vc0.j(closeable, "$delegateSubscription");
        closeable.close();
    }

    public final Closeable a(final Consumer consumer) {
        vc0.j(consumer, "onFrameAvailable");
        final Closeable closeableA = this.b.a(new Consumer() { // from class: com.snap.camerakit.internal.dg5
            public final void accept(Object obj) {
                fg5.d(consumer, this, (ImageProcessor.Input) obj);
            }
        });
        return new Closeable() { // from class: com.snap.camerakit.internal.eg5
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                fg5.e(closeableA);
            }
        };
    }

    public final void b(int i) {
        this.b.b(i);
    }

    public final boolean c() {
        return this.b.c();
    }

    public final int getHeight() {
        return this.b.getHeight();
    }

    public final int getRotationDegrees() {
        return this.b.getRotationDegrees();
    }

    public final int getWidth() {
        return this.b.getWidth();
    }

    public final ImageProcessor.Input.Frame readFrame() {
        return this.b.readFrame();
    }

    @Override // com.snap.camerakit.internal.oy1
    public final jf b() {
        return wa4.b(this.b);
    }
}
