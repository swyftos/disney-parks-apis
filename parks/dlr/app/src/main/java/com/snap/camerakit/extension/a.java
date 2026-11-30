package com.snap.camerakit.extension;

import com.snap.camerakit.internal.vc0;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class a implements Extension.Point, Closeable {
    public final Object a;
    public final /* synthetic */ Closeable b;

    public a(Object obj, Closeable closeable) {
        vc0.j(closeable, "closeable");
        this.a = obj;
        this.b = closeable;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // com.snap.camerakit.extension.Extension.Point
    public final Object getValue() {
        return this.a;
    }
}
