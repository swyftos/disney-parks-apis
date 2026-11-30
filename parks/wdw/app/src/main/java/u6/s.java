package u6;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.exoplayer.h2;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.h1;
import com.google.common.collect.i3;
import h6.k0;
import h6.m0;
import h6.q0;
import j7.l0;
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
import m6.k2;
import n6.u0;

/* JADX INFO: loaded from: classes13.dex */
public abstract class s extends androidx.media3.exoplayer.a {
    private static final byte[] X0 = {0, 0, 1, 103, 66, SeosApduFactory.INS_RESPONSE, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private final i A;
    private boolean A0;
    private final MediaCodec.BufferInfo B;
    private int B0;
    private final ArrayDeque<e> C;
    private int C0;
    private final u0 D;
    private int D0;
    private final AtomicInteger E;
    private boolean E0;
    private androidx.media3.common.a F;
    private boolean F0;
    private androidx.media3.common.a G;
    private boolean G0;
    private q6.m H;
    private long H0;
    private q6.m I;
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
    protected l6.c N0;
    private m O;
    private e O0;
    private long P0;
    private androidx.media3.common.a Q;
    private boolean Q0;
    private MediaFormat R;
    private boolean R0;
    private boolean S;
    private boolean S0;
    private float T;
    private long T0;
    private androidx.media3.exoplayer.b U0;
    private ArrayDeque<p> V;
    private androidx.media3.exoplayer.b V0;
    private c W;
    private h1<String> W0;
    private p X;
    private int Y;
    private boolean Z;
    private boolean h0;
    private boolean m0;
    private boolean n0;
    private boolean o0;
    private long p0;
    private boolean q0;
    private long r0;
    private final Context s;
    private int s0;
    private final m.b t;
    private int t0;
    private final v u;
    private ByteBuffer u0;
    private final boolean v;
    private boolean v0;
    private final float w;
    private boolean w0;
    private final k6.f x;
    private boolean x0;
    private final k6.f y;
    private boolean y0;
    private final k6.f z;
    private boolean z0;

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

        @Override // u6.m.c
        public void a() {
            if (s.this.J != null) {
                s.this.J.onWakeup();
            }
        }

        @Override // u6.m.c
        public void b() {
            if (s.this.J != null) {
                s.this.J.onWakeup();
            }
        }
    }

