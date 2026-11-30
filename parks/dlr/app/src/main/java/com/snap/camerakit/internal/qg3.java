package com.snap.camerakit.internal;

import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qg3 implements g03 {
    public static final Logger d = Logger.getLogger(qk3.class.getName());
    public final i63 a;
    public final g03 b;
    public final oh4 c = new oh4(Level.FINE);

    public qg3(qk3 qk3Var, xt3 xt3Var) {
        this.a = qk3Var;
        this.b = xt3Var;
    }

    @Override // com.snap.camerakit.internal.g03
    public final void B(boolean z, int i, ArrayList arrayList) {
        try {
            this.b.B(z, i, arrayList);
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final void L0(aw2 aw2Var, byte[] bArr) {
        oh4 oh4Var = this.c;
        mu3 mu3Var = mu3.OUTBOUND;
        yn3 yn3Var = yn3.d;
        oh4Var.a(mu3Var, 0, aw2Var, si2.b(bArr));
        try {
            this.b.L0(aw2Var, bArr);
            this.b.flush();
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final void M0(boolean z, int i, ox3 ox3Var, int i2) {
        oh4 oh4Var = this.c;
        mu3 mu3Var = mu3.OUTBOUND;
        ox3Var.getClass();
        oh4Var.b(mu3Var, i, ox3Var, i2, z);
        try {
            this.b.M0(z, i, ox3Var, i2);
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final void Y1(int i, aw2 aw2Var) {
        oh4 oh4Var = this.c;
        mu3 mu3Var = mu3.OUTBOUND;
        if (oh4Var.a.isLoggable(oh4Var.b)) {
            oh4Var.a.log(oh4Var.b, mu3Var + " RST_STREAM: streamId=" + i + " errorCode=" + aw2Var);
        }
        try {
            this.b.Y1(i, aw2Var);
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final void Z(v0 v0Var) {
        oh4 oh4Var = this.c;
        mu3 mu3Var = mu3.OUTBOUND;
        if (oh4Var.a.isLoggable(oh4Var.b)) {
            oh4Var.a.log(oh4Var.b, mu3Var + " SETTINGS: ack=true");
        }
        try {
            this.b.Z(v0Var);
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final void b1(int i, int i2, boolean z) {
        if (z) {
            oh4 oh4Var = this.c;
            mu3 mu3Var = mu3.OUTBOUND;
            long j = (KeyboardMap.kValueMask & ((long) i2)) | (((long) i) << 32);
            if (oh4Var.a.isLoggable(oh4Var.b)) {
                oh4Var.a.log(oh4Var.b, mu3Var + " PING: ack=true bytes=" + j);
            }
        } else {
            oh4 oh4Var2 = this.c;
            mu3 mu3Var2 = mu3.OUTBOUND;
            long j2 = (KeyboardMap.kValueMask & ((long) i2)) | (((long) i) << 32);
            if (oh4Var2.a.isLoggable(oh4Var2.b)) {
                oh4Var2.a.log(oh4Var2.b, mu3Var2 + " PING: ack=false bytes=" + j2);
            }
        }
        try {
            this.b.b1(i, i2, z);
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.b.close();
        } catch (IOException e) {
            d.log(e.getClass().equals(IOException.class) ? Level.FINE : Level.INFO, "Failed closing connection", (Throwable) e);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final void d(int i, long j) {
        oh4 oh4Var = this.c;
        mu3 mu3Var = mu3.OUTBOUND;
        if (oh4Var.a.isLoggable(oh4Var.b)) {
            oh4Var.a.log(oh4Var.b, mu3Var + " WINDOW_UPDATE: streamId=" + i + " windowSizeIncrement=" + j);
        }
        try {
            this.b.d(i, j);
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final void flush() {
        try {
            this.b.flush();
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final int g() {
        return this.b.g();
    }

    @Override // com.snap.camerakit.internal.g03
    public final void j() {
        try {
            this.b.j();
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final void j1(v0 v0Var) {
        this.c.c(mu3.OUTBOUND, v0Var);
        try {
            this.b.j1(v0Var);
        } catch (IOException e) {
            ((qk3) this.a).m(e);
        }
    }
}
