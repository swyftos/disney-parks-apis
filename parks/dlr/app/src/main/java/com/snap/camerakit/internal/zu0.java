package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zu0 extends InputStream {
    public final /* synthetic */ t41 a;

    public zu0(t41 t41Var) {
        this.a = t41Var;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        t41 t41Var = this.a;
        if (t41Var.c) {
            throw new IOException("closed");
        }
        return (int) Math.min(t41Var.b.b, IntCompanionObject.MAX_VALUE);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        t41 t41Var = this.a;
        if (t41Var.c) {
            throw new IOException("closed");
        }
        ox3 ox3Var = t41Var.b;
        if (ox3Var.b == 0 && t41Var.a.c2(8192L, ox3Var) == -1) {
            return -1;
        }
        return this.a.b.K0() & UByte.MAX_VALUE;
    }

    public final String toString() {
        return this.a + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        if (!this.a.c) {
            ya1.a(bArr.length, i, i2);
            t41 t41Var = this.a;
            ox3 ox3Var = t41Var.b;
            if (ox3Var.b == 0 && t41Var.a.c2(8192L, ox3Var) == -1) {
                return -1;
            }
            return this.a.b.a(bArr, i, i2);
        }
        throw new IOException("closed");
    }
}
