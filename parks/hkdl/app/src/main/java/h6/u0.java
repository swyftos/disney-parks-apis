package h6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.media3.exoplayer.h2;
import androidx.media3.exoplayer.i2;
import com.baidu.mapauto.auth.constant.ErrorCode;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class u0 extends q6.s implements f6.f0 {
    private final Context Y0;
    private final u.a Z0;
    private final v a1;
    private final q6.k b1;
    private int c1;
    private boolean d1;
    private boolean e1;
    private androidx.media3.common.a f1;
    private androidx.media3.common.a g1;
    private long h1;
    private boolean i1;
    private boolean j1;
    private boolean k1;
    private boolean l1;
    private int m1;
    private boolean n1;
    private long o1;

    private final class b implements v.d {
        private b() {
        }

        @Override // h6.v.d
        public void a(long j) {
            u0.this.l1 = true;
            u0.this.Z0.z(j);
        }

        @Override // h6.v.d
        public void b(v.a aVar) {
            u0.this.Z0.s(aVar);
        }

        @Override // h6.v.d
        public void c(Exception exc) {
            z5.v.d("MediaCodecAudioRenderer", "Audio sink error", exc);
            u0.this.Z0.r(exc);
        }

        @Override // h6.v.d
        public void d(v.a aVar) {
            u0.this.Z0.t(aVar);
        }

        @Override // h6.v.d
        public void e() {
            u0.this.k1 = true;
        }

        @Override // h6.v.d
        public void f(int i, long j, long j2) {
            u0.this.Z0.B(i, j, j2);
        }

        @Override // h6.v.d
        public void g() {
            u0.this.j0();
        }

        @Override // h6.v.d
        public void h() {
            h2.a aVarH1 = u0.this.h1();
            if (aVarH1 != null) {
                aVarH1.a();
            }
        }

        @Override // h6.v.d
        public void i() {
            u0.this.C2();
        }

        @Override // h6.v.d
        public void j() {
            h2.a aVarH1 = u0.this.h1();
            if (aVarH1 != null) {
                aVarH1.b();
            }
        }

        @Override // h6.v.d
        public void onAudioSessionIdChanged(int i) {
            if (Build.VERSION.SDK_INT >= 35 && u0.this.b1 != null) {
                u0.this.b1.e(i);
            }
            u0.this.Z0.q(i);
        }

        @Override // h6.v.d
        public void onSkipSilenceEnabledChanged(boolean z) {
            u0.this.Z0.A(z);
        }
    }

    public u0(Context context, q6.v vVar, boolean z, Handler handler, u uVar, v vVar2) {
        this(context, q6.m.b.b(context), vVar, z, handler, uVar, vVar2);
    }

    private static List<q6.p> A2(q6.v vVar, androidx.media3.common.a aVar, boolean z, v vVar2) throws q6.a0.c {
        q6.p pVarP;
        if (aVar.o == null) {
            return com.google.common.collect.j0.w();
        }
        return (!vVar2.a(aVar) || (pVarP = q6.a0.p()) == null) ? q6.a0.m(vVar, aVar, z, false) : com.google.common.collect.j0.x(pVarP);
    }

    private void D2(int i) {
        q6.k kVar;
        this.a1.s(i);
        if (Build.VERSION.SDK_INT < 35 || (kVar = this.b1) == null) {
            return;
        }
        kVar.e(i);
    }

    private void E2() {
        q6.m mVarQ0 = Q0();
        if (mVarQ0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.m1));
            mVarQ0.a(bundle);
        }
    }

    private void F2() {
        long jX = this.a1.x(isEnded());
        if (jX != Long.MIN_VALUE) {
            if (!this.i1) {
                jX = Math.max(this.h1, jX);
            }
            this.h1 = jX;
            this.i1 = false;
        }
    }

    private static boolean u2(String str) {
        return false;
    }

    private static boolean v2(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    private static boolean w2() {
        return false;
    }

    private int x2(androidx.media3.common.a aVar) {
        d dVarQ = this.a1.q(aVar);
        if (!dVarQ.a) {
            return 0;
        }
        int i = dVarQ.b ? 1536 : 512;
        return dVarQ.c ? i | 2048 : i;
    }

    private int y2(q6.p pVar, androidx.media3.common.a aVar) {
        "OMX.google.raw.decoder".equals(pVar.a);
        return aVar.p;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s
    protected f6.d A1(f6.d0 d0Var) throws x5.x {
        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.p.s(d0Var.b);
        this.f1 = aVar;
        f6.d dVarA1 = super.A1(d0Var);
        this.Z0.y(aVar, dVarA1);
        return dVarA1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s
    protected void B1(androidx.media3.common.a aVar, MediaFormat mediaFormat) throws x5.x {
        int iK0;
        int i;
        androidx.media3.common.a aVar2 = this.g1;
        int[] iArrA = null;
        if (aVar2 != null) {
            aVar = aVar2;
        } else if (Q0() != null) {
            com.google.common.base.p.s(mediaFormat);
            if ("audio/raw".equals(aVar.o)) {
                iK0 = aVar.I;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iK0 = mediaFormat.getInteger("pcm-encoding");
            } else {
                iK0 = mediaFormat.containsKey("v-bits-per-sample") ? z5.t0.k0(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            }
            androidx.media3.common.a aVarP = new androidx.media3.common.a.b().y0("audio/raw").s0(iK0).d0(aVar.J).e0(aVar.K).r0(aVar.l).Z(aVar.m).j0(aVar.a).l0(aVar.b).m0(aVar.c).n0(aVar.d).A0(aVar.e).w0(aVar.f).T(mediaFormat.getInteger("channel-count")).z0(mediaFormat.getInteger("sample-rate")).P();
            if (this.d1 && aVarP.G == 6 && (i = aVar.G) < 6) {
                iArrA = new int[i];
                for (int i2 = 0; i2 < aVar.G; i2++) {
                    iArrA[i2] = i2;
                }
            } else if (this.e1) {
                iArrA = e7.x0.a(aVarP.G);
            }
            aVar = aVarP;
        }
        try {
            if (!o1() || U().a == 0) {
                this.a1.i(0);
            } else {
                this.a1.i(U().a);
            }
            this.a1.l(aVar, 0, iArrA);
        } catch (v.b e) {
            throw R(e, e.a, 5001);
        }
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat B2(androidx.media3.common.a aVar, String str, int i, float f) {
        Pair pairU;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", aVar.G);
        mediaFormat.setInteger("sample-rate", aVar.H);
        z5.y.e(mediaFormat, aVar.r);
        z5.y.d(mediaFormat, "max-input-size", i);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f && !w2()) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if ("audio/ac4".equals(aVar.o) && (pairU = z5.j.u(aVar)) != null) {
            z5.y.d(mediaFormat, "profile", ((Integer) pairU.first).intValue());
            z5.y.d(mediaFormat, MapBundleKey.MapObjKey.OBJ_LEVEL, ((Integer) pairU.second).intValue());
        }
        int i2 = Build.VERSION.SDK_INT;
        if (this.a1.o(z5.t0.m0(4, aVar.G, aVar.H)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i2 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.m1));
        }
        u0(mediaFormat);
        return mediaFormat;
    }

    @Override // q6.s
    protected void C1(long j) {
        this.a1.y(j);
    }

    protected void C2() {
        this.i1 = true;
    }

    @Override // q6.s
    protected void E1() {
        super.E1();
        this.a1.z();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s
    protected boolean H1(long j, long j2, q6.m mVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, androidx.media3.common.a aVar) throws x5.x {
        com.google.common.base.p.s(byteBuffer);
        this.o1 = -9223372036854775807L;
        if (this.g1 != null && (i2 & 2) != 0) {
            ((q6.m) com.google.common.base.p.s(mVar)).k(i, false);
            return true;
        }
        if (z) {
            if (mVar != null) {
                mVar.k(i, false);
            }
            this.N0.f += i3;
            this.a1.z();
            return true;
        }
        try {
            if (!this.a1.v(byteBuffer, j3, i3)) {
                this.o1 = j3;
                return false;
            }
            if (mVar != null) {
                mVar.k(i, false);
            }
            this.N0.e += i3;
            return true;
        } catch (v.c e) {
            throw S(e, this.f1, e.b, (!o1() || U().a == 0) ? 5001 : 5004);
        } catch (v.f e2) {
            throw S(e2, aVar, e2.b, (!o1() || U().a == 0) ? 5002 : 5003);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s
    protected void M1() throws x5.x {
        try {
            this.a1.w();
            if (Z0() != -9223372036854775807L) {
                this.o1 = Z0();
            }
        } catch (v.f e) {
            throw S(e, e.c, e.b, o1() ? 5003 : 5002);
        }
    }

    @Override // q6.s
    protected float U0(float f, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int iMax = -1;
        for (androidx.media3.common.a aVar2 : aVarArr) {
            int i = aVar2.H;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @Override // q6.s
    protected List<q6.p> W0(q6.v vVar, androidx.media3.common.a aVar, boolean z) throws q6.a0.c {
        return q6.a0.n(this.Y0, A2(vVar, aVar, z, this.a1), aVar);
    }

    @Override // q6.s
    protected long X0(long j, long j2, boolean z) {
        boolean z2 = this.a1.r() && this.o1 != -9223372036854775807L;
        if (!this.n1) {
            return (z2 || super.isEnded()) ? 1000000L : 10000L;
        }
        long jH = this.a1.h();
        if (this.l1 && z2 && jH != -9223372036854775807L) {
            return Math.max(10000L, (long) ((Math.min(jH, this.o1 - j) / (c() != null ? c().a : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    @Override // f6.f0
    public void b(x5.y yVar) {
        this.a1.b(yVar);
    }

    @Override // f6.f0
    public x5.y c() {
        return this.a1.c();
    }

    @Override // q6.s
    protected q6.m.a c1(q6.p pVar, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, float f) {
        this.c1 = z2(pVar, aVar, a0());
        this.d1 = u2(pVar.a);
        this.e1 = v2(pVar.a);
        MediaFormat mediaFormatB2 = B2(aVar, pVar.c, this.c1, f);
        this.g1 = (!"audio/raw".equals(pVar.b) || "audio/raw".equals(aVar.o)) ? null : aVar;
        return q6.m.a.a(pVar, mediaFormatB2, aVar, mediaCrypto, this.b1);
    }

    @Override // q6.s, androidx.media3.exoplayer.a
    protected void e0() {
        this.j1 = true;
        this.f1 = null;
        this.o1 = -9223372036854775807L;
        this.l1 = false;
        try {
            this.a1.flush();
            try {
                super.e0();
            } finally {
                this.Z0.w(this.N0);
            }
        } catch (Throwable th2) {
            try {
                super.e0();
                throw th2;
            } finally {
                this.Z0.w(this.N0);
            }
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s, androidx.media3.exoplayer.a
    protected void f0(boolean z, boolean z2) {
        super.f0(z, z2);
        this.Z0.x(this.N0);
        if (U().b) {
            this.a1.m();
        } else {
            this.a1.j();
        }
        this.a1.g(Z());
        this.a1.e(T());
    }

    @Override // q6.s
    protected boolean f2(androidx.media3.common.a aVar) {
        if (U().a != 0) {
            int iX2 = x2(aVar);
            if ((iX2 & 512) != 0) {
                if (U().a == 2 || (iX2 & BmLocated.HALF_TOP) != 0) {
                    return true;
                }
                if (aVar.J == 0 && aVar.K == 0) {
                    return true;
                }
            }
        }
        return this.a1.a(aVar);
    }

    @Override // q6.s
    protected int g2(q6.v vVar, androidx.media3.common.a aVar) throws q6.a0.c {
        int iX2;
        boolean z;
        if (!x5.v.o(aVar.o)) {
            return i2.H(0);
        }
        boolean z2 = true;
        boolean z3 = aVar.P != 0;
        boolean zH2 = q6.s.h2(aVar);
        int i = 8;
        if (!zH2 || (z3 && q6.a0.p() == null)) {
            iX2 = 0;
        } else {
            iX2 = x2(aVar);
            if (this.a1.a(aVar)) {
                return i2.g(4, 8, 32, iX2);
            }
        }
        if ((!"audio/raw".equals(aVar.o) || this.a1.a(aVar)) && this.a1.a(z5.t0.m0(2, aVar.G, aVar.H))) {
            List<q6.p> listA2 = A2(vVar, aVar, false, this.a1);
            if (listA2.isEmpty()) {
                return i2.H(1);
            }
            if (!zH2) {
                return i2.H(2);
            }
            q6.p pVar = listA2.get(0);
            boolean zQ = pVar.q(this.Y0, aVar);
            if (!zQ) {
                int i2 = 1;
                while (true) {
                    if (i2 >= listA2.size()) {
                        z = true;
                        z2 = zQ;
                        break;
                    }
                    q6.p pVar2 = listA2.get(i2);
                    if (pVar2.q(this.Y0, aVar)) {
                        z = false;
                        pVar = pVar2;
                        break;
                    }
                    i2++;
                }
            } else {
                z = true;
                z2 = zQ;
                break;
            }
            int i3 = z2 ? 4 : 3;
            if (z2 && pVar.t(aVar)) {
                i = 16;
            }
            return i2.q(i3, i, 32, pVar.h ? 64 : 0, z ? BmTrackAnimation.TRACK_MOVE_FORWARD : 0, iX2);
        }
        return i2.H(1);
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // f6.f0
    public long h() {
        if (getState() == 2) {
            F2();
        }
        return this.h1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s, androidx.media3.exoplayer.a
    protected void h0(long j, boolean z, boolean z2) throws x5.x {
        super.h0(j, z, z2);
        this.a1.flush();
        this.h1 = j;
        this.o1 = -9223372036854775807L;
        this.k1 = false;
        this.l1 = false;
        this.i1 = true;
    }

    @Override // androidx.media3.exoplayer.a
    protected void i0() {
        q6.k kVar;
        this.a1.release();
        if (Build.VERSION.SDK_INT < 35 || (kVar = this.b1) == null) {
            return;
        }
        kVar.c();
    }

    @Override // q6.s
    protected void i1(e6.f fVar) {
        androidx.media3.common.a aVar = fVar.b;
        if (aVar != null && Objects.equals(aVar.o, "audio/opus") && o1()) {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.common.base.p.s(fVar.g);
            int i = ((androidx.media3.common.a) com.google.common.base.p.s(fVar.b)).J;
            if (byteBuffer.remaining() == 8) {
                this.a1.f(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
            }
        }
    }

    @Override // q6.s, androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return super.isEnded() && this.a1.isEnded();
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        return this.a1.r();
    }

    @Override // f6.f0
    public boolean k() {
        boolean z = this.k1;
        this.k1 = false;
        return z;
    }

    @Override // q6.s, androidx.media3.exoplayer.a
    protected void k0() {
        this.k1 = false;
        this.l1 = false;
        this.o1 = -9223372036854775807L;
        try {
            super.k0();
        } finally {
            if (this.j1) {
                this.j1 = false;
                this.a1.reset();
            }
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // q6.s, androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void l(int i, Object obj) {
        if (i == 2) {
            this.a1.d(((Float) com.google.common.base.p.s(obj)).floatValue());
            return;
        }
        if (i == 3) {
            this.a1.n((x5.c) com.google.common.base.p.s((x5.c) obj));
            return;
        }
        if (i == 6) {
            this.a1.u((x5.d) com.google.common.base.p.s((x5.d) obj));
            return;
        }
        if (i == 12) {
            this.a1.setPreferredDevice((AudioDeviceInfo) obj);
            return;
        }
        if (i == 16) {
            this.m1 = ((Integer) com.google.common.base.p.s(obj)).intValue();
            E2();
            return;
        }
        if (i == 9) {
            this.a1.A(((Boolean) com.google.common.base.p.s(obj)).booleanValue());
            return;
        }
        if (i == 10) {
            D2(((Integer) com.google.common.base.p.s(obj)).intValue());
            return;
        }
        if (i == 19) {
            this.a1.k(((Integer) com.google.common.base.p.s(obj)).intValue());
        } else if (i != 20) {
            super.l(i, obj);
        } else {
            this.a1.t((f) com.google.common.base.p.s(obj));
        }
    }

    @Override // q6.s, androidx.media3.exoplayer.a
    protected void l0() {
        super.l0();
        this.a1.play();
        this.n1 = true;
    }

    @Override // q6.s, androidx.media3.exoplayer.a
    protected void m0() {
        F2();
        this.n1 = false;
        this.a1.pause();
        super.m0();
        this.l1 = false;
    }

    @Override // q6.s
    protected void w1(Exception exc) {
        z5.v.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.Z0.o(exc);
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.h2
    public f6.f0 x() {
        return this;
    }

    @Override // q6.s
    protected f6.d x0(q6.p pVar, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        f6.d dVarE = pVar.e(aVar, aVar2);
        int i = dVarE.e;
        if (p1(aVar2)) {
            i |= 32768;
        }
        if (y2(pVar, aVar2) > this.c1) {
            i |= 64;
        }
        int i2 = i;
        return new f6.d(pVar.a, aVar, aVar2, i2 != 0 ? 0 : dVarE.d, i2);
    }

    @Override // q6.s
    protected void x1(String str, q6.m.a aVar, long j, long j2) {
        this.Z0.u(str, j, j2);
    }

    @Override // q6.s
    protected void y1(androidx.media3.exoplayer.b bVar) {
        this.Z0.p(bVar);
    }

    @Override // q6.s
    protected void z1(String str) {
        this.Z0.v(str);
    }

    protected int z2(q6.p pVar, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int iY2 = y2(pVar, aVar);
        if (aVarArr.length == 1) {
            return iY2;
        }
        for (androidx.media3.common.a aVar2 : aVarArr) {
            if (pVar.e(aVar, aVar2).d != 0) {
                iY2 = Math.max(iY2, y2(pVar, aVar2));
            }
        }
        return iY2;
    }

    public u0(Context context, q6.m.b bVar, q6.v vVar, boolean z, Handler handler, u uVar, v vVar2) {
        this(context, bVar, vVar, z, handler, uVar, vVar2, Build.VERSION.SDK_INT >= 35 ? new q6.k() : null);
    }

    public u0(Context context, q6.m.b bVar, q6.v vVar, boolean z, Handler handler, u uVar, v vVar2, q6.k kVar) {
        super(context.getApplicationContext(), 1, bVar, vVar, z, 44100.0f);
        this.Y0 = context.getApplicationContext();
        this.a1 = vVar2;
        this.b1 = kVar;
        this.m1 = ErrorCode.CODE_UNKNOWN_ERROR;
        this.Z0 = new u.a(handler, uVar);
        this.o1 = -9223372036854775807L;
        vVar2.p(new b());
    }
}
