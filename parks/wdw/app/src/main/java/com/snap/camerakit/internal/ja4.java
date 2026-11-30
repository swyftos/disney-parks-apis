package com.snap.camerakit.internal;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: classes31.dex */
public final class ja4 implements ea3 {
    public final sz3 a;
    public gm c;
    public final vw g;
    public final hc1 h;
    public boolean i;
    public int j;
    public long l;
    public int b = -1;
    public ic2 d = k22.a;
    public final lp3 e = new lp3(this);
    public final ByteBuffer f = ByteBuffer.allocate(5);
    public int k = -1;

    public ja4(u63 u63Var, vw vwVar, hc1 hc1Var) {
        this.a = u63Var;
        this.g = vwVar;
        this.h = hc1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int c(InputStream inputStream, OutputStream outputStream) throws IOException {
        long j = 0;
        if (!(inputStream instanceof h53)) {
            int i = uu0.a;
            inputStream.getClass();
            outputStream.getClass();
            byte[] bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                outputStream.write(bArr, 0, i2);
                j += (long) i2;
            }
            if (j <= 2147483647L) {
                return (int) j;
            }
            throw new IllegalArgumentException(yv3.a("Message size overflow: %s", Long.valueOf(j)));
        }
        cy5 cy5Var = (cy5) ((h53) inputStream);
        t40 t40Var = cy5Var.a;
        if (t40Var != null) {
            int iA = ((sm1) t40Var).a(null);
            cy5Var.a.c(outputStream);
            cy5Var.a = null;
            return iA;
        }
        ByteArrayInputStream byteArrayInputStream = cy5Var.c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        lj ljVar = n4.a;
        gt0.a(outputStream, "outputStream cannot be null!");
        byte[] bArr2 = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
        while (true) {
            int i3 = byteArrayInputStream.read(bArr2);
            if (i3 == -1) {
                int i4 = (int) j;
                cy5Var.c = null;
                return i4;
            }
            outputStream.write(bArr2, 0, i3);
            j += (long) i3;
        }
    }

    @Override // com.snap.camerakit.internal.ea3
    public final void a(int i) {
        gt0.f("max size already set", this.b == -1);
        this.b = i;
    }

    public final int b(InputStream inputStream, int i) throws IOException {
        if (i == -1) {
            re3 re3Var = new re3(this);
            int iC = c(inputStream, re3Var);
            e(re3Var, false);
            return iC;
        }
        this.l = i;
        int i2 = this.b;
        if (i2 >= 0 && i > i2) {
            lg2 lg2Var = lg2.l;
            Locale locale = Locale.US;
            throw lg2Var.e("message too large " + i + " > " + i2).d();
        }
        this.f.clear();
        this.f.put((byte) 0).putInt(i);
        if (this.c == null) {
            vw vwVar = this.g;
            int iPosition = this.f.position() + i;
            vwVar.getClass();
            this.c = new gm(new ox3(), Math.min(1048576, Math.max(ConstantsKt.DEFAULT_BLOCK_SIZE, iPosition)));
        }
        f(this.f.array(), 0, this.f.position());
        return c(inputStream, this.e);
    }

    @Override // com.snap.camerakit.internal.ea3
    public final void close() {
        if (this.i) {
            return;
        }
        this.i = true;
        gm gmVar = this.c;
        if (gmVar != null && gmVar.c == 0) {
            this.c = null;
        }
        gm gmVar2 = this.c;
        this.c = null;
        ((u63) this.a).j(gmVar2, true, true, this.j);
        this.j = 0;
    }

    @Override // com.snap.camerakit.internal.ea3
    public final ea3 d(ic2 ic2Var) {
        this.d = ic2Var;
        return this;
    }

