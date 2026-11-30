package com.snap.camerakit.internal;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class di1 extends InputStream implements g22 {
    public dx2 a;
    public ByteArrayInputStream b;

    public di1(dx2 dx2Var) {
        this.a = dx2Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        dx2 dx2Var = this.a;
        if (dx2Var != null) {
            int iA = dx2Var.a();
            dx2Var.a = iA;
            return iA;
        }
        ByteArrayInputStream byteArrayInputStream = this.b;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    public final void b() {
        if (this.a != null) {
            dx2 dx2Var = this.a;
            int iA = dx2Var.a();
            dx2Var.a = iA;
            byte[] bArr = new byte[iA];
            try {
                py4 py4Var = new py4(bArr, 0, iA);
                dx2Var.c(py4Var);
                if (py4Var.a.remaining() != 0) {
                    throw new IllegalStateException("Did not write as much data as expected.");
                }
                this.b = new ByteArrayInputStream(bArr);
                this.a = null;
            } catch (IOException e) {
                throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        b();
        ByteArrayInputStream byteArrayInputStream = this.b;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        dx2 dx2Var = this.a;
        if (dx2Var != null) {
            int iA = dx2Var.a();
            dx2Var.a = iA;
            if (iA == 0) {
                this.a = null;
                this.b = null;
                return -1;
            }
            if (i2 >= iA) {
                py4 py4Var = new py4(bArr, i, iA);
                this.a.c(py4Var);
                if (py4Var.a.remaining() == 0) {
                    this.a = null;
                    this.b = null;
                    return iA;
                }
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            b();
        }
        ByteArrayInputStream byteArrayInputStream = this.b;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }
}
