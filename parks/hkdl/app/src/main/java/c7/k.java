package c7;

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
import com.baidu.mapauto.auth.constant.ErrorCode;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.NodeType;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;
import x5.m0;
import z5.p0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class k extends q6.s implements u.b {
    private static final int[] S1 = {1920, 1600, 1440, 1280, 960, 854, 640, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 480};
    private static boolean T1;
    private static boolean U1;
    private int A1;
    private f6.k0 B1;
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
    private final c7.a f1;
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
    private z5.h0 t1;
    private boolean u1;
    private int v1;
    private int w1;
    private long x1;
    private int y1;
    private int z1;

    class a implements l0.a {
        a() {
        }

        @Override // c7.l0.a
        public void a() {
            if (k.this.r1 != null) {
                k.this.Z2();
            }
        }

        @Override // c7.l0.a
        public void b() {
            h2.a aVarH1 = k.this.h1();
            if (aVarH1 != null) {
                aVarH1.b();
            }
        }

        @Override // c7.l0.a
        public void c() {
            if (k.this.r1 != null) {
                k.this.u3(0, 1);
            }
        }

        @Override // c7.l0.a
        public void onVideoSizeChanged(m0 m0Var) {
        }
    }

    class b implements l0.b {
        final /* synthetic */ q6.m a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;

        b(q6.m mVar, int i, long j) {
            this.a = mVar;
            this.b = i;
            this.c = j;
        }

        @Override // c7.l0.b
        public void a() {
            k.this.B2(this.a, this.b, this.c);
        }

        @Override // c7.l0.b
        public void b(long j) {
            k.this.e3(this.a, this.b, this.c, j);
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
        private q6.m.b d;
        private long e;
        private boolean f;
        private Handler g;
        private k0 h;
        private int i;
        private l0 k;
        private boolean l;
        private boolean n;
        private q6.v c = q6.v.a;
        private float j = 30.0f;
        private long m = -9223372036854775807L;

        public d(Context context) {
            this.a = context;
            this.d = q6.m.b.b(context);
        }

        public k n() {
            com.google.common.base.p.y(!this.b);
            Handler handler = this.g;
            com.google.common.base.p.y((handler == null && this.h == null) || !(handler == null || this.h == null));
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

        public d s(q6.m.b bVar) {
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

        public d x(q6.v vVar) {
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

    private final class f implements q6.m.d, Handler.Callback {
        private final Handler a;

        public f(q6.m mVar) {
            Handler handlerA = t0.A(this);
            this.a = handlerA;
            mVar.l(this, handlerA);
        }

        private void b(long j) {
            k kVar = k.this;
            if (this != kVar.M1 || kVar.Q0() == null) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                k.this.b3();
                return;
            }
            try {
                k.this.a3(j);
            } catch (androidx.media3.exoplayer.m e) {
                k.this.W1(e);
            }
        }

        @Override // q6.m.d
        public void a(q6.m mVar, long j, long j2) {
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
            b(t0.C1(message.arg1, message.arg2));
            return true;
        }
    }

    @Deprecated
    public k(Context context, q6.v vVar, long j, boolean z, Handler handler, k0 k0Var, int i) {
        this(new d(context).x(vVar).r(j).t(z).u(handler).v(k0Var).w(i));
    }

    private static boolean A2() {
        return "NVIDIA".equals(Build.MANUFACTURER);
    }

    private static boolean C2() {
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

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    public static int E2(q6.p pVar, androidx.media3.common.a aVar) {
        int i = aVar.v;
        int i2 = aVar.w;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        String str = (String) com.google.common.base.p.s(aVar.o);
        if ("video/dolby-vision".equals(str)) {
            Pair pairU = z5.j.u(aVar);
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
                return J2(i * i2, 2);
            case "video/hevc":
                return Math.max(BmLocated.ALIGN_BOTTOM, J2(i * i2, 2));
            case "video/avc":
                String str2 = Build.MODEL;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Build.MANUFACTURER) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && pVar.g)))) {
                    return -1;
                }
                return J2(t0.k(i, 16) * t0.k(i2, 16) * 256, 2);
            case "video/x-vnd.on2.vp9":
                return J2(i * i2, 4);
            default:
                return -1;
        }
    }

    private static Point F2(q6.p pVar, androidx.media3.common.a aVar) {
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

    private static List<q6.p> H2(Context context, q6.v vVar, androidx.media3.common.a aVar, boolean z, boolean z2) throws q6.a0.c {
        String str = aVar.o;
        if (str == null) {
            return com.google.common.collect.j0.w();
        }
        if ("video/dolby-vision".equals(str) && !c.a(context)) {
            List<q6.p> listH = q6.a0.h(vVar, aVar, z, z2);
            if (!listH.isEmpty()) {
                return listH;
            }
        }
        return q6.a0.m(vVar, aVar, z, z2);
    }

    protected static int I2(q6.p pVar, androidx.media3.common.a aVar) {
        if (aVar.p == -1) {
            return E2(pVar, aVar);
        }
        int size = aVar.r.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += ((byte[]) aVar.r.get(i)).length;
        }
        return aVar.p + length;
    }

    private static int J2(int i, int i2) {
        return (i * 3) / (i2 * 2);
    }

    private Surface L2(q6.p pVar) {
        l0 l0Var = this.n1;
        if (l0Var != null) {
            return l0Var.j();
        }
        Surface surface = this.r1;
        if (surface != null) {
            return surface;
        }
        if (p3(pVar)) {
            return null;
        }
        com.google.common.base.p.y(q3(pVar));
        PlaceholderSurface placeholderSurface = this.s1;
        if (placeholderSurface != null && placeholderSurface.a != pVar.g) {
            d3();
        }
        if (this.s1 == null) {
            this.s1 = PlaceholderSurface.c(this.Y0, pVar.g);
        }
        return this.s1;
    }

    private boolean M2(q6.p pVar) {
        if (this.n1 != null) {
            return true;
        }
        Surface surface = this.r1;
        return (surface != null && surface.isValid()) || p3(pVar) || q3(pVar);
    }

    private boolean N2(e6.f fVar) {
        return fVar.f < X();
    }

    private boolean O2(e6.f fVar) {
        if (f() || fVar.o() || this.P1 == -9223372036854775807L) {
            return true;
        }
        return this.P1 - (fVar.f - d1()) <= 100000;
    }

    private void Q2() {
        if (this.y1 > 0) {
            long jElapsedRealtime = T().elapsedRealtime();
            this.a1.o(this.y1, jElapsedRealtime - this.x1);
            this.y1 = 0;
            this.x1 = jElapsedRealtime;
        }
    }

    private void R2() {
        if (!this.d1.g() || this.r1 == null) {
            return;
        }
        Z2();
    }

    private void S2() {
        int i = this.F1;
        if (i != 0) {
            this.a1.s(this.E1, i);
            this.E1 = 0L;
            this.F1 = 0;
        }
    }

    private void T2(m0 m0Var) {
        if (m0Var.equals(m0.e) || m0Var.equals(this.I1)) {
            return;
        }
        this.I1 = m0Var;
        this.a1.v(m0Var);
    }

    private void U2() {
        Surface surface = this.r1;
        if (surface == null || !this.u1) {
            return;
        }
        this.a1.r(surface);
    }

    private void V2() {
        m0 m0Var = this.I1;
        if (m0Var != null) {
            this.a1.v(m0Var);
        }
    }

    private void W2(MediaFormat mediaFormat) {
        if (this.n1 == null || t0.K0(this.Y0)) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    private void X2() {
        q6.m mVarQ0;
        if (this.K1 && (mVarQ0 = Q0()) != null) {
            this.M1 = new f(mVarQ0);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                mVarQ0.a(bundle);
            }
        }
    }

    private void Y2(long j, long j2, androidx.media3.common.a aVar) {
        t tVar = this.N1;
        if (tVar != null) {
            tVar.onVideoFrameAboutToBeRendered(j, j2, aVar, V0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z2() {
        this.a1.r(this.r1);
        this.u1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b3() {
        V1();
    }

    private void c3(q6.m mVar, int i, long j, androidx.media3.common.a aVar) {
        k kVar;
        long jG = this.e1.g();
        long jF = this.e1.f();
        if (o3() && jG == this.G1) {
            r3(mVar, i, j);
            kVar = this;
        } else {
            kVar = this;
            kVar.Y2(j, jG, aVar);
            kVar.f3(mVar, i, j, jG);
            jG = jG;
        }
        kVar.x3(jF);
        kVar.G1 = jG;
    }

    private void d3() {
        PlaceholderSurface placeholderSurface = this.s1;
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.s1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e3(q6.m mVar, int i, long j, long j2) {
        f3(mVar, i, j, j2);
    }

    private static void g3(q6.m mVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mVar.a(bundle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void h3(Object obj) throws x5.x {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.r1 == surface) {
            if (surface != null) {
                V2();
                U2();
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
        q6.m mVarQ0 = Q0();
        if (mVarQ0 != null && this.n1 == null) {
            q6.p pVar = (q6.p) com.google.common.base.p.s(S0());
            if (!M2(pVar) || this.l1) {
                L1();
                t1();
            } else {
                i3(mVarQ0, L2(pVar));
            }
        }
        if (surface != null) {
            V2();
        } else {
            this.I1 = null;
            l0 l0Var = this.n1;
            if (l0Var != null) {
                l0Var.t();
            }
        }
        if (state == 2) {
            l0 l0Var2 = this.n1;
            if (l0Var2 != null) {
                l0Var2.v(true);
            } else {
                this.d1.e(true);
            }
        }
        X2();
    }

    private void i3(q6.m mVar, Surface surface) {
        if (surface != null) {
            j3(mVar, surface);
        } else {
            if (Build.VERSION.SDK_INT < 35) {
                throw new IllegalStateException();
            }
            z2(mVar);
        }
    }

    private static int s3(Context context, q6.v vVar, androidx.media3.common.a aVar) throws q6.a0.c {
        boolean z;
        int i = 0;
        if (!x5.v.t(aVar.o)) {
            return i2.H(0);
        }
        boolean z2 = aVar.s != null;
        List<q6.p> listH2 = H2(context, vVar, aVar, z2, false);
        if (z2 && listH2.isEmpty()) {
            listH2 = H2(context, vVar, aVar, false, false);
        }
        if (listH2.isEmpty()) {
            return i2.H(1);
        }
        if (!q6.s.h2(aVar)) {
            return i2.H(2);
        }
        q6.p pVar = listH2.get(0);
        boolean zQ = pVar.q(context, aVar);
        if (!zQ) {
            int i2 = 1;
            while (true) {
                if (i2 >= listH2.size()) {
                    z = true;
                    break;
                }
                q6.p pVar2 = listH2.get(i2);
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
        int i10 = z ? BmTrackAnimation.TRACK_MOVE_FORWARD : 0;
        if ("video/dolby-vision".equals(aVar.o) && !c.a(context)) {
            i10 = 256;
        }
        if (zQ) {
            List<q6.p> listH3 = H2(context, vVar, aVar, z2, true);
            if (!listH3.isEmpty()) {
                q6.p pVar3 = q6.a0.n(context, listH3, aVar).get(0);
                if (pVar3.q(context, aVar) && pVar3.t(aVar)) {
                    i = 32;
                }
            }
        }
        return i2.E(i3, i4, i, i5, i10);
    }

    private void t3() {
        q6.m mVarQ0 = Q0();
        if (mVarQ0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.J1));
            mVarQ0.a(bundle);
        }
    }

    private static boolean u2() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            return i == 30 && Build.MODEL.startsWith("MiTV");
        }
        return true;
    }

    private void v3(long j) {
        int i = 0;
        while (true) {
            Long lPeek = this.i1.peek();
            if (lPeek == null || lPeek.longValue() >= j) {
                break;
            }
            i++;
            this.i1.poll();
        }
        u3(i, 0);
    }

    private void w3(z6.d0.b bVar) {
        x5.d0 d0VarC0 = c0();
        if (d0VarC0.q()) {
            this.P1 = -9223372036854775807L;
            return;
        }
        int iB = d0VarC0.b(bVar.a);
        if (iB == -1) {
            this.P1 = -9223372036854775807L;
        } else {
            this.P1 = d0VarC0.f(iB, new x5.d0.b()).k();
        }
    }

    private void x2() {
        this.n1.g(new a(), com.google.common.util.concurrent.r.a());
        t tVar = this.N1;
        if (tVar != null) {
            this.n1.e(tVar);
        }
        if (this.r1 != null && !this.t1.equals(z5.h0.c)) {
            this.n1.r(this.r1, this.t1);
        }
        this.n1.m(this.w1);
        this.n1.s(f1());
        List<Object> list = this.q1;
        if (list != null) {
            this.n1.p(list);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s
    protected f6.d A1(f6.d0 d0Var) throws x5.x {
        f6.d dVarA1 = super.A1(d0Var);
        this.a1.q((androidx.media3.common.a) com.google.common.base.p.s(d0Var.b), dVarA1);
        v vVar = this.h1;
        if (vVar != null) {
            vVar.d();
        }
        return dVarA1;
    }

    @Override // q6.s
    protected void B1(androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        int integer;
        int i;
        q6.m mVarQ0 = Q0();
        if (mVarQ0 != null) {
            mVarQ0.f(this.v1);
        }
        if (this.K1) {
            i = aVar.v;
            integer = aVar.w;
        } else {
            com.google.common.base.p.s(mediaFormat);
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
            v2(l0Var, 1, aVar.b().F0(i).h0(integer).u0(f2).P(), this.p1);
            this.p1 = 2;
        }
        this.Q1 = false;
    }

    protected void B2(q6.m mVar, int i, long j) {
        p0.a("dropVideoBuffer");
        mVar.k(i, false);
        p0.b();
        u3(0, 1);
    }

    @Override // androidx.media3.exoplayer.h2
    public void C() {
        l0 l0Var = this.n1;
        if (l0Var == null) {
            this.d1.a();
            return;
        }
        int i = this.p1;
        if (i == 0 || i == 1) {
            this.p1 = 0;
        } else {
            l0Var.i();
        }
    }

    @Override // q6.s
    protected q6.o D0(Throwable th2, q6.p pVar) {
        return new j(th2, pVar, this.r1);
    }

    @Override // q6.s
    protected void D1(long j) {
        super.D1(j);
        if (this.K1) {
            return;
        }
        this.A1--;
    }

    protected long D2() {
        return -this.O1;
    }

    @Override // q6.s
    protected void E1() {
        super.E1();
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.f();
            if (this.O1 == -9223372036854775807L) {
                this.O1 = e1();
            }
            this.n1.o(D2());
        } else {
            this.d1.j(2);
        }
        this.Q1 = true;
        X2();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s
    protected void F1(e6.f fVar) {
        ByteBuffer byteBuffer;
        if (this.f1 != null && ((q6.p) com.google.common.base.p.s(S0())).b.equals("video/av01") && fVar.n() && (byteBuffer = fVar.d) != null) {
            this.f1.c(byteBuffer);
        }
        this.R1 = 0;
        int iR0 = R0(fVar);
        if ((Build.VERSION.SDK_INT < 34 || (iR0 & 32) == 0) && !this.K1) {
            this.A1++;
        }
    }

    protected e G2(q6.p pVar, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int iE2;
        int iMax = aVar.v;
        int iMax2 = aVar.w;
        int iI2 = I2(pVar, aVar);
        if (aVarArr.length == 1) {
            if (iI2 != -1 && (iE2 = E2(pVar, aVar)) != -1) {
                iI2 = Math.min((int) (iI2 * 1.5f), iE2);
            }
            return new e(iMax, iMax2, iI2);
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
                iI2 = Math.max(iI2, I2(pVar, aVarP));
            }
        }
        if (z) {
            z5.v.h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointF2 = F2(pVar, aVar);
            if (pointF2 != null) {
                iMax = Math.max(iMax, pointF2.x);
                iMax2 = Math.max(iMax2, pointF2.y);
                iI2 = Math.max(iI2, E2(pVar, aVar.b().F0(iMax).h0(iMax2).P()));
                z5.v.h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new e(iMax, iMax2, iI2);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s
    protected boolean H1(long j, long j2, q6.m mVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, androidx.media3.common.a aVar) {
        com.google.common.base.p.s(mVar);
        long jD1 = j3 - d1();
        v3(j3);
        l0 l0Var = this.n1;
        if (l0Var != null) {
            if (!z || z2) {
                return l0Var.w(j3, new b(mVar, i, jD1));
            }
            r3(mVar, i, jD1);
            return true;
        }
        int iC = this.d1.c(j3, j, j2, e1(), z, z2, this.e1);
        v vVar = this.h1;
        if (vVar != null && iC != 5 && iC != 4) {
            vVar.b(j3, this.e1.f());
        }
        if (iC == 0) {
            long jNanoTime = T().nanoTime();
            Y2(jD1, jNanoTime, aVar);
            e3(mVar, i, jD1, jNanoTime);
            x3(this.e1.f());
            return true;
        }
        if (iC == 1) {
            c3((q6.m) com.google.common.base.p.s(mVar), i, jD1, aVar);
            return true;
        }
        if (iC == 2) {
            B2(mVar, i, jD1);
            x3(this.e1.f());
            return true;
        }
        if (iC == 3) {
            r3(mVar, i, jD1);
            x3(this.e1.f());
            return true;
        }
        if (iC == 4 || iC == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(iC));
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean J(long j) {
        if (Y0() == -9223372036854775807L || j < this.C1) {
            return false;
        }
        long jB1 = b1();
        return jB1 == -9223372036854775807L || j > jB1;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // c7.u.b
    public boolean K(long j, long j2, long j3, boolean z, boolean z2) {
        if (this.n1 != null && this.Z0) {
            j2 -= D2();
        }
        return l3(j, j3, z) && P2(j2, z2);
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat K2(androidx.media3.common.a aVar, String str, e eVar, float f2, boolean z, int i) {
        Pair pairU;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", aVar.v);
        mediaFormat.setInteger("height", aVar.w);
        z5.y.e(mediaFormat, aVar.r);
        z5.y.c(mediaFormat, "frame-rate", aVar.z);
        z5.y.d(mediaFormat, "rotation-degrees", aVar.A);
        z5.y.b(mediaFormat, aVar.E);
        if ("video/dolby-vision".equals(aVar.o) && (pairU = z5.j.u(aVar)) != null) {
            z5.y.d(mediaFormat, "profile", ((Integer) pairU.first).intValue());
        }
        mediaFormat.setInteger("max-width", eVar.a);
        mediaFormat.setInteger("max-height", eVar.b);
        z5.y.d(mediaFormat, "max-input-size", eVar.c);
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
        u0(mediaFormat);
        return mediaFormat;
    }

    @Override // q6.s
    protected void M1() {
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.f();
        }
    }

    @Override // q6.s
    protected void O1() {
        super.O1();
        this.i1.clear();
        this.A1 = 0;
        this.R1 = 0;
        this.D1 = false;
        c7.a aVar = this.f1;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s, androidx.media3.exoplayer.h2
    public void P(float f2, float f3) throws x5.x {
        super.P(f2, f3);
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.s(f2);
        } else {
            this.d1.p(f2);
        }
        v vVar = this.h1;
        if (vVar != null) {
            vVar.e(f2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected boolean P2(long j, boolean z) throws x5.x {
        int iR0 = r0(j);
        if (iR0 == 0) {
            return false;
        }
        this.C1 = j;
        if (z) {
            f6.c cVar = this.N0;
            int i = cVar.d + iR0;
            cVar.d = i;
            cVar.f += this.A1;
            cVar.d = i + this.i1.size();
        } else {
            this.N0.j++;
            u3(iR0 + this.i1.size(), this.A1);
        }
        N0();
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.u(false);
        }
        return true;
    }

    @Override // q6.s
    protected int R0(e6.f fVar) {
        f6.k0 k0Var;
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.j1 || (((k0Var = this.B1) != null && k0Var.h) || this.K1)) && N2(fVar) && !O2(fVar)) ? 32 : 0;
        }
        return 0;
    }

    @Override // q6.s
    protected float U0(float f2, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        q6.p pVarS0;
        float fMax = -1.0f;
        for (androidx.media3.common.a aVar2 : aVarArr) {
            float f3 = aVar2.z;
            if (f3 != -1.0f) {
                fMax = Math.max(fMax, f3);
            }
        }
        float f4 = fMax == -1.0f ? -1.0f : fMax * f2;
        if (this.B1 == null || (pVarS0 = S0()) == null) {
            return f4;
        }
        float fH = pVarS0.h(aVar.v, aVar.w);
        return f4 != -1.0f ? Math.max(f4, fH) : fH;
    }

    @Override // q6.s
    protected List<q6.p> W0(q6.v vVar, androidx.media3.common.a aVar, boolean z) throws q6.a0.c {
        Context context = this.Y0;
        return q6.a0.n(context, H2(context, vVar, aVar, z, this.K1), aVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    @Override // q6.s
    protected boolean Z1(e6.f fVar) {
        boolean z;
        ByteBuffer byteBuffer;
        boolean z2 = false;
        if (O2(fVar)) {
            return false;
        }
        boolean zN2 = N2(fVar);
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
        if ((!zN2 && !z) || fVar.j()) {
            return false;
        }
        if (!fVar.p()) {
            if (this.f1 != null && ((q6.p) com.google.common.base.p.s(S0())).b.equals("video/av01") && (byteBuffer = fVar.d) != null) {
                boolean z3 = zN2 || this.R1 <= 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                byteBufferAsReadOnlyBuffer.flip();
                int iE = this.f1.e(byteBufferAsReadOnlyBuffer, z3);
                if (iE == 0) {
                    fVar.g();
                } else if (iE != byteBufferAsReadOnlyBuffer.limit() && ((e) com.google.common.base.p.s(this.k1)).c + iE < byteBufferAsReadOnlyBuffer.capacity() && !fVar.u()) {
                    ((ByteBuffer) com.google.common.base.p.s(fVar.d)).position(iE);
                }
            }
            if (z2) {
                if (zN2) {
                    this.N0.d++;
                    return z2;
                }
                this.i1.add(Long.valueOf(fVar.f));
                this.R1++;
            }
            return z2;
        }
        fVar.g();
        z2 = true;
        if (z2) {
            if (zN2) {
                this.N0.d++;
                return z2;
            }
            this.i1.add(Long.valueOf(fVar.f));
            this.R1++;
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    @Override // q6.s
    protected final boolean a2() {
        boolean z;
        androidx.media3.common.a aVarT0 = T0();
        long j = this.P1;
        if (j != -9223372036854775807L) {
            if (g1() + j + 1 > Long.MAX_VALUE - (d1() + this.P1)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        f6.k0 k0Var = this.B1;
        if (k0Var == null) {
            return super.a2();
        }
        return !k0Var.f || this.D1 || this.K1 || (aVarT0 != null && aVarT0.q > 0) || z || Z0() != -9223372036854775807L;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected void a3(long j) {
        m2(j);
        T2(this.H1);
        this.N0.e++;
        R2();
        D1(j);
    }

    @Override // q6.s
    protected boolean b2(q6.p pVar) {
        return M2(pVar);
    }

    @Override // q6.s
    protected q6.m.a c1(q6.p pVar, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, float f2) {
        String str = pVar.c;
        e eVarG2 = G2(pVar, aVar, a0());
        this.k1 = eVarG2;
        MediaFormat mediaFormatK2 = K2(aVar, str, eVarG2, f2, this.c1, this.K1 ? this.L1 : 0);
        Surface surfaceL2 = L2(pVar);
        W2(mediaFormatK2);
        return q6.m.a.b(pVar, mediaFormatK2, aVar, surfaceL2, mediaCrypto);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s, androidx.media3.exoplayer.h2
    public void d(long j, long j2) throws x5.x {
        l0 l0Var = this.n1;
        if (l0Var != null) {
            try {
                l0Var.d(j, j2);
            } catch (l0.c e2) {
                throw R(e2, e2.a, 7001);
            }
        }
        super.d(j, j2);
    }

    @Override // q6.s
    protected final boolean d2() {
        q6.p pVarS0 = S0();
        if (this.n1 == null || pVarS0 == null || !(pVarS0.a.equals("c2.mtk.avc.decoder") || pVarS0.a.equals("c2.mtk.hevc.decoder"))) {
            return super.d2();
        }
        return true;
    }

    @Override // q6.s, androidx.media3.exoplayer.a
    protected void e0() {
        this.I1 = null;
        this.P1 = -9223372036854775807L;
        X2();
        this.u1 = false;
        this.M1 = null;
        this.D1 = true;
        try {
            super.e0();
        } finally {
            this.a1.n(this.N0);
            this.a1.v(m0.e);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s, androidx.media3.exoplayer.a
    protected void f0(boolean z, boolean z2) {
        super.f0(z, z2);
        boolean z3 = U().b;
        com.google.common.base.p.y((z3 && this.L1 == 0) ? false : true);
        if (this.K1 != z3) {
            this.K1 = z3;
            L1();
        }
        this.a1.p(this.N0);
        if (!this.o1) {
            if (this.q1 != null && this.n1 == null) {
                n nVarY2 = y2(this.Y0, this.d1);
                nVarY2.U(1);
                this.n1 = nVarY2.H(0);
            }
            this.o1 = true;
        }
        if (this.n1 == null) {
            this.d1.m(T());
            this.d1.j(!z2 ? 1 : 0);
        } else {
            x2();
            this.p1 = !z2 ? 1 : 0;
            K0();
        }
    }

    protected void f3(q6.m mVar, int i, long j, long j2) {
        p0.a("releaseOutputBuffer");
        mVar.i(i, j2);
        p0.b();
        this.N0.e++;
        this.z1 = 0;
        if (this.n1 == null) {
            T2(this.H1);
            R2();
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void g0() {
        super.g0();
    }

    @Override // q6.s
    protected int g2(q6.v vVar, androidx.media3.common.a aVar) throws q6.a0.c {
        return s3(this.Y0, vVar, aVar);
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s, androidx.media3.exoplayer.a
    protected void h0(long j, boolean z, boolean z2) throws x5.x {
        l0 l0Var = this.n1;
        if (l0Var != null && !z) {
            l0Var.u(true);
        }
        if (z2) {
            this.C1 = j;
        }
        super.h0(j, z, z2);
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
                l0Var2.v(false);
            } else {
                this.d1.e(false);
            }
        }
        X2();
        this.z1 = 0;
    }

    @Override // androidx.media3.exoplayer.a
    protected void i0() {
        super.i0();
        l0 l0Var = this.n1;
        if (l0Var == null || !this.Z0) {
            return;
        }
        l0Var.release();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s
    @TargetApi(MapBundleKey.MapLayerType.EMAP_SHARELOCATIONBUBBLE)
    protected void i1(e6.f fVar) {
        if (this.m1) {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.common.base.p.s(fVar.g);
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
                        g3((q6.m) com.google.common.base.p.s(Q0()), bArr);
                    }
                }
            }
        }
    }

    @Override // q6.s, androidx.media3.exoplayer.h2
    public boolean isEnded() {
        if (!super.isEnded()) {
            return false;
        }
        l0 l0Var = this.n1;
        return l0Var == null || l0Var.isEnded();
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        boolean zS1 = s1();
        l0 l0Var = this.n1;
        if (l0Var != null) {
            return l0Var.q(zS1);
        }
        if (zS1 && (Q0() == null || this.K1)) {
            return true;
        }
        return this.d1.d(zS1);
    }

    protected void j3(q6.m mVar, Surface surface) {
        mVar.q(surface);
    }

    @Override // q6.s, androidx.media3.exoplayer.a
    protected void k0() {
        try {
            super.k0();
        } finally {
            this.o1 = false;
            this.O1 = -9223372036854775807L;
            d3();
        }
    }

    public void k3(List<Object> list) {
        if (list.equals(x5.k0.a)) {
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
            l0Var2.p(list);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s, androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void l(int i, Object obj) throws x5.x {
        if (i == 1) {
            h3(obj);
            return;
        }
        if (i == 7) {
            t tVar = (t) com.google.common.base.p.s(obj);
            this.N1 = tVar;
            l0 l0Var = this.n1;
            if (l0Var != null) {
                l0Var.e(tVar);
                return;
            }
            return;
        }
        if (i == 10) {
            int iIntValue = ((Integer) com.google.common.base.p.s(obj)).intValue();
            if (this.L1 != iIntValue) {
                this.L1 = iIntValue;
                if (this.K1) {
                    L1();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            this.v1 = ((Integer) com.google.common.base.p.s(obj)).intValue();
            q6.m mVarQ0 = Q0();
            if (mVarQ0 != null) {
                mVarQ0.f(this.v1);
                return;
            }
            return;
        }
        if (i == 5) {
            int iIntValue2 = ((Integer) com.google.common.base.p.s(obj)).intValue();
            this.w1 = iIntValue2;
            l0 l0Var2 = this.n1;
            if (l0Var2 != null) {
                l0Var2.m(iIntValue2);
                return;
            } else {
                this.d1.l(iIntValue2);
                return;
            }
        }
        if (i == 13) {
            k3((List) com.google.common.base.p.s(obj));
            return;
        }
        if (i == 14) {
            z5.h0 h0Var = (z5.h0) com.google.common.base.p.s(obj);
            if (h0Var.b() == 0 || h0Var.a() == 0) {
                return;
            }
            this.t1 = h0Var;
            l0 l0Var3 = this.n1;
            if (l0Var3 != null) {
                l0Var3.r((Surface) com.google.common.base.p.s(this.r1), h0Var);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                this.J1 = ((Integer) com.google.common.base.p.s(obj)).intValue();
                t3();
                break;
            case 17:
                Surface surface = this.r1;
                h3(null);
                ((k) com.google.common.base.p.s(obj)).l(1, surface);
                break;
            case 18:
                f6.k0 k0Var = this.B1;
                boolean z = k0Var != null && k0Var.d;
                f6.k0 k0Var2 = (f6.k0) obj;
                this.B1 = k0Var2;
                if (z != (k0Var2 != null && k0Var2.d)) {
                    i2();
                }
                break;
            default:
                super.l(i, obj);
                break;
        }
    }

    @Override // q6.s, androidx.media3.exoplayer.a
    protected void l0() {
        super.l0();
        this.y1 = 0;
        this.x1 = T().elapsedRealtime();
        this.E1 = 0L;
        this.F1 = 0;
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.l();
        } else {
            this.d1.h();
        }
    }

    protected boolean l3(long j, long j2, boolean z) {
        return j < -500000 && !z;
    }

    @Override // q6.s, androidx.media3.exoplayer.a
    protected void m0() {
        Q2();
        S2();
        l0 l0Var = this.n1;
        if (l0Var != null) {
            l0Var.k();
        } else {
            this.d1.i();
        }
        v vVar = this.h1;
        if (vVar != null) {
            vVar.d();
        }
        super.m0();
    }

    protected boolean m3(long j, long j2, boolean z) {
        return j < -30000 && !z;
    }

    @Override // c7.u.b
    public boolean n(long j, long j2) {
        return n3(j, j2);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s, androidx.media3.exoplayer.a
    protected void n0(androidx.media3.common.a[] aVarArr, long j, long j2, z6.d0.b bVar) {
        super.n0(aVarArr, j, j2, bVar);
        w3(bVar);
        v vVar = this.h1;
        if (vVar != null) {
            vVar.d();
        }
    }

    protected boolean n3(long j, long j2) {
        return j < -30000 && j2 > 100000;
    }

    @Override // androidx.media3.exoplayer.a
    protected void o0(x5.d0 d0Var) {
        super.o0(d0Var);
        z6.d0.b bVarY = Y();
        if (bVarY != null) {
            w3(bVarY);
        }
    }

    protected boolean o3() {
        return true;
    }

    protected boolean p3(q6.p pVar) {
        return Build.VERSION.SDK_INT >= 35 && pVar.k;
    }

    protected boolean q3(q6.p pVar) {
        if (this.K1 || w2(pVar.a)) {
            return false;
        }
        return !pVar.g || PlaceholderSurface.b(this.Y0);
    }

    protected void r3(q6.m mVar, int i, long j) {
        p0.a("skipVideoBuffer");
        mVar.k(i, false);
        p0.b();
        this.N0.f++;
    }

    @Override // c7.u.b
    public boolean u(long j, long j2, boolean z) {
        return m3(j, j2, z);
    }

    protected void u3(int i, int i2) {
        f6.c cVar = this.N0;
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
        Q2();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s
    protected boolean v1(androidx.media3.common.a aVar) throws x5.x {
        l0 l0Var = this.n1;
        if (l0Var == null || l0Var.isInitialized()) {
            return true;
        }
        try {
            return this.n1.h(aVar);
        } catch (l0.c e2) {
            throw R(e2, aVar, NodeType.E_PARTICLE);
        }
    }

    protected void v2(l0 l0Var, int i, androidx.media3.common.a aVar, int i2) {
        List listW = this.q1;
        if (listW == null) {
            listW = com.google.common.collect.j0.w();
        }
        l0Var.n(i, aVar, e1(), i2, listW);
    }

    @Override // q6.s
    protected void w1(Exception exc) {
        z5.v.d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.a1.t(exc);
    }

    protected boolean w2(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (k.class) {
            try {
                if (!T1) {
                    U1 = C2();
                    T1 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return U1;
    }

    @Override // q6.s
    protected f6.d x0(q6.p pVar, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        f6.d dVarE = pVar.e(aVar, aVar2);
        int i = dVarE.e;
        e eVar = (e) com.google.common.base.p.s(this.k1);
        if (aVar2.v > eVar.a || aVar2.w > eVar.b) {
            i |= 256;
        }
        if (I2(pVar, aVar2) > eVar.c) {
            i |= 64;
        }
        if (this.w1 != Integer.MIN_VALUE) {
            float f2 = aVar.z;
            if (f2 != -1.0f) {
                float f3 = aVar2.z;
                if (f3 != -1.0f && Math.abs(f3 - f2) > 1.0f && u2()) {
                    i |= 65536;
                }
            }
        }
        int i2 = i;
        return new f6.d(pVar.a, aVar, aVar2, i2 != 0 ? 0 : dVarE.d, i2);
    }

    @Override // q6.s
    protected void x1(String str, q6.m.a aVar, long j, long j2) {
        this.a1.l(str, j, j2);
        this.l1 = w2(str);
        this.m1 = ((q6.p) com.google.common.base.p.s(S0())).r();
        X2();
    }

    protected void x3(long j) {
        this.N0.a(j);
        this.E1 += j;
        this.F1++;
    }

    @Override // q6.s
    protected void y1(androidx.media3.exoplayer.b bVar) {
        this.a1.u(bVar);
    }

    protected n y2(Context context, u uVar) {
        n.b bVarK = new n.b(context, uVar).k(true);
        long j = this.g1;
        return bVarK.i(j != -9223372036854775807L ? -j : -9223372036854775807L).j(T()).h();
    }

    @Override // q6.s
    protected void z1(String str) {
        this.a1.m(str);
    }

    protected void z2(q6.m mVar) {
        mVar.n();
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
        this.c1 = A2();
        this.t1 = z5.h0.c;
        this.v1 = 1;
        this.w1 = 0;
        this.H1 = m0.e;
        this.L1 = 0;
        this.I1 = null;
        this.J1 = ErrorCode.CODE_UNKNOWN_ERROR;
        this.O1 = -9223372036854775807L;
        this.P1 = -9223372036854775807L;
        this.f1 = dVar.l ? new c7.a() : null;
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
}