    public final void e(re3 re3Var, boolean z) {
        Iterator it = re3Var.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((gm) it.next()).c;
        }
        int i2 = this.b;
        if (i2 >= 0 && i > i2) {
            lg2 lg2Var = lg2.l;
            Locale locale = Locale.US;
            throw lg2Var.e("message too large " + i + " > " + i2).d();
        }
        this.f.clear();
        this.f.put(z ? (byte) 1 : (byte) 0).putInt(i);
        this.g.getClass();
        int iMin = Math.min(1048576, Math.max(ConstantsKt.DEFAULT_BLOCK_SIZE, 5));
        ox3 ox3Var = new ox3();
        gm gmVar = new gm(ox3Var, iMin);
        byte[] bArrArray = this.f.array();
        int iPosition = this.f.position();
        ox3Var.X(bArrArray, 0, iPosition);
        gmVar.b -= iPosition;
        gmVar.c += iPosition;
        if (i == 0) {
            this.c = gmVar;
            return;
        }
        ((u63) this.a).j(gmVar, false, false, this.j - 1);
        this.j = 1;
        ArrayList arrayList = re3Var.a;
        for (int i3 = 0; i3 < arrayList.size() - 1; i3++) {
            ((u63) this.a).j((gm) arrayList.get(i3), false, false, 0);
        }
        this.c = (gm) arrayList.get(arrayList.size() - 1);
        this.l = i;
    }

    public final void f(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            gm gmVar = this.c;
            if (gmVar != null && gmVar.b == 0) {
                this.c = null;
                ((u63) this.a).j(gmVar, false, false, this.j);
                this.j = 0;
            }
            if (this.c == null) {
                this.g.getClass();
                this.c = new gm(new ox3(), Math.min(1048576, Math.max(ConstantsKt.DEFAULT_BLOCK_SIZE, i2)));
            }
            int iMin = Math.min(i2, this.c.b);
            gm gmVar2 = this.c;
            gmVar2.a.X(bArr, i, iMin);
            gmVar2.b -= iMin;
            gmVar2.c += iMin;
            i += iMin;
            i2 -= iMin;
        }
    }

    @Override // com.snap.camerakit.internal.ea3
    public final void flush() {
        gm gmVar = this.c;
        if (gmVar == null || gmVar.c <= 0) {
            return;
        }
        this.c = null;
        ((u63) this.a).j(gmVar, false, true, this.j);
        this.j = 0;
    }

    public final int g(InputStream inputStream) throws IOException {
        re3 re3Var = new re3(this);
        OutputStream outputStreamA = this.d.a(re3Var);
        try {
            int iC = c(inputStream, outputStreamA);
            outputStreamA.close();
            int i = this.b;
            if (i < 0 || iC <= i) {
                e(re3Var, true);
                return iC;
            }
            lg2 lg2Var = lg2.l;
            Locale locale = Locale.US;
            throw lg2Var.e("message too large " + iC + " > " + i).d();
        } catch (Throwable th) {
            outputStreamA.close();
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.ea3
    public final boolean a() {
        return this.i;
    }

    @Override // com.snap.camerakit.internal.ea3
    public final void a(InputStream inputStream) {
        int iB;
        if (!this.i) {
            this.j++;
            this.k++;
            this.l = 0L;
            for (d24 d24Var : this.h.a) {
                d24Var.getClass();
            }
            boolean z = this.d != k22.a;
            try {
                int iAvailable = ((inputStream instanceof g22) || (inputStream instanceof ByteArrayInputStream)) ? inputStream.available() : -1;
                if (iAvailable != 0 && z) {
                    iB = g(inputStream);
                } else {
                    iB = b(inputStream, iAvailable);
                }
                if (iAvailable != -1 && iB != iAvailable) {
                    throw lg2.n.e("Message length inaccurate " + iB + " != " + iAvailable).d();
                }
                for (d24 d24Var2 : this.h.a) {
                    d24Var2.getClass();
                }
                hc1 hc1Var = this.h;
                long j = this.l;
                for (d24 d24Var3 : hc1Var.a) {
                    d24Var3.a(j);
                }
                for (d24 d24Var4 : this.h.a) {
                    d24Var4.getClass();
                }
                return;
            } catch (rv3 e) {
                throw e;
            } catch (IOException e2) {
                throw lg2.n.e("Failed to frame message").b(e2).d();
            } catch (RuntimeException e3) {
                throw lg2.n.e("Failed to frame message").b(e3).d();
            }
        }
        throw new IllegalStateException("Framer already closed");
    }
}
