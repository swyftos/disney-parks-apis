package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class br1 implements com.snap.camerakit.a.a {
    public final int a;
    public final /* synthetic */ af1 b;

    public br1(ei4 ei4Var, af1 af1Var) {
        this.b = af1Var;
        ei4Var.getClass();
        this.a = ei4Var.a;
    }

    public static final void b(com.snap.camerakit.a.a.a aVar) {
    }

    public static final void c(af1 af1Var) {
        vc0.j(af1Var, "$onFrameAvailableConsumer");
        af1Var.a = new Consumer() { // from class: com.snap.camerakit.internal.ar1
            public final void accept(Object obj) {
                br1.b((com.snap.camerakit.a.a.a) obj);
            }
        };
    }

    public final Closeable a(Consumer consumer) {
        vc0.j(consumer, "onFrameAvailable");
        final af1 af1Var = this.b;
        af1Var.a = consumer;
        return new Closeable() { // from class: com.snap.camerakit.internal.zq1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                br1.c(af1Var);
            }
        };
    }

    public final int d() {
        return 44100;
    }

    public final int e() {
        return 1;
    }

    public final int f() {
        return this.a;
    }
}
