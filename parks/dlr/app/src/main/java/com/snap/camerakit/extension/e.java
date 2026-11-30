package com.snap.camerakit.extension;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class e implements Extension.Point {
    public final /* synthetic */ Extension.Point a;
    public final /* synthetic */ Extension.Point b;
    public final /* synthetic */ AtomicReference c;

    public e(Extension.Point point, Extension.Point point2, AtomicReference atomicReference) {
        this.b = point2;
        this.c = atomicReference;
        this.a = point;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
        Extension.Point point = (Extension.Point) this.c.getAndSet(null);
        if (point != null) {
            point.close();
        }
    }

    @Override // com.snap.camerakit.extension.Extension.Point
    public final Object getValue() {
        return this.a.getValue();
    }
}
