package com.snap.camerakit.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lk0 implements ok4 {
    public final np2 a;
    public final ox3 b;
    public boolean c;

    public lk0(np2 np2Var) {
        vc0.j(np2Var, "sink");
        this.a = np2Var;
        this.b = new ox3();
    }

    @Override // com.snap.camerakit.internal.np2
    public final void Z1(long j, ox3 ox3Var) {
        vc0.j(ox3Var, "source");
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.b.Z1(j, ox3Var);
        n();
    }

    @Override // com.snap.camerakit.internal.ok4
    public final ok4 a(String str) {
        vc0.j(str, "string");
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.b.u(str, 0, str.length());
        return n();
    }

    public final ok4 b(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.b.b0(i);
        return n();
    }

    public final ok4 c(byte[] bArr) {
        vc0.j(bArr, "source");
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.b.W(bArr, 0, bArr.length);
        return n();
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.c) {
            return;
        }
        ox3 ox3Var = this.b;
        long j = ox3Var.b;
        if (j > 0) {
            this.a.Z1(j, ox3Var);
        }
        th = null;
        try {
            this.a.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Flushable
    public final void flush() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        ox3 ox3Var = this.b;
        long j = ox3Var.b;
        if (j > 0) {
            this.a.Z1(j, ox3Var);
        }
        this.a.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    public final ok4 n() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jV = this.b.V();
        if (jV > 0) {
            this.a.Z1(jV, this.b);
        }
        return this;
    }

    public final ok4 q(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.b.p0(i);
        return n();
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    public final ok4 u(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.b.r0(i);
        return n();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        vc0.j(byteBuffer, "source");
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.b.write(byteBuffer);
        n();
        return iWrite;
    }

    @Override // com.snap.camerakit.internal.np2
    public final mc3 a() {
        return this.a.a();
    }
}
