package n6;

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
import androidx.recyclerview.widget.RecyclerView;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class t0 extends u6.s implements l6.y {
    private final Context Y0;
    private final u.a Z0;
    private final v a1;
    private final u6.k b1;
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

        @Override // n6.v.d
        public void a(v.a aVar) {
            t0.this.Z0.t(aVar);
        }

        @Override // n6.v.d
        public void b(v.a aVar) {
            t0.this.Z0.s(aVar);
        }

        @Override // n6.v.d
        public void c() {
            t0.this.k1 = true;
        }

        @Override // n6.v.d
        public void d() {
            t0.this.P();
        }

        @Override // n6.v.d
        public void e() {
            h2.a aVarN0 = t0.this.N0();
            if (aVarN0 != null) {
                aVarN0.a();
            }
        }

        @Override // n6.v.d
        public void onAudioSessionIdChanged(int i) {
            if (Build.VERSION.SDK_INT >= 35 && t0.this.b1 != null) {
                t0.this.b1.e(i);
            }
            t0.this.Z0.q(i);
        }

        @Override // n6.v.d
        public void onAudioSinkError(Exception exc) {
            h6.t.d("MediaCodecAudioRenderer", "Audio sink error", exc);
            t0.this.Z0.r(exc);
        }

        @Override // n6.v.d
        public void onOffloadBufferEmptying() {
            h2.a aVarN0 = t0.this.N0();
            if (aVarN0 != null) {
                aVarN0.onWakeup();
            }
        }

        @Override // n6.v.d
        public void onPositionAdvancing(long j) {
            t0.this.l1 = true;
            t0.this.Z0.z(j);
        }

        @Override // n6.v.d
        public void onPositionDiscontinuity() {
            t0.this.i2();
        }

        @Override // n6.v.d
        public void onSkipSilenceEnabledChanged(boolean z) {
            t0.this.Z0.A(z);
        }

        @Override // n6.v.d
        public void onUnderrun(int i, long j, long j2) {
            t0.this.Z0.B(i, j, j2);
        }
    }

    public t0(Context context, u6.m.b bVar, u6.v vVar, boolean z, Handler handler, u uVar, v vVar2) {
        this(context, bVar, vVar, z, handler, uVar, vVar2, Build.VERSION.SDK_INT >= 35 ? new u6.k() : null);
    }

    private static boolean a2(String str) {
        return false;
    }

    private static boolean b2(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    private static boolean c2() {
        return false;
    }

    private int d2(androidx.media3.common.a aVar) {
        d dVarM = this.a1.m(aVar);
        if (!dVarM.a) {
            return 0;
        }
        int i = dVarM.b ? 1536 : 512;
        return dVarM.c ? i | RecyclerView.n.FLAG_MOVED : i;
    }

    private int e2(u6.p pVar, androidx.media3.common.a aVar) {
        "OMX.google.raw.decoder".equals(pVar.a);
        return aVar.p;
    }

    private static List<u6.p> g2(u6.v vVar, androidx.media3.common.a aVar, boolean z, v vVar2) throws u6.a0.c {
        u6.p pVarP;
        if (aVar.o == null) {
            return com.google.common.collect.v0.y();
        }
        return (!vVar2.a(aVar) || (pVarP = u6.a0.p()) == null) ? u6.a0.m(vVar, aVar, z, false) : com.google.common.collect.v0.z(pVarP);
    }

    private void j2(int i) {
        u6.k kVar;
        this.a1.setAudioSessionId(i);
        if (Build.VERSION.SDK_INT < 35 || (kVar = this.b1) == null) {
            return;
        }
        kVar.e(i);
    }

    private void k2() {
        u6.m mVarW0 = w0();
        if (mVarW0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.m1));
            mVarW0.setParameters(bundle);
        }
    }

    private void l2() {
        long currentPositionUs = this.a1.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.i1) {
                currentPositionUs = Math.max(this.h1, currentPositionUs);
            }
            this.h1 = currentPositionUs;
            this.i1 = false;
        }
    }

    @Override // u6.s
    protected float A0(float f, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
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

    @Override // u6.s
    protected List<u6.p> C0(u6.v vVar, androidx.media3.common.a aVar, boolean z) throws u6.a0.c {
        return u6.a0.n(this.Y0, g2(vVar, aVar, z, this.a1), aVar);
    }

    @Override // u6.s
    protected long D0(long j, long j2, boolean z) {
        boolean z2 = this.a1.hasPendingData() && this.o1 != -9223372036854775807L;
        if (!this.n1) {
            if (z2 || super.isEnded()) {
                return 1000000L;
            }
            return ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT;
        }
        long jF = this.a1.f();
        if (this.l1 && z2 && jF != -9223372036854775807L) {
            return Math.max(ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT, (long) ((Math.min(jF, this.o1 - j) / (getPlaybackParameters() != null ? getPlaybackParameters().a : 1.0f)) / 2.0f));
        }
        return ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT;
    }

    @Override // u6.s
    protected u6.m.a I0(u6.p pVar, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, float f) {
        this.c1 = f2(pVar, aVar, G());
        this.d1 = a2(pVar.a);
        this.e1 = b2(pVar.a);
        MediaFormat mediaFormatH2 = h2(aVar, pVar.c, this.c1, f);
        this.g1 = (!"audio/raw".equals(pVar.b) || "audio/raw".equals(aVar.o)) ? null : aVar;
        return u6.m.a.a(pVar, mediaFormatH2, aVar, mediaCrypto, this.b1);
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void K() {
        this.j1 = true;
        this.f1 = null;
        this.o1 = -9223372036854775807L;
        this.l1 = false;
        try {
            this.a1.flush();
            try {
                super.K();
            } finally {
                this.Z0.w(this.N0);
            }
        } catch (Throwable th2) {
            try {
                super.K();
                throw th2;
            } finally {
                this.Z0.w(this.N0);
            }
        }
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void L(boolean z, boolean z2) throws androidx.media3.exoplayer.m {
        super.L(z, z2);
        this.Z0.x(this.N0);
        if (A().b) {
            this.a1.enableTunnelingV21();
        } else {
            this.a1.disableTunneling();
        }
        this.a1.c(F());
        this.a1.d(z());
    }

    @Override // u6.s
    protected boolean L1(androidx.media3.common.a aVar) {
        if (A().a != 0) {
            int iD2 = d2(aVar);
            if ((iD2 & 512) != 0) {
                if (A().a == 2 || (iD2 & 1024) != 0) {
                    return true;
                }
                if (aVar.J == 0 && aVar.K == 0) {
                    return true;
                }
            }
        }
        return this.a1.a(aVar);
    }

    @Override // u6.s
    protected int M1(u6.v vVar, androidx.media3.common.a aVar) throws u6.a0.c {
        int iD2;
        boolean z;
        if (!e6.v.o(aVar.o)) {
            return i2.create(0);
        }
        boolean z2 = true;
        boolean z3 = aVar.P != 0;
        boolean zN1 = u6.s.N1(aVar);
        int i = 8;
        if (!zN1 || (z3 && u6.a0.p() == null)) {
            iD2 = 0;
        } else {
            iD2 = d2(aVar);
            if (this.a1.a(aVar)) {
                return i2.c(4, 8, 32, iD2);
            }
        }
        if ((!"audio/raw".equals(aVar.o) || this.a1.a(aVar)) && this.a1.a(h6.q0.m0(2, aVar.G, aVar.H))) {
            List<u6.p> listG2 = g2(vVar, aVar, false, this.a1);
            if (listG2.isEmpty()) {
                return i2.create(1);
            }
            if (!zN1) {
                return i2.create(2);
            }
            u6.p pVar = listG2.get(0);
            boolean zQ = pVar.q(this.Y0, aVar);
            if (!zQ) {
                int i2 = 1;
                while (true) {
                    if (i2 >= listG2.size()) {
                        z = true;
                        z2 = zQ;
                        break;
                    }
                    u6.p pVar2 = listG2.get(i2);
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
            return i2.g(i3, i, 32, pVar.h ? 64 : 0, z ? 128 : 0, iD2);
        }
        return i2.create(1);
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void N(long j, boolean z, boolean z2) throws androidx.media3.exoplayer.m {
        super.N(j, z, z2);
        this.a1.flush();
        this.h1 = j;
        this.o1 = -9223372036854775807L;
        this.k1 = false;
        this.l1 = false;
        this.i1 = true;
    }

    @Override // androidx.media3.exoplayer.a
    protected void O() {
        u6.k kVar;
        this.a1.release();
        if (Build.VERSION.SDK_INT < 35 || (kVar = this.b1) == null) {
            return;
        }
        kVar.c();
    }

    @Override // u6.s
    protected void O0(k6.f fVar) {
        androidx.media3.common.a aVar = fVar.b;
        if (aVar != null && Objects.equals(aVar.o, "audio/opus") && U0()) {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.common.base.s.s(fVar.g);
            int i = ((androidx.media3.common.a) com.google.common.base.s.s(fVar.b)).J;
            if (byteBuffer.remaining() == 8) {
                this.a1.e(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
            }
        }
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void Q() {
        this.k1 = false;
        this.l1 = false;
        this.o1 = -9223372036854775807L;
        try {
            super.Q();
        } finally {
            if (this.j1) {
                this.j1 = false;
                this.a1.reset();
            }
        }
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void R() {
        super.R();
        this.a1.play();
        this.n1 = true;
    }

    @Override // u6.s, androidx.media3.exoplayer.a
    protected void S() {
        l2();
        this.n1 = false;
        this.a1.pause();
        super.S();
        this.l1 = false;
    }

    @Override // l6.y
    public void b(e6.y yVar) {
        this.a1.b(yVar);
    }

    @Override // u6.s
    protected void c1(Exception exc) {
        h6.t.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.Z0.o(exc);
    }

    @Override // l6.y
    public boolean d() {
        boolean z = this.k1;
        this.k1 = false;
        return z;
    }

    @Override // u6.s
    protected l6.d d0(u6.p pVar, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        l6.d dVarE = pVar.e(aVar, aVar2);
        int i = dVarE.e;
        if (V0(aVar2)) {
            i |= 32768;
        }
        if (e2(pVar, aVar2) > this.c1) {
            i |= 64;
        }
        int i2 = i;
        return new l6.d(pVar.a, aVar, aVar2, i2 != 0 ? 0 : dVarE.d, i2);
    }

    @Override // u6.s
    protected void d1(String str, u6.m.a aVar, long j, long j2) {
        this.Z0.u(str, j, j2);
    }

    @Override // u6.s
    protected void e1(androidx.media3.exoplayer.b bVar) {
        this.Z0.p(bVar);
    }

    @Override // u6.s
    protected void f1(String str) {
        this.Z0.v(str);
    }

    protected int f2(u6.p pVar, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int iE2 = e2(pVar, aVar);
        if (aVarArr.length == 1) {
            return iE2;
        }
        for (androidx.media3.common.a aVar2 : aVarArr) {
            if (pVar.e(aVar, aVar2).d != 0) {
                iE2 = Math.max(iE2, e2(pVar, aVar2));
            }
        }
        return iE2;
    }

    @Override // u6.s
    protected l6.d g1(l6.w wVar) throws androidx.media3.exoplayer.m {
        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.s.s(wVar.b);
        this.f1 = aVar;
        l6.d dVarG1 = super.g1(wVar);
        this.Z0.y(aVar, dVarG1);
        return dVarG1;
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.h2
    public l6.y getMediaClock() {
        return this;
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // l6.y
    public e6.y getPlaybackParameters() {
        return this.a1.getPlaybackParameters();
    }

    @Override // l6.y
    public long getPositionUs() {
        if (getState() == 2) {
            l2();
        }
        return this.h1;
    }

    @Override // u6.s
    protected void h1(androidx.media3.common.a aVar, MediaFormat mediaFormat) throws androidx.media3.exoplayer.m {
        int iK0;
        int i;
        androidx.media3.common.a aVar2 = this.g1;
        int[] iArrA = null;
        if (aVar2 != null) {
            aVar = aVar2;
        } else if (w0() != null) {
            com.google.common.base.s.s(mediaFormat);
            if ("audio/raw".equals(aVar.o)) {
                iK0 = aVar.I;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iK0 = mediaFormat.getInteger("pcm-encoding");
            } else {
                iK0 = mediaFormat.containsKey("v-bits-per-sample") ? h6.q0.k0(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            }
            androidx.media3.common.a aVarP = new androidx.media3.common.a.b().y0("audio/raw").s0(iK0).d0(aVar.J).e0(aVar.K).r0(aVar.l).Z(aVar.m).j0(aVar.a).l0(aVar.b).m0(aVar.c).n0(aVar.d).A0(aVar.e).w0(aVar.f).T(mediaFormat.getInteger("channel-count")).z0(mediaFormat.getInteger("sample-rate")).P();
            if (this.d1 && aVarP.G == 6 && (i = aVar.G) < 6) {
                iArrA = new int[i];
                for (int i2 = 0; i2 < aVar.G; i2++) {
                    iArrA[i2] = i2;
                }
            } else if (this.e1) {
                iArrA = j7.x0.a(aVarP.G);
            }
            aVar = aVarP;
        }
        try {
            if (!U0() || A().a == 0) {
                this.a1.g(0);
            } else {
                this.a1.g(A().a);
            }
            this.a1.j(aVar, 0, iArrA);
        } catch (v.b e) {
            throw x(e, e.a, 5001);
        }
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat h2(androidx.media3.common.a aVar, String str, int i, float f) {
        Pair<Integer, Integer> pairU;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", aVar.G);
        mediaFormat.setInteger("sample-rate", aVar.H);
        h6.w.e(mediaFormat, aVar.r);
        h6.w.d(mediaFormat, "max-input-size", i);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f && !c2()) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if ("audio/ac4".equals(aVar.o) && (pairU = h6.h.u(aVar)) != null) {
            h6.w.d(mediaFormat, "profile", ((Integer) pairU.first).intValue());
            h6.w.d(mediaFormat, "level", ((Integer) pairU.second).intValue());
        }
        int i2 = Build.VERSION.SDK_INT;
        if (this.a1.l(h6.q0.m0(4, aVar.G, aVar.H)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i2 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.m1));
        }
        a0(mediaFormat);
        return mediaFormat;
    }

    @Override // u6.s, androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void handleMessage(int i, Object obj) throws androidx.media3.exoplayer.m {
        if (i == 2) {
            this.a1.setVolume(((Float) com.google.common.base.s.s(obj)).floatValue());
            return;
        }
        if (i == 3) {
            this.a1.n((e6.c) com.google.common.base.s.s((e6.c) obj));
            return;
        }
        if (i == 6) {
            this.a1.h((e6.d) com.google.common.base.s.s((e6.d) obj));
            return;
        }
        if (i == 12) {
            this.a1.setPreferredDevice((AudioDeviceInfo) obj);
            return;
        }
        if (i == 16) {
            this.m1 = ((Integer) com.google.common.base.s.s(obj)).intValue();
            k2();
            return;
        }
        if (i == 9) {
            this.a1.setSkipSilenceEnabled(((Boolean) com.google.common.base.s.s(obj)).booleanValue());
            return;
        }
        if (i == 10) {
            j2(((Integer) com.google.common.base.s.s(obj)).intValue());
            return;
        }
        if (i == 19) {
            this.a1.i(((Integer) com.google.common.base.s.s(obj)).intValue());
        } else if (i != 20) {
            super.handleMessage(i, obj);
        } else {
            this.a1.k((f) com.google.common.base.s.s(obj));
        }
    }

    @Override // u6.s
    protected void i1(long j) {
        this.a1.p(j);
    }

    protected void i2() {
        this.i1 = true;
    }

    @Override // u6.s, androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return super.isEnded() && this.a1.isEnded();
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        return this.a1.hasPendingData();
    }

    @Override // u6.s
    protected void k1() {
        super.k1();
        this.a1.handleDiscontinuity();
    }

    @Override // u6.s
    protected boolean n1(long j, long j2, u6.m mVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, androidx.media3.common.a aVar) throws androidx.media3.exoplayer.m {
        com.google.common.base.s.s(byteBuffer);
        this.o1 = -9223372036854775807L;
        if (this.g1 != null && (i2 & 2) != 0) {
            ((u6.m) com.google.common.base.s.s(mVar)).releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            if (mVar != null) {
                mVar.releaseOutputBuffer(i, false);
            }
            this.N0.f += i3;
            this.a1.handleDiscontinuity();
            return true;
        }
        try {
            if (!this.a1.handleBuffer(byteBuffer, j3, i3)) {
                this.o1 = j3;
                return false;
            }
            if (mVar != null) {
                mVar.releaseOutputBuffer(i, false);
            }
            this.N0.e += i3;
            return true;
        } catch (v.c e) {
            throw y(e, this.f1, e.b, (!U0() || A().a == 0) ? 5001 : 5004);
        } catch (v.f e2) {
            throw y(e2, aVar, e2.b, (!U0() || A().a == 0) ? 5002 : 5003);
        }
    }

    @Override // u6.s
    protected void s1() throws androidx.media3.exoplayer.m {
        try {
            this.a1.playToEndOfStream();
            if (F0() != -9223372036854775807L) {
                this.o1 = F0();
            }
        } catch (v.f e) {
            throw y(e, e.c, e.b, U0() ? 5003 : 5002);
        }
    }

    public t0(Context context, u6.m.b bVar, u6.v vVar, boolean z, Handler handler, u uVar, v vVar2, u6.k kVar) {
        super(context.getApplicationContext(), 1, bVar, vVar, z, 44100.0f);
        this.Y0 = context.getApplicationContext();
        this.a1 = vVar2;
        this.b1 = kVar;
        this.m1 = -1000;
        this.Z0 = new u.a(handler, uVar);
        this.o1 = -9223372036854775807L;
        vVar2.o(new b());
    }
}
