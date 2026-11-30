package q6;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.exoplayer.h2;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.collect.b2;
import com.google.common.collect.p0;
import e7.l0;
import g6.k2;
import h6.v0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import z5.n0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class s extends androidx.media3.exoplayer.a {
    private static final byte[] X0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private final i A;
    private final MediaCodec.BufferInfo B;
    private int B0;
    private final ArrayDeque<e> C;
    private int C0;
    private final v0 D;
    private int D0;
    private final AtomicInteger E;
    private boolean E0;
    private androidx.media3.common.a F;
    private boolean F0;
    private androidx.media3.common.a G;
    private boolean G0;
    private l6.m H;
    private long H0;
    private l6.m I;
    private boolean I0;
    private h2.a J;
    private boolean J0;
    private MediaCrypto K;
    private boolean K0;
    private long L;
    private boolean L0;
    private float M;
    private androidx.media3.exoplayer.m M0;
    private float N;
    protected f6.c N0;
    private m O;
    private e O0;
    private androidx.media3.common.a P;
    private long P0;
    private MediaFormat Q;
    private boolean Q0;
    private boolean R;
    private boolean R0;
    private float S;
    private boolean S0;
    private ArrayDeque<p> T;
    private long T0;
    private c U;
    private androidx.media3.exoplayer.b U0;
    private p V;
    private androidx.media3.exoplayer.b V0;
    private int W;
    private p0<String> W0;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private boolean a0;
    private boolean b0;
    private long c0;
    private boolean d0;
    private long e0;
    private int f0;
    private int g0;
    private ByteBuffer h0;
    private boolean i0;
    private boolean j0;
    private boolean k0;
    private boolean l0;
    private boolean m0;
    private boolean n0;
    private final Context s;
    private final m.b t;
    private final v u;
    private final boolean v;
    private final float w;
    private final e6.f x;
    private final e6.f y;
    private final e6.f z;

    private static final class b {
        public static void a(m.a aVar, k2 k2Var) {
            LogSessionId logSessionIdA = k2Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.b.setString("log-session-id", logSessionIdA.getStringId());
        }
    }

    private final class d implements m.c {
        private d() {
        }

        @Override // q6.m.c
        public void a() {
            if (s.this.J != null) {
                s.this.J.b();
            }
        }

        @Override // q6.m.c
        public void b() {
            if (s.this.J != null) {
                s.this.J.b();
            }
        }
    }

    private static final class e {
        public static final e f = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);
        public final long a;
        public final long b;
        public final long c;
        public final n0<androidx.media3.common.a> d = new n0<>();
        public long e = -9223372036854775807L;

        public e(long j, long j2, long j3) {
            this.a = j;
            this.b = j2;
            this.c = j3;
        }
    }

    public s(Context context, int i, m.b bVar, v vVar, boolean z, float f) {
        super(i);
        this.s = context.getApplicationContext();
        this.t = bVar;
        this.u = (v) com.google.common.base.p.s(vVar);
        this.v = z;
        this.w = f;
        this.E = new AtomicInteger();
        this.x = e6.f.v();
        this.y = new e6.f(0);
        this.z = new e6.f(2);
        i iVar = new i();
        this.A = iVar;
        this.B = new MediaCodec.BufferInfo();
        this.M = 1.0f;
        this.N = 1.0f;
        this.L = -9223372036854775807L;
        this.C = new ArrayDeque<>();
        this.O0 = e.f;
        iVar.s(0);
        ((e6.f) iVar).d.order(ByteOrder.nativeOrder());
        this.D = new v0();
        this.S = -1.0f;
        this.W = 0;
        this.B0 = 0;
        this.f0 = -1;
        this.g0 = -1;
        this.e0 = -9223372036854775807L;
        this.H0 = -9223372036854775807L;
        this.P0 = -9223372036854775807L;
        this.c0 = -9223372036854775807L;
        this.C0 = 0;
        this.D0 = 0;
        this.N0 = new f6.c();
        this.S0 = false;
        this.T0 = 0L;
        this.W0 = p0.w();
        androidx.media3.exoplayer.b bVar2 = androidx.media3.exoplayer.b.b;
        this.U0 = bVar2;
        this.V0 = bVar2;
    }

    private static boolean A0(String str) {
        return false;
    }

    private static boolean B0(p pVar) {
        String str = pVar.a;
        if (Build.VERSION.SDK_INT > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && pVar.g;
        }
        return true;
    }

    private static boolean C0(String str) {
        return Build.VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void E0() {
        this.k0 = false;
        N1();
    }

    private boolean F0() {
        if (this.E0) {
            this.C0 = 1;
            if (this.Y) {
                this.D0 = 3;
                return false;
            }
            this.D0 = 1;
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void G0() throws x5.x {
        if (!this.E0) {
            K1();
        } else {
            this.C0 = 1;
            this.D0 = 3;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void G1() throws x5.x {
        int i = this.D0;
        if (i == 1) {
            M0();
            return;
        }
        if (i == 2) {
            M0();
            l2();
        } else if (i == 3) {
            K1();
        } else {
            this.J0 = true;
            M1();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean H0() throws x5.x {
        if (this.E0) {
            this.C0 = 1;
            if (this.Y) {
                this.D0 = 3;
                return false;
            }
            this.D0 = 2;
        } else {
            l2();
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean I0(long j, long j2) throws x5.x {
        m mVar = (m) com.google.common.base.p.s(this.O);
        if (!j1()) {
            int iJ = mVar.j(this.B);
            if (iJ < 0) {
                if (iJ == -2) {
                    I1();
                    return true;
                }
                if (this.b0 && (this.I0 || this.C0 == 2)) {
                    G1();
                }
                long j3 = this.c0;
                if (j3 != -9223372036854775807L && j3 + 100 < T().currentTimeMillis()) {
                    G1();
                }
                return false;
            }
            MediaCodec.BufferInfo bufferInfo = this.B;
            bufferInfo.presentationTimeUs -= this.T0;
            if (this.a0) {
                this.a0 = false;
                mVar.k(iJ, false);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                G1();
                return false;
            }
            this.g0 = iJ;
            ByteBuffer byteBufferS = mVar.s(iJ);
            this.h0 = byteBufferS;
            if (byteBufferS != null) {
                byteBufferS.position(this.B.offset);
                ByteBuffer byteBuffer = this.h0;
                MediaCodec.BufferInfo bufferInfo2 = this.B;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            m2(this.B.presentationTimeUs);
        }
        boolean z = this.S0 || this.B.presentationTimeUs < X();
        this.i0 = z;
        long j4 = this.O0.e;
        boolean z2 = j4 != -9223372036854775807L && j4 <= this.B.presentationTimeUs;
        this.j0 = z2;
        ByteBuffer byteBuffer2 = this.h0;
        int i = this.g0;
        MediaCodec.BufferInfo bufferInfo3 = this.B;
        if (H1(j, j2, mVar, byteBuffer2, i, bufferInfo3.flags, 1, bufferInfo3.presentationTimeUs, z, z2, (androidx.media3.common.a) com.google.common.base.p.s(this.G))) {
            D1(this.B.presentationTimeUs);
            boolean z3 = (this.B.flags & 4) != 0;
            if (!z3 && this.F0 && this.j0) {
                this.c0 = T().currentTimeMillis();
            }
            S1();
            if (!z3) {
                return true;
            }
            G1();
        }
        return false;
    }

    private void I1() {
        this.G0 = true;
        MediaFormat mediaFormatM = ((m) com.google.common.base.p.s(this.O)).m();
        if (this.W != 0 && mediaFormatM.getInteger("width") == 32 && mediaFormatM.getInteger("height") == 32) {
            this.a0 = true;
            return;
        }
        y0(mediaFormatM);
        this.Q = mediaFormatM;
        this.R = true;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean J0(p pVar, androidx.media3.common.a aVar, l6.m mVar, l6.m mVar2) {
        e6.b bVarC;
        e6.b bVarC2;
        if (mVar == mVar2) {
            return false;
        }
        if (mVar2 != null && mVar != null && (bVarC = mVar2.c()) != null && (bVarC2 = mVar.c()) != null && bVarC.getClass().equals(bVarC2.getClass())) {
            if (!(bVarC instanceof l6.b0)) {
                return false;
            }
            if (!mVar2.f().equals(mVar.f())) {
                return true;
            }
            UUID uuid = x5.f.e;
            if (!uuid.equals(mVar.f()) && !uuid.equals(mVar2.f())) {
                return !pVar.g && (mVar2.getState() == 2 || ((mVar2.getState() == 3 || mVar2.getState() == 4) && mVar2.h((String) com.google.common.base.p.s(aVar.o))));
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean J1(int i) throws x5.x {
        f6.d0 d0VarV = V();
        this.x.g();
        int iP0 = p0(d0VarV, this.x, i | 4);
        if (iP0 == -5) {
            A1(d0VarV);
            return true;
        }
        if (iP0 != -4 || !this.x.l()) {
            return false;
        }
        this.I0 = true;
        G1();
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void K1() throws x5.x {
        L1();
        t1();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean L0() throws x5.x {
        int i;
        if (this.O == null || (i = this.C0) == 2 || this.I0) {
            return false;
        }
        if (i == 0 && c2()) {
            G0();
        }
        m mVar = (m) com.google.common.base.p.s(this.O);
        if (this.f0 < 0) {
            int iR = mVar.r();
            this.f0 = iR;
            if (iR < 0) {
                return false;
            }
            this.y.d = mVar.p(iR);
            this.y.g();
        }
        if (this.C0 == 1) {
            if (!this.b0) {
                this.F0 = true;
                mVar.c(this.f0, 0, 0, 0L, 4);
                R1();
            }
            this.C0 = 2;
            return false;
        }
        if (this.Z) {
            this.Z = false;
            ByteBuffer byteBuffer = (ByteBuffer) com.google.common.base.p.s(this.y.d);
            byte[] bArr = X0;
            byteBuffer.put(bArr);
            mVar.c(this.f0, 0, bArr.length, 0L, 0);
            R1();
            this.E0 = true;
            return true;
        }
        if (this.B0 == 1) {
            for (int i2 = 0; i2 < ((androidx.media3.common.a) com.google.common.base.p.s(this.P)).r.size(); i2++) {
                ((ByteBuffer) com.google.common.base.p.s(this.y.d)).put((byte[]) this.P.r.get(i2));
            }
            this.B0 = 2;
        }
        int iPosition = ((ByteBuffer) com.google.common.base.p.s(this.y.d)).position();
        final f6.d0 d0VarV = V();
        try {
            mVar.h(new Runnable() { // from class: q6.r
                @Override // java.lang.Runnable
                public final void run() {
                    s sVar = this.a;
                    sVar.E.set(sVar.p0(d0VarV, sVar.y, 0));
                }
            });
            int i3 = this.E.get();
            if (i3 == -3) {
                if (f()) {
                    a1().e = this.H0;
                }
                return false;
            }
            if (i3 == -5) {
                if (this.B0 == 2) {
                    this.y.g();
                    this.B0 = 1;
                }
                A1(d0VarV);
                return true;
            }
            if (this.y.l()) {
                a1().e = this.H0;
                if (this.B0 == 2) {
                    this.y.g();
                    this.B0 = 1;
                }
                this.I0 = true;
                if (!this.E0) {
                    G1();
                    return false;
                }
                if (!this.b0) {
                    this.F0 = true;
                    mVar.c(this.f0, 0, 0, 0L, 4);
                    R1();
                }
                return false;
            }
            if (!this.E0 && !this.y.n()) {
                this.y.g();
                if (this.B0 == 2) {
                    this.B0 = 1;
                }
                return true;
            }
            e6.f fVar = this.y;
            long j = fVar.f;
            if (Z1(fVar)) {
                return true;
            }
            boolean zU = this.y.u();
            if (zU) {
                this.y.c.b(iPosition);
            }
            if (this.K0) {
                a1().d.a(j, (androidx.media3.common.a) com.google.common.base.p.s(this.F));
                this.K0 = false;
            }
            this.H0 = Math.max(this.H0, j);
            if (f() || this.y.o()) {
                a1().e = this.H0;
            }
            this.y.t();
            if (this.y.j()) {
                i1(this.y);
            }
            if (this.S0) {
                long j2 = this.H0;
                if (j <= j2) {
                    this.T0 += (j2 - j) + 1;
                }
                this.H0 = j;
                this.S0 = false;
            }
            F1(this.y);
            int iR0 = R0(this.y);
            long j3 = j + this.T0;
            if (zU) {
                ((m) com.google.common.base.p.s(mVar)).b(this.f0, 0, this.y.c, j3, iR0);
            } else {
                ((m) com.google.common.base.p.s(mVar)).c(this.f0, 0, ((ByteBuffer) com.google.common.base.p.s(this.y.d)).limit(), j3, iR0);
            }
            R1();
            this.E0 = true;
            this.B0 = 0;
            this.N0.c++;
            return true;
        } catch (e6.f.a e2) {
            w1(e2);
            J1(0);
            M0();
            return true;
        }
    }

    private void M0() {
        try {
            ((m) com.google.common.base.p.s(this.O)).flush();
        } finally {
            O1();
        }
    }

    private void N1() {
        Q1();
        this.m0 = false;
        this.A.g();
        this.z.g();
        this.l0 = false;
        this.D.d();
    }

    private boolean O0() {
        if (this.O == null) {
            return false;
        }
        if (d2()) {
            L1();
            return true;
        }
        if (a2()) {
            M0();
        } else {
            this.S0 = true;
        }
        return false;
    }

    private List<p> P0(boolean z) throws a0.c {
        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.p.s(this.F);
        List<p> listW0 = W0(this.u, aVar, z);
        if (!listW0.isEmpty() || !z) {
            return listW0;
        }
        List<p> listW1 = W0(this.u, aVar, false);
        if (!listW1.isEmpty()) {
            z5.v.h("MediaCodecRenderer", "Drm session requires secure decoder for " + aVar.o + ", but no secure decoder available. Trying to proceed with " + listW1 + ".");
        }
        return listW1;
    }

    private void Q1() {
        this.H0 = -9223372036854775807L;
        a1().e = -9223372036854775807L;
        this.P0 = -9223372036854775807L;
    }

    private void R1() {
        this.f0 = -1;
        this.y.d = null;
    }

    private void S1() {
        this.g0 = -1;
        this.h0 = null;
    }

    private void T1(l6.m mVar) {
        l6.m.e(this.H, mVar);
        this.H = mVar;
    }

    private void U1(e eVar) {
        this.O0 = eVar;
        long j = eVar.c;
        if (j != -9223372036854775807L) {
            this.Q0 = true;
            C1(j);
        }
    }

    private void X1(l6.m mVar) {
        l6.m.e(this.I, mVar);
        this.I = mVar;
    }

    private boolean Y1(long j) {
        return this.L == -9223372036854775807L || T().elapsedRealtime() - j < this.L;
    }

    private e a1() {
        return !this.C.isEmpty() ? this.C.getLast() : this.O0;
    }

    protected static boolean h2(androidx.media3.common.a aVar) {
        int i = aVar.P;
        return i == 0 || i == 2;
    }

    private boolean j1() {
        return this.g0 >= 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean j2(androidx.media3.common.a aVar) throws x5.x {
        if (this.O != null && this.D0 != 3 && getState() != 0) {
            float fU0 = U0(this.N, (androidx.media3.common.a) com.google.common.base.p.s(aVar), a0());
            float f = this.S;
            if (f == fU0) {
                return true;
            }
            if (fU0 == -1.0f) {
                G0();
                return false;
            }
            if (f == -1.0f && fU0 <= this.w) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fU0);
            ((m) com.google.common.base.p.s(this.O)).a(bundle);
            this.S = fU0;
        }
        return true;
    }

    private boolean k1() {
        if (!this.A.C()) {
            return true;
        }
        long jX = X();
        return q1(jX, this.A.A()) == q1(jX, this.z.f);
    }

    private void k2(p0<String> p0Var) {
        if (this.W0.equals(p0Var)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            HashSet hashSet = new HashSet((Collection) p0Var);
            HashSet hashSet2 = new HashSet();
            b2 b2VarH = this.W0.h();
            while (b2VarH.hasNext()) {
                String str = (String) b2VarH.next();
                if (!hashSet.remove(str)) {
                    hashSet2.add(str);
                }
            }
            m mVarQ0 = Q0();
            if (mVarQ0 != null) {
                if (!hashSet2.isEmpty()) {
                    mVarQ0.o(new ArrayList(hashSet2));
                }
                if (!hashSet.isEmpty()) {
                    mVarQ0.d(new ArrayList(hashSet));
                }
            }
        }
        this.W0 = p0Var;
    }

    private void l1(androidx.media3.common.a aVar) {
        E0();
        String str = aVar.o;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.A.D(32);
        } else {
            this.A.D(1);
        }
        this.k0 = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void l2() throws x5.x {
        e6.b bVarC = ((l6.m) com.google.common.base.p.s(this.I)).c();
        if (bVarC instanceof l6.b0) {
            try {
                ((MediaCrypto) com.google.common.base.p.s(this.K)).setMediaDrmSession(((l6.b0) bVarC).b);
            } catch (MediaCryptoException e2) {
                throw R(e2, this.F, 6006);
            }
        }
        T1(this.I);
        this.C0 = 0;
        this.D0 = 0;
    }

    private void m1(p pVar, MediaCrypto mediaCrypto) throws Exception {
        this.V = pVar;
        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.p.s(this.F);
        String str = pVar.a;
        float fU0 = U0(this.N, aVar, a0());
        if (fU0 <= this.w) {
            fU0 = -1.0f;
        }
        long jElapsedRealtime = T().elapsedRealtime();
        m.a aVarC1 = c1(pVar, aVar, mediaCrypto, fU0);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b.a(aVarC1, Z());
        }
        try {
            z5.p0.a("createCodec:" + str);
            m mVarA = this.t.a(aVarC1);
            this.O = mVarA;
            this.d0 = mVarA.e(new d());
            z5.p0.b();
            long jElapsedRealtime2 = T().elapsedRealtime();
            if (!pVar.q(this.s, aVar)) {
                z5.v.h("MediaCodecRenderer", t0.G("Format exceeds selected codec's capabilities [%s, %s]", new Object[]{androidx.media3.common.a.h(aVar), str}));
            }
            this.S = fU0;
            this.P = aVar;
            this.W = z0(str);
            this.X = C0(str);
            this.Y = A0(str);
            this.b0 = B0(pVar);
            if (((m) com.google.common.base.p.s(this.O)).g()) {
                this.n0 = true;
                this.B0 = 1;
                this.Z = this.W != 0;
            }
            if (getState() == 2) {
                this.e0 = T().elapsedRealtime() + 1000;
            }
            this.N0.a++;
            long j = jElapsedRealtime2 - jElapsedRealtime;
            if (i >= 31 && !this.W0.isEmpty()) {
                ((m) com.google.common.base.p.s(Q0())).d(new ArrayList((Collection) this.W0));
            }
            x1(str, aVarC1, jElapsedRealtime2, j);
        } catch (Throwable th2) {
            z5.p0.b();
            throw th2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean n1() throws x5.x {
        com.google.common.base.p.y(this.K == null);
        l6.m mVar = this.H;
        e6.b bVarC = mVar.c();
        if (l6.b0.d && (bVarC instanceof l6.b0)) {
            int state = mVar.getState();
            if (state == 1) {
                l6.m.a aVar = (l6.m.a) com.google.common.base.p.s(mVar.getError());
                throw R(aVar, this.F, aVar.a);
            }
            if (state != 4) {
                return false;
            }
        }
        if (bVarC == null) {
            return mVar.getError() != null;
        }
        if (bVarC instanceof l6.b0) {
            l6.b0 b0Var = (l6.b0) bVarC;
            try {
                this.K = new MediaCrypto(b0Var.a, b0Var.b);
            } catch (MediaCryptoException e2) {
                throw R(e2, this.F, 6006);
            }
        }
        return true;
    }

    private boolean q1(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        androidx.media3.common.a aVar = this.G;
        return (aVar != null && Objects.equals(aVar.o, "audio/opus") && l0.g(j, j2)) ? false : true;
    }

    private static boolean r1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void u1(MediaCrypto mediaCrypto, boolean z) throws c {
        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.p.s(this.F);
        if (this.T == null) {
            try {
                List<p> listP0 = P0(z);
                ArrayDeque<p> arrayDeque = new ArrayDeque<>();
                this.T = arrayDeque;
                if (this.v) {
                    arrayDeque.addAll(listP0);
                } else if (!listP0.isEmpty()) {
                    this.T.add(listP0.get(0));
                }
                this.U = null;
            } catch (a0.c e2) {
                throw new c(aVar, e2, z, -49998);
            }
        }
        if (this.T.isEmpty()) {
            throw new c(aVar, (Throwable) null, z, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) com.google.common.base.p.s(this.T);
        while (this.O == null) {
            p pVar = (p) com.google.common.base.p.s((p) arrayDeque2.peekFirst());
            if (!v1(aVar) || !b2(pVar)) {
                return;
            }
            try {
                m1(pVar, mediaCrypto);
            } catch (Exception e3) {
                z5.v.i("MediaCodecRenderer", "Failed to initialize decoder: " + pVar, e3);
                arrayDeque2.removeFirst();
                c cVar = new c(aVar, e3, z, pVar);
                w1(cVar);
                if (this.U == null) {
                    this.U = cVar;
                } else {
                    this.U = this.U.c(cVar);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.U;
                }
            }
        }
        this.T = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void v0() throws x5.x {
        com.google.common.base.p.y(!this.I0);
        f6.d0 d0VarV = V();
        this.z.g();
        do {
            this.z.g();
            int iP0 = p0(d0VarV, this.z, 0);
            if (iP0 == -5) {
                A1(d0VarV);
                return;
            }
            if (iP0 == -4) {
                if (!this.z.l()) {
                    this.H0 = Math.max(this.H0, this.z.f);
                    if (f() || this.y.o()) {
                        a1().e = this.H0;
                    }
                    if (this.K0) {
                        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.p.s(this.F);
                        this.G = aVar;
                        if (Objects.equals(aVar.o, "audio/opus") && !this.G.r.isEmpty()) {
                            this.G = this.G.b().d0(l0.f((byte[]) this.G.r.get(0))).P();
                        }
                        B1(this.G, null);
                        this.K0 = false;
                    }
                    this.z.t();
                    androidx.media3.common.a aVar2 = this.G;
                    if (aVar2 != null && Objects.equals(aVar2.o, "audio/opus")) {
                        if (this.z.j()) {
                            e6.f fVar = this.z;
                            fVar.b = this.G;
                            i1(fVar);
                        }
                        if (l0.g(X(), this.z.f)) {
                            this.D.a(this.z, this.G.r);
                        }
                    }
                    if (!k1()) {
                        break;
                    }
                } else {
                    this.I0 = true;
                    a1().e = this.H0;
                    return;
                }
            } else {
                if (iP0 != -3) {
                    throw new IllegalStateException();
                }
                if (f()) {
                    a1().e = this.H0;
                    return;
                }
                return;
            }
        } while (this.A.x(this.z));
        this.l0 = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean w0(long j, long j2) throws x5.x {
        boolean z;
        com.google.common.base.p.y(!this.J0);
        if (this.A.C()) {
            i iVar = this.A;
            z = false;
            if (!H1(j, j2, null, ((e6.f) iVar).d, this.g0, 0, iVar.B(), this.A.z(), q1(X(), this.A.A()), this.A.l(), (androidx.media3.common.a) com.google.common.base.p.s(this.G))) {
                return false;
            }
            D1(this.A.A());
            this.A.g();
        } else {
            z = false;
        }
        if (this.I0) {
            this.J0 = true;
            return z;
        }
        if (this.l0) {
            com.google.common.base.p.y(this.A.x(this.z));
            this.l0 = z;
        }
        if (this.m0) {
            if (this.A.C()) {
                return true;
            }
            E0();
            this.m0 = z;
            t1();
            if (!this.k0) {
                return z;
            }
        }
        v0();
        if (this.A.C()) {
            this.A.t();
        }
        if (this.A.C() || this.I0 || this.m0) {
            return true;
        }
        return z;
    }

    private void y0(MediaFormat mediaFormat) {
        if (this.W0.isEmpty()) {
            return;
        }
        androidx.media3.exoplayer.b bVarA = androidx.media3.exoplayer.b.d(mediaFormat, this.W0).a();
        if (bVarA.equals(this.V0)) {
            return;
        }
        this.V0 = bVarA;
        y1(bVarA);
    }

    private int z0(String str) {
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    protected f6.d A1(f6.d0 d0Var) throws x5.x {
        int i;
        boolean z = true;
        this.K0 = true;
        androidx.media3.common.a aVarP = (androidx.media3.common.a) com.google.common.base.p.s(d0Var.b);
        String str = aVarP.o;
        if (str == null) {
            throw R(new IllegalArgumentException("Sample MIME type is null."), aVarP, 4005);
        }
        if ((Objects.equals(str, "video/av01") || Objects.equals(aVarP.o, "video/x-vnd.on2.vp9")) && !aVarP.r.isEmpty()) {
            aVarP = aVarP.b().k0((List) null).P();
        }
        androidx.media3.common.a aVar = aVarP;
        X1(d0Var.a);
        this.F = aVar;
        if (this.k0) {
            this.m0 = true;
            return null;
        }
        m mVar = this.O;
        if (mVar == null) {
            this.T = null;
            t1();
            return null;
        }
        p pVar = (p) com.google.common.base.p.s(this.V);
        androidx.media3.common.a aVar2 = (androidx.media3.common.a) com.google.common.base.p.s(this.P);
        if (J0(pVar, aVar, this.H, this.I)) {
            G0();
            return new f6.d(pVar.a, aVar2, aVar, 0, BmTrackAnimation.TRACK_MOVE_FORWARD);
        }
        boolean z2 = this.I != this.H;
        f6.d dVarX0 = x0(pVar, aVar2, aVar);
        int i2 = dVarX0.d;
        if (i2 != 0) {
            i = 16;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (j2(aVar)) {
                        this.P = aVar;
                        if (z2 && !H0()) {
                            i = 2;
                        }
                    }
                } else if (j2(aVar)) {
                    this.n0 = true;
                    this.B0 = 1;
                    int i3 = this.W;
                    if (i3 != 2 && (i3 != 1 || aVar.v != aVar2.v || aVar.w != aVar2.w)) {
                        z = false;
                    }
                    this.Z = z;
                    this.P = aVar;
                    if (z2 && !H0()) {
                        i = 2;
                    }
                }
            } else if (j2(aVar)) {
                this.P = aVar;
                if (!z2 ? !F0() : !H0()) {
                    i = 2;
                }
            }
            return (dVarX0.d != 0 || (this.O == mVar && this.D0 != 3)) ? dVarX0 : new f6.d(pVar.a, aVar2, aVar, 0, i);
        }
        G0();
        i = 0;
        if (dVarX0.d != 0) {
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected abstract void B1(androidx.media3.common.a aVar, MediaFormat mediaFormat);

    protected void C1(long j) {
    }

    protected o D0(Throwable th2, p pVar) {
        return new o(th2, pVar);
    }

    protected void D1(long j) {
        this.P0 = j;
        while (!this.C.isEmpty() && j >= this.C.peek().a) {
            U1((e) com.google.common.base.p.s(this.C.poll()));
            E1();
        }
    }

    protected void E1() {
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected void F1(e6.f fVar) {
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected abstract boolean H1(long j, long j2, m mVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, androidx.media3.common.a aVar);

    public void K0() {
        this.R0 = true;
    }

    @Override // androidx.media3.exoplayer.h2
    public final long L(long j, long j2) {
        return X0(j, j2, this.d0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void L1() {
        try {
            m mVar = this.O;
            if (mVar != null) {
                mVar.release();
                this.N0.b++;
                z1(((p) com.google.common.base.p.s(this.V)).a);
            }
            this.O = null;
            try {
                MediaCrypto mediaCrypto = this.K;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.K = null;
                T1(null);
                P1();
            }
        } catch (Throwable th2) {
            this.O = null;
            try {
                MediaCrypto mediaCrypto2 = this.K;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
                this.K = null;
                T1(null);
                P1();
            }
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected abstract void M1();

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected final boolean N0() throws x5.x {
        boolean zO0 = O0();
        if (zO0) {
            t1();
        }
        return zO0;
    }

    protected void O1() {
        R1();
        S1();
        Q1();
        this.e0 = -9223372036854775807L;
        this.F0 = false;
        this.c0 = -9223372036854775807L;
        this.E0 = false;
        this.Z = false;
        this.a0 = false;
        this.i0 = false;
        this.j0 = false;
        this.C0 = 0;
        this.D0 = 0;
        this.B0 = this.n0 ? 1 : 0;
        this.S0 = false;
        this.T0 = 0L;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.h2
    public void P(float f, float f2) throws x5.x {
        this.M = f;
        this.N = f2;
        j2(this.P);
    }

    protected void P1() {
        O1();
        this.M0 = null;
        this.T = null;
        this.V = null;
        this.P = null;
        this.Q = null;
        this.R = false;
        this.G0 = false;
        this.S = -1.0f;
        this.W = 0;
        this.X = false;
        this.Y = false;
        this.b0 = false;
        this.d0 = false;
        this.n0 = false;
        this.B0 = 0;
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.i2
    public final int Q() {
        return 8;
    }

    protected final m Q0() {
        return this.O;
    }

    protected int R0(e6.f fVar) {
        return 0;
    }

    protected final p S0() {
        return this.V;
    }

    protected final androidx.media3.common.a T0() {
        return this.P;
    }

    protected abstract float U0(float f, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr);

    protected final MediaFormat V0() {
        return this.Q;
    }

    protected final void V1() {
        this.L0 = true;
    }

    protected abstract List<p> W0(v vVar, androidx.media3.common.a aVar, boolean z) throws a0.c;

    protected final void W1(androidx.media3.exoplayer.m mVar) {
        this.M0 = mVar;
    }

    protected long X0(long j, long j2, boolean z) {
        return super.L(j, j2);
    }

    protected long Y0() {
        return this.H0;
    }

    protected long Z0() {
        return this.O0.e;
    }

    protected boolean Z1(e6.f fVar) {
        if (!e2(fVar)) {
            return false;
        }
        fVar.g();
        this.N0.d++;
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.i2
    public final int a(androidx.media3.common.a aVar) throws x5.x {
        try {
            return g2(this.u, aVar);
        } catch (a0.c e2) {
            throw R(e2, aVar, 4002);
        }
    }

    protected boolean a2() {
        return true;
    }

    protected final long b1() {
        return this.P0;
    }

    protected boolean b2(p pVar) {
        return true;
    }

    protected abstract m.a c1(p pVar, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, float f);

    protected boolean c2() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Throwable, q6.o] */
    @Override // androidx.media3.exoplayer.h2
    public void d(long j, long j2) throws x5.x {
        boolean z = false;
        if (this.L0) {
            this.L0 = false;
            G1();
        }
        x5.x xVar = this.M0;
        if (xVar != null) {
            this.M0 = null;
            throw xVar;
        }
        try {
            if (this.J0) {
                M1();
                return;
            }
            if (this.F != null || J1(2)) {
                t1();
                if (this.k0) {
                    z5.p0.a("bypassRender");
                    while (w0(j, j2)) {
                    }
                    z5.p0.b();
                } else if (this.O != null) {
                    long jElapsedRealtime = T().elapsedRealtime();
                    z5.p0.a("drainAndFeed");
                    while (I0(j, j2) && Y1(jElapsedRealtime)) {
                    }
                    while (L0() && Y1(jElapsedRealtime)) {
                    }
                    z5.p0.b();
                } else {
                    this.N0.d += r0(j);
                    J1(1);
                }
                this.N0.c();
            }
        } catch (MediaCodec.CryptoException e2) {
            throw R(e2, this.F, t0.c0(e2.getErrorCode()));
        } catch (IllegalStateException e3) {
            if (!r1(e3)) {
                throw e3;
            }
            w1(e3);
            if ((e3 instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e3).isRecoverable()) {
                z = true;
            }
            if (z) {
                L1();
            }
            ?? D0 = D0(e3, S0());
            throw S(D0, this.F, z, D0.c == 1101 ? 4006 : 4003);
        }
    }

    protected final long d1() {
        return this.O0.c;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    protected boolean d2() throws x5.x {
        int i = this.D0;
        if (i == 3 || ((this.X && !this.G0) || (this.Y && this.F0))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            l2();
            return false;
        } catch (androidx.media3.exoplayer.m e2) {
            z5.v.i("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e2);
            return true;
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void e0() {
        this.F = null;
        U1(e.f);
        this.C.clear();
        if (this.k0) {
            E0();
        } else {
            O0();
        }
    }

    protected final long e1() {
        return this.O0.b;
    }

    protected boolean e2(e6.f fVar) {
        return false;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a
    protected void f0(boolean z, boolean z2) {
        this.N0 = new f6.c();
    }

    protected float f1() {
        return this.M;
    }

    protected boolean f2(androidx.media3.common.a aVar) {
        return false;
    }

    protected long g1() {
        return this.T0;
    }

    protected abstract int g2(v vVar, androidx.media3.common.a aVar) throws a0.c;

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a
    protected void h0(long j, boolean z, boolean z2) throws x5.x {
        if (!this.C.isEmpty()) {
            this.O0 = this.C.getLast();
        }
        this.C.clear();
        if (z2) {
            this.I0 = false;
            this.J0 = false;
            this.L0 = false;
            if (this.k0) {
                N1();
            } else {
                N0();
            }
            if (this.O0.d.l() > 0) {
                this.K0 = true;
            }
            this.O0.d.c();
        }
    }

    protected final h2.a h1() {
        return this.J;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected abstract void i1(e6.f fVar);

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected final boolean i2() {
        return j2(this.P);
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return this.J0;
    }

    @Override // androidx.media3.exoplayer.a
    protected void k0() {
        try {
            E0();
            L1();
        } finally {
            X1(null);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void l(int i, Object obj) {
        if (i == 11) {
            this.J = (h2.a) com.google.common.base.p.s((h2.a) obj);
            return;
        }
        if (i != 21) {
            if (i != 22) {
                super.l(i, obj);
                return;
            } else {
                k2((p0) com.google.common.base.p.s(obj));
                return;
            }
        }
        this.U0 = (androidx.media3.exoplayer.b) com.google.common.base.p.s(obj);
        m mVarQ0 = Q0();
        if (mVarQ0 != null) {
            mVarQ0.a(this.U0.f());
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void l0() {
    }

    @Override // androidx.media3.exoplayer.a
    protected void m0() {
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected final void m2(long j) {
        androidx.media3.common.a aVar = (androidx.media3.common.a) this.O0.d.j(j);
        if (aVar == null && this.Q0 && this.Q != null) {
            aVar = (androidx.media3.common.a) this.O0.d.i();
        }
        if (aVar != null) {
            this.G = aVar;
        } else if (!this.R || this.G == null) {
            return;
        }
        B1((androidx.media3.common.a) com.google.common.base.p.s(this.G), this.Q);
        this.R = false;
        this.Q0 = false;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // androidx.media3.exoplayer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n0(androidx.media3.common.a[] aVarArr, long j, long j2, z6.d0.b bVar) {
        if (this.O0.c == -9223372036854775807L) {
            U1(new e(-9223372036854775807L, j, j2));
            if (this.R0) {
                E1();
                return;
            }
            return;
        }
        if (this.C.isEmpty()) {
            long j3 = this.H0;
            if (j3 != -9223372036854775807L) {
                long j4 = this.P0;
                if (j4 != -9223372036854775807L) {
                }
            }
            U1(new e(-9223372036854775807L, j, j2));
            if (this.O0.c != -9223372036854775807L) {
                E1();
                return;
            }
            return;
        }
        this.C.add(new e(this.H0, j, j2));
    }

    protected final boolean o1() {
        return this.k0;
    }

    protected final boolean p1(androidx.media3.common.a aVar) {
        return this.I == null && f2(aVar);
    }

    protected final boolean s1() {
        if (this.F == null) {
            return false;
        }
        if (d0() || j1()) {
            return true;
        }
        return this.e0 != -9223372036854775807L && T().elapsedRealtime() < this.e0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    protected final void t1() throws x5.x {
        androidx.media3.common.a aVar;
        boolean z;
        if (this.O != null || this.k0 || (aVar = this.F) == null) {
            return;
        }
        if (p1(aVar)) {
            l1(aVar);
            return;
        }
        T1(this.I);
        if (this.H == null || n1()) {
            try {
                l6.m mVar = this.H;
                if (mVar == null || !(mVar.getState() == 3 || this.H.getState() == 4)) {
                    z = false;
                } else if (this.H.h((String) com.google.common.base.p.s(aVar.o))) {
                    z = true;
                } else {
                    z = false;
                }
                u1(this.K, z);
            } catch (c e2) {
                throw R(e2, aVar, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.K;
        if (mediaCrypto == null || this.O != null) {
            return;
        }
        mediaCrypto.release();
        this.K = null;
    }

    protected final void u0(MediaFormat mediaFormat) {
        this.U0.b(mediaFormat);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected boolean v1(androidx.media3.common.a aVar) {
        return true;
    }

    protected abstract void w1(Exception exc);

    protected abstract f6.d x0(p pVar, androidx.media3.common.a aVar, androidx.media3.common.a aVar2);

    protected abstract void x1(String str, m.a aVar, long j, long j2);

    protected abstract void y1(androidx.media3.exoplayer.b bVar);

    protected abstract void z1(String str);

    public static class c extends Exception {
        public final String a;
        public final boolean b;
        public final p c;
        public final String d;
        public final c e;

        public c(androidx.media3.common.a aVar, Throwable th2, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + aVar, th2, aVar.o, z, null, b(i), null);
        }

        private static String b(int i) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c c(c cVar) {
            return new c(getMessage(), getCause(), this.a, this.b, this.c, this.d, cVar);
        }

        public c(androidx.media3.common.a aVar, Throwable th2, boolean z, p pVar) {
            this("Decoder init failed: " + pVar.a + ", " + aVar, th2, aVar.o, z, pVar, th2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th2).getDiagnosticInfo() : null, null);
        }

        private c(String str, Throwable th2, String str2, boolean z, p pVar, String str3, c cVar) {
            super(str, th2);
            this.a = str2;
            this.b = z;
            this.c = pVar;
            this.d = str3;
            this.e = cVar;
        }
    }
}