    private static final class e {
        public static final e f = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);
        public final long a;
        public final long b;
        public final long c;
        public final k0<androidx.media3.common.a> d = new k0<>();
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
        this.u = (v) com.google.common.base.s.s(vVar);
        this.v = z;
        this.w = f;
        this.E = new AtomicInteger();
        this.x = k6.f.r();
        this.y = new k6.f(0);
        this.z = new k6.f(2);
        i iVar = new i();
        this.A = iVar;
        this.B = new MediaCodec.BufferInfo();
        this.M = 1.0f;
        this.N = 1.0f;
        this.L = -9223372036854775807L;
        this.C = new ArrayDeque<>();
        this.O0 = e.f;
        iVar.o(0);
        iVar.d.order(ByteOrder.nativeOrder());
        this.D = new u0();
        this.T = -1.0f;
        this.Y = 0;
        this.B0 = 0;
        this.s0 = -1;
        this.t0 = -1;
        this.r0 = -9223372036854775807L;
        this.H0 = -9223372036854775807L;
        this.P0 = -9223372036854775807L;
        this.p0 = -9223372036854775807L;
        this.C0 = 0;
        this.D0 = 0;
        this.N0 = new l6.c();
        this.S0 = false;
        this.T0 = 0L;
        this.W0 = h1.y();
        androidx.media3.exoplayer.b bVar2 = androidx.media3.exoplayer.b.b;
        this.U0 = bVar2;
        this.V0 = bVar2;
    }

    private void A1(e eVar) {
        this.O0 = eVar;
        long j = eVar.c;
        if (j != -9223372036854775807L) {
            this.Q0 = true;
            i1(j);
        }
    }

    private void D1(q6.m mVar) {
        q6.m.b(this.I, mVar);
        this.I = mVar;
    }

    private boolean E1(long j) {
        return this.L == -9223372036854775807L || z().elapsedRealtime() - j < this.L;
    }

    private e G0() {
        return !this.C.isEmpty() ? this.C.getLast() : this.O0;
    }

    protected static boolean N1(androidx.media3.common.a aVar) {
        int i = aVar.P;
        return i == 0 || i == 2;
    }

    private boolean P0() {
        return this.t0 >= 0;
    }

    private boolean P1(androidx.media3.common.a aVar) throws androidx.media3.exoplayer.m {
        if (this.O != null && this.D0 != 3 && getState() != 0) {
            float fA0 = A0(this.N, (androidx.media3.common.a) com.google.common.base.s.s(aVar), G());
            float f = this.T;
            if (f == fA0) {
                return true;
            }
            if (fA0 == -1.0f) {
                m0();
                return false;
            }
            if (f == -1.0f && fA0 <= this.w) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fA0);
            ((m) com.google.common.base.s.s(this.O)).setParameters(bundle);
            this.T = fA0;
        }
        return true;
    }

    private boolean Q0() {
        if (!this.A.y()) {
            return true;
        }
        long jD = D();
        return W0(jD, this.A.w()) == W0(jD, this.z.f);
    }

    private void Q1(h1<String> h1Var) {
        if (this.W0.equals(h1Var)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            HashSet hashSet = new HashSet((Collection) h1Var);
            HashSet hashSet2 = new HashSet();
            i3 i3VarJ = this.W0.j();
            while (i3VarJ.hasNext()) {
                String str = (String) i3VarJ.next();
                if (!hashSet.remove(str)) {
                    hashSet2.add(str);
                }
            }
            m mVarW0 = w0();
            if (mVarW0 != null) {
                if (!hashSet2.isEmpty()) {
                    mVarW0.e(new ArrayList(hashSet2));
                }
                if (!hashSet.isEmpty()) {
                    mVarW0.b(new ArrayList(hashSet));
                }
            }
        }
        this.W0 = h1Var;
    }

    private void R0(androidx.media3.common.a aVar) {
        k0();
        String str = aVar.o;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.A.z(32);
        } else {
            this.A.z(1);
        }
        this.x0 = true;
    }

    private void R1() throws androidx.media3.exoplayer.m {
        k6.b cryptoConfig = ((q6.m) com.google.common.base.s.s(this.I)).getCryptoConfig();
        if (cryptoConfig instanceof q6.b0) {
            try {
                ((MediaCrypto) com.google.common.base.s.s(this.K)).setMediaDrmSession(((q6.b0) cryptoConfig).b);
            } catch (MediaCryptoException e2) {
                throw x(e2, this.F, 6006);
            }
        }
        z1(this.I);
        this.C0 = 0;
        this.D0 = 0;
    }

    private void S0(p pVar, MediaCrypto mediaCrypto) throws Exception {
        this.X = pVar;
        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.s.s(this.F);
        String str = pVar.a;
        float fA0 = A0(this.N, aVar, G());
        if (fA0 <= this.w) {
            fA0 = -1.0f;
        }
        long jElapsedRealtime = z().elapsedRealtime();
        m.a aVarI0 = I0(pVar, aVar, mediaCrypto, fA0);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b.a(aVarI0, F());
        }
        try {
            m0.a("createCodec:" + str);
            m mVarB = this.t.b(aVarI0);
            this.O = mVarB;
            this.q0 = mVarB.g(new d());
            m0.b();
            long jElapsedRealtime2 = z().elapsedRealtime();
            if (!pVar.q(this.s, aVar)) {
                h6.t.h("MediaCodecRenderer", q0.G("Format exceeds selected codec's capabilities [%s, %s]", androidx.media3.common.a.h(aVar), str));
            }
            this.T = fA0;
            this.Q = aVar;
            this.Y = f0(str);
            this.Z = i0(str);
            this.h0 = g0(str);
            this.o0 = h0(pVar);
            if (((m) com.google.common.base.s.s(this.O)).needsReconfiguration()) {
                this.A0 = true;
                this.B0 = 1;
                this.m0 = this.Y != 0;
            }
            if (getState() == 2) {
                this.r0 = z().elapsedRealtime() + 1000;
            }
            this.N0.a++;
            long j = jElapsedRealtime2 - jElapsedRealtime;
            if (i >= 31 && !this.W0.isEmpty()) {
                ((m) com.google.common.base.s.s(w0())).b(new ArrayList((Collection) this.W0));
            }
            d1(str, aVarI0, jElapsedRealtime2, j);
        } catch (Throwable th2) {
            m0.b();
            throw th2;
        }
    }

    private boolean T0() throws androidx.media3.exoplayer.m {
        com.google.common.base.s.y(this.K == null);
        q6.m mVar = this.H;
        k6.b cryptoConfig = mVar.getCryptoConfig();
        if (q6.b0.d && (cryptoConfig instanceof q6.b0)) {
            int state = mVar.getState();
            if (state == 1) {
                q6.m.a aVar = (q6.m.a) com.google.common.base.s.s(mVar.getError());
                throw x(aVar, this.F, aVar.a);
            }
            if (state != 4) {
                return false;
            }
        }
        if (cryptoConfig == null) {
            return mVar.getError() != null;
        }
        if (cryptoConfig instanceof q6.b0) {
            q6.b0 b0Var = (q6.b0) cryptoConfig;
            try {
                this.K = new MediaCrypto(b0Var.a, b0Var.b);
            } catch (MediaCryptoException e2) {
                throw x(e2, this.F, 6006);
            }
        }
        return true;
    }

    private boolean W0(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        androidx.media3.common.a aVar = this.G;
        return (aVar != null && Objects.equals(aVar.o, "audio/opus") && l0.g(j, j2)) ? false : true;
    }

    private static boolean X0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private void a1(MediaCrypto mediaCrypto, boolean z) throws c, androidx.media3.exoplayer.m {
        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.s.s(this.F);
        if (this.V == null) {
            try {
                List<p> listV0 = v0(z);
                ArrayDeque<p> arrayDeque = new ArrayDeque<>();
                this.V = arrayDeque;
                if (this.v) {
                    arrayDeque.addAll(listV0);
                } else if (!listV0.isEmpty()) {
                    this.V.add(listV0.get(0));
                }
                this.W = null;
            } catch (a0.c e2) {
                throw new c(aVar, e2, z, -49998);
            }
        }
        if (this.V.isEmpty()) {
            throw new c(aVar, (Throwable) null, z, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) com.google.common.base.s.s(this.V);
        while (this.O == null) {
            p pVar = (p) com.google.common.base.s.s((p) arrayDeque2.peekFirst());
            if (!b1(aVar) || !H1(pVar)) {
                return;
            }
            try {
                S0(pVar, mediaCrypto);
            } catch (Exception e3) {
                h6.t.i("MediaCodecRenderer", "Failed to initialize decoder: " + pVar, e3);
                arrayDeque2.removeFirst();
                c cVar = new c(aVar, e3, z, pVar);
                c1(cVar);
                if (this.W == null) {
                    this.W = cVar;
                } else {
                    this.W = this.W.c(cVar);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.W;
                }
            }
        }
        this.V = null;
    }

    private void b0() throws androidx.media3.exoplayer.m {
        com.google.common.base.s.y(!this.I0);
        l6.y yVarB = B();
        this.z.c();
        do {
            this.z.c();
            int iV = V(yVarB, this.z, 0);
            if (iV == -5) {
                g1(yVarB);
                return;
            }
            if (iV == -4) {
                if (!this.z.f()) {
                    this.H0 = Math.max(this.H0, this.z.f);
                    if (hasReadStreamToEnd() || this.y.i()) {
                        G0().e = this.H0;
                    }
                    if (this.K0) {
                        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.s.s(this.F);
                        this.G = aVar;
                        if (Objects.equals(aVar.o, "audio/opus") && !this.G.r.isEmpty()) {
                            this.G = this.G.b().d0(l0.f(this.G.r.get(0))).P();
                        }
                        h1(this.G, null);
                        this.K0 = false;
                    }
                    this.z.p();
                    androidx.media3.common.a aVar2 = this.G;
                    if (aVar2 != null && Objects.equals(aVar2.o, "audio/opus")) {
                        if (this.z.e()) {
                            k6.f fVar = this.z;
                            fVar.b = this.G;
                            O0(fVar);
                        }
                        if (l0.g(D(), this.z.f)) {
                            this.D.a(this.z, this.G.r);
                        }
                    }
                    if (!Q0()) {
                        break;
                    }
                } else {
                    this.I0 = true;
                    G0().e = this.H0;
                    return;
                }
            } else {
                if (iV != -3) {
                    throw new IllegalStateException();
                }
                if (hasReadStreamToEnd()) {
                    G0().e = this.H0;
                    return;
                }
                return;
            }
        } while (this.A.t(this.z));
        this.y0 = true;
    }

    private boolean c0(long j, long j2) throws androidx.media3.exoplayer.m {
        boolean z;
        com.google.common.base.s.y(!this.J0);
        if (this.A.y()) {
            i iVar = this.A;
            z = false;
            if (!n1(j, j2, null, iVar.d, this.t0, 0, iVar.x(), this.A.v(), W0(D(), this.A.w()), this.A.f(), (androidx.media3.common.a) com.google.common.base.s.s(this.G))) {
                return false;
            }
            j1(this.A.w());
            this.A.c();
        } else {
            z = false;
        }
        if (this.I0) {
            this.J0 = true;
            return z;
        }
        if (this.y0) {
            com.google.common.base.s.y(this.A.t(this.z));
            this.y0 = z;
        }
        if (this.z0) {
            if (this.A.y()) {
                return true;
            }
            k0();
            this.z0 = z;
            Z0();
            if (!this.x0) {
                return z;
            }
        }
        b0();
        if (this.A.y()) {
            this.A.p();
        }
        if (this.A.y() || this.I0 || this.z0) {
            return true;
        }
        return z;
    }

    private void e0(MediaFormat mediaFormat) {
        if (this.W0.isEmpty()) {
            return;
        }
        androidx.media3.exoplayer.b bVarA = androidx.media3.exoplayer.b.d(mediaFormat, this.W0).a();
        if (bVarA.equals(this.V0)) {
            return;
        }
        this.V0 = bVarA;
        e1(bVarA);
    }

    private int f0(String str) {
        return 0;
    }

    private static boolean g0(String str) {
        return false;
    }

    private static boolean h0(p pVar) {
        String str = pVar.a;
        if (Build.VERSION.SDK_INT > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && pVar.g;
        }
        return true;
    }

    private static boolean i0(String str) {
        return Build.VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void k0() {
        this.x0 = false;
        t1();
    }

    private boolean l0() {
        if (this.E0) {
            this.C0 = 1;
            if (this.h0) {
                this.D0 = 3;
                return false;
            }
            this.D0 = 1;
        }
        return true;
    }

    private void m0() throws androidx.media3.exoplayer.m {
        if (!this.E0) {
            q1();
        } else {
            this.C0 = 1;
            this.D0 = 3;
        }
    }

    private void m1() throws androidx.media3.exoplayer.m {
        int i = this.D0;
        if (i == 1) {
            s0();
            return;
        }
        if (i == 2) {
            s0();
            R1();
        } else if (i == 3) {
            q1();
        } else {
            this.J0 = true;
            s1();
        }
    }

    private boolean n0() throws androidx.media3.exoplayer.m {
        if (this.E0) {
            this.C0 = 1;
            if (this.h0) {
                this.D0 = 3;
                return false;
            }
            this.D0 = 2;
        } else {
            R1();
        }
        return true;
    }

    private boolean o0(long j, long j2) throws androidx.media3.exoplayer.m {
        m mVar = (m) com.google.common.base.s.s(this.O);
        if (!P0()) {
            int iDequeueOutputBufferIndex = mVar.dequeueOutputBufferIndex(this.B);
            if (iDequeueOutputBufferIndex < 0) {
                if (iDequeueOutputBufferIndex == -2) {
                    o1();
                    return true;
                }
                if (this.o0 && (this.I0 || this.C0 == 2)) {
                    m1();
                }
                long j3 = this.p0;
                if (j3 != -9223372036854775807L && j3 + 100 < z().currentTimeMillis()) {
                    m1();
                }
                return false;
            }
            MediaCodec.BufferInfo bufferInfo = this.B;
            bufferInfo.presentationTimeUs -= this.T0;
            if (this.n0) {
                this.n0 = false;
                mVar.releaseOutputBuffer(iDequeueOutputBufferIndex, false);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m1();
                return false;
            }
            this.t0 = iDequeueOutputBufferIndex;
            ByteBuffer outputBuffer = mVar.getOutputBuffer(iDequeueOutputBufferIndex);
            this.u0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.B.offset);
                ByteBuffer byteBuffer = this.u0;
                MediaCodec.BufferInfo bufferInfo2 = this.B;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            S1(this.B.presentationTimeUs);
        }
        boolean z = this.S0 || this.B.presentationTimeUs < D();
        this.v0 = z;
        long j4 = this.O0.e;
        boolean z2 = j4 != -9223372036854775807L && j4 <= this.B.presentationTimeUs;
        this.w0 = z2;
        ByteBuffer byteBuffer2 = this.u0;
        int i = this.t0;
        MediaCodec.BufferInfo bufferInfo3 = this.B;
        if (n1(j, j2, mVar, byteBuffer2, i, bufferInfo3.flags, 1, bufferInfo3.presentationTimeUs, z, z2, (androidx.media3.common.a) com.google.common.base.s.s(this.G))) {
            j1(this.B.presentationTimeUs);
            boolean z3 = (this.B.flags & 4) != 0;
            if (!z3 && this.F0 && this.w0) {
                this.p0 = z().currentTimeMillis();
            }
            y1();
            if (!z3) {
                return true;
            }
            m1();
        }
        return false;
    }

    private void o1() {
        this.G0 = true;
        MediaFormat outputFormat = ((m) com.google.common.base.s.s(this.O)).getOutputFormat();
        if (this.Y != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.n0 = true;
            return;
        }
        e0(outputFormat);
        this.R = outputFormat;
        this.S = true;
    }

    private boolean p0(p pVar, androidx.media3.common.a aVar, q6.m mVar, q6.m mVar2) throws androidx.media3.exoplayer.m {
        k6.b cryptoConfig;
        k6.b cryptoConfig2;
        if (mVar == mVar2) {
            return false;
        }
        if (mVar2 != null && mVar != null && (cryptoConfig = mVar2.getCryptoConfig()) != null && (cryptoConfig2 = mVar.getCryptoConfig()) != null && cryptoConfig.getClass().equals(cryptoConfig2.getClass())) {
            if (!(cryptoConfig instanceof q6.b0)) {
                return false;
            }
            if (!mVar2.getSchemeUuid().equals(mVar.getSchemeUuid())) {
                return true;
            }
            UUID uuid = e6.f.e;
            if (!uuid.equals(mVar.getSchemeUuid()) && !uuid.equals(mVar2.getSchemeUuid())) {
                return !pVar.g && (mVar2.getState() == 2 || ((mVar2.getState() == 3 || mVar2.getState() == 4) && mVar2.requiresSecureDecoder((String) com.google.common.base.s.s(aVar.o))));
            }
        }
        return true;
    }

    private boolean p1(int i) throws androidx.media3.exoplayer.m {
        l6.y yVarB = B();
        this.x.c();
        int iV = V(yVarB, this.x, i | 4);
        if (iV == -5) {
            g1(yVarB);
            return true;
        }
        if (iV != -4 || !this.x.f()) {
            return false;
        }
        this.I0 = true;
        m1();
        return false;
    }

    private void q1() throws androidx.media3.exoplayer.m {
        r1();
        Z0();
    }

    private boolean r0() throws androidx.media3.exoplayer.m {
        int i;
        if (this.O == null || (i = this.C0) == 2 || this.I0) {
            return false;
        }
        if (i == 0 && I1()) {
            m0();
        }
        m mVar = (m) com.google.common.base.s.s(this.O);
        if (this.s0 < 0) {
            int iDequeueInputBufferIndex = mVar.dequeueInputBufferIndex();
            this.s0 = iDequeueInputBufferIndex;
            if (iDequeueInputBufferIndex < 0) {
                return false;
            }
            this.y.d = mVar.getInputBuffer(iDequeueInputBufferIndex);
            this.y.c();
        }
        if (this.C0 == 1) {
            if (!this.o0) {
                this.F0 = true;
                mVar.queueInputBuffer(this.s0, 0, 0, 0L, 4);
                x1();
            }
            this.C0 = 2;
            return false;
        }
        if (this.m0) {
            this.m0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) com.google.common.base.s.s(this.y.d);
            byte[] bArr = X0;
            byteBuffer.put(bArr);
            mVar.queueInputBuffer(this.s0, 0, bArr.length, 0L, 0);
            x1();
            this.E0 = true;
            return true;
        }
        if (this.B0 == 1) {
            for (int i2 = 0; i2 < ((androidx.media3.common.a) com.google.common.base.s.s(this.Q)).r.size(); i2++) {
                ((ByteBuffer) com.google.common.base.s.s(this.y.d)).put(this.Q.r.get(i2));
            }
            this.B0 = 2;
        }
        int iPosition = ((ByteBuffer) com.google.common.base.s.s(this.y.d)).position();
        final l6.y yVarB = B();
        try {
            mVar.c(new Runnable() { // from class: u6.r
                @Override // java.lang.Runnable
                public final void run() {
                    s sVar = this.a;
                    sVar.E.set(sVar.V(yVarB, sVar.y, 0));
                }
            });
            int i3 = this.E.get();
            if (i3 == -3) {
                if (hasReadStreamToEnd()) {
                    G0().e = this.H0;
                }
                return false;
            }
            if (i3 == -5) {
                if (this.B0 == 2) {
                    this.y.c();
                    this.B0 = 1;
                }
                g1(yVarB);
                return true;
            }
            if (this.y.f()) {
                G0().e = this.H0;
                if (this.B0 == 2) {
                    this.y.c();
                    this.B0 = 1;
                }
                this.I0 = true;
                if (!this.E0) {
                    m1();
                    return false;
                }
                if (!this.o0) {
                    this.F0 = true;
                    mVar.queueInputBuffer(this.s0, 0, 0, 0L, 4);
                    x1();
                }
                return false;
            }
            if (!this.E0 && !this.y.h()) {
                this.y.c();
                if (this.B0 == 2) {
                    this.B0 = 1;
                }
                return true;
            }
            k6.f fVar = this.y;
            long j = fVar.f;
            if (F1(fVar)) {
                return true;
            }
            boolean zQ = this.y.q();
            if (zQ) {
                this.y.c.b(iPosition);
            }
            if (this.K0) {
                G0().d.a(j, (androidx.media3.common.a) com.google.common.base.s.s(this.F));
                this.K0 = false;
            }
            this.H0 = Math.max(this.H0, j);
            if (hasReadStreamToEnd() || this.y.i()) {
                G0().e = this.H0;
            }
            this.y.p();
            if (this.y.e()) {
                O0(this.y);
            }
            if (this.S0) {
                long j2 = this.H0;
                if (j <= j2) {
                    this.T0 += (j2 - j) + 1;
                }
                this.H0 = j;
                this.S0 = false;
            }
            l1(this.y);
            int iX0 = x0(this.y);
            long j3 = j + this.T0;
            if (zQ) {
                ((m) com.google.common.base.s.s(mVar)).a(this.s0, 0, this.y.c, j3, iX0);
            } else {
                ((m) com.google.common.base.s.s(mVar)).queueInputBuffer(this.s0, 0, ((ByteBuffer) com.google.common.base.s.s(this.y.d)).limit(), j3, iX0);
            }
            x1();
            this.E0 = true;
            this.B0 = 0;
            this.N0.c++;
            return true;
        } catch (k6.f.a e2) {
            c1(e2);
            p1(0);
            s0();
            return true;
        }
    }

    private void s0() {
        try {
            ((m) com.google.common.base.s.s(this.O)).flush();
        } finally {
            u1();
        }
    }

    private void t1() {
        w1();
        this.z0 = false;
        this.A.c();
        this.z.c();
        this.y0 = false;
        this.D.d();
    }

    private boolean u0() {
        if (this.O == null) {
            return false;
        }
        if (J1()) {
            r1();
            return true;
        }
        if (G1()) {
            s0();
        } else {
            this.S0 = true;
        }
        return false;
    }

    private List<p> v0(boolean z) throws a0.c {
        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.s.s(this.F);
        List<p> listC0 = C0(this.u, aVar, z);
        if (!listC0.isEmpty() || !z) {
            return listC0;
        }
        List<p> listC1 = C0(this.u, aVar, false);
        if (!listC1.isEmpty()) {
            h6.t.h("MediaCodecRenderer", "Drm session requires secure decoder for " + aVar.o + ", but no secure decoder available. Trying to proceed with " + listC1 + ".");
        }
        return listC1;
    }

    private void w1() {
        this.H0 = -9223372036854775807L;
        G0().e = -9223372036854775807L;
        this.P0 = -9223372036854775807L;
    }

    private void x1() {
        this.s0 = -1;
        this.y.d = null;
    }

    private void y1() {
        this.t0 = -1;
        this.u0 = null;
    }

    private void z1(q6.m mVar) {
        q6.m.b(this.H, mVar);
        this.H = mVar;
    }

    protected abstract float A0(float f, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr);

    protected final MediaFormat B0() {
        return this.R;
    }

    protected final void B1() {
        this.L0 = true;
    }

    protected abstract List<p> C0(v vVar, androidx.media3.common.a aVar, boolean z) throws a0.c;

    protected final void C1(androidx.media3.exoplayer.m mVar) {
        this.M0 = mVar;
    }

    protected long D0(long j, long j2, boolean z) {
        return super.u(j, j2);
    }

    protected long E0() {
        return this.H0;
    }

    protected long F0() {
        return this.O0.e;
    }

    protected boolean F1(k6.f fVar) {
        if (!K1(fVar)) {
            return false;
        }
        fVar.c();
        this.N0.d++;
        return true;
    }

    protected boolean G1() {
        return true;
    }

    protected final long H0() {
        return this.P0;
    }

    protected boolean H1(p pVar) {
        return true;
    }

    protected abstract m.a I0(p pVar, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, float f);

    protected boolean I1() {
        return false;
    }

    protected final long J0() {
        return this.O0.c;
    }

    protected boolean J1() {
        int i = this.D0;
        if (i == 3 || ((this.Z && !this.G0) || (this.h0 && this.F0))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            R1();
            return false;
        } catch (androidx.media3.exoplayer.m e2) {
            h6.t.i("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e2);
            return true;
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void K() {
        this.F = null;
        A1(e.f);
        this.C.clear();
        if (this.x0) {
            k0();
        } else {
            u0();
        }
    }

    protected final long K0() {
        return this.O0.b;
    }

    protected boolean K1(k6.f fVar) {
        return false;
    }

    @Override // androidx.media3.exoplayer.a
    protected void L(boolean z, boolean z2) throws androidx.media3.exoplayer.m {
        this.N0 = new l6.c();
    }

    protected float L0() {
        return this.M;
    }

    protected boolean L1(androidx.media3.common.a aVar) {
        return false;
    }

    protected long M0() {
        return this.T0;
    }

    protected abstract int M1(v vVar, androidx.media3.common.a aVar) throws a0.c;

    @Override // androidx.media3.exoplayer.a
    protected void N(long j, boolean z, boolean z2) throws androidx.media3.exoplayer.m {
        if (!this.C.isEmpty()) {
            this.O0 = this.C.getLast();
        }
        this.C.clear();
        if (z2) {
            this.I0 = false;
            this.J0 = false;
            this.L0 = false;
            if (this.x0) {
                t1();
            } else {
                t0();
            }
            if (this.O0.d.l() > 0) {
                this.K0 = true;
            }
            this.O0.d.c();
        }
    }

    protected final h2.a N0() {
        return this.J;
    }

    protected abstract void O0(k6.f fVar) throws androidx.media3.exoplayer.m;

    protected final boolean O1() throws androidx.media3.exoplayer.m {
        return P1(this.Q);
    }

    @Override // androidx.media3.exoplayer.a
    protected void Q() {
        try {
            k0();
            r1();
        } finally {
            D1(null);
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void R() {
    }

    @Override // androidx.media3.exoplayer.a
    protected void S() {
    }

    protected final void S1(long j) throws androidx.media3.exoplayer.m {
        androidx.media3.common.a aVarJ = this.O0.d.j(j);
        if (aVarJ == null && this.Q0 && this.R != null) {
            aVarJ = this.O0.d.i();
        }
        if (aVarJ != null) {
            this.G = aVarJ;
        } else if (!this.S || this.G == null) {
            return;
        }
        h1((androidx.media3.common.a) com.google.common.base.s.s(this.G), this.R);
        this.S = false;
        this.Q0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // androidx.media3.exoplayer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void T(androidx.media3.common.a[] r12, long r13, long r15, b7.d0.b r17) throws androidx.media3.exoplayer.m {
        /*
            r11 = this;
            u6.s$e r12 = r11.O0
            long r0 = r12.c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 != 0) goto L24
            u6.s$e r4 = new u6.s$e
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.A1(r4)
            boolean r12 = r11.R0
            if (r12 == 0) goto L56
            r11.k1()
            return
        L24:
            java.util.ArrayDeque<u6.s$e> r12 = r11.C
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L57
            long r0 = r11.H0
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 == 0) goto L3c
            long r4 = r11.P0
            int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r12 == 0) goto L57
            int r12 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r12 < 0) goto L57
        L3c:
            u6.s$e r4 = new u6.s$e
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.A1(r4)
            u6.s$e r12 = r11.O0
            long r12 = r12.c
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L56
            r11.k1()
        L56:
            return
        L57:
            java.util.ArrayDeque<u6.s$e> r12 = r11.C
            u6.s$e r0 = new u6.s$e
            long r1 = r11.H0
            r3 = r13
            r5 = r15
            r0.<init>(r1, r3, r5)
            r12.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u6.s.T(androidx.media3.common.a[], long, long, b7.d0$b):void");
    }

    protected final boolean U0() {
        return this.x0;
    }

    protected final boolean V0(androidx.media3.common.a aVar) {
        return this.I == null && L1(aVar);
    }

    protected final boolean Y0() {
        if (this.F == null) {
            return false;
        }
        if (J() || P0()) {
            return true;
        }
        return this.r0 != -9223372036854775807L && z().elapsedRealtime() < this.r0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    protected final void Z0() throws androidx.media3.exoplayer.m {
        androidx.media3.common.a aVar;
        boolean z;
        if (this.O != null || this.x0 || (aVar = this.F) == null) {
            return;
        }
        if (V0(aVar)) {
            R0(aVar);
            return;
        }
        z1(this.I);
        if (this.H == null || T0()) {
            try {
                q6.m mVar = this.H;
                if (mVar == null || !(mVar.getState() == 3 || this.H.getState() == 4)) {
                    z = false;
                } else if (this.H.requiresSecureDecoder((String) com.google.common.base.s.s(aVar.o))) {
                    z = true;
                } else {
                    z = false;
                }
                a1(this.K, z);
            } catch (c e2) {
                throw x(e2, aVar, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.K;
        if (mediaCrypto == null || this.O != null) {
            return;
        }
        mediaCrypto.release();
        this.K = null;
    }

    @Override // androidx.media3.exoplayer.i2
    public final int a(androidx.media3.common.a aVar) throws androidx.media3.exoplayer.m {
        try {
            return M1(this.u, aVar);
        } catch (a0.c e2) {
            throw x(e2, aVar, 4002);
        }
    }

    protected final void a0(MediaFormat mediaFormat) {
        this.U0.b(mediaFormat);
    }

    protected boolean b1(androidx.media3.common.a aVar) throws androidx.media3.exoplayer.m {
        return true;
    }

    protected abstract void c1(Exception exc);

    protected abstract l6.d d0(p pVar, androidx.media3.common.a aVar, androidx.media3.common.a aVar2);

    protected abstract void d1(String str, m.a aVar, long j, long j2);

    protected abstract void e1(androidx.media3.exoplayer.b bVar);

    protected abstract void f1(String str);

    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    protected l6.d g1(l6.y yVar) throws androidx.media3.exoplayer.m {
        int i;
        boolean z = true;
        this.K0 = true;
        androidx.media3.common.a aVarP = (androidx.media3.common.a) com.google.common.base.s.s(yVar.b);
        String str = aVarP.o;
        if (str == null) {
            throw x(new IllegalArgumentException("Sample MIME type is null."), aVarP, 4005);
        }
        if ((Objects.equals(str, "video/av01") || Objects.equals(aVarP.o, "video/x-vnd.on2.vp9")) && !aVarP.r.isEmpty()) {
            aVarP = aVarP.b().k0(null).P();
        }
        androidx.media3.common.a aVar = aVarP;
        D1(yVar.a);
        this.F = aVar;
        if (this.x0) {
            this.z0 = true;
            return null;
        }
        m mVar = this.O;
        if (mVar == null) {
            this.V = null;
            Z0();
            return null;
        }
        p pVar = (p) com.google.common.base.s.s(this.X);
        androidx.media3.common.a aVar2 = (androidx.media3.common.a) com.google.common.base.s.s(this.Q);
        if (p0(pVar, aVar, this.H, this.I)) {
            m0();
            return new l6.d(pVar.a, aVar2, aVar, 0, 128);
        }
        boolean z2 = this.I != this.H;
        l6.d dVarD0 = d0(pVar, aVar2, aVar);
        int i2 = dVarD0.d;
        if (i2 != 0) {
            i = 16;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (P1(aVar)) {
                        this.Q = aVar;
                        if (z2 && !n0()) {
                            i = 2;
                        }
                    }
                } else if (P1(aVar)) {
                    this.A0 = true;
                    this.B0 = 1;
                    int i3 = this.Y;
                    if (i3 != 2 && (i3 != 1 || aVar.v != aVar2.v || aVar.w != aVar2.w)) {
                        z = false;
                    }
                    this.m0 = z;
                    this.Q = aVar;
                    if (z2 && !n0()) {
                        i = 2;
                    }
                }
            } else if (P1(aVar)) {
                this.Q = aVar;
                if (!z2 ? !l0() : !n0()) {
                    i = 2;
                }
            }
            return (dVarD0.d != 0 || (this.O == mVar && this.D0 != 3)) ? dVarD0 : new l6.d(pVar.a, aVar2, aVar, 0, i);
        }
        m0();
        i = 0;
        if (dVarD0.d != 0) {
        }
    }

    protected abstract void h1(androidx.media3.common.a aVar, MediaFormat mediaFormat) throws androidx.media3.exoplayer.m;

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void handleMessage(int i, Object obj) throws androidx.media3.exoplayer.m {
        if (i == 11) {
            this.J = (h2.a) com.google.common.base.s.s((h2.a) obj);
            return;
        }
        if (i != 21) {
            if (i != 22) {
                super.handleMessage(i, obj);
                return;
            } else {
                Q1((h1) com.google.common.base.s.s(obj));
                return;
            }
        }
        this.U0 = (androidx.media3.exoplayer.b) com.google.common.base.s.s(obj);
        m mVarW0 = w0();
        if (mVarW0 != null) {
            mVarW0.setParameters(this.U0.f());
        }
    }

    protected void i1(long j) {
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return this.J0;
    }

    protected o j0(Throwable th2, p pVar) {
        return new o(th2, pVar);
    }

    protected void j1(long j) {
        this.P0 = j;
        while (!this.C.isEmpty() && j >= this.C.peek().a) {
            A1((e) com.google.common.base.s.s(this.C.poll()));
            k1();
        }
    }

    protected void k1() {
    }

    protected void l1(k6.f fVar) throws androidx.media3.exoplayer.m {
    }

    protected abstract boolean n1(long j, long j2, m mVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, androidx.media3.common.a aVar) throws androidx.media3.exoplayer.m;

    public void q0() {
        this.R0 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void r1() {
        try {
            m mVar = this.O;
            if (mVar != null) {
                mVar.release();
                this.N0.b++;
                f1(((p) com.google.common.base.s.s(this.X)).a);
            }
            this.O = null;
            try {
                MediaCrypto mediaCrypto = this.K;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.K = null;
                z1(null);
                v1();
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
                z1(null);
                v1();
            }
        }
    }

    @Override // androidx.media3.exoplayer.h2
    public void render(long j, long j2) throws androidx.media3.exoplayer.m {
        boolean z = false;
        if (this.L0) {
            this.L0 = false;
            m1();
        }
        androidx.media3.exoplayer.m mVar = this.M0;
        if (mVar != null) {
            this.M0 = null;
            throw mVar;
        }
        try {
            if (this.J0) {
                s1();
                return;
            }
            if (this.F != null || p1(2)) {
                Z0();
                if (this.x0) {
                    m0.a("bypassRender");
                    while (c0(j, j2)) {
                    }
                    m0.b();
                } else if (this.O != null) {
                    long jElapsedRealtime = z().elapsedRealtime();
                    m0.a("drainAndFeed");
                    while (o0(j, j2) && E1(jElapsedRealtime)) {
                    }
                    while (r0() && E1(jElapsedRealtime)) {
                    }
                    m0.b();
                } else {
                    this.N0.d += X(j);
                    p1(1);
                }
                this.N0.c();
            }
        } catch (MediaCodec.CryptoException e2) {
            throw x(e2, this.F, q0.c0(e2.getErrorCode()));
        } catch (IllegalStateException e3) {
            if (!X0(e3)) {
                throw e3;
            }
            c1(e3);
            if ((e3 instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e3).isRecoverable()) {
                z = true;
            }
            if (z) {
                r1();
            }
            o oVarJ0 = j0(e3, y0());
            throw y(oVarJ0, this.F, z, oVarJ0.c == 1101 ? 4006 : 4003);
        }
    }

    protected abstract void s1() throws androidx.media3.exoplayer.m;

    @Override // androidx.media3.exoplayer.h2
    public void setPlaybackSpeed(float f, float f2) throws androidx.media3.exoplayer.m {
        this.M = f;
        this.N = f2;
        P1(this.Q);
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.i2
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    protected final boolean t0() throws androidx.media3.exoplayer.m {
        boolean zU0 = u0();
        if (zU0) {
            Z0();
        }
        return zU0;
    }

    @Override // androidx.media3.exoplayer.h2
    public final long u(long j, long j2) {
        return D0(j, j2, this.q0);
    }

    protected void u1() {
        x1();
        y1();
        w1();
        this.r0 = -9223372036854775807L;
        this.F0 = false;
        this.p0 = -9223372036854775807L;
        this.E0 = false;
        this.m0 = false;
        this.n0 = false;
        this.v0 = false;
        this.w0 = false;
        this.C0 = 0;
        this.D0 = 0;
        this.B0 = this.A0 ? 1 : 0;
        this.S0 = false;
        this.T0 = 0L;
    }

    protected void v1() {
        u1();
        this.M0 = null;
        this.V = null;
        this.X = null;
        this.Q = null;
        this.R = null;
        this.S = false;
        this.G0 = false;
        this.T = -1.0f;
        this.Y = 0;
        this.Z = false;
        this.h0 = false;
        this.o0 = false;
        this.q0 = false;
        this.A0 = false;
        this.B0 = 0;
    }

    protected final m w0() {
        return this.O;
    }

    protected int x0(k6.f fVar) {
        return 0;
    }

    protected final p y0() {
        return this.X;
    }

    protected final androidx.media3.common.a z0() {
        return this.Q;
    }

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
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : ResidentOffersDataFactory.EMPTY_STRING) + Math.abs(i);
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
