package androidx.media3.exoplayer.audio;

import K0.C0396c;
import K0.C0398e;
import K0.r;
import K0.y;
import K0.z;
import N0.C0574a;
import N0.G;
import N0.p;
import R0.o;
import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.p0;
import androidx.media3.exoplayer.q0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;
import p023e1.S;
import v5.t;

/* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l extends MediaCodecRenderer implements o {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private final Context f10502a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final e.a f10503b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final AudioSink f10504c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f10505d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private boolean f10506e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private boolean f10507f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private r f10508g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private r f10509h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f10510i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private boolean f10511j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private boolean f10512k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private boolean f10513l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private int f10514m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private boolean f10515n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private long f10516o1;

    /* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
    private static final class b {
        public static void a(AudioSink audioSink, Object obj) {
            audioSink.f((AudioDeviceInfo) obj);
        }
    }

    /* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
    private final class c implements AudioSink.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void a(long j5) {
            l.this.f10503b1.v(j5);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void b(AudioSink.a aVar) {
            l.this.f10503b1.o(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void c(AudioSink.a aVar) {
            l.this.f10503b1.p(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void d(boolean z4) {
            l.this.f10503b1.w(z4);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void e(Exception exc) {
            N0.m.d("MediaCodecAudioRenderer", "Audio sink error", exc);
            l.this.f10503b1.n(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void f() {
            l.this.f10513l1 = true;
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void g() {
            p0.a aVarD1 = l.this.d1();
            if (aVarD1 != null) {
                aVarD1.a();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void h(int i5, long j5, long j6) {
            l.this.f10503b1.x(i5, j5, j6);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void i() {
            l.this.j0();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void j() {
            l.this.o2();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void k() {
            p0.a aVarD1 = l.this.d1();
            if (aVarD1 != null) {
                aVarD1.b();
            }
        }
    }

    public l(Context context, androidx.media3.exoplayer.mediacodec.h.b bVar, androidx.media3.exoplayer.mediacodec.l lVar, boolean z4, Handler handler, e eVar, AudioSink audioSink) {
        super(1, bVar, lVar, z4, 44100.0f);
        this.f10502a1 = context.getApplicationContext();
        this.f10504c1 = audioSink;
        this.f10514m1 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        this.f10503b1 = new e.a(handler, eVar);
        this.f10516o1 = -9223372036854775807L;
        audioSink.i(new c());
    }

    private static boolean g2(String str) {
        if (G.f3052a >= 24 || !"OMX.SEC.aac.dec".equals(str) || !"samsung".equals(G.f3054c)) {
            return false;
        }
        String str2 = G.f3053b;
        return str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte");
    }

    private static boolean h2(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    private static boolean i2() {
        if (G.f3052a != 23) {
            return false;
        }
        String str = G.f3055d;
        return "ZTE B2017G".equals(str) || "AXON 7 mini".equals(str);
    }

    private int j2(r rVar) {
        d dVarR = this.f10504c1.r(rVar);
        if (!dVarR.f10426a) {
            return 0;
        }
        int i5 = dVarR.f10427b ? 1536 : 512;
        return dVarR.f10428c ? i5 | 2048 : i5;
    }

    private int k2(androidx.media3.exoplayer.mediacodec.j jVar, r rVar) {
        int i5;
        if (!"OMX.google.raw.decoder".equals(jVar.f10941a) || (i5 = G.f3052a) >= 24 || (i5 == 23 && G.G0(this.f10502a1))) {
            return rVar.f1909o;
        }
        return -1;
    }

    private static List<androidx.media3.exoplayer.mediacodec.j> m2(androidx.media3.exoplayer.mediacodec.l lVar, r rVar, boolean z4, AudioSink audioSink) throws MediaCodecUtil.DecoderQueryException {
        androidx.media3.exoplayer.mediacodec.j jVarX;
        if (rVar.f1908n == null) {
            return t.z();
        }
        return (!audioSink.b(rVar) || (jVarX = MediaCodecUtil.x()) == null) ? MediaCodecUtil.v(lVar, rVar, z4, false) : t.C(jVarX);
    }

    private void p2() {
        androidx.media3.exoplayer.mediacodec.h hVarQ0 = Q0();
        if (hVarQ0 != null && G.f3052a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f10514m1));
            hVarQ0.c(bundle);
        }
    }

    private void q2() {
        long jU = this.f10504c1.u(d());
        if (jU != Long.MIN_VALUE) {
            if (!this.f10511j1) {
                jU = Math.max(this.f10510i1, jU);
            }
            this.f10510i1 = jU;
            this.f10511j1 = false;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean D1(long j5, long j6, androidx.media3.exoplayer.mediacodec.h hVar, ByteBuffer byteBuffer, int i5, int i6, int i7, long j7, boolean z4, boolean z5, r rVar) throws ExoPlaybackException {
        C0574a.e(byteBuffer);
        this.f10516o1 = -9223372036854775807L;
        if (this.f10509h1 != null && (i6 & 2) != 0) {
            ((androidx.media3.exoplayer.mediacodec.h) C0574a.e(hVar)).o(i5, false);
            return true;
        }
        if (z4) {
            if (hVar != null) {
                hVar.o(i5, false);
            }
            this.f10834V0.f3789f += i7;
            this.f10504c1.w();
            return true;
        }
        try {
            if (!this.f10504c1.p(byteBuffer, j7, i7)) {
                this.f10516o1 = j7;
                return false;
            }
            if (hVar != null) {
                hVar.o(i5, false);
            }
            this.f10834V0.f3788e += i7;
            return true;
        } catch (AudioSink.InitializationException e5) {
            throw V(e5, this.f10508g1, e5.f10278b, (!k1() || X().f3816a == 0) ? 5001 : 5004);
        } catch (AudioSink.WriteException e6) {
            throw V(e6, rVar, e6.f10283b, (!k1() || X().f3816a == 0) ? 5002 : 5003);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void I1() throws ExoPlaybackException {
        try {
            this.f10504c1.q();
            if (Y0() != -9223372036854775807L) {
                this.f10516o1 = Y0();
            }
        } catch (AudioSink.WriteException e5) {
            throw V(e5, e5.f10284c, e5.f10283b, k1() ? 5003 : 5002);
        }
    }

    @Override // R0.o
    public long L() {
        if (getState() == 2) {
            q2();
        }
        return this.f10510i1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected float U0(float f5, r rVar, r[] rVarArr) {
        int iMax = -1;
        for (r rVar2 : rVarArr) {
            int i5 = rVar2.f1885C;
            if (i5 != -1) {
                iMax = Math.max(iMax, i5);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f5;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean V1(r rVar) {
        if (X().f3816a != 0) {
            int iJ2 = j2(rVar);
            if ((iJ2 & 512) != 0) {
                if (X().f3816a == 2 || (iJ2 & 1024) != 0) {
                    return true;
                }
                if (rVar.f1887E == 0 && rVar.f1888F == 0) {
                    return true;
                }
            }
        }
        return this.f10504c1.b(rVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected List<androidx.media3.exoplayer.mediacodec.j> W0(androidx.media3.exoplayer.mediacodec.l lVar, r rVar, boolean z4) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.w(m2(lVar, rVar, z4, this.f10504c1), rVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int W1(androidx.media3.exoplayer.mediacodec.l lVar, r rVar) throws MediaCodecUtil.DecoderQueryException {
        int i5;
        boolean z4;
        if (!y.l(rVar.f1908n)) {
            return q0.w(0);
        }
        int i6 = G.f3052a >= 21 ? 32 : 0;
        boolean z5 = true;
        boolean z6 = rVar.f1893K != 0;
        boolean zX1 = MediaCodecRenderer.X1(rVar);
        int i7 = 8;
        if (!zX1 || (z6 && MediaCodecUtil.x() == null)) {
            i5 = 0;
        } else {
            int iJ2 = j2(rVar);
            if (this.f10504c1.b(rVar)) {
                return q0.t(4, 8, i6, iJ2);
            }
            i5 = iJ2;
        }
        if ("audio/raw".equals(rVar.f1908n) && !this.f10504c1.b(rVar)) {
            return q0.w(1);
        }
        if (!this.f10504c1.b(G.e0(2, rVar.f1884B, rVar.f1885C))) {
            return q0.w(1);
        }
        List<androidx.media3.exoplayer.mediacodec.j> listM2 = m2(lVar, rVar, false, this.f10504c1);
        if (listM2.isEmpty()) {
            return q0.w(1);
        }
        if (!zX1) {
            return q0.w(2);
        }
        androidx.media3.exoplayer.mediacodec.j jVar = listM2.get(0);
        boolean zM = jVar.m(rVar);
        if (!zM) {
            int i8 = 1;
            while (true) {
                if (i8 >= listM2.size()) {
                    z4 = true;
                    z5 = zM;
                    break;
                }
                androidx.media3.exoplayer.mediacodec.j jVar2 = listM2.get(i8);
                if (jVar2.m(rVar)) {
                    z4 = false;
                    jVar = jVar2;
                    break;
                }
                i8++;
            }
        } else {
            z4 = true;
            z5 = zM;
            break;
        }
        int i9 = z5 ? 4 : 3;
        if (z5 && jVar.p(rVar)) {
            i7 = 16;
        }
        return q0.G(i9, i7, i6, jVar.f10948h ? 64 : 0, z4 ? 128 : 0, i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public long X0(boolean z4, long j5, long j6) {
        long j7 = this.f10516o1;
        if (j7 == -9223372036854775807L) {
            return super.X0(z4, j5, j6);
        }
        long jL0 = (long) (((j7 - j5) / (o() != null ? o().f2225a : 1.0f)) / 2.0f);
        if (this.f10515n1) {
            jL0 -= G.L0(W().c()) - j6;
        }
        return Math.max(10000L, jL0);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected androidx.media3.exoplayer.mediacodec.h.a Z0(androidx.media3.exoplayer.mediacodec.j jVar, r rVar, MediaCrypto mediaCrypto, float f5) {
        this.f10505d1 = l2(jVar, rVar, c0());
        this.f10506e1 = g2(jVar.f10941a);
        this.f10507f1 = h2(jVar.f10941a);
        MediaFormat mediaFormatN2 = n2(rVar, jVar.f10943c, this.f10505d1, f5);
        this.f10509h1 = (!"audio/raw".equals(jVar.f10942b) || "audio/raw".equals(rVar.f1908n)) ? null : rVar;
        return androidx.media3.exoplayer.mediacodec.h.a.a(jVar, mediaFormatN2, rVar, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.p0
    public boolean d() {
        return super.d() && this.f10504c1.d();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.p0
    public boolean e() {
        return this.f10504c1.g() || super.e();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void e0() {
        this.f10512k1 = true;
        this.f10508g1 = null;
        try {
            this.f10504c1.flush();
            try {
                super.e0();
            } finally {
                this.f10503b1.s(this.f10834V0);
            }
        } catch (Throwable th) {
            try {
                super.e0();
                throw th;
            } finally {
                this.f10503b1.s(this.f10834V0);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void e1(DecoderInputBuffer decoderInputBuffer) {
        r rVar;
        if (G.f3052a < 29 || (rVar = decoderInputBuffer.f9964b) == null || !Objects.equals(rVar.f1908n, "audio/opus") || !k1()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C0574a.e(decoderInputBuffer.f9969g);
        int i5 = ((r) C0574a.e(decoderInputBuffer.f9964b)).f1887E;
        if (byteBuffer.remaining() == 8) {
            this.f10504c1.s(i5, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void f0(boolean z4, boolean z5) throws ExoPlaybackException {
        super.f0(z4, z5);
        this.f10503b1.t(this.f10834V0);
        if (X().f3817b) {
            this.f10504c1.B();
        } else {
            this.f10504c1.k();
        }
        this.f10504c1.A(b0());
        this.f10504c1.t(W());
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void h0(long j5, boolean z4) throws ExoPlaybackException {
        super.h0(j5, z4);
        this.f10504c1.flush();
        this.f10510i1 = j5;
        this.f10513l1 = false;
        this.f10511j1 = true;
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void i0() {
        this.f10504c1.a();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void k0() {
        this.f10513l1 = false;
        try {
            super.k0();
        } finally {
            if (this.f10512k1) {
                this.f10512k1 = false;
                this.f10504c1.c();
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void l0() {
        super.l0();
        this.f10504c1.y();
        this.f10515n1 = true;
    }

    protected int l2(androidx.media3.exoplayer.mediacodec.j jVar, r rVar, r[] rVarArr) {
        int iK2 = k2(jVar, rVar);
        if (rVarArr.length == 1) {
            return iK2;
        }
        for (r rVar2 : rVarArr) {
            if (jVar.e(rVar, rVar2).f3799d != 0) {
                iK2 = Math.max(iK2, k2(jVar, rVar2));
            }
        }
        return iK2;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void m0() {
        q2();
        this.f10515n1 = false;
        this.f10504c1.m();
        super.m0();
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat n2(r rVar, String str, int i5, float f5) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", rVar.f1884B);
        mediaFormat.setInteger("sample-rate", rVar.f1885C);
        p.e(mediaFormat, rVar.f1911q);
        p.d(mediaFormat, "max-input-size", i5);
        int i6 = G.f3052a;
        if (i6 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f5 != -1.0f && !i2()) {
                mediaFormat.setFloat("operating-rate", f5);
            }
        }
        if (i6 <= 28 && "audio/ac4".equals(rVar.f1908n)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i6 >= 24 && this.f10504c1.C(G.e0(4, rVar.f1884B, rVar.f1885C)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i6 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i6 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f10514m1));
        }
        return mediaFormat;
    }

    @Override // R0.o
    public z o() {
        return this.f10504c1.o();
    }

    protected void o2() {
        this.f10511j1 = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void s1(Exception exc) {
        N0.m.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f10503b1.m(exc);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void t1(String str, androidx.media3.exoplayer.mediacodec.h.a aVar, long j5, long j6) {
        this.f10503b1.q(str, j5, j6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void u1(String str) {
        this.f10503b1.r(str);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected R0.c v0(androidx.media3.exoplayer.mediacodec.j jVar, r rVar, r rVar2) {
        R0.c cVarE = jVar.e(rVar, rVar2);
        int i5 = cVarE.f3800e;
        if (l1(rVar2)) {
            i5 |= 32768;
        }
        if (k2(jVar, rVar2) > this.f10505d1) {
            i5 |= 64;
        }
        int i6 = i5;
        return new R0.c(jVar.f10941a, rVar, rVar2, i6 != 0 ? 0 : cVarE.f3799d, i6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected R0.c v1(R0.m mVar) throws ExoPlaybackException {
        r rVar = (r) C0574a.e(mVar.f3814b);
        this.f10508g1 = rVar;
        R0.c cVarV1 = super.v1(mVar);
        this.f10503b1.u(rVar, cVarV1);
        return cVarV1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void w1(r rVar, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iD0;
        int i5;
        r rVar2 = this.f10509h1;
        int[] iArrA = null;
        if (rVar2 != null) {
            rVar = rVar2;
        } else if (Q0() != null) {
            C0574a.e(mediaFormat);
            if ("audio/raw".equals(rVar.f1908n)) {
                iD0 = rVar.f1886D;
            } else if (G.f3052a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iD0 = mediaFormat.containsKey("v-bits-per-sample") ? G.d0(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iD0 = mediaFormat.getInteger("pcm-encoding");
            }
            r rVarK = new r.b().o0("audio/raw").i0(iD0).V(rVar.f1887E).W(rVar.f1888F).h0(rVar.f1905k).T(rVar.f1906l).a0(rVar.f1895a).c0(rVar.f1896b).d0(rVar.f1897c).e0(rVar.f1898d).q0(rVar.f1899e).m0(rVar.f1900f).N(mediaFormat.getInteger("channel-count")).p0(mediaFormat.getInteger("sample-rate")).K();
            if (this.f10506e1 && rVarK.f1884B == 6 && (i5 = rVar.f1884B) < 6) {
                iArrA = new int[i5];
                for (int i6 = 0; i6 < rVar.f1884B; i6++) {
                    iArrA[i6] = i6;
                }
            } else if (this.f10507f1) {
                iArrA = S.a(rVarK.f1884B);
            }
            rVar = rVarK;
        }
        try {
            if (G.f3052a >= 29) {
                if (!k1() || X().f3816a == 0) {
                    this.f10504c1.j(0);
                } else {
                    this.f10504c1.j(X().f3816a);
                }
            }
            this.f10504c1.l(rVar, 0, iArrA);
        } catch (AudioSink.ConfigurationException e5) {
            throw U(e5, e5.f10276a, 5001);
        }
    }

    @Override // R0.o
    public boolean x() {
        boolean z4 = this.f10513l1;
        this.f10513l1 = false;
        return z4;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void x1(long j5) {
        this.f10504c1.v(j5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d, androidx.media3.exoplayer.n0.b
    public void y(int i5, Object obj) throws ExoPlaybackException {
        if (i5 == 2) {
            this.f10504c1.x(((Float) C0574a.e(obj)).floatValue());
            return;
        }
        if (i5 == 3) {
            this.f10504c1.n((C0396c) C0574a.e((C0396c) obj));
            return;
        }
        if (i5 == 6) {
            this.f10504c1.e((C0398e) C0574a.e((C0398e) obj));
            return;
        }
        if (i5 == 12) {
            if (G.f3052a >= 23) {
                b.a(this.f10504c1, obj);
            }
        } else if (i5 == 16) {
            this.f10514m1 = ((Integer) C0574a.e(obj)).intValue();
            p2();
        } else if (i5 == 9) {
            this.f10504c1.D(((Boolean) C0574a.e(obj)).booleanValue());
        } else if (i5 != 10) {
            super.y(i5, obj);
        } else {
            this.f10504c1.h(((Integer) C0574a.e(obj)).intValue());
        }
    }

    @Override // R0.o
    public void z(z zVar) {
        this.f10504c1.z(zVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void z1() {
        super.z1();
        this.f10504c1.w();
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d, androidx.media3.exoplayer.p0
    public o S() {
        return this;
    }
}
