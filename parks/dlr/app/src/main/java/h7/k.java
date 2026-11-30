package h7;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.exoplayer.h2;
import androidx.media3.exoplayer.i2;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import androidx.security.crypto.MasterKey;
import com.google.common.collect.v0;
import e6.m0;
import h6.q0;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class k extends u6.s implements u.b {
    private static final int[] S1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean T1;
    private static boolean U1;
    private int A1;
    private l6.c0 B1;
    private long C1;
    private boolean D1;
    private long E1;
    private int F1;
    private long G1;
    private m0 H1;
    private m0 I1;
    private int J1;
    private boolean K1;
    private int L1;
    f M1;
    private t N1;
    private long O1;
    private long P1;
    private boolean Q1;
    private int R1;
    private final Context Y0;
    private final boolean Z0;
    private final k0.a a1;
    private final int b1;
    private final boolean c1;
    private final u d1;
    private final u.a e1;
    private final h7.a f1;
    private final long g1;
    private final v h1;
    private final PriorityQueue<Long> i1;
    private final boolean j1;
    private e k1;
    private boolean l1;
    private boolean m1;
    private l0 n1;
    private boolean o1;
    private int p1;
    private List<Object> q1;
    private Surface r1;
    private PlaceholderSurface s1;
    private h6.e0 t1;
    private boolean u1;
    private int v1;
    private int w1;
    private long x1;
    private int y1;
    private int z1;

    class a implements l0.a {
        a() {
        }

        @Override // h7.l0.a
        public void a() {
            if (k.this.r1 != null) {
                k.this.F2();
            }
        }

        @Override // h7.l0.a
        public void b() {
            h2.a aVarN0 = k.this.N0();
            if (aVarN0 != null) {
                aVarN0.onWakeup();
            }
        }

        @Override // h7.l0.a
        public void c() {
            if (k.this.r1 != null) {
                k.this.a3(0, 1);
            }
        }

        @Override // h7.l0.a
        public void onVideoSizeChanged(m0 m0Var) {
        }
    }

    class b implements l0.b {
        final /* synthetic */ u6.m a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;

        b(u6.m mVar, int i, long j) {
            this.a = mVar;
            this.b = i;
            this.c = j;
        }

        @Override // h7.l0.b
        public void a() {
            k.this.h2(this.a, this.b, this.c);
        }

        @Override // h7.l0.b
        public void b(long j) {
            k.this.K2(this.a, this.b, this.c, j);
        }
    }

    private static final class c {
        public static boolean a(Context context) {
            Display.HdrCapabilities hdrCapabilities;
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr() || (hdrCapabilities = display.getHdrCapabilities()) == null) {
                return false;
            }
            for (int i : hdrCapabilities.getSupportedHdrTypes()) {
                if (i == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class d {
        private final Context a;
        private boolean b;
        private u6.m.b d;
        private long e;
        private boolean f;
        private Handler g;
        private k0 h;
        private int i;
        private l0 k;
        private boolean l;
        private boolean n;
        private u6.v c = u6.v.a;
        private float j = 30.0f;
        private long m = -9223372036854775807L;

        public d(Context context) {
            this.a = context;
            this.d = u6.m.b.a(context);
        }

        public k n() {
            com.google.common.base.s.y(!this.b);
            Handler handler = this.g;
            com.google.common.base.s.y((handler == null && this.h == null) || !(handler == null || this.h == null));
            this.b = true;
            return new k(this);
        }

        public d o(boolean z) {
            this.n = z;
            return this;
        }

        public d p(long j) {
            this.m = j;
            return this;
        }

        public d q(boolean z) {
            this.l = z;
            return this;
        }

        public d r(long j) {
            this.e = j;
            return this;
        }

        public d s(u6.m.b bVar) {
            this.d = bVar;
            return this;
        }

        public d t(boolean z) {
            this.f = z;
            return this;
        }

        public d u(Handler handler) {
            this.g = handler;
            return this;
        }

        public d v(k0 k0Var) {
            this.h = k0Var;
            return this;
        }

        public d w(int i) {
            this.i = i;
            return this;
        }

        public d x(u6.v vVar) {
            this.c = vVar;
            return this;
        }
    }

    protected static final class e {
        public final int a;
        public final int b;
        public final int c;

        public e(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    private final class f implements u6.m.d, Handler.Callback {
        private final Handler a;

        public f(u6.m mVar) {
            Handler handlerA = q0.A(this);
            this.a = handlerA;
            mVar.f(this, handlerA);
        }

        private void b(long j) {
            k kVar = k.this;
            if (this != kVar.M1 || kVar.w0() == null) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                k.this.H2();
                return;
            }
            try {
                k.this.G2(j);
            } catch (androidx.media3.exoplayer.m e) {
                k.this.C1(e);
            }
        }

        @Override // u6.m.d
        public void a(u6.m mVar, long j, long j2) {
            if (Build.VERSION.SDK_INT >= 30) {
                b(j);
            } else {
                this.a.sendMessageAtFrontOfQueue(Message.obtain(this.a, 0, (int) (j >> 32), (int) j));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(q0.y1(message.arg1, message.arg2));
            return true;
        }
    }

    protected k(d dVar) {
        super(dVar.a.getApplicationContext(), 2, dVar.d, dVar.c, dVar.f, dVar.j);
        Context applicationContext = dVar.a.getApplicationContext();
        this.Y0 = applicationContext;
        this.b1 = dVar.i;
        this.n1 = dVar.k;
        this.a1 = new k0.a(dVar.g, dVar.h);
        this.Z0 = this.n1 == null;
        this.d1 = new u(applicationContext, this, dVar.e);
        this.e1 = new u.a();
        this.c1 = g2();
        this.t1 = h6.e0.c;
        this.v1 = 1;
        this.w1 = 0;
        this.H1 = m0.e;
        this.L1 = 0;
        this.I1 = null;
        this.J1 = -1000;
        this.O1 = -9223372036854775807L;
        this.P1 = -9223372036854775807L;
        this.f1 = dVar.l ? new h7.a() : null;
        this.i1 = new PriorityQueue<>();
        if (dVar.m != -9223372036854775807L) {
            this.g1 = -dVar.m;
            this.h1 = new v(1.0f);
        } else {
            this.g1 = -9223372036854775807L;
            this.h1 = null;
        }
        this.j1 = dVar.n;
        this.B1 = null;
    }

    private void A2() {
        Surface surface = this.r1;
        if (surface == null || !this.u1) {
            return;
        }
        this.a1.r(surface);
    }

    private void B2() {
        m0 m0Var = this.I1;
        if (m0Var != null) {
            this.a1.v(m0Var);
        }
    }

    private void C2(MediaFormat mediaFormat) {
        if (this.n1 == null || q0.K0(this.Y0)) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    private void D2() {
        u6.m mVarW0;
        if (this.K1 && (mVarW0 = w0()) != null) {
            this.M1 = new f(mVarW0);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                mVarW0.setParameters(bundle);
            }
        }
    }

    private void E2(long j, long j2, androidx.media3.common.a aVar) {
        t tVar = this.N1;
        if (tVar != null) {
            tVar.c(j, j2, aVar, B0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F2() {
        this.a1.r(this.r1);
        this.u1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H2() {
        B1();
    }

    private void I2(u6.m mVar, int i, long j, androidx.media3.common.a aVar) {
        k kVar;
        long jG = this.e1.g();
        long jF = this.e1.f();
        if (U2() && jG == this.G1) {
            X2(mVar, i, j);
            kVar = this;
        } else {
            kVar = this;
            kVar.E2(j, jG, aVar);
            kVar.L2(mVar, i, j, jG);
            jG = jG;
        }
        kVar.d3(jF);
        kVar.G1 = jG;
    }

    private void J2() {
        PlaceholderSurface placeholderSurface = this.s1;
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.s1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K2(u6.m mVar, int i, long j, long j2) {
        L2(mVar, i, j, j2);
    }

    private static void M2(u6.m mVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mVar.setParameters(bundle);
    }

    private void N2(Object obj) throws androidx.media3.exoplayer.m {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.r1 == surface) {
            if (surface != null) {
                B2();
                A2();
                return;
            }
            return;
        }
        this.r1 = surface;
        if (this.n1 == null) {
            this.d1.o(surface);
        }
        this.u1 = false;
        int state = getState();
        u6.m mVarW0 = w0();
        if (mVarW0 != null && this.n1 == null) {
            u6.p pVar = (u6.p) com.google.common.base.s.s(y0());
            if (!s2(pVar) || this.l1) {
                r1();
                Z0();
            } else {
                O2(mVarW0, r2(pVar));
            }
        }
        if (surface != null) {
            B2();
        } else {
            this.I1 = null;
            l0 l0Var = this.n1;
            if (l0Var != null) {
                l0Var.p();
            }
        }
        if (state == 2) {
            l0 l0Var2 = this.n1;
            if (l0Var2 != null) {
                l0Var2.r(true);
            } else {
                this.d1.e(true);
            }
        }
        D2();
    }

    private void O2(u6.m mVar, Surface surface) {
        if (surface != null) {
            P2(mVar, surface);
        } else {
            if (Build.VERSION.SDK_INT < 35) {
                throw new IllegalStateException();
            }
            f2(mVar);
        }
    }

    private static int Y2(Context context, u6.v vVar, androidx.media3.common.a aVar) throws u6.a0.c {
        boolean z;
        int i = 0;
        if (!e6.v.t(aVar.o)) {
            return i2.create(0);
        }
        boolean z2 = aVar.s != null;
        List<u6.p> listN2 = n2(context, vVar, aVar, z2, false);
        if (z2 && listN2.isEmpty()) {
            listN2 = n2(context, vVar, aVar, false, false);
        }
        if (listN2.isEmpty()) {
            return i2.create(1);
        }
        if (!u6.s.N1(aVar)) {
            return i2.create(2);
        }
        u6.p pVar = listN2.get(0);
        boolean zQ = pVar.q(context, aVar);
        if (!zQ) {
            int i2 = 1;
            while (true) {
                if (i2 >= listN2.size()) {
                    z = true;
                    break;
                }
                u6.p pVar2 = listN2.get(i2);
                if (pVar2.q(context, aVar)) {
                    z = false;
                    zQ = true;
                    pVar = pVar2;
                    break;
                }
                i2++;
            }
        } else {
            z = true;
            break;
        }
        int i3 = zQ ? 4 : 3;
        int i4 = pVar.t(aVar) ? 16 : 8;
        int i5 = pVar.h ? 64 : 0;
        int i10 = z ? 128 : 0;
        if ("video/dolby-vision".equals(aVar.o) && !c.a(context)) {
            i10 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        }
        if (zQ) {
            List<u6.p> listN3 = n2(context, vVar, aVar, z2, true);
            if (!listN3.isEmpty()) {
                u6.p pVar3 = u6.a0.n(context, listN3, aVar).get(0);
                if (pVar3.q(context, aVar) && pVar3.t(aVar)) {
                    i = 32;
                }
            }
        }
        return i2.r(i3, i4, i, i5, i10);
    }

    private void Z2() {
        u6.m mVarW0 = w0();
        if (mVarW0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.J1));
            mVarW0.setParameters(bundle);
        }
    }

    private static boolean a2() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            return i == 30 && Build.MODEL.startsWith("MiTV");
        }
        return true;
    }

    private void b3(long j) {
        int i = 0;
        while (true) {
            Long lPeek = this.i1.peek();
            if (lPeek == null || lPeek.longValue() >= j) {
                break;
            }
            i++;
            this.i1.poll();
        }
        a3(i, 0);
    }

    private void c3(b7.d0.b bVar) {
        e6.d0 d0VarI = I();
        if (d0VarI.q()) {
            this.P1 = -9223372036854775807L;
            return;
        }
        int iB = d0VarI.b(bVar.a);
        if (iB == -1) {
            this.P1 = -9223372036854775807L;
        } else {
            this.P1 = d0VarI.f(iB, new e6.d0.b()).k();
        }
    }

    private void d2() {
        this.n1.o(new a(), com.google.common.util.concurrent.r.a());
        t tVar = this.N1;
        if (tVar != null) {
            this.n1.s(tVar);
        }
        if (this.r1 != null && !this.t1.equals(h6.e0.c)) {
            this.n1.t(this.r1, this.t1);
        }
        this.n1.j(this.w1);
        this.n1.setPlaybackSpeed(L0());
        List<Object> list = this.q1;
        if (list != null) {
            this.n1.m(list);
        }
    }

    private static boolean g2() {
        return "NVIDIA".equals(Build.MANUFACTURER);
    }

    private static boolean i2() {
        String str = Build.MODEL;
        str.getClass();
        switch (str) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    public static int k2(u6.p pVar, androidx.media3.common.a aVar) {
        int i = aVar.v;
        int i2 = aVar.w;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        String str = (String) com.google.common.base.s.s(aVar.o);
        if ("video/dolby-vision".equals(str)) {
            Pair<Integer, Integer> pairU = h6.h.u(aVar);
            if (pairU == null) {
                str = "video/hevc";
            } else {
                int iIntValue = ((Integer) pairU.first).intValue();
                if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                    str = "video/avc";
                } else if (iIntValue == 1024) {
                    str = "video/av01";
                } else {
                    str = "video/hevc";
                }
            }
        }
        str.getClass();
        switch (str) {
            case "video/3gpp":
            case "video/av01":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                return p2(i * i2, 2);
            case "video/hevc":
                return Math.max(2097152, p2(i * i2, 2));
            case "video/avc":
                String str2 = Build.MODEL;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Build.MANUFACTURER) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && pVar.g)))) {
                    return -1;
                }
                return p2(q0.k(i, 16) * q0.k(i2, 16) * MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 2);
            case "video/x-vnd.on2.vp9":
                return p2(i * i2, 4);
            default:
                return -1;
        }
    }

    private static Point l2(u6.p pVar, androidx.media3.common.a aVar) {
        int i = aVar.w;
        int i2 = aVar.v;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f2 = i / i3;
        for (int i4 : S1) {
            int i5 = (int) (i4 * f2);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            int i10 = z ? i5 : i4;
            if (!z) {
                i4 = i5;
            }
            Point pointC = pVar.c(i10, i4);
            float f3 = aVar.z;
            if (pointC != null && pVar.w(pointC.x, pointC.y, f3)) {
                return pointC;
            }
        }
        return null;
    }

    private static List<u6.p> n2(Context context, u6.v vVar, androidx.media3.common.a aVar, boolean z, boolean z2) throws u6.a0.c {
        String str = aVar.o;
        if (str == null) {
            return v0.y();
        }
        if ("video/dolby-vision".equals(str) && !c.a(context)) {
            List<u6.p> listH = u6.a0.h(vVar, aVar, z, z2);
            if (!listH.isEmpty()) {
                return listH;
            }
        }
        return u6.a0.m(vVar, aVar, z, z2);
    }

    protected static int o2(u6.p pVar, androidx.media3.common.a aVar) {
        if (aVar.p == -1) {
            return k2(pVar, aVar);
        }
        int size = aVar.r.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += aVar.r.get(i).length;
        }
        return aVar.p + length;
    }

    private static int p2(int i, int i2) {
        return (i * 3) / (i2 * 2);
    }

    private Surface r2(u6.p pVar) {
        l0 l0Var = this.n1;
        if (l0Var != null) {
            return l0Var.getInputSurface();
        }
        Surface surface = this.r1;
        if (surface != null) {
            return surface;
        }
        if (V2(pVar)) {
            return null;
        }
        com.google.common.base.s.y(W2(pVar));
        PlaceholderSurface placeholderSurface = this.s1;
        if (placeholderSurface != null && placeholderSurface.a != pVar.g) {
            J2();
        }
        if (this.s1 == null) {
            this.s1 = PlaceholderSurface.c(this.Y0, pVar.g);
        }
        return this.s1;
    }

    private boolean s2(u6.p pVar) {
        if (this.n1 != null) {
            return true;
        }
        Surface surface = this.r1;
        return (surface != null && surface.isValid()) || V2(pVar) || W2(pVar);
    }

    private boolean t2(k6.f fVar) {
        return fVar.f < D();
    }

    private boolean u2(k6.f fVar) {
        if (hasReadStreamToEnd() || fVar.i() || this.P1 == -9223372036854775807L) {
            return true;
        }
        return this.P1 - (fVar.f - J0()) <= 100000;
    }

    private void w2() {
        if (this.y1 > 0) {
            long jElapsedRealtime = z().elapsedRealtime();
            this.a1.o(this.y1, jElapsedRealtime - this.x1);
            this.y1 = 0;
            this.x1 = jElapsedRealtime;
        }
    }

    private void x2() {
        if (!this.d1.g() || this.r1 == null) {
            return;
        }
        F2();
    }

    private void y2() {
        int i = this.F1;
        if (i != 0) {
            this.a1.s(this.E1, i);
            this.E1 = 0L;
            this.F1 = 0;
        }
    }

    private void z2(m0 m0Var) {
        if (m0Var.equals(m0.e) || m0Var.equals(this.I1)) {
            return;
        }
        this.I1 = m0Var;
        this.a1.v(m0Var);
    }

    @Override // u6.s
    protected float A0(float f2, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        u6.p pVarY0;
        float fMax = -1.0f;
        for (androidx.media3.common.a aVar2 : aVarArr) {
            float f3 = aVar2.z;
            if (f3 != -1.0f) {
                fMax = Math.max(fMax, f3);
            }
        }
        float f4 = fMax == -1.0f ? -1.0f : fMax * f2;
        if (this.B1 == null || (pVarY0 = y0()) == null) {
            return f4;
        }
        float fH = pVarY0.h(aVar.v, aVar.w);
        return f4 != -1.0f ? Math.max(f4, fH) : fH;
    }

    @Override // u6.s
    protected List<u6.p> C0(u6.v vVar, androidx.media3.common.a aVar, boolean z) throws u6.a0.c {
        Context context = this.Y0;
        return u6.a0.n(context, n2(context, vVar, aVar, z, this.K1), aVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00af  */
    @Override // u6.s
    protected boolean F1(k6.f fVar) {
        boolean z;
        ByteBuffer byteBuffer;
        boolean z2 = false;
        if (u2(fVar)) {
            return false;
        }
        boolean zT2 = t2(fVar);
        v vVar = this.h1;
        if (vVar != null) {
            long jC = vVar.c(fVar.f);
            if (jC == -9223372036854775807L || jC >= this.g1) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if ((!zT2 && !z) || fVar.e()) {
            return false;
        }
        if (!fVar.j()) {
            if (this.f1 != null && ((u6.p) com.google.common.base.s.s(y0())).b.equals("video/av01") && (byteBuffer = fVar.d) != null) {
                boolean z3 = zT2 || this.R1 <= 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                byteBufferAsReadOnlyBuffer.flip();
                int iE = this.f1.e(byteBufferAsReadOnlyBuffer, z3);
                if (iE == 0) {
                    fVar.c();
                } else if (iE != byteBufferAsReadOnlyBuffer.limit() && ((e) com.google.common.base.s.s(this.k1)).c + iE < byteBufferAsReadOnlyBuffer.capacity() && !fVar.q()) {
                    ((ByteBuffer) com.google.common.base.s.s(fVar.d)).position(iE);
                }
            }
            if (z2) {
                if (zT2) {
                    this.N0.d++;
                    return z2;
                }
                this.i1.add(Long.valueOf(fVar.f));
                this.R1++;
            }
            return z2;
        }
        fVar.c();
        z2 = true;
        if (z2) {
            if (zT2) {
                this.N0.d++;
                return z2;
            }
            this.i1.add(Long.valueOf(fVar.f));
            this.R1++;
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    @Override // u6.s
    protected final boolean G1() {
        boolean z;
        androidx.media3.common.a aVarZ0 = z0();
        long j = this.P1;
        if (j != -9223372036854775807L) {
            if (M0() + j + 1 > Long.MAX_VALUE - (J0() + this.P1)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        l6.c0 c0Var = this.B1;
        if (c0Var == null) {
            return super.G1();
        }
        return !c0Var.f || this.D1 || this.K1 || (aVarZ0 != null && aVarZ0.q > 0) || z || F0() != -9223372036854775807L;
    }

    protected void G2(long j) throws androidx.media3.exoplayer.m {
        S1(j);
        z2(this.H1);
        this.N0.e++;
        x2();
        j1(j);
    }

    @Override // u6.s
    protected boolean H1(u6.p pVar) {
        return s2(pVar);
    }

    @Override // u6.s
    protected u6.m.a I0(u6.p pVar, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, float f2) {
        String str = pVar.c;
        e eVarM2 = m2(pVar, aVar, G());
        this.k1 = eVarM2;
        MediaFormat mediaFormatQ2 = q2(aVar, str, eVarM2, f2, this.c1, this.K1 ? this.L1 : 0);
        Surface surfaceR2 = r2(pVar);
        C2(mediaFormatQ2);
        return u6.m.a.b(pVar, mediaFormatQ2, aVar, surfaceR2, mediaCrypto);
    }

    @Override // u6.s
    protected final boolean J1() {
        u6.p pVarY0 = y0();
        if (this.n1 == null || pVarY0 == null || !(pVarY0.a.equals("c2.mtk.avc.decoder") || pVarY0.a.equals("c2.mtk.hevc.decoder"))) {
            return super.J1();
        }
        return true;
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void K() {
        this.I1 = null;
        this.P1 = -9223372036854775807L;
        D2();
        this.u1 = false;
        this.M1 = null;
        this.D1 = true;
        try {
            super.K();
        } finally {
            this.a1.n(this.N0);
            this.a1.v(m0.e);
        }
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void L(boolean z, boolean z2) throws androidx.media3.exoplayer.m {
        super.L(z, z2);
        boolean z3 = A().b;
        com.google.common.base.s.y((z3 && this.L1 == 0) ? false : true);
        if (this.K1 != z3) {
            this.K1 = z3;
            r1();
        }
        this.a1.p(this.N0);
        if (!this.o1) {
            if (this.q1 != null && this.n1 == null) {
                n nVarE2 = e2(this.Y0, this.d1);
                nVarE2.U(1);
                this.n1 = nVarE2.H(0);
            }
            this.o1 = true;
        }
        if (this.n1 == null) {
            this.d1.m(z());
            this.d1.j(!z2 ? 1 : 0);
        } else {
            d2();
            this.p1 = !z2 ? 1 : 0;
            q0();
        }
    }

    protected void L2(u6.m mVar, int i, long j, long j2) {
        h6.m0.a("releaseOutputBuffer");
        mVar.releaseOutputBuffer(i, j2);
        h6.m0.b();
        this.N0.e++;
        this.z1 = 0;
        if (this.n1 == null) {
            z2(this.H1);
            x2();
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void M() {
        super.M();
    }

    @Override // u6.s
    protected int M1(u6.v vVar, androidx.media3.common.a aVar) throws u6.a0.c {
        return Y2(this.Y0, vVar, aVar);
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void N(long j, boolean z, boolean z2) throws androidx.media3.exoplayer.m {
        l0 l0Var = this.n1;
        if (l0Var != null && !z) {
            l0Var.q(true);
        }
        if (z2) {
            this.C1 = j;
        }
        super.N(j, z, z2);
        if (this.n1 == null) {
            this.d1.k();
        }
        v vVar = this.h1;
        if (vVar != null) {
            vVar.d();
        }
        if (z) {
            l0 l0Var2 = this.n1;
            if (l0Var2 != null) {
                l0Var2.r(false);
            } else {
                this.d1.e(false);
            }
        }
        D2();
        this.z1 = 0;
    }

    @Override // androidx.media3.exoplayer.a
    protected void O() {
        super.O();
        l0 l0Var = this.n1;
        if (l0Var == null || !this.Z0) {
            return;
        }
        l0Var.release();
    }

    @Override // u6.s
    @TargetApi(29)
    protected void O0(k6.f fVar) throws androidx.media3.exoplayer.m {
        if (this.m1) {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.common.base.s.s(fVar.g);
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 == -75 && s == 60 && s2 == 1 && b3 == 4) {
                    if (b4 == 0 || b4 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        M2((u6.m) com.google.common.base.s.s(w0()), bArr);
                    }
                }
            }
        }
    }

    protected void P2(u6.m mVar, Surface surface) {
        mVar.setOutputSurface(surface);
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void Q() {
        try {
            super.Q();
        } finally {
            this.o1 = false;
            this.O1 = -9223372036854775807L;
            J2();
        }
    }

    public void Q2(List<Object> list) {
        if (list.equals(e6.k0.a)) {
            l0 l0Var = this.n1;
            if (l0Var == null || !l0Var.isInitialized()) {
                return;
            }
            this.n1.b();
            return;
        }
        this.q1 = list;
        l0 l0Var2 = this.n1;
        if (l0Var2 != null) {
            l0Var2.m(list);
        }
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void R() {
        super.R();
        this.y1 = 0;
        this.x1 = z().elapsedRealtime();
        this.E1 = 0L;
        this.F1 = 0;
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.i();
        } else {
            this.d1.h();
        }
    }

    protected boolean R2(long j, long j2, boolean z) {
        return j < -500000 && !z;
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void S() {
        w2();
        y2();
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.h();
        } else {
            this.d1.i();
        }
        v vVar = this.h1;
        if (vVar != null) {
            vVar.d();
        }
        super.S();
    }

    protected boolean S2(long j, long j2, boolean z) {
        return j < -30000 && !z;
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void T(androidx.media3.common.a[] aVarArr, long j, long j2, b7.d0.b bVar) throws androidx.media3.exoplayer.m {
        super.T(aVarArr, j, j2, bVar);
        c3(bVar);
        v vVar = this.h1;
        if (vVar != null) {
            vVar.d();
        }
    }

    protected boolean T2(long j, long j2) {
        return j < -30000 && j2 > 100000;
    }

    @Override // androidx.media3.exoplayer.a
    protected void U(e6.d0 d0Var) {
        super.U(d0Var);
        b7.d0.b bVarE = E();
        if (bVarE != null) {
            c3(bVarE);
        }
    }

    protected boolean U2() {
        return true;
    }

    protected boolean V2(u6.p pVar) {
        return Build.VERSION.SDK_INT >= 35 && pVar.k;
    }

    protected boolean W2(u6.p pVar) {
        if (this.K1 || c2(pVar.a)) {
            return false;
        }
        return !pVar.g || PlaceholderSurface.b(this.Y0);
    }

    protected void X2(u6.m mVar, int i, long j) {
        h6.m0.a("skipVideoBuffer");
        mVar.releaseOutputBuffer(i, false);
        h6.m0.b();
        this.N0.f++;
    }

    protected void a3(int i, int i2) {
        l6.c cVar = this.N0;
        cVar.h += i;
        int i3 = i + i2;
        cVar.g += i3;
        this.y1 += i3;
        int i4 = this.z1 + i3;
        this.z1 = i4;
        cVar.i = Math.max(i4, cVar.i);
        int i5 = this.b1;
        if (i5 <= 0 || this.y1 < i5) {
            return;
        }
        w2();
    }

    @Override // u6.s
    protected boolean b1(androidx.media3.common.a aVar) throws androidx.media3.exoplayer.m {
        l0 l0Var = this.n1;
        if (l0Var == null || l0Var.isInitialized()) {
            return true;
        }
        try {
            return this.n1.f(aVar);
        } catch (l0.c e2) {
            throw x(e2, aVar, 7000);
        }
    }

    protected void b2(l0 l0Var, int i, androidx.media3.common.a aVar, int i2) {
        List listY = this.q1;
        if (listY == null) {
            listY = v0.y();
        }
        l0Var.k(i, aVar, K0(), i2, listY);
    }

    @Override // u6.s
    protected void c1(Exception exc) {
        h6.t.d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.a1.t(exc);
    }

    protected boolean c2(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (k.class) {
            try {
                if (!T1) {
                    U1 = i2();
                    T1 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return U1;
    }

    @Override // u6.s
    protected l6.d d0(u6.p pVar, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        l6.d dVarE = pVar.e(aVar, aVar2);
        int i = dVarE.e;
        e eVar = (e) com.google.common.base.s.s(this.k1);
        if (aVar2.v > eVar.a || aVar2.w > eVar.b) {
            i |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        }
        if (o2(pVar, aVar2) > eVar.c) {
            i |= 64;
        }
        if (this.w1 != Integer.MIN_VALUE) {
            float f2 = aVar.z;
            if (f2 != -1.0f) {
                float f3 = aVar2.z;
                if (f3 != -1.0f && Math.abs(f3 - f2) > 1.0f && a2()) {
                    i |= 65536;
                }
            }
        }
        int i2 = i;
        return new l6.d(pVar.a, aVar, aVar2, i2 != 0 ? 0 : dVarE.d, i2);
    }

    @Override // u6.s
    protected void d1(String str, u6.m.a aVar, long j, long j2) {
        this.a1.l(str, j, j2);
        this.l1 = c2(str);
        this.m1 = ((u6.p) com.google.common.base.s.s(y0())).r();
        D2();
    }

    protected void d3(long j) {
        this.N0.a(j);
        this.E1 += j;
        this.F1++;
    }

    @Override // u6.s
    protected void e1(androidx.media3.exoplayer.b bVar) {
        this.a1.u(bVar);
    }

    protected n e2(Context context, u uVar) {
        n.b bVarK = new n.b(context, uVar).k(true);
        long j = this.g1;
        return bVarK.i(j != -9223372036854775807L ? -j : -9223372036854775807L).j(z()).h();
    }

    @Override // h7.u.b
    public boolean f(long j, long j2) {
        return T2(j, j2);
    }

    @Override // u6.s
    protected void f1(String str) {
        this.a1.m(str);
    }

    protected void f2(u6.m mVar) {
        mVar.d();
    }

    @Override // u6.s
    protected l6.d g1(l6.w wVar) throws androidx.media3.exoplayer.m {
        l6.d dVarG1 = super.g1(wVar);
        this.a1.q((androidx.media3.common.a) com.google.common.base.s.s(wVar.b), dVarG1);
        v vVar = this.h1;
        if (vVar != null) {
            vVar.d();
        }
        return dVarG1;
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // u6.s
    protected void h1(androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        int integer;
        int i;
        u6.m mVarW0 = w0();
        if (mVarW0 != null) {
            mVarW0.setVideoScalingMode(this.v1);
        }
        if (this.K1) {
            i = aVar.v;
            integer = aVar.w;
        } else {
            com.google.common.base.s.s(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i = integer2;
        }
        float f2 = aVar.B;
        int i2 = aVar.A;
        if (i2 == 90 || i2 == 270) {
            f2 = 1.0f / f2;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.H1 = new m0(i, integer, f2);
        l0 l0Var = this.n1;
        if (l0Var == null || !this.Q1) {
            this.d1.n(aVar.z);
        } else {
            b2(l0Var, 1, aVar.b().F0(i).h0(integer).u0(f2).P(), this.p1);
            this.p1 = 2;
        }
        this.Q1 = false;
    }

    protected void h2(u6.m mVar, int i, long j) {
        h6.m0.a("dropVideoBuffer");
        mVar.releaseOutputBuffer(i, false);
        h6.m0.b();
        a3(0, 1);
    }

    @Override // u6.s, androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void handleMessage(int i, Object obj) throws androidx.media3.exoplayer.m {
        if (i == 1) {
            N2(obj);
            return;
        }
        if (i == 7) {
            t tVar = (t) com.google.common.base.s.s(obj);
            this.N1 = tVar;
            l0 l0Var = this.n1;
            if (l0Var != null) {
                l0Var.s(tVar);
                return;
            }
            return;
        }
        if (i == 10) {
            int iIntValue = ((Integer) com.google.common.base.s.s(obj)).intValue();
            if (this.L1 != iIntValue) {
                this.L1 = iIntValue;
                if (this.K1) {
                    r1();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            this.v1 = ((Integer) com.google.common.base.s.s(obj)).intValue();
            u6.m mVarW0 = w0();
            if (mVarW0 != null) {
                mVarW0.setVideoScalingMode(this.v1);
                return;
            }
            return;
        }
        if (i == 5) {
            int iIntValue2 = ((Integer) com.google.common.base.s.s(obj)).intValue();
            this.w1 = iIntValue2;
            l0 l0Var2 = this.n1;
            if (l0Var2 != null) {
                l0Var2.j(iIntValue2);
                return;
            } else {
                this.d1.l(iIntValue2);
                return;
            }
        }
        if (i == 13) {
            Q2((List) com.google.common.base.s.s(obj));
            return;
        }
        if (i == 14) {
            h6.e0 e0Var = (h6.e0) com.google.common.base.s.s(obj);
            if (e0Var.b() == 0 || e0Var.a() == 0) {
                return;
            }
            this.t1 = e0Var;
            l0 l0Var3 = this.n1;
            if (l0Var3 != null) {
                l0Var3.t((Surface) com.google.common.base.s.s(this.r1), e0Var);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                this.J1 = ((Integer) com.google.common.base.s.s(obj)).intValue();
                Z2();
                break;
            case 17:
                Surface surface = this.r1;
                N2(null);
                ((k) com.google.common.base.s.s(obj)).handleMessage(1, surface);
                break;
            case 18:
                l6.c0 c0Var = this.B1;
                boolean z = c0Var != null && c0Var.d;
                l6.c0 c0Var2 = (l6.c0) obj;
                this.B1 = c0Var2;
                if (z != (c0Var2 != null && c0Var2.d)) {
                    O1();
                }
                break;
            default:
                super.handleMessage(i, obj);
                break;
        }
    }

    @Override // u6.s, androidx.media3.exoplayer.h2
    public boolean isEnded() {
        if (!super.isEnded()) {
            return false;
        }
        l0 l0Var = this.n1;
        return l0Var == null || l0Var.isEnded();
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        boolean zY0 = Y0();
        l0 l0Var = this.n1;
        if (l0Var != null) {
            return l0Var.n(zY0);
        }
        if (zY0 && (w0() == null || this.K1)) {
            return true;
        }
        return this.d1.d(zY0);
    }

    @Override // h7.u.b
    public boolean j(long j, long j2, boolean z) {
        return S2(j, j2, z);
    }

    @Override // u6.s
    protected u6.o j0(Throwable th2, u6.p pVar) {
        return new j(th2, pVar, this.r1);
    }

    @Override // u6.s
    protected void j1(long j) {
        super.j1(j);
        if (this.K1) {
            return;
        }
        this.A1--;
    }

    protected long j2() {
        return -this.O1;
    }

    @Override // u6.s
    protected void k1() {
        super.k1();
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.d();
            if (this.O1 == -9223372036854775807L) {
                this.O1 = K0();
            }
            this.n1.l(j2());
        } else {
            this.d1.j(2);
        }
        this.Q1 = true;
        D2();
    }

    @Override // u6.s
    protected void l1(k6.f fVar) throws androidx.media3.exoplayer.m {
        ByteBuffer byteBuffer;
        if (this.f1 != null && ((u6.p) com.google.common.base.s.s(y0())).b.equals("video/av01") && fVar.h() && (byteBuffer = fVar.d) != null) {
            this.f1.c(byteBuffer);
        }
        this.R1 = 0;
        int iX0 = x0(fVar);
        if ((Build.VERSION.SDK_INT < 34 || (iX0 & 32) == 0) && !this.K1) {
            this.A1++;
        }
    }

    protected e m2(u6.p pVar, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int iK2;
        int iMax = aVar.v;
        int iMax2 = aVar.w;
        int iO2 = o2(pVar, aVar);
        if (aVarArr.length == 1) {
            if (iO2 != -1 && (iK2 = k2(pVar, aVar)) != -1) {
                iO2 = Math.min((int) (iO2 * 1.5f), iK2);
            }
            return new e(iMax, iMax2, iO2);
        }
        int length = aVarArr.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            androidx.media3.common.a aVarP = aVarArr[i];
            if (aVar.E != null && aVarP.E == null) {
                aVarP = aVarP.b().V(aVar.E).P();
            }
            if (pVar.e(aVar, aVarP).d != 0) {
                int i2 = aVarP.v;
                z |= i2 == -1 || aVarP.w == -1;
                iMax = Math.max(iMax, i2);
                iMax2 = Math.max(iMax2, aVarP.w);
                iO2 = Math.max(iO2, o2(pVar, aVarP));
            }
        }
        if (z) {
            h6.t.h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointL2 = l2(pVar, aVar);
            if (pointL2 != null) {
                iMax = Math.max(iMax, pointL2.x);
                iMax2 = Math.max(iMax2, pointL2.y);
                iO2 = Math.max(iO2, k2(pVar, aVar.b().F0(iMax).h0(iMax2).P()));
                h6.t.h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new e(iMax, iMax2, iO2);
    }

    @Override // u6.s
    protected boolean n1(long j, long j2, u6.m mVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, androidx.media3.common.a aVar) throws androidx.media3.exoplayer.m {
        com.google.common.base.s.s(mVar);
        long jJ0 = j3 - J0();
        b3(j3);
        l0 l0Var = this.n1;
        if (l0Var != null) {
            if (!z || z2) {
                return l0Var.e(j3, new b(mVar, i, jJ0));
            }
            X2(mVar, i, jJ0);
            return true;
        }
        int iC = this.d1.c(j3, j, j2, K0(), z, z2, this.e1);
        v vVar = this.h1;
        if (vVar != null && iC != 5 && iC != 4) {
            vVar.b(j3, this.e1.f());
        }
        if (iC == 0) {
            long jNanoTime = z().nanoTime();
            E2(jJ0, jNanoTime, aVar);
            K2(mVar, i, jJ0, jNanoTime);
            d3(this.e1.f());
            return true;
        }
        if (iC == 1) {
            I2((u6.m) com.google.common.base.s.s(mVar), i, jJ0, aVar);
            return true;
        }
        if (iC == 2) {
            h2(mVar, i, jJ0);
            d3(this.e1.f());
            return true;
        }
        if (iC == 3) {
            X2(mVar, i, jJ0);
            d3(this.e1.f());
            return true;
        }
        if (iC == 4 || iC == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(iC));
    }

    @Override // androidx.media3.exoplayer.h2
    public void p() {
        l0 l0Var = this.n1;
        if (l0Var == null) {
            this.d1.a();
            return;
        }
        int i = this.p1;
        if (i == 0 || i == 1) {
            this.p1 = 0;
        } else {
            l0Var.g();
        }
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat q2(androidx.media3.common.a aVar, String str, e eVar, float f2, boolean z, int i) {
        Pair<Integer, Integer> pairU;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", aVar.v);
        mediaFormat.setInteger("height", aVar.w);
        h6.w.e(mediaFormat, aVar.r);
        h6.w.c(mediaFormat, "frame-rate", aVar.z);
        h6.w.d(mediaFormat, "rotation-degrees", aVar.A);
        h6.w.b(mediaFormat, aVar.E);
        if ("video/dolby-vision".equals(aVar.o) && (pairU = h6.h.u(aVar)) != null) {
            h6.w.d(mediaFormat, "profile", ((Integer) pairU.first).intValue());
        }
        mediaFormat.setInteger("max-width", eVar.a);
        mediaFormat.setInteger("max-height", eVar.b);
        h6.w.d(mediaFormat, "max-input-size", eVar.c);
        mediaFormat.setInteger("priority", 0);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f2);
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.J1));
        }
        a0(mediaFormat);
        return mediaFormat;
    }

    @Override // u6.s, androidx.media3.exoplayer.h2
    public void render(long j, long j2) throws androidx.media3.exoplayer.m {
        l0 l0Var = this.n1;
        if (l0Var != null) {
            try {
                l0Var.render(j, j2);
            } catch (l0.c e2) {
                throw x(e2, e2.a, 7001);
            }
        }
        super.render(j, j2);
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean s(long j) {
        if (E0() == -9223372036854775807L || j < this.C1) {
            return false;
        }
        long jH0 = H0();
        return jH0 == -9223372036854775807L || j > jH0;
    }

    @Override // u6.s
    protected void s1() {
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.d();
        }
    }

    @Override // u6.s, androidx.media3.exoplayer.h2
    public void setPlaybackSpeed(float f2, float f3) throws androidx.media3.exoplayer.m {
        super.setPlaybackSpeed(f2, f3);
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.setPlaybackSpeed(f2);
        } else {
            this.d1.p(f2);
        }
        v vVar = this.h1;
        if (vVar != null) {
            vVar.e(f2);
        }
    }

    @Override // h7.u.b
    public boolean t(long j, long j2, long j3, boolean z, boolean z2) throws androidx.media3.exoplayer.m {
        if (this.n1 != null && this.Z0) {
            j2 -= j2();
        }
        return R2(j, j3, z) && v2(j2, z2);
    }

    @Override // u6.s
    protected void u1() {
        super.u1();
        this.i1.clear();
        this.A1 = 0;
        this.R1 = 0;
        this.D1 = false;
        h7.a aVar = this.f1;
        if (aVar != null) {
            aVar.d();
        }
    }

    protected boolean v2(long j, boolean z) throws androidx.media3.exoplayer.m {
        int iX = X(j);
        if (iX == 0) {
            return false;
        }
        this.C1 = j;
        if (z) {
            l6.c cVar = this.N0;
            int i = cVar.d + iX;
            cVar.d = i;
            cVar.f += this.A1;
            cVar.d = i + this.i1.size();
        } else {
            this.N0.j++;
            a3(iX + this.i1.size(), this.A1);
        }
        t0();
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.q(false);
        }
        return true;
    }

    @Override // u6.s
    protected int x0(k6.f fVar) {
        l6.c0 c0Var;
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.j1 || (((c0Var = this.B1) != null && c0Var.h) || this.K1)) && t2(fVar) && !u2(fVar)) ? 32 : 0;
        }
        return 0;
    }
}
