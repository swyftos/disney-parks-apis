package com.snap.camerakit.extension;

import com.snap.camerakit.internal.vc0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class b implements Extension.Point {
    public final Object a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && vc0.f(this.a, ((b) obj).a);
    }

    @Override // com.snap.camerakit.extension.Extension.Point
    public final Object getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "JustExtensionPoint(_value=" + this.a + ')';
    }
}
