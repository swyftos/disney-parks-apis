package com.snap.camerakit.internal;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cy5 extends InputStream implements h53, g22 {
    public t40 a;
    public final cs0 b;
    public ByteArrayInputStream c;

    public cy5(t40 t40Var, cs0 cs0Var) {
        this.a = t40Var;
        this.b = cs0Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        t40 t40Var = this.a;
        if (t40Var != null) {
            return ((sm1) t40Var).a(null);
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.a != null) {
            this.c = new ByteArrayInputStream(this.a.e());
            this.a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        t40 t40Var = this.a;
        if (t40Var != null) {
            int iA = ((sm1) t40Var).a(null);
            if (iA == 0) {
                this.a = null;
                this.c = null;
                return -1;
            }
            if (i2 >= iA) {
                Logger logger = l26.b;
                o85 o85Var = new o85(bArr, i, iA);
                this.a.b(o85Var);
                if (o85Var.V() == 0) {
                    this.a = null;
                    this.c = null;
                    return iA;
                }
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            this.c = new ByteArrayInputStream(this.a.e());
            this.a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }
}
