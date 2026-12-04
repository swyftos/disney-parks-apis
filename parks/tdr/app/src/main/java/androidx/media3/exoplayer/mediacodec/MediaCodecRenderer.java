package androidx.media3.exoplayer.mediacodec;

import K0.C0400g;
import N0.C;
import N0.C0574a;
import N0.G;
import S0.u1;
import T0.A;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC0872d;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.p0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.H;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class MediaCodecRenderer extends AbstractC0872d {

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private static final byte[] f10801Z0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ArrayDeque<e> f10802A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f10803A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final A f10804B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private ByteBuffer f10805B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private K0.r f10806C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private boolean f10807C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private K0.r f10808D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private boolean f10809D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private DrmSession f10810E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean f10811E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private DrmSession f10812F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f10813F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p0.a f10814G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f10815G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private MediaCrypto f10816H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private boolean f10817H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f10818I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f10819I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f10820J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private int f10821J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f10822K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private boolean f10823L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private boolean f10824M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f10825N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private long f10826O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private long f10827P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private boolean f10828Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private boolean f10829R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f10830S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private boolean f10831T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private ExoPlaybackException f10832U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private float f10833V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    protected R0.b f10834V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private h f10835W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private e f10836W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private K0.r f10837X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private long f10838X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private MediaFormat f10839Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private boolean f10840Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f10841Z;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f10842i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ArrayDeque<j> f10843j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private DecoderInitializationException f10844k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private j f10845l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f10846m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f10847n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f10848o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f10849p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f10850q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h.b f10851r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f10852r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final l f10853s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f10854s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f10855t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f10856t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f10857u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f10858u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final DecoderInputBuffer f10859v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f10860v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final DecoderInputBuffer f10861w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f10862w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final DecoderInputBuffer f10863x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f10864x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final f f10865y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private long f10866y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final MediaCodec.BufferInfo f10867z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f10868z0;

    private static final class b {
        public static boolean a(h hVar, d dVar) {
            return hVar.e(dVar);
        }
    }

    private static final class c {
        public static void a(h.a aVar, u1 u1Var) {
            LogSessionId logSessionIdA = u1Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f10936b.setString("log-session-id", logSessionIdA.getStringId());
        }
    }

    private final class d implements h.c {
        private d() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.h.c
        public void a() {
            if (MediaCodecRenderer.this.f10814G != null) {
                MediaCodecRenderer.this.f10814G.b();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.h.c
        public void b() {
            if (MediaCodecRenderer.this.f10814G != null) {
                MediaCodecRenderer.this.f10814G.b();
            }
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f10875e = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f10876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final N0.A<K0.r> f10879d = new N0.A<>();

        public e(long j5, long j6, long j7) {
            this.f10876a = j5;
            this.f10877b = j6;
            this.f10878c = j7;
        }
    }

    public MediaCodecRenderer(int i5, h.b bVar, l lVar, boolean z4, float f5) {
        super(i5);
        this.f10851r = bVar;
        this.f10853s = (l) C0574a.e(lVar);
        this.f10855t = z4;
        this.f10857u = f5;
        this.f10859v = DecoderInputBuffer.w();
        this.f10861w = new DecoderInputBuffer(0);
        this.f10863x = new DecoderInputBuffer(2);
        f fVar = new f();
        this.f10865y = fVar;
        this.f10867z = new MediaCodec.BufferInfo();
        this.f10820J = 1.0f;
        this.f10833V = 1.0f;
        this.f10818I = -9223372036854775807L;
        this.f10802A = new ArrayDeque<>();
        this.f10836W0 = e.f10875e;
        fVar.t(0);
        fVar.f9966d.order(ByteOrder.nativeOrder());
        this.f10804B = new A();
        this.f10842i0 = -1.0f;
        this.f10846m0 = 0;
        this.f10819I0 = 0;
        this.f10868z0 = -1;
        this.f10803A0 = -1;
        this.f10866y0 = -9223372036854775807L;
        this.f10826O0 = -9223372036854775807L;
        this.f10827P0 = -9223372036854775807L;
        this.f10838X0 = -9223372036854775807L;
        this.f10821J0 = 0;
        this.f10822K0 = 0;
        this.f10834V0 = new R0.b();
    }

    private static boolean A0(String str) {
        return G.f3052a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean B0(j jVar) {
        String str = jVar.f10941a;
        int i5 = G.f3052a;
        if (i5 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i5 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(G.f3054c) && "AFTS".equals(G.f3055d) && jVar.f10947g;
        }
        return true;
    }

    private static boolean C0(String str) {
        if (G.f3052a == 19 && G.f3055d.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    @TargetApi(23)
    private void C1() throws ExoPlaybackException {
        int i5 = this.f10822K0;
        if (i5 == 1) {
            M0();
            return;
        }
        if (i5 == 2) {
            M0();
            Z1();
        } else if (i5 == 3) {
            G1();
        } else {
            this.f10829R0 = true;
            I1();
        }
    }

    private static boolean D0(String str) {
        return G.f3052a == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void E1() {
        this.f10825N0 = true;
        MediaFormat mediaFormatG = ((h) C0574a.e(this.f10835W)).g();
        if (this.f10846m0 != 0 && mediaFormatG.getInteger("width") == 32 && mediaFormatG.getInteger("height") == 32) {
            this.f10860v0 = true;
            return;
        }
        if (this.f10856t0) {
            mediaFormatG.setInteger("channel-count", 1);
        }
        this.f10839Y = mediaFormatG;
        this.f10841Z = true;
    }

    private void F0() {
        this.f10815G0 = false;
        this.f10865y.k();
        this.f10863x.k();
        this.f10813F0 = false;
        this.f10811E0 = false;
        this.f10804B.d();
    }

    private boolean F1(int i5) throws ExoPlaybackException {
        R0.m mVarY = Y();
        this.f10859v.k();
        int iP0 = p0(mVarY, this.f10859v, i5 | 4);
        if (iP0 == -5) {
            v1(mVarY);
            return true;
        }
        if (iP0 != -4 || !this.f10859v.n()) {
            return false;
        }
        this.f10828Q0 = true;
        C1();
        return false;
    }

    private boolean G0() {
        if (this.f10823L0) {
            this.f10821J0 = 1;
            if (this.f10848o0 || this.f10850q0) {
                this.f10822K0 = 3;
                return false;
            }
            this.f10822K0 = 1;
        }
        return true;
    }

    private void G1() throws ExoPlaybackException {
        H1();
        q1();
    }

    private void H0() throws ExoPlaybackException {
        if (!this.f10823L0) {
            G1();
        } else {
            this.f10821J0 = 1;
            this.f10822K0 = 3;
        }
    }

    @TargetApi(23)
    private boolean I0() throws ExoPlaybackException {
        if (this.f10823L0) {
            this.f10821J0 = 1;
            if (this.f10848o0 || this.f10850q0) {
                this.f10822K0 = 3;
                return false;
            }
            this.f10822K0 = 2;
        } else {
            Z1();
        }
        return true;
    }

    private boolean J0(long j5, long j6) throws ExoPlaybackException {
        boolean z4;
        boolean zD1;
        int iN;
        h hVar = (h) C0574a.e(this.f10835W);
        if (!f1()) {
            if (this.f10852r0 && this.f10824M0) {
                try {
                    iN = hVar.n(this.f10867z);
                } catch (IllegalStateException unused) {
                    C1();
                    if (this.f10829R0) {
                        H1();
                    }
                    return false;
                }
            } else {
                iN = hVar.n(this.f10867z);
            }
            if (iN < 0) {
                if (iN == -2) {
                    E1();
                    return true;
                }
                if (this.f10862w0 && (this.f10828Q0 || this.f10821J0 == 2)) {
                    C1();
                }
                return false;
            }
            if (this.f10860v0) {
                this.f10860v0 = false;
                hVar.o(iN, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f10867z;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                C1();
                return false;
            }
            this.f10803A0 = iN;
            ByteBuffer byteBufferP = hVar.p(iN);
            this.f10805B0 = byteBufferP;
            if (byteBufferP != null) {
                byteBufferP.position(this.f10867z.offset);
                ByteBuffer byteBuffer = this.f10805B0;
                MediaCodec.BufferInfo bufferInfo2 = this.f10867z;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f10854s0) {
                MediaCodec.BufferInfo bufferInfo3 = this.f10867z;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0 && this.f10826O0 != -9223372036854775807L) {
                    bufferInfo3.presentationTimeUs = this.f10827P0;
                }
            }
            this.f10807C0 = this.f10867z.presentationTimeUs < a0();
            long j7 = this.f10827P0;
            this.f10809D0 = j7 != -9223372036854775807L && j7 <= this.f10867z.presentationTimeUs;
            a2(this.f10867z.presentationTimeUs);
        }
        if (this.f10852r0 && this.f10824M0) {
            try {
                ByteBuffer byteBuffer2 = this.f10805B0;
                int i5 = this.f10803A0;
                MediaCodec.BufferInfo bufferInfo4 = this.f10867z;
                z4 = false;
                try {
                    zD1 = D1(j5, j6, hVar, byteBuffer2, i5, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f10807C0, this.f10809D0, (K0.r) C0574a.e(this.f10808D));
                } catch (IllegalStateException unused2) {
                    C1();
                    if (this.f10829R0) {
                        H1();
                    }
                    return z4;
                }
            } catch (IllegalStateException unused3) {
                z4 = false;
            }
        } else {
            z4 = false;
            ByteBuffer byteBuffer3 = this.f10805B0;
            int i6 = this.f10803A0;
            MediaCodec.BufferInfo bufferInfo5 = this.f10867z;
            zD1 = D1(j5, j6, hVar, byteBuffer3, i6, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f10807C0, this.f10809D0, (K0.r) C0574a.e(this.f10808D));
        }
        if (zD1) {
            y1(this.f10867z.presentationTimeUs);
            boolean z5 = (this.f10867z.flags & 4) != 0 ? true : z4;
            M1();
            if (!z5) {
                return true;
            }
            C1();
        }
        return z4;
    }

    private boolean K0(j jVar, K0.r rVar, DrmSession drmSession, DrmSession drmSession2) throws ExoPlaybackException {
        Q0.b bVarE;
        Q0.b bVarE2;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 != null && drmSession != null && (bVarE = drmSession2.e()) != null && (bVarE2 = drmSession.e()) != null && bVarE.getClass().equals(bVarE2.getClass())) {
            if (!(bVarE instanceof U0.l)) {
                return false;
            }
            if (!drmSession2.a().equals(drmSession.a()) || G.f3052a < 23) {
                return true;
            }
            UUID uuid = C0400g.f1801e;
            if (!uuid.equals(drmSession.a()) && !uuid.equals(drmSession2.a())) {
                return !jVar.f10947g && drmSession2.i((String) C0574a.e(rVar.f1908n));
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.media3.exoplayer.d, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.media3.exoplayer.d, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    private boolean L0() throws ExoPlaybackException {
        int i5;
        ?? r5 = this;
        if (r5.f10835W == null || (i5 = r5.f10821J0) == 2 || r5.f10828Q0) {
            return false;
        }
        if (i5 == 0 && r5.U1()) {
            r5.H0();
        }
        h hVar = (h) C0574a.e(r5.f10835W);
        if (r5.f10868z0 < 0) {
            int iM = hVar.m();
            r5.f10868z0 = iM;
            if (iM < 0) {
                return false;
            }
            r5.f10861w.f9966d = hVar.i(iM);
            r5.f10861w.k();
        }
        if (r5.f10821J0 == 1) {
            if (!r5.f10862w0) {
                r5.f10824M0 = true;
                hVar.b(r5.f10868z0, 0, 0, 0L, 4);
                r5.L1();
            }
            r5.f10821J0 = 2;
            return false;
        }
        if (r5.f10858u0) {
            r5.f10858u0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) C0574a.e(r5.f10861w.f9966d);
            byte[] bArr = f10801Z0;
            byteBuffer.put(bArr);
            hVar.b(r5.f10868z0, 0, bArr.length, 0L, 0);
            r5.L1();
            r5.f10823L0 = true;
            return true;
        }
        if (r5.f10819I0 == 1) {
            for (int i6 = 0; i6 < ((K0.r) C0574a.e(r5.f10837X)).f1911q.size(); i6++) {
                ((ByteBuffer) C0574a.e(r5.f10861w.f9966d)).put(r5.f10837X.f1911q.get(i6));
            }
            r5.f10819I0 = 2;
        }
        int iPosition = ((ByteBuffer) C0574a.e(r5.f10861w.f9966d)).position();
        R0.m mVarY = r5.Y();
        try {
            int iP0 = r5.p0(mVarY, r5.f10861w, 0);
            if (iP0 == -3) {
                if (r5.l()) {
                    r5.f10827P0 = r5.f10826O0;
                }
                return false;
            }
            if (iP0 == -5) {
                if (r5.f10819I0 == 2) {
                    r5.f10861w.k();
                    r5.f10819I0 = 1;
                }
                r5.v1(mVarY);
                return true;
            }
            if (r5.f10861w.n()) {
                r5.f10827P0 = r5.f10826O0;
                if (r5.f10819I0 == 2) {
                    r5.f10861w.k();
                    r5.f10819I0 = 1;
                }
                r5.f10828Q0 = true;
                if (!r5.f10823L0) {
                    r5.C1();
                    return false;
                }
                try {
                    if (!r5.f10862w0) {
                        r5.f10824M0 = true;
                        hVar.b(r5.f10868z0, 0, 0, 0L, 4);
                        r5.L1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e5) {
                    throw r5.U(e5, r5.f10806C, G.V(e5.getErrorCode()));
                }
            }
            if (!r5.f10823L0 && !r5.f10861w.p()) {
                r5.f10861w.k();
                if (r5.f10819I0 == 2) {
                    r5.f10819I0 = 1;
                }
                return true;
            }
            boolean zV = r5.f10861w.v();
            if (zV) {
                r5.f10861w.f9965c.b(iPosition);
            }
            if (r5.f10847n0 && !zV) {
                O0.d.b((ByteBuffer) C0574a.e(r5.f10861w.f9966d));
                if (((ByteBuffer) C0574a.e(r5.f10861w.f9966d)).position() == 0) {
                    return true;
                }
                r5.f10847n0 = false;
            }
            long j5 = r5.f10861w.f9968f;
            if (r5.f10830S0) {
                if (r5.f10802A.isEmpty()) {
                    r5.f10836W0.f10879d.a(j5, (K0.r) C0574a.e(r5.f10806C));
                } else {
                    r5.f10802A.peekLast().f10879d.a(j5, (K0.r) C0574a.e(r5.f10806C));
                }
                r5.f10830S0 = false;
            }
            r5.f10826O0 = Math.max(r5.f10826O0, j5);
            if (r5.l() || r5.f10861w.q()) {
                r5.f10827P0 = r5.f10826O0;
            }
            r5.f10861w.u();
            if (r5.f10861w.m()) {
                r5.e1(r5.f10861w);
            }
            r5.A1(r5.f10861w);
            int iR0 = r5.R0(r5.f10861w);
            try {
                if (zV) {
                    ((h) C0574a.e(hVar)).d(r5.f10868z0, 0, r5.f10861w.f9965c, j5, iR0);
                } else {
                    ((h) C0574a.e(hVar)).b(r5.f10868z0, 0, ((ByteBuffer) C0574a.e(r5.f10861w.f9966d)).limit(), j5, iR0);
                }
                r5.L1();
                r5.f10823L0 = true;
                r5.f10819I0 = 0;
                R0.b bVar = r5.f10834V0;
                r5 = bVar.f3786c + 1;
                bVar.f3786c = r5;
                return true;
            } catch (MediaCodec.CryptoException e6) {
                throw r5.U(e6, r5.f10806C, G.V(e6.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e7) {
            r5.s1(e7);
            r5.F1(0);
            r5.M0();
            return true;
        }
    }

    private void L1() {
        this.f10868z0 = -1;
        this.f10861w.f9966d = null;
    }

    private void M0() {
        try {
            ((h) C0574a.i(this.f10835W)).flush();
        } finally {
            J1();
        }
    }

    private void M1() {
        this.f10803A0 = -1;
        this.f10805B0 = null;
    }

    private void N1(DrmSession drmSession) {
        DrmSession.c(this.f10810E, drmSession);
        this.f10810E = drmSession;
    }

    private void O1(e eVar) {
        this.f10836W0 = eVar;
        long j5 = eVar.f10878c;
        if (j5 != -9223372036854775807L) {
            this.f10840Y0 = true;
            x1(j5);
        }
    }

    private List<j> P0(boolean z4) throws MediaCodecUtil.DecoderQueryException {
        K0.r rVar = (K0.r) C0574a.e(this.f10806C);
        List<j> listW0 = W0(this.f10853s, rVar, z4);
        if (!listW0.isEmpty() || !z4) {
            return listW0;
        }
        List<j> listW1 = W0(this.f10853s, rVar, false);
        if (!listW1.isEmpty()) {
            N0.m.h("MediaCodecRenderer", "Drm session requires secure decoder for " + rVar.f1908n + ", but no secure decoder available. Trying to proceed with " + listW1 + ".");
        }
        return listW1;
    }

    private void R1(DrmSession drmSession) {
        DrmSession.c(this.f10812F, drmSession);
        this.f10812F = drmSession;
    }

    private boolean S1(long j5) {
        return this.f10818I == -9223372036854775807L || W().c() - j5 < this.f10818I;
    }

    protected static boolean X1(K0.r rVar) {
        int i5 = rVar.f1893K;
        return i5 == 0 || i5 == 2;
    }

    private boolean Y1(K0.r rVar) throws ExoPlaybackException {
        if (G.f3052a >= 23 && this.f10835W != null && this.f10822K0 != 3 && getState() != 0) {
            float fU0 = U0(this.f10833V, (K0.r) C0574a.e(rVar), c0());
            float f5 = this.f10842i0;
            if (f5 == fU0) {
                return true;
            }
            if (fU0 == -1.0f) {
                H0();
                return false;
            }
            if (f5 == -1.0f && fU0 <= this.f10857u) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fU0);
            ((h) C0574a.e(this.f10835W)).c(bundle);
            this.f10842i0 = fU0;
        }
        return true;
    }

    private void Z1() throws ExoPlaybackException {
        Q0.b bVarE = ((DrmSession) C0574a.e(this.f10812F)).e();
        if (bVarE instanceof U0.l) {
            try {
                ((MediaCrypto) C0574a.e(this.f10816H)).setMediaDrmSession(((U0.l) bVarE).f4463b);
            } catch (MediaCryptoException e5) {
                throw U(e5, this.f10806C, 6006);
            }
        }
        N1(this.f10812F);
        this.f10821J0 = 0;
        this.f10822K0 = 0;
    }

    private boolean f1() {
        return this.f10803A0 >= 0;
    }

    private boolean g1() {
        if (!this.f10865y.G()) {
            return true;
        }
        long jA0 = a0();
        return m1(jA0, this.f10865y.D()) == m1(jA0, this.f10863x.f9968f);
    }

    private void h1(K0.r rVar) {
        F0();
        String str = rVar.f1908n;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f10865y.H(32);
        } else {
            this.f10865y.H(1);
        }
        this.f10811E0 = true;
    }

    private void i1(j jVar, MediaCrypto mediaCrypto) throws Exception {
        K0.r rVar = (K0.r) C0574a.e(this.f10806C);
        String str = jVar.f10941a;
        int i5 = G.f3052a;
        float fU0 = i5 < 23 ? -1.0f : U0(this.f10833V, rVar, c0());
        float f5 = fU0 > this.f10857u ? fU0 : -1.0f;
        B1(rVar);
        long jC = W().c();
        h.a aVarZ0 = Z0(jVar, rVar, mediaCrypto, f5);
        if (i5 >= 31) {
            c.a(aVarZ0, b0());
        }
        try {
            C.a("createCodec:" + str);
            h hVarA = this.f10851r.a(aVarZ0);
            this.f10835W = hVarA;
            this.f10864x0 = i5 >= 21 && b.a(hVarA, new d());
            C.b();
            long jC2 = W().c();
            if (!jVar.m(rVar)) {
                N0.m.h("MediaCodecRenderer", G.F("Format exceeds selected codec's capabilities [%s, %s]", K0.r.g(rVar), str));
            }
            this.f10845l0 = jVar;
            this.f10842i0 = f5;
            this.f10837X = rVar;
            this.f10846m0 = w0(str);
            this.f10847n0 = x0(str, (K0.r) C0574a.e(this.f10837X));
            this.f10848o0 = C0(str);
            this.f10849p0 = D0(str);
            this.f10850q0 = z0(str);
            this.f10852r0 = A0(str);
            this.f10854s0 = y0(str);
            this.f10856t0 = false;
            this.f10862w0 = B0(jVar) || T0();
            if (((h) C0574a.e(this.f10835W)).k()) {
                this.f10817H0 = true;
                this.f10819I0 = 1;
                this.f10858u0 = this.f10846m0 != 0;
            }
            if (getState() == 2) {
                this.f10866y0 = W().c() + 1000;
            }
            this.f10834V0.f3784a++;
            t1(str, aVarZ0, jC2, jC2 - jC);
        } catch (Throwable th) {
            C.b();
            throw th;
        }
    }

    @RequiresNonNull({"this.codecDrmSession"})
    private boolean j1() throws ExoPlaybackException {
        C0574a.g(this.f10816H == null);
        DrmSession drmSession = this.f10810E;
        Q0.b bVarE = drmSession.e();
        if (U0.l.f4461d && (bVarE instanceof U0.l)) {
            int state = drmSession.getState();
            if (state == 1) {
                DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) C0574a.e(drmSession.d());
                throw U(drmSessionException, this.f10806C, drmSessionException.f10640a);
            }
            if (state != 4) {
                return false;
            }
        }
        if (bVarE == null) {
            return drmSession.d() != null;
        }
        if (bVarE instanceof U0.l) {
            U0.l lVar = (U0.l) bVarE;
            try {
                this.f10816H = new MediaCrypto(lVar.f4462a, lVar.f4463b);
            } catch (MediaCryptoException e5) {
                throw U(e5, this.f10806C, 6006);
            }
        }
        return true;
    }

    private boolean m1(long j5, long j6) {
        if (j6 >= j5) {
            return false;
        }
        K0.r rVar = this.f10808D;
        return (rVar != null && Objects.equals(rVar.f1908n, "audio/opus") && H.g(j5, j6)) ? false : true;
    }

    private static boolean n1(IllegalStateException illegalStateException) {
        if (G.f3052a >= 21 && o1(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private static boolean o1(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    private static boolean p1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    private void r1(MediaCrypto mediaCrypto, boolean z4) throws DecoderInitializationException {
        K0.r rVar = (K0.r) C0574a.e(this.f10806C);
        if (this.f10843j0 == null) {
            try {
                List<j> listP0 = P0(z4);
                ArrayDeque<j> arrayDeque = new ArrayDeque<>();
                this.f10843j0 = arrayDeque;
                if (this.f10855t) {
                    arrayDeque.addAll(listP0);
                } else if (!listP0.isEmpty()) {
                    this.f10843j0.add(listP0.get(0));
                }
                this.f10844k0 = null;
            } catch (MediaCodecUtil.DecoderQueryException e5) {
                throw new DecoderInitializationException(rVar, e5, z4, -49998);
            }
        }
        if (this.f10843j0.isEmpty()) {
            throw new DecoderInitializationException(rVar, (Throwable) null, z4, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) C0574a.e(this.f10843j0);
        while (this.f10835W == null) {
            j jVar = (j) C0574a.e((j) arrayDeque2.peekFirst());
            if (!T1(jVar)) {
                return;
            }
            try {
                i1(jVar, mediaCrypto);
            } catch (Exception e6) {
                N0.m.i("MediaCodecRenderer", "Failed to initialize decoder: " + jVar, e6);
                arrayDeque2.removeFirst();
                DecoderInitializationException decoderInitializationException = new DecoderInitializationException(rVar, e6, z4, jVar);
                s1(decoderInitializationException);
                if (this.f10844k0 == null) {
                    this.f10844k0 = decoderInitializationException;
                } else {
                    this.f10844k0 = this.f10844k0.c(decoderInitializationException);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f10844k0;
                }
            }
        }
        this.f10843j0 = null;
    }

    private void t0() throws ExoPlaybackException {
        C0574a.g(!this.f10828Q0);
        R0.m mVarY = Y();
        this.f10863x.k();
        do {
            this.f10863x.k();
            int iP0 = p0(mVarY, this.f10863x, 0);
            if (iP0 == -5) {
                v1(mVarY);
                return;
            }
            if (iP0 == -4) {
                if (!this.f10863x.n()) {
                    this.f10826O0 = Math.max(this.f10826O0, this.f10863x.f9968f);
                    if (l() || this.f10861w.q()) {
                        this.f10827P0 = this.f10826O0;
                    }
                    if (this.f10830S0) {
                        K0.r rVar = (K0.r) C0574a.e(this.f10806C);
                        this.f10808D = rVar;
                        if (Objects.equals(rVar.f1908n, "audio/opus") && !this.f10808D.f1911q.isEmpty()) {
                            this.f10808D = ((K0.r) C0574a.e(this.f10808D)).a().V(H.f(this.f10808D.f1911q.get(0))).K();
                        }
                        w1(this.f10808D, null);
                        this.f10830S0 = false;
                    }
                    this.f10863x.u();
                    K0.r rVar2 = this.f10808D;
                    if (rVar2 != null && Objects.equals(rVar2.f1908n, "audio/opus")) {
                        if (this.f10863x.m()) {
                            DecoderInputBuffer decoderInputBuffer = this.f10863x;
                            decoderInputBuffer.f9964b = this.f10808D;
                            e1(decoderInputBuffer);
                        }
                        if (H.g(a0(), this.f10863x.f9968f)) {
                            this.f10804B.a(this.f10863x, ((K0.r) C0574a.e(this.f10808D)).f1911q);
                        }
                    }
                    if (!g1()) {
                        break;
                    }
                } else {
                    this.f10828Q0 = true;
                    this.f10827P0 = this.f10826O0;
                    return;
                }
            } else {
                if (iP0 != -3) {
                    throw new IllegalStateException();
                }
                if (l()) {
                    this.f10827P0 = this.f10826O0;
                    return;
                }
                return;
            }
        } while (this.f10865y.y(this.f10863x));
        this.f10813F0 = true;
    }

    private boolean u0(long j5, long j6) throws ExoPlaybackException {
        boolean z4;
        C0574a.g(!this.f10829R0);
        if (this.f10865y.G()) {
            f fVar = this.f10865y;
            z4 = false;
            if (!D1(j5, j6, null, fVar.f9966d, this.f10803A0, 0, fVar.E(), this.f10865y.C(), m1(a0(), this.f10865y.D()), this.f10865y.n(), (K0.r) C0574a.e(this.f10808D))) {
                return false;
            }
            y1(this.f10865y.D());
            this.f10865y.k();
        } else {
            z4 = false;
        }
        if (this.f10828Q0) {
            this.f10829R0 = true;
            return z4;
        }
        if (this.f10813F0) {
            C0574a.g(this.f10865y.y(this.f10863x));
            this.f10813F0 = z4;
        }
        if (this.f10815G0) {
            if (this.f10865y.G()) {
                return true;
            }
            F0();
            this.f10815G0 = z4;
            q1();
            if (!this.f10811E0) {
                return z4;
            }
        }
        t0();
        if (this.f10865y.G()) {
            this.f10865y.u();
        }
        if (this.f10865y.G() || this.f10828Q0 || this.f10815G0) {
            return true;
        }
        return z4;
    }

    private int w0(String str) {
        int i5 = G.f3052a;
        if (i5 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = G.f3055d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i5 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = G.f3053b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private static boolean x0(String str, K0.r rVar) {
        return G.f3052a < 21 && rVar.f1911q.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private static boolean y0(String str) {
        if (G.f3052a >= 21 || !"OMX.SEC.mp3.dec".equals(str) || !"samsung".equals(G.f3054c)) {
            return false;
        }
        String str2 = G.f3053b;
        return str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01");
    }

    private static boolean z0(String str) {
        int i5 = G.f3052a;
        if (i5 <= 23 && "OMX.google.vorbis.decoder".equals(str)) {
            return true;
        }
        if (i5 != 19) {
            return false;
        }
        String str2 = G.f3053b;
        if ("hb2000".equals(str2) || "stvm8".equals(str2)) {
            return "OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str);
        }
        return false;
    }

    protected abstract boolean D1(long j5, long j6, h hVar, ByteBuffer byteBuffer, int i5, int i6, int i7, long j7, boolean z4, boolean z5, K0.r rVar) throws ExoPlaybackException;

    protected MediaCodecDecoderException E0(Throwable th, j jVar) {
        return new MediaCodecDecoderException(th, jVar);
    }

    @Override // androidx.media3.exoplayer.p0
    public final long H(long j5, long j6) {
        return X0(this.f10864x0, j5, j6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void H1() {
        try {
            h hVar = this.f10835W;
            if (hVar != null) {
                hVar.a();
                this.f10834V0.f3785b++;
                u1(((j) C0574a.e(this.f10845l0)).f10941a);
            }
            this.f10835W = null;
            try {
                MediaCrypto mediaCrypto = this.f10816H;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f10816H = null;
                N1(null);
                K1();
            }
        } catch (Throwable th) {
            this.f10835W = null;
            try {
                MediaCrypto mediaCrypto2 = this.f10816H;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f10816H = null;
                N1(null);
                K1();
            }
        }
    }

    protected void J1() {
        L1();
        M1();
        this.f10866y0 = -9223372036854775807L;
        this.f10824M0 = false;
        this.f10823L0 = false;
        this.f10858u0 = false;
        this.f10860v0 = false;
        this.f10807C0 = false;
        this.f10809D0 = false;
        this.f10826O0 = -9223372036854775807L;
        this.f10827P0 = -9223372036854775807L;
        this.f10838X0 = -9223372036854775807L;
        this.f10821J0 = 0;
        this.f10822K0 = 0;
        this.f10819I0 = this.f10817H0 ? 1 : 0;
    }

    protected void K1() {
        J1();
        this.f10832U0 = null;
        this.f10843j0 = null;
        this.f10845l0 = null;
        this.f10837X = null;
        this.f10839Y = null;
        this.f10841Z = false;
        this.f10825N0 = false;
        this.f10842i0 = -1.0f;
        this.f10846m0 = 0;
        this.f10847n0 = false;
        this.f10848o0 = false;
        this.f10849p0 = false;
        this.f10850q0 = false;
        this.f10852r0 = false;
        this.f10854s0 = false;
        this.f10856t0 = false;
        this.f10862w0 = false;
        this.f10864x0 = false;
        this.f10817H0 = false;
        this.f10819I0 = 0;
    }

    @Override // androidx.media3.exoplayer.p0
    public void M(float f5, float f6) throws ExoPlaybackException {
        this.f10820J = f5;
        this.f10833V = f6;
        Y1(this.f10837X);
    }

    protected final boolean N0() throws ExoPlaybackException {
        boolean zO0 = O0();
        if (zO0) {
            q1();
        }
        return zO0;
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d, androidx.media3.exoplayer.q0
    public final int O() {
        return 8;
    }

    protected boolean O0() {
        if (this.f10835W == null) {
            return false;
        }
        int i5 = this.f10822K0;
        if (i5 == 3 || this.f10848o0 || ((this.f10849p0 && !this.f10825N0) || (this.f10850q0 && this.f10824M0))) {
            H1();
            return true;
        }
        if (i5 == 2) {
            int i6 = G.f3052a;
            C0574a.g(i6 >= 23);
            if (i6 >= 23) {
                try {
                    Z1();
                } catch (ExoPlaybackException e5) {
                    N0.m.i("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e5);
                    H1();
                    return true;
                }
            }
        }
        M0();
        return false;
    }

    protected final void P1() {
        this.f10831T0 = true;
    }

    protected final h Q0() {
        return this.f10835W;
    }

    protected final void Q1(ExoPlaybackException exoPlaybackException) {
        this.f10832U0 = exoPlaybackException;
    }

    protected int R0(DecoderInputBuffer decoderInputBuffer) {
        return 0;
    }

    protected final j S0() {
        return this.f10845l0;
    }

    protected boolean T0() {
        return false;
    }

    protected boolean T1(j jVar) {
        return true;
    }

    protected abstract float U0(float f5, K0.r rVar, K0.r[] rVarArr);

    protected boolean U1() {
        return false;
    }

    protected final MediaFormat V0() {
        return this.f10839Y;
    }

    protected boolean V1(K0.r rVar) {
        return false;
    }

    protected abstract List<j> W0(l lVar, K0.r rVar, boolean z4) throws MediaCodecUtil.DecoderQueryException;

    protected abstract int W1(l lVar, K0.r rVar) throws MediaCodecUtil.DecoderQueryException;

    protected long X0(boolean z4, long j5, long j6) {
        return super.H(j5, j6);
    }

    protected long Y0() {
        return this.f10827P0;
    }

    protected abstract h.a Z0(j jVar, K0.r rVar, MediaCrypto mediaCrypto, float f5);

    protected final long a1() {
        return this.f10836W0.f10878c;
    }

    protected final void a2(long j5) throws ExoPlaybackException {
        K0.r rVarJ = this.f10836W0.f10879d.j(j5);
        if (rVarJ == null && this.f10840Y0 && this.f10839Y != null) {
            rVarJ = this.f10836W0.f10879d.i();
        }
        if (rVarJ != null) {
            this.f10808D = rVarJ;
        } else if (!this.f10841Z || this.f10808D == null) {
            return;
        }
        w1((K0.r) C0574a.e(this.f10808D), this.f10839Y);
        this.f10841Z = false;
        this.f10840Y0 = false;
    }

    @Override // androidx.media3.exoplayer.q0
    public final int b(K0.r rVar) throws ExoPlaybackException {
        try {
            return W1(this.f10853s, rVar);
        } catch (MediaCodecUtil.DecoderQueryException e5) {
            throw U(e5, rVar, 4002);
        }
    }

    protected final long b1() {
        return this.f10836W0.f10877b;
    }

    protected float c1() {
        return this.f10820J;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return this.f10829R0;
    }

    protected final p0.a d1() {
        return this.f10814G;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        if (this.f10806C == null) {
            return false;
        }
        if (d0() || f1()) {
            return true;
        }
        return this.f10866y0 != -9223372036854775807L && W().c() < this.f10866y0;
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void e0() {
        this.f10806C = null;
        O1(e.f10875e);
        this.f10802A.clear();
        O0();
    }

    protected abstract void e1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException;

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void f0(boolean z4, boolean z5) throws ExoPlaybackException {
        this.f10834V0 = new R0.b();
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void h0(long j5, boolean z4) throws ExoPlaybackException {
        this.f10828Q0 = false;
        this.f10829R0 = false;
        this.f10831T0 = false;
        if (this.f10811E0) {
            this.f10865y.k();
            this.f10863x.k();
            this.f10813F0 = false;
            this.f10804B.d();
        } else {
            N0();
        }
        if (this.f10836W0.f10879d.l() > 0) {
            this.f10830S0 = true;
        }
        this.f10836W0.f10879d.c();
        this.f10802A.clear();
    }

    @Override // androidx.media3.exoplayer.p0
    public void i(long j5, long j6) throws ExoPlaybackException {
        boolean z4 = false;
        if (this.f10831T0) {
            this.f10831T0 = false;
            C1();
        }
        ExoPlaybackException exoPlaybackException = this.f10832U0;
        if (exoPlaybackException != null) {
            this.f10832U0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f10829R0) {
                I1();
                return;
            }
            if (this.f10806C != null || F1(2)) {
                q1();
                if (this.f10811E0) {
                    C.a("bypassRender");
                    while (u0(j5, j6)) {
                    }
                    C.b();
                } else if (this.f10835W != null) {
                    long jC = W().c();
                    C.a("drainAndFeed");
                    while (J0(j5, j6) && S1(jC)) {
                    }
                    while (L0() && S1(jC)) {
                    }
                    C.b();
                } else {
                    this.f10834V0.f3787d += r0(j5);
                    F1(1);
                }
                this.f10834V0.c();
            }
        } catch (IllegalStateException e5) {
            if (!n1(e5)) {
                throw e5;
            }
            s1(e5);
            if (G.f3052a >= 21 && p1(e5)) {
                z4 = true;
            }
            if (z4) {
                H1();
            }
            MediaCodecDecoderException mediaCodecDecoderExceptionE0 = E0(e5, S0());
            throw V(mediaCodecDecoderExceptionE0, this.f10806C, z4, mediaCodecDecoderExceptionE0.f10800c == 1101 ? 4006 : 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void k0() {
        try {
            F0();
            H1();
        } finally {
            R1(null);
        }
    }

    protected final boolean k1() {
        return this.f10811E0;
    }

    protected final boolean l1(K0.r rVar) {
        return this.f10812F == null && V1(rVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // androidx.media3.exoplayer.AbstractC0872d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n0(K0.r[] rVarArr, long j5, long j6, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
        if (this.f10836W0.f10878c == -9223372036854775807L) {
            O1(new e(-9223372036854775807L, j5, j6));
            return;
        }
        if (this.f10802A.isEmpty()) {
            long j7 = this.f10826O0;
            if (j7 != -9223372036854775807L) {
                long j8 = this.f10838X0;
                if (j8 != -9223372036854775807L) {
                }
            }
            O1(new e(-9223372036854775807L, j5, j6));
            if (this.f10836W0.f10878c != -9223372036854775807L) {
                z1();
                return;
            }
            return;
        }
        this.f10802A.add(new e(this.f10826O0, j5, j6));
    }

    protected final void q1() throws ExoPlaybackException {
        K0.r rVar;
        if (this.f10835W != null || this.f10811E0 || (rVar = this.f10806C) == null) {
            return;
        }
        if (l1(rVar)) {
            h1(rVar);
            return;
        }
        N1(this.f10812F);
        if (this.f10810E == null || j1()) {
            try {
                DrmSession drmSession = this.f10810E;
                r1(this.f10816H, drmSession != null && drmSession.i((String) C0574a.i(rVar.f1908n)));
            } catch (DecoderInitializationException e5) {
                throw U(e5, rVar, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f10816H;
        if (mediaCrypto == null || this.f10835W != null) {
            return;
        }
        mediaCrypto.release();
        this.f10816H = null;
    }

    protected abstract void s1(Exception exc);

    protected abstract void t1(String str, h.a aVar, long j5, long j6);

    protected abstract void u1(String str);

    protected abstract R0.c v0(j jVar, K0.r rVar, K0.r rVar2);

    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    protected R0.c v1(R0.m mVar) throws ExoPlaybackException {
        int i5;
        boolean z4 = true;
        this.f10830S0 = true;
        K0.r rVarK = (K0.r) C0574a.e(mVar.f3814b);
        String str = rVarK.f1908n;
        if (str == null) {
            throw U(new IllegalArgumentException("Sample MIME type is null."), rVarK, 4005);
        }
        if (Objects.equals(str, "video/av01") && !rVarK.f1911q.isEmpty()) {
            rVarK = rVarK.a().b0(null).K();
        }
        K0.r rVar = rVarK;
        R1(mVar.f3813a);
        this.f10806C = rVar;
        if (this.f10811E0) {
            this.f10815G0 = true;
            return null;
        }
        h hVar = this.f10835W;
        if (hVar == null) {
            this.f10843j0 = null;
            q1();
            return null;
        }
        j jVar = (j) C0574a.e(this.f10845l0);
        K0.r rVar2 = (K0.r) C0574a.e(this.f10837X);
        if (K0(jVar, rVar, this.f10810E, this.f10812F)) {
            H0();
            return new R0.c(jVar.f10941a, rVar2, rVar, 0, 128);
        }
        boolean z5 = this.f10812F != this.f10810E;
        C0574a.g(!z5 || G.f3052a >= 23);
        R0.c cVarV0 = v0(jVar, rVar2, rVar);
        int i6 = cVarV0.f3799d;
        if (i6 != 0) {
            i5 = 16;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        throw new IllegalStateException();
                    }
                    if (Y1(rVar)) {
                        this.f10837X = rVar;
                        if (z5 && !I0()) {
                            i5 = 2;
                        }
                    }
                } else if (Y1(rVar)) {
                    this.f10817H0 = true;
                    this.f10819I0 = 1;
                    int i7 = this.f10846m0;
                    if (i7 != 2 && (i7 != 1 || rVar.f1914t != rVar2.f1914t || rVar.f1915u != rVar2.f1915u)) {
                        z4 = false;
                    }
                    this.f10858u0 = z4;
                    this.f10837X = rVar;
                    if (z5 && !I0()) {
                        i5 = 2;
                    }
                }
            } else if (Y1(rVar)) {
                this.f10837X = rVar;
                if (!z5 ? !G0() : !I0()) {
                    i5 = 2;
                }
            }
            return (cVarV0.f3799d != 0 || (this.f10835W == hVar && this.f10822K0 != 3)) ? cVarV0 : new R0.c(jVar.f10941a, rVar2, rVar, 0, i5);
        }
        H0();
        i5 = 0;
        if (cVarV0.f3799d != 0) {
        }
    }

    protected abstract void w1(K0.r rVar, MediaFormat mediaFormat) throws ExoPlaybackException;

    @Override // androidx.media3.exoplayer.AbstractC0872d, androidx.media3.exoplayer.n0.b
    public void y(int i5, Object obj) throws ExoPlaybackException {
        if (i5 == 11) {
            this.f10814G = (p0.a) obj;
        } else {
            super.y(i5, obj);
        }
    }

    protected void y1(long j5) {
        this.f10838X0 = j5;
        while (!this.f10802A.isEmpty() && j5 >= this.f10802A.peek().f10876a) {
            O1((e) C0574a.e(this.f10802A.poll()));
            z1();
        }
    }

    public static class DecoderInitializationException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final j f10871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f10872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final DecoderInitializationException f10873e;

        public DecoderInitializationException(K0.r rVar, Throwable th, boolean z4, int i5) {
            this("Decoder init failed: [" + i5 + "], " + rVar, th, rVar.f1908n, z4, null, b(i5), null);
        }

        private static String b(int i5) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i5 < 0 ? "neg_" : "") + Math.abs(i5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DecoderInitializationException c(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.f10869a, this.f10870b, this.f10871c, this.f10872d, decoderInitializationException);
        }

        private static String d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public DecoderInitializationException(K0.r rVar, Throwable th, boolean z4, j jVar) {
            this("Decoder init failed: " + jVar.f10941a + ", " + rVar, th, rVar.f1908n, z4, jVar, G.f3052a >= 21 ? d(th) : null, null);
        }

        private DecoderInitializationException(String str, Throwable th, String str2, boolean z4, j jVar, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.f10869a = str2;
            this.f10870b = z4;
            this.f10871c = jVar;
            this.f10872d = str3;
            this.f10873e = decoderInitializationException;
        }
    }

    protected void I1() throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void l0() {
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void m0() {
    }

    protected void z1() {
    }

    protected void A1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    protected void B1(K0.r rVar) throws ExoPlaybackException {
    }

    protected void x1(long j5) {
    }
}
