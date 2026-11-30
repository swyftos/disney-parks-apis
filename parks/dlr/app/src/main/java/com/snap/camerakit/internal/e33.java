package com.snap.camerakit.internal;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.TimeoutType;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class e33 extends a94 implements se1 {
    public final Context D0;
    public final tq2 E0;
    public final l80 F0;
    public int G0;
    public boolean H0;
    public th4 I0;
    public long J0;
    public boolean K0;
    public boolean L0;
    public boolean M0;
    public g24 N0;

    public e33(Context context, gl4 gl4Var, Handler handler, r03 r03Var) {
        l80 l80Var = new l80(new fw1[0]);
        super(1, wy1.a, gl4Var, 44100.0f);
        this.D0 = context.getApplicationContext();
        this.F0 = l80Var;
        this.E0 = new tq2(handler, r03Var);
        l80Var.l = new ht2(this);
    }

    @Override // com.snap.camerakit.internal.a94
    public final List A(gl4 gl4Var, th4 th4Var, boolean z) {
        String str = th4Var.l;
        if (str == null) {
            return Collections.EMPTY_LIST;
        }
        if (this.F0.a(th4Var) != 0) {
            List listI = cq.i("audio/raw", false, false);
            do3 do3Var = listI.isEmpty() ? null : (do3) listI.get(0);
            if (do3Var != null) {
                return Collections.singletonList(do3Var);
            }
        }
        ArrayList arrayListH = cq.h(gl4Var.a(str, z, false), th4Var);
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList = new ArrayList(arrayListH);
            arrayList.addAll(gl4Var.a("audio/eac3", z, false));
            arrayListH = arrayList;
        }
        return Collections.unmodifiableList(arrayListH);
    }

    @Override // com.snap.camerakit.internal.a94
    public final void F(th4 th4Var, MediaFormat mediaFormat) throws mi1 {
        int iA;
        int i;
        th4 th4Var2 = this.I0;
        int[] iArr = null;
        if (th4Var2 != null) {
            th4Var = th4Var2;
        } else if (this.H != null) {
            if ("audio/raw".equals(th4Var.l)) {
                iA = th4Var.A;
            } else if (up3.a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                iA = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                iA = up3.a(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                iA = "audio/raw".equals(th4Var.l) ? th4Var.A : 2;
            }
            s54 s54Var = new s54();
            s54Var.k = "audio/raw";
            s54Var.z = iA;
            s54Var.A = th4Var.B;
            s54Var.B = th4Var.C;
            s54Var.x = mediaFormat.getInteger("channel-count");
            s54Var.y = mediaFormat.getInteger("sample-rate");
            th4 th4Var3 = new th4(s54Var);
            if (this.H0 && th4Var3.y == 6 && (i = th4Var.y) < 6) {
                iArr = new int[i];
                for (int i2 = 0; i2 < th4Var.y; i2++) {
                    iArr[i2] = i2;
                }
            }
            th4Var = th4Var3;
        }
        try {
            this.F0.d(th4Var, iArr);
        } catch (na3 e) {
            throw d(e, e.a, false, TimeoutType.PAGE_READY_TIMED_OUT);
        }
    }

    @Override // com.snap.camerakit.internal.a94
    public final void G(Exception exc) {
        LogInstrumentation.e("MediaCodecAudioRenderer", bn5.a("Audio codec error", exc));
        this.E0.e(exc);
    }

    @Override // com.snap.camerakit.internal.a94
    public final void H(String str) {
        this.E0.f(str);
    }

    @Override // com.snap.camerakit.internal.a94
    public final void I(String str, long j, long j2) {
        this.E0.g(str, j, j2);
    }

    @Override // com.snap.camerakit.internal.a94
    public final boolean K(long j, long j2, wi2 wi2Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, th4 th4Var) throws mi1 {
        byteBuffer.getClass();
        if (this.I0 != null && (i2 & 2) != 0) {
            wi2Var.getClass();
            wi2Var.e(i, false);
            return true;
        }
        if (z) {
            if (wi2Var != null) {
                wi2Var.e(i, false);
            }
            this.y0.getClass();
            this.F0.z = true;
            return true;
        }
        try {
            if (!this.F0.h(byteBuffer, j3, i3)) {
                return false;
            }
            if (wi2Var != null) {
                wi2Var.e(i, false);
            }
            this.y0.getClass();
            return true;
        } catch (k64 e) {
            throw d(e, th4Var, e.a, 5002);
        } catch (ol3 e2) {
            throw d(e2, e2.b, e2.a, TimeoutType.PAGE_READY_TIMED_OUT);
        }
    }

    @Override // com.snap.camerakit.internal.a94
    public final boolean M(th4 th4Var) {
        return this.F0.a(th4Var) != 0;
    }

    @Override // com.snap.camerakit.internal.a94
    public final void P(fs0 fs0Var) {
        if (!this.K0 || fs0Var.a(IntCompanionObject.MIN_VALUE)) {
            return;
        }
        if (Math.abs(fs0Var.e - this.J0) > 500000) {
            this.J0 = fs0Var.e;
        }
        this.K0 = false;
    }

    @Override // com.snap.camerakit.internal.a94
    public final void Z() {
        this.F0.z = true;
    }

    @Override // com.snap.camerakit.internal.se1
    public final hb3 a() {
        l80 l80Var = this.F0;
        l80Var.getClass();
        return l80Var.k().a;
    }

    @Override // com.snap.camerakit.internal.se1
    public final long b() {
        if (this.e == 2) {
            long jB = this.F0.b(n());
            if (jB != Long.MIN_VALUE) {
                if (!this.L0) {
                    jB = Math.max(this.J0, jB);
                }
                this.J0 = jB;
                this.L0 = false;
            }
        }
        return this.J0;
    }

    @Override // com.snap.camerakit.internal.a94
    public final void c0() throws mi1 {
        try {
            l80 l80Var = this.F0;
            if (!l80Var.L && l80Var.n() && l80Var.f()) {
                l80Var.q();
                l80Var.L = true;
            }
        } catch (k64 e) {
            throw d(e, e.b, e.a, 5002);
        }
    }

    @Override // com.snap.camerakit.internal.a94, com.snap.camerakit.internal.k80
    public final void g(long j, boolean z) throws mi1 {
        super.g(j, z);
        this.F0.i();
        this.J0 = j;
        this.K0 = true;
        this.L0 = true;
    }

    public final int g0(th4 th4Var, do3 do3Var) {
        int i;
        if (!"OMX.google.raw.decoder".equals(do3Var.a) || (i = up3.a) >= 24 || (i == 23 && up3.z(this.D0))) {
            return th4Var.m;
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.k80
    public final void h(boolean z) {
        xm xmVar = new xm();
        this.y0 = xmVar;
        this.E0.k(xmVar);
        km4 km4Var = this.c;
        km4Var.getClass();
        if (!km4Var.a) {
            l80 l80Var = this.F0;
            if (l80Var.R) {
                l80Var.R = false;
                l80Var.i();
                return;
            }
            return;
        }
        l80 l80Var2 = this.F0;
        l80Var2.getClass();
        if (up3.a < 21) {
            throw new IllegalStateException();
        }
        if (!l80Var2.O) {
            throw new IllegalStateException();
        }
        if (l80Var2.R) {
            return;
        }
        l80Var2.R = true;
        l80Var2.i();
    }

    @Override // com.snap.camerakit.internal.k80
    public final se1 j() {
        return this;
    }

    @Override // com.snap.camerakit.internal.k80
    public final String k() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.snap.camerakit.internal.se1
    public final void m(hb3 hb3Var) {
        l80 l80Var = this.F0;
        l80Var.getClass();
        float f = hb3Var.a;
        int i = up3.a;
        hb3 hb3Var2 = new hb3(Math.max(0.1f, Math.min(f, 8.0f)), Math.max(0.1f, Math.min(hb3Var.b, 8.0f)));
        boolean z = l80Var.k().b;
        q66 q66VarK = l80Var.k();
        if (hb3Var2.equals(q66VarK.a) && z == q66VarK.b) {
            return;
        }
        q66 q66Var = new q66(hb3Var2, z, -9223372036854775807L, -9223372036854775807L);
        if (l80Var.n()) {
            l80Var.q = q66Var;
        } else {
            l80Var.r = q66Var;
        }
    }

    @Override // com.snap.camerakit.internal.a94, com.snap.camerakit.internal.k80
    public final boolean n() {
        if (!this.u0) {
            return false;
        }
        l80 l80Var = this.F0;
        if (!l80Var.n()) {
            return true;
        }
        if (l80Var.L) {
            return (l80Var.n() && l80Var.g.c(l80Var.l())) ? false : true;
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.a94, com.snap.camerakit.internal.k80
    public final boolean o() {
        l80 l80Var = this.F0;
        return (l80Var.n() && l80Var.g.c(l80Var.l())) || super.o();
    }

    @Override // com.snap.camerakit.internal.k80
    public final void p() {
        this.M0 = true;
        try {
            this.F0.i();
            try {
                this.y = null;
                this.z0 = -9223372036854775807L;
                this.A0 = -9223372036854775807L;
                this.B0 = 0;
                W();
            } finally {
                this.E0.c(this.y0);
            }
        } catch (Throwable th) {
            try {
                this.y = null;
                this.z0 = -9223372036854775807L;
                this.A0 = -9223372036854775807L;
                this.B0 = 0;
                W();
                throw th;
            } finally {
                this.E0.c(this.y0);
            }
        }
    }

    @Override // com.snap.camerakit.internal.k80
    public final void q() {
        try {
            try {
                this.j0 = false;
                this.r.b();
                this.q.b();
                this.i0 = false;
                this.h0 = false;
                b0();
                dg3.b(this.B, null);
                this.B = null;
                if (this.M0) {
                    this.M0 = false;
                    l80 l80Var = this.F0;
                    l80Var.i();
                    for (fw1 fw1Var : l80Var.d) {
                        fw1Var.reset();
                    }
                    for (fw1 fw1Var2 : l80Var.e) {
                        fw1Var2.reset();
                    }
                    l80Var.N = false;
                    l80Var.T = false;
                }
            } catch (Throwable th) {
                dg3.b(this.B, null);
                this.B = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.M0) {
                this.M0 = false;
                l80 l80Var2 = this.F0;
                l80Var2.i();
                for (fw1 fw1Var3 : l80Var2.d) {
                    fw1Var3.reset();
                }
                for (fw1 fw1Var4 : l80Var2.e) {
                    fw1Var4.reset();
                }
                l80Var2.N = false;
                l80Var2.T = false;
            }
            throw th2;
        }
    }

    @Override // com.snap.camerakit.internal.k80
    public final void r() {
        this.F0.p();
    }

    @Override // com.snap.camerakit.internal.k80
    public final void s() {
        long jB = this.F0.b(n());
        if (jB != Long.MIN_VALUE) {
            if (!this.L0) {
                jB = Math.max(this.J0, jB);
            }
            this.J0 = jB;
            this.L0 = false;
        }
        this.F0.o();
    }

    @Override // com.snap.camerakit.internal.a94
    public final float t(float f, th4[] th4VarArr) {
        int iMax = -1;
        for (th4 th4Var : th4VarArr) {
            int i = th4Var.z;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if ((r4.isEmpty() ? null : (com.snap.camerakit.internal.do3) r4.get(0)) != null) goto L29;
     */
    @Override // com.snap.camerakit.internal.a94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int u(gl4 gl4Var, th4 th4Var) {
        if (!"audio".equals(el2.c(th4Var.l))) {
            return 0;
        }
        int i = up3.a >= 21 ? 32 : 0;
        int i2 = th4Var.E;
        boolean z = i2 != 0;
        boolean z2 = i2 == 0 || i2 == 2;
        if (z2 && this.F0.a(th4Var) != 0) {
            if (z) {
                List listI = cq.i("audio/raw", false, false);
            }
            return i | 12;
        }
        if ("audio/raw".equals(th4Var.l) && this.F0.a(th4Var) == 0) {
            return 1;
        }
        l80 l80Var = this.F0;
        int i3 = th4Var.y;
        int i4 = th4Var.z;
        s54 s54Var = new s54();
        s54Var.k = "audio/raw";
        s54Var.x = i3;
        s54Var.y = i4;
        s54Var.z = 2;
        if (l80Var.a(new th4(s54Var)) == 0) {
            return 1;
        }
        List listA = A(gl4Var, th4Var, false);
        if (listA.isEmpty()) {
            return 1;
        }
        if (!z2) {
            return 2;
        }
        do3 do3Var = (do3) listA.get(0);
        boolean zG = do3Var.g(th4Var);
        return ((zG && do3Var.h(th4Var)) ? 16 : 8) | (zG ? 4 : 3) | i;
    }

    @Override // com.snap.camerakit.internal.a94
    public final cc1 v(do3 do3Var, th4 th4Var, th4 th4Var2) {
        cc1 cc1VarB = do3Var.b(th4Var, th4Var2);
        int i = cc1VarB.e;
        if (g0(th4Var2, do3Var) > this.G0) {
            i |= 64;
        }
        int i2 = i;
        return new cc1(do3Var.a, th4Var, th4Var2, i2 != 0 ? 0 : cc1VarB.d, i2);
    }

    @Override // com.snap.camerakit.internal.a94
    public final cc1 w(sr4 sr4Var) throws mi1 {
        cc1 cc1VarW = super.w(sr4Var);
        this.E0.d(sr4Var.b, cc1VarW);
        return cc1VarW;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    @Override // com.snap.camerakit.internal.a94
    public final yo1 x(do3 do3Var, th4 th4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        th4[] th4VarArr = this.g;
        th4VarArr.getClass();
        int iG0 = g0(th4Var, do3Var);
        if (th4VarArr.length != 1) {
            for (th4 th4Var2 : th4VarArr) {
                if (do3Var.b(th4Var, th4Var2).d != 0) {
                    iG0 = Math.max(iG0, g0(th4Var2, do3Var));
                }
            }
        }
        this.G0 = iG0;
        String str = do3Var.a;
        int i = up3.a;
        if (i < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(up3.c)) {
            String str2 = up3.b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.H0 = z;
        String str3 = do3Var.c;
        int i2 = this.G0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        mediaFormat.setInteger("channel-count", th4Var.y);
        mediaFormat.setInteger("sample-rate", th4Var.z);
        List list = th4Var.n;
        for (int i3 = 0; i3 < list.size(); i3++) {
            mediaFormat.setByteBuffer(ue5.a(i3, "csd-"), ByteBuffer.wrap((byte[]) list.get(i3)));
        }
        z41.a(mediaFormat, "max-input-size", i2);
        if (i >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                if (i == 23) {
                    String str4 = up3.d;
                    if (!"ZTE B2017G".equals(str4) && !"AXON 7 mini".equals(str4)) {
                        mediaFormat.setFloat("operating-rate", f);
                    }
                } else {
                    mediaFormat.setFloat("operating-rate", f);
                }
            }
        }
        if (i <= 28 && "audio/ac4".equals(th4Var.l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i >= 24) {
            l80 l80Var = this.F0;
            int i4 = th4Var.y;
            int i5 = th4Var.z;
            s54 s54Var = new s54();
            s54Var.k = "audio/raw";
            s54Var.x = i4;
            s54Var.y = i5;
            s54Var.z = 4;
            if (l80Var.a(new th4(s54Var)) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        this.I0 = (!"audio/raw".equals(do3Var.b) || "audio/raw".equals(th4Var.l)) ? null : th4Var;
        return new yo1(do3Var, mediaFormat, th4Var, null, mediaCrypto);
    }

    @Override // com.snap.camerakit.internal.dd5
    public final void a(int i, Object obj) {
        if (i == 2) {
            l80 l80Var = this.F0;
            float fFloatValue = ((Float) obj).floatValue();
            if (l80Var.C != fFloatValue) {
                l80Var.C = fFloatValue;
                l80Var.r();
                return;
            }
            return;
        }
        if (i == 3) {
            yv1 yv1Var = (yv1) obj;
            l80 l80Var2 = this.F0;
            if (l80Var2.p.equals(yv1Var)) {
                return;
            }
            l80Var2.p = yv1Var;
            if (l80Var2.R) {
                return;
            }
            l80Var2.i();
            return;
        }
        if (i != 6) {
            switch (i) {
                case 9:
                    l80 l80Var3 = this.F0;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    hb3 hb3Var = l80Var3.k().a;
                    q66 q66VarK = l80Var3.k();
                    if (!hb3Var.equals(q66VarK.a) || zBooleanValue != q66VarK.b) {
                        q66 q66Var = new q66(hb3Var, zBooleanValue, -9223372036854775807L, -9223372036854775807L);
                        if (l80Var3.n()) {
                            l80Var3.q = q66Var;
                        } else {
                            l80Var3.r = q66Var;
                        }
                    }
                    break;
                case 10:
                    l80 l80Var4 = this.F0;
                    int iIntValue = ((Integer) obj).intValue();
                    if (l80Var4.P != iIntValue) {
                        l80Var4.P = iIntValue;
                        l80Var4.O = iIntValue != 0;
                        l80Var4.i();
                    }
                    break;
                case 11:
                    this.N0 = (g24) obj;
                    break;
            }
            return;
        }
        zq2 zq2Var = (zq2) obj;
        l80 l80Var5 = this.F0;
        if (l80Var5.Q.equals(zq2Var)) {
            return;
        }
        zq2Var.getClass();
        if (l80Var5.o != null) {
            l80Var5.Q.getClass();
        }
        l80Var5.Q = zq2Var;
    }
}
