package com.snap.camerakit.internal;

import com.snap.camerakit.Session;
import com.snap.camerakit.lenses.LensesComponent;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ty4 implements Session, Closeable {
    public static final ty4 b = new ty4();
    public static final t85 c = t85.a;
    public static final LensesComponent.Noop d = LensesComponent.Noop.INSTANCE;
    public static final ek0.b.b e = ek0.b.b.a;
    public final /* synthetic */ Closeable a = ki1.a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    public final ek0.b getAdjustments() {
        return e;
    }

    public final LensesComponent getLenses() {
        return d;
    }

    public final Session.Processor getProcessor() {
        return c;
    }
}
