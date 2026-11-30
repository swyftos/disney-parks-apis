package com.snap.camerakit.internal;

import java.io.InputStream;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kn3 extends InputStream {
    public final /* synthetic */ ox3 a;

    public kn3(ox3 ox3Var) {
        this.a = ox3Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) Math.min(this.a.b, IntCompanionObject.MAX_VALUE);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.InputStream
    public final int read() {
        ox3 ox3Var = this.a;
        if (ox3Var.b > 0) {
            return ox3Var.K0() & UByte.MAX_VALUE;
        }
        return -1;
    }

    public final String toString() {
        return this.a + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        vc0.j(bArr, "sink");
        return this.a.a(bArr, i, i2);
    }
}
