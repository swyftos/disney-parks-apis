package androidx.media3.exoplayer.mediacodec;

import J0.C0888g;
import M0.C;
import M0.C1466a;
import M0.G;
import R0.u1;
import S0.A;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC2345d;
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
import p042d1.H;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class MediaCodecRenderer extends AbstractC2345d {

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private static final byte[] f20153Z0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ArrayDeque<e> f20154A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f20155A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final A f20156B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private ByteBuffer f20157B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private J0.r f20158C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private boolean f20159C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private J0.r f20160D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private boolean f20161D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private DrmSession f20162E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean f20163E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private DrmSession f20164F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f20165F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p0.a f20166G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f20167G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private MediaCrypto f20168H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private boolean f20169H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f20170I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f20171I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f20172J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private int f20173J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f20174K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private boolean f20175L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private boolean f20176M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f20177N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private long f20178O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private long f20179P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private boolean f20180Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private boolean f20181R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f20182S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private boolean f20183T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private ExoPlaybackException f20184U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private float f20185V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    protected Q0.b f20186V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private h f20187W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private e f20188W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private J0.r f20189X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private long f20190X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private MediaFormat f20191Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private boolean f20192Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f20193Z;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f20194i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ArrayDeque<j> f20195j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private DecoderInitializationException f20196k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private j f20197l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f20198m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f20199n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f20200o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f20201p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f20202q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h.b f20203r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f20204r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final l f20205s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f20206s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f20207t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f20208t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f20209u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f20210u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final DecoderInputBuffer f20211v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f20212v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final DecoderInputBuffer f20213w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f20214w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final DecoderInputBuffer f20215x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f20216x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final f f20217y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private long f20218y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final MediaCodec.BufferInfo f20219z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f20220z0;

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
            aVar.f20288b.setString("log-session-id", logSessionIdA.getStringId());
        }
    }

    private final class d implements h.c {
        private d() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.h.c
        public void a() {
            if (MediaCodecRenderer.this.f20166G != null) {
                MediaCodecRenderer.this.f20166G.b();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.h.c
        public void b() {
            if (MediaCodecRenderer.this.f20166G != null) {
                MediaCodecRenderer.this.f20166G.b();
            }
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f20227e = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f20229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f20230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final M0.A<J0.r> f20231d = new M0.A<>();

        public e(long j10, long j11, long j12) {
            this.f20228a = j10;
            this.f20229b = j11;
            this.f20230c = j12;
        }
    }

    public MediaCodecRenderer(int i10, h.b bVar, l lVar, boolean z10, float f10) {
        super(i10);
        this.f20203r = bVar;
        this.f20205s = (l) C1466a.e(lVar);
        this.f20207t = z10;
        this.f20209u = f10;
        this.f20211v = DecoderInputBuffer.w();
        this.f20213w = new DecoderInputBuffer(0);
        this.f20215x = new DecoderInputBuffer(2);
        f fVar = new f();
        this.f20217y = fVar;
        this.f20219z = new MediaCodec.BufferInfo();
        this.f20172J = 1.0f;
        this.f20185V = 1.0f;
        this.f20170I = -9223372036854775807L;
        this.f20154A = new ArrayDeque<>();
        this.f20188W0 = e.f20227e;
        fVar.t(0);
        fVar.f19318d.order(ByteOrder.nativeOrder());
        this.f20156B = new A();
        this.f20194i0 = -1.0f;
        this.f20198m0 = 0;
        this.f20171I0 = 0;
        this.f20220z0 = -1;
        this.f20155A0 = -1;
        this.f20218y0 = -9223372036854775807L;
        this.f20178O0 = -9223372036854775807L;
        this.f20179P0 = -9223372036854775807L;
        this.f20190X0 = -9223372036854775807L;
        this.f20173J0 = 0;
        this.f20174K0 = 0;
        this.f20186V0 = new Q0.b();
    }

    private static boolean A0(String str) {
        return G.f7399a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean B0(j jVar) {
        String str = jVar.f20293a;
        int i10 = G.f7399a;
        if (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i10 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(G.f7401c) && "AFTS".equals(G.f7402d) && jVar.f20299g;
        }
        return true;
    }

    private static boolean C0(String str) {
        if (G.f7399a == 19 && G.f7402d.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    @TargetApi(23)
    private void C1() throws ExoPlaybackException {
        int i10 = this.f20174K0;
        if (i10 == 1) {
            M0();
            return;
        }
        if (i10 == 2) {
            M0();
            Z1();
        } else if (i10 == 3) {
            G1();
        } else {
            this.f20181R0 = true;
            I1();
        }
    }

    private static boolean D0(String str) {
        return G.f7399a == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void E1() {
        this.f20177N0 = true;
        MediaFormat mediaFormatG = ((h) C1466a.e(this.f20187W)).g();
        if (this.f20198m0 != 0 && mediaFormatG.getInteger("width") == 32 && mediaFormatG.getInteger("height") == 32) {
            this.f20212v0 = true;
            return;
        }
        if (this.f20208t0) {
            mediaFormatG.setInteger("channel-count", 1);
        }
        this.f20191Y = mediaFormatG;
        this.f20193Z = true;
    }

    private void F0() {
        this.f20167G0 = false;
        this.f20217y.k();
        this.f20215x.k();
        this.f20165F0 = false;
        this.f20163E0 = false;
        this.f20156B.d();
    }

    private boolean F1(int i10) throws ExoPlaybackException {
        Q0.m mVarY = Y();
        this.f20211v.k();
        int iP0 = p0(mVarY, this.f20211v, i10 | 4);
        if (iP0 == -5) {
            v1(mVarY);
            return true;
        }
        if (iP0 != -4 || !this.f20211v.n()) {
            return false;
        }
        this.f20180Q0 = true;
        C1();
        return false;
    }

    private boolean G0() {
        if (this.f20175L0) {
            this.f20173J0 = 1;
            if (this.f20200o0 || this.f20202q0) {
                this.f20174K0 = 3;
                return false;
            }
            this.f20174K0 = 1;
        }
        return true;
    }

    private void G1() throws ExoPlaybackException {
        H1();
        q1();
    }

    private void H0() throws ExoPlaybackException {
        if (!this.f20175L0) {
            G1();
        } else {
            this.f20173J0 = 1;
            this.f20174K0 = 3;
        }
    }

    @TargetApi(23)
    private boolean I0() throws ExoPlaybackException {
        if (this.f20175L0) {
            this.f20173J0 = 1;
            if (this.f20200o0 || this.f20202q0) {
                this.f20174K0 = 3;
                return false;
            }
            this.f20174K0 = 2;
        } else {
            Z1();
        }
        return true;
    }

    private boolean J0(long j10, long j11) throws ExoPlaybackException {
        boolean z10;
        boolean zD1;
        int iN;
        h hVar = (h) C1466a.e(this.f20187W);
        if (!f1()) {
            if (this.f20204r0 && this.f20176M0) {
                try {
                    iN = hVar.n(this.f20219z);
                } catch (IllegalStateException unused) {
                    C1();
                    if (this.f20181R0) {
                        H1();
                    }
                    return false;
                }
            } else {
                iN = hVar.n(this.f20219z);
            }
            if (iN < 0) {
                if (iN == -2) {
                    E1();
                    return true;
                }
                if (this.f20214w0 && (this.f20180Q0 || this.f20173J0 == 2)) {
                    C1();
                }
                return false;
            }
            if (this.f20212v0) {
                this.f20212v0 = false;
                hVar.o(iN, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f20219z;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                C1();
                return false;
            }
            this.f20155A0 = iN;
            ByteBuffer byteBufferP = hVar.p(iN);
            this.f20157B0 = byteBufferP;
            if (byteBufferP != null) {
                byteBufferP.position(this.f20219z.offset);
                ByteBuffer byteBuffer = this.f20157B0;
                MediaCodec.BufferInfo bufferInfo2 = this.f20219z;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f20206s0) {
                MediaCodec.BufferInfo bufferInfo3 = this.f20219z;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0 && this.f20178O0 != -9223372036854775807L) {
                    bufferInfo3.presentationTimeUs = this.f20179P0;
                }
            }
            this.f20159C0 = this.f20219z.presentationTimeUs < a0();
            long j12 = this.f20179P0;
            this.f20161D0 = j12 != -9223372036854775807L && j12 <= this.f20219z.presentationTimeUs;
            a2(this.f20219z.presentationTimeUs);
        }
        if (this.f20204r0 && this.f20176M0) {
            try {
                ByteBuffer byteBuffer2 = this.f20157B0;
                int i10 = this.f20155A0;
                MediaCodec.BufferInfo bufferInfo4 = this.f20219z;
                z10 = false;
                try {
                    zD1 = D1(j10, j11, hVar, byteBuffer2, i10, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f20159C0, this.f20161D0, (J0.r) C1466a.e(this.f20160D));
                } catch (IllegalStateException unused2) {
                    C1();
                    if (this.f20181R0) {
                        H1();
                    }
                    return z10;
                }
            } catch (IllegalStateException unused3) {
                z10 = false;
            }
        } else {
            z10 = false;
            ByteBuffer byteBuffer3 = this.f20157B0;
            int i11 = this.f20155A0;
            MediaCodec.BufferInfo bufferInfo5 = this.f20219z;
            zD1 = D1(j10, j11, hVar, byteBuffer3, i11, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f20159C0, this.f20161D0, (J0.r) C1466a.e(this.f20160D));
        }
        if (zD1) {
            y1(this.f20219z.presentationTimeUs);
            boolean z11 = (this.f20219z.flags & 4) != 0 ? true : z10;
            M1();
            if (!z11) {
                return true;
            }
            C1();
        }
        return z10;
    }

    private boolean K0(j jVar, J0.r rVar, DrmSession drmSession, DrmSession drmSession2) throws ExoPlaybackException {
        P0.b bVarE;
        P0.b bVarE2;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 != null && drmSession != null && (bVarE = drmSession2.e()) != null && (bVarE2 = drmSession.e()) != null && bVarE.getClass().equals(bVarE2.getClass())) {
            if (!(bVarE instanceof T0.l)) {
                return false;
            }
            if (!drmSession2.a().equals(drmSession.a()) || G.f7399a < 23) {
                return true;
            }
            UUID uuid = C0888g.f3356e;
            if (!uuid.equals(drmSession.a()) && !uuid.equals(drmSession2.a())) {
                return !jVar.f20299g && drmSession2.i((String) C1466a.e(rVar.f3463n));
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.media3.exoplayer.d, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.media3.exoplayer.d, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    private boolean L0() throws ExoPlaybackException {
        int i10;
        ?? r10 = this;
        if (r10.f20187W == null || (i10 = r10.f20173J0) == 2 || r10.f20180Q0) {
            return false;
        }
        if (i10 == 0 && r10.U1()) {
            r10.H0();
        }
        h hVar = (h) C1466a.e(r10.f20187W);
        if (r10.f20220z0 < 0) {
            int iM = hVar.m();
            r10.f20220z0 = iM;
            if (iM < 0) {
                return false;
            }
            r10.f20213w.f19318d = hVar.i(iM);
            r10.f20213w.k();
        }
        if (r10.f20173J0 == 1) {
            if (!r10.f20214w0) {
                r10.f20176M0 = true;
                hVar.b(r10.f20220z0, 0, 0, 0L, 4);
                r10.L1();
            }
            r10.f20173J0 = 2;
            return false;
        }
        if (r10.f20210u0) {
            r10.f20210u0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) C1466a.e(r10.f20213w.f19318d);
            byte[] bArr = f20153Z0;
            byteBuffer.put(bArr);
            hVar.b(r10.f20220z0, 0, bArr.length, 0L, 0);
            r10.L1();
            r10.f20175L0 = true;
            return true;
        }
        if (r10.f20171I0 == 1) {
            for (int i11 = 0; i11 < ((J0.r) C1466a.e(r10.f20189X)).f3466q.size(); i11++) {
                ((ByteBuffer) C1466a.e(r10.f20213w.f19318d)).put(r10.f20189X.f3466q.get(i11));
            }
            r10.f20171I0 = 2;
        }
        int iPosition = ((ByteBuffer) C1466a.e(r10.f20213w.f19318d)).position();
        Q0.m mVarY = r10.Y();
        try {
            int iP0 = r10.p0(mVarY, r10.f20213w, 0);
            if (iP0 == -3) {
                if (r10.l()) {
                    r10.f20179P0 = r10.f20178O0;
                }
                return false;
            }
            if (iP0 == -5) {
                if (r10.f20171I0 == 2) {
                    r10.f20213w.k();
                    r10.f20171I0 = 1;
                }
                r10.v1(mVarY);
                return true;
            }
            if (r10.f20213w.n()) {
                r10.f20179P0 = r10.f20178O0;
                if (r10.f20171I0 == 2) {
                    r10.f20213w.k();
                    r10.f20171I0 = 1;
                }
                r10.f20180Q0 = true;
                if (!r10.f20175L0) {
                    r10.C1();
                    return false;
                }
                try {
                    if (!r10.f20214w0) {
                        r10.f20176M0 = true;
                        hVar.b(r10.f20220z0, 0, 0, 0L, 4);
                        r10.L1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e10) {
                    throw r10.U(e10, r10.f20158C, G.V(e10.getErrorCode()));
                }
            }
            if (!r10.f20175L0 && !r10.f20213w.p()) {
                r10.f20213w.k();
                if (r10.f20171I0 == 2) {
                    r10.f20171I0 = 1;
                }
                return true;
            }
            boolean zV = r10.f20213w.v();
            if (zV) {
                r10.f20213w.f19317c.b(iPosition);
            }
            if (r10.f20199n0 && !zV) {
                N0.d.b((ByteBuffer) C1466a.e(r10.f20213w.f19318d));
                if (((ByteBuffer) C1466a.e(r10.f20213w.f19318d)).position() == 0) {
                    return true;
                }
                r10.f20199n0 = false;
            }
            long j10 = r10.f20213w.f19320f;
            if (r10.f20182S0) {
                if (r10.f20154A.isEmpty()) {
                    r10.f20188W0.f20231d.a(j10, (J0.r) C1466a.e(r10.f20158C));
                } else {
                    r10.f20154A.peekLast().f20231d.a(j10, (J0.r) C1466a.e(r10.f20158C));
                }
                r10.f20182S0 = false;
            }
            r10.f20178O0 = Math.max(r10.f20178O0, j10);
            if (r10.l() || r10.f20213w.q()) {
                r10.f20179P0 = r10.f20178O0;
            }
            r10.f20213w.u();
            if (r10.f20213w.m()) {
                r10.e1(r10.f20213w);
            }
            r10.A1(r10.f20213w);
            int iR0 = r10.R0(r10.f20213w);
            try {
                if (zV) {
                    ((h) C1466a.e(hVar)).d(r10.f20220z0, 0, r10.f20213w.f19317c, j10, iR0);
                } else {
                    ((h) C1466a.e(hVar)).b(r10.f20220z0, 0, ((ByteBuffer) C1466a.e(r10.f20213w.f19318d)).limit(), j10, iR0);
                }
                r10.L1();
                r10.f20175L0 = true;
                r10.f20171I0 = 0;
                Q0.b bVar = r10.f20186V0;
                r10 = bVar.f9999c + 1;
                bVar.f9999c = r10;
                return true;
            } catch (MediaCodec.CryptoException e11) {
                throw r10.U(e11, r10.f20158C, G.V(e11.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e12) {
            r10.s1(e12);
            r10.F1(0);
            r10.M0();
            return true;
        }
    }

    private void L1() {
        this.f20220z0 = -1;
        this.f20213w.f19318d = null;
    }

    private void M0() {
        try {
            ((h) C1466a.i(this.f20187W)).flush();
        } finally {
            J1();
        }
    }

    private void M1() {
        this.f20155A0 = -1;
        this.f20157B0 = null;
    }

    private void N1(DrmSession drmSession) {
        DrmSession.c(this.f20162E, drmSession);
        this.f20162E = drmSession;
    }

    private void O1(e eVar) {
        this.f20188W0 = eVar;
        long j10 = eVar.f20230c;
        if (j10 != -9223372036854775807L) {
            this.f20192Y0 = true;
            x1(j10);
        }
    }

    private List<j> P0(boolean z10) throws MediaCodecUtil.DecoderQueryException {
        J0.r rVar = (J0.r) C1466a.e(this.f20158C);
        List<j> listW0 = W0(this.f20205s, rVar, z10);
        if (!listW0.isEmpty() || !z10) {
            return listW0;
        }
        List<j> listW1 = W0(this.f20205s, rVar, false);
        if (!listW1.isEmpty()) {
            M0.m.h("MediaCodecRenderer", "Drm session requires secure decoder for " + rVar.f3463n + ", but no secure decoder available. Trying to proceed with " + listW1 + ".");
        }
        return listW1;
    }

    private void R1(DrmSession drmSession) {
        DrmSession.c(this.f20164F, drmSession);
        this.f20164F = drmSession;
    }

    private boolean S1(long j10) {
        return this.f20170I == -9223372036854775807L || W().c() - j10 < this.f20170I;
    }

    protected static boolean X1(J0.r rVar) {
        int i10 = rVar.f3448K;
        return i10 == 0 || i10 == 2;
    }

    private boolean Y1(J0.r rVar) throws ExoPlaybackException {
        if (G.f7399a >= 23 && this.f20187W != null && this.f20174K0 != 3 && getState() != 0) {
            float fU0 = U0(this.f20185V, (J0.r) C1466a.e(rVar), c0());
            float f10 = this.f20194i0;
            if (f10 == fU0) {
                return true;
            }
            if (fU0 == -1.0f) {
                H0();
                return false;
            }
            if (f10 == -1.0f && fU0 <= this.f20209u) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fU0);
            ((h) C1466a.e(this.f20187W)).c(bundle);
            this.f20194i0 = fU0;
        }
        return true;
    }

    private void Z1() throws ExoPlaybackException {
        P0.b bVarE = ((DrmSession) C1466a.e(this.f20164F)).e();
        if (bVarE instanceof T0.l) {
            try {
                ((MediaCrypto) C1466a.e(this.f20168H)).setMediaDrmSession(((T0.l) bVarE).f11257b);
            } catch (MediaCryptoException e10) {
                throw U(e10, this.f20158C, 6006);
            }
        }
        N1(this.f20164F);
        this.f20173J0 = 0;
        this.f20174K0 = 0;
    }

    private boolean f1() {
        return this.f20155A0 >= 0;
    }

    private boolean g1() {
        if (!this.f20217y.G()) {
            return true;
        }
        long jA0 = a0();
        return m1(jA0, this.f20217y.D()) == m1(jA0, this.f20215x.f19320f);
    }

    private void h1(J0.r rVar) {
        F0();
        String str = rVar.f3463n;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f20217y.H(32);
        } else {
            this.f20217y.H(1);
        }
        this.f20163E0 = true;
    }

    private void i1(j jVar, MediaCrypto mediaCrypto) throws Exception {
        J0.r rVar = (J0.r) C1466a.e(this.f20158C);
        String str = jVar.f20293a;
        int i10 = G.f7399a;
        float fU0 = i10 < 23 ? -1.0f : U0(this.f20185V, rVar, c0());
        float f10 = fU0 > this.f20209u ? fU0 : -1.0f;
        B1(rVar);
        long jC = W().c();
        h.a aVarZ0 = Z0(jVar, rVar, mediaCrypto, f10);
        if (i10 >= 31) {
            c.a(aVarZ0, b0());
        }
        try {
            C.a("createCodec:" + str);
            h hVarA = this.f20203r.a(aVarZ0);
            this.f20187W = hVarA;
            this.f20216x0 = i10 >= 21 && b.a(hVarA, new d());
            C.b();
            long jC2 = W().c();
            if (!jVar.m(rVar)) {
                M0.m.h("MediaCodecRenderer", G.F("Format exceeds selected codec's capabilities [%s, %s]", J0.r.g(rVar), str));
            }
            this.f20197l0 = jVar;
            this.f20194i0 = f10;
            this.f20189X = rVar;
            this.f20198m0 = w0(str);
            this.f20199n0 = x0(str, (J0.r) C1466a.e(this.f20189X));
            this.f20200o0 = C0(str);
            this.f20201p0 = D0(str);
            this.f20202q0 = z0(str);
            this.f20204r0 = A0(str);
            this.f20206s0 = y0(str);
            this.f20208t0 = false;
            this.f20214w0 = B0(jVar) || T0();
            if (((h) C1466a.e(this.f20187W)).k()) {
                this.f20169H0 = true;
                this.f20171I0 = 1;
                this.f20210u0 = this.f20198m0 != 0;
            }
            if (getState() == 2) {
                this.f20218y0 = W().c() + 1000;
            }
            this.f20186V0.f9997a++;
            t1(str, aVarZ0, jC2, jC2 - jC);
        } catch (Throwable th) {
            C.b();
            throw th;
        }
    }

    @RequiresNonNull({"this.codecDrmSession"})
    private boolean j1() throws ExoPlaybackException {
        C1466a.g(this.f20168H == null);
        DrmSession drmSession = this.f20162E;
        P0.b bVarE = drmSession.e();
        if (T0.l.f11255d && (bVarE instanceof T0.l)) {
            int state = drmSession.getState();
            if (state == 1) {
                DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) C1466a.e(drmSession.d());
                throw U(drmSessionException, this.f20158C, drmSessionException.f19992a);
            }
            if (state != 4) {
                return false;
            }
        }
        if (bVarE == null) {
            return drmSession.d() != null;
        }
        if (bVarE instanceof T0.l) {
            T0.l lVar = (T0.l) bVarE;
            try {
                this.f20168H = new MediaCrypto(lVar.f11256a, lVar.f11257b);
            } catch (MediaCryptoException e10) {
                throw U(e10, this.f20158C, 6006);
            }
        }
        return true;
    }

    private boolean m1(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        J0.r rVar = this.f20160D;
        return (rVar != null && Objects.equals(rVar.f3463n, "audio/opus") && H.g(j10, j11)) ? false : true;
    }

    private static boolean n1(IllegalStateException illegalStateException) {
        if (G.f7399a >= 21 && o1(illegalStateException)) {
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

    private void r1(MediaCrypto mediaCrypto, boolean z10) throws DecoderInitializationException {
        J0.r rVar = (J0.r) C1466a.e(this.f20158C);
        if (this.f20195j0 == null) {
            try {
                List<j> listP0 = P0(z10);
                ArrayDeque<j> arrayDeque = new ArrayDeque<>();
                this.f20195j0 = arrayDeque;
                if (this.f20207t) {
                    arrayDeque.addAll(listP0);
                } else if (!listP0.isEmpty()) {
                    this.f20195j0.add(listP0.get(0));
                }
                this.f20196k0 = null;
            } catch (MediaCodecUtil.DecoderQueryException e10) {
                throw new DecoderInitializationException(rVar, e10, z10, -49998);
            }
        }
        if (this.f20195j0.isEmpty()) {
            throw new DecoderInitializationException(rVar, (Throwable) null, z10, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) C1466a.e(this.f20195j0);
        while (this.f20187W == null) {
            j jVar = (j) C1466a.e((j) arrayDeque2.peekFirst());
            if (!T1(jVar)) {
                return;
            }
            try {
                i1(jVar, mediaCrypto);
            } catch (Exception e11) {
                M0.m.i("MediaCodecRenderer", "Failed to initialize decoder: " + jVar, e11);
                arrayDeque2.removeFirst();
                DecoderInitializationException decoderInitializationException = new DecoderInitializationException(rVar, e11, z10, jVar);
                s1(decoderInitializationException);
                if (this.f20196k0 == null) {
                    this.f20196k0 = decoderInitializationException;
                } else {
                    this.f20196k0 = this.f20196k0.c(decoderInitializationException);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f20196k0;
                }
            }
        }
        this.f20195j0 = null;
    }

    private void t0() throws ExoPlaybackException {
        C1466a.g(!this.f20180Q0);
        Q0.m mVarY = Y();
        this.f20215x.k();
        do {
            this.f20215x.k();
            int iP0 = p0(mVarY, this.f20215x, 0);
            if (iP0 == -5) {
                v1(mVarY);
                return;
            }
            if (iP0 == -4) {
                if (!this.f20215x.n()) {
                    this.f20178O0 = Math.max(this.f20178O0, this.f20215x.f19320f);
                    if (l() || this.f20213w.q()) {
                        this.f20179P0 = this.f20178O0;
                    }
                    if (this.f20182S0) {
                        J0.r rVar = (J0.r) C1466a.e(this.f20158C);
                        this.f20160D = rVar;
                        if (Objects.equals(rVar.f3463n, "audio/opus") && !this.f20160D.f3466q.isEmpty()) {
                            this.f20160D = ((J0.r) C1466a.e(this.f20160D)).a().V(H.f(this.f20160D.f3466q.get(0))).K();
                        }
                        w1(this.f20160D, null);
                        this.f20182S0 = false;
                    }
                    this.f20215x.u();
                    J0.r rVar2 = this.f20160D;
                    if (rVar2 != null && Objects.equals(rVar2.f3463n, "audio/opus")) {
                        if (this.f20215x.m()) {
                            DecoderInputBuffer decoderInputBuffer = this.f20215x;
                            decoderInputBuffer.f19316b = this.f20160D;
                            e1(decoderInputBuffer);
                        }
                        if (H.g(a0(), this.f20215x.f19320f)) {
                            this.f20156B.a(this.f20215x, ((J0.r) C1466a.e(this.f20160D)).f3466q);
                        }
                    }
                    if (!g1()) {
                        break;
                    }
                } else {
                    this.f20180Q0 = true;
                    this.f20179P0 = this.f20178O0;
                    return;
                }
            } else {
                if (iP0 != -3) {
                    throw new IllegalStateException();
                }
                if (l()) {
                    this.f20179P0 = this.f20178O0;
                    return;
                }
                return;
            }
        } while (this.f20217y.y(this.f20215x));
        this.f20165F0 = true;
    }

    private boolean u0(long j10, long j11) throws ExoPlaybackException {
        boolean z10;
        C1466a.g(!this.f20181R0);
        if (this.f20217y.G()) {
            f fVar = this.f20217y;
            z10 = false;
            if (!D1(j10, j11, null, fVar.f19318d, this.f20155A0, 0, fVar.F(), this.f20217y.C(), m1(a0(), this.f20217y.D()), this.f20217y.n(), (J0.r) C1466a.e(this.f20160D))) {
                return false;
            }
            y1(this.f20217y.D());
            this.f20217y.k();
        } else {
            z10 = false;
        }
        if (this.f20180Q0) {
            this.f20181R0 = true;
            return z10;
        }
        if (this.f20165F0) {
            C1466a.g(this.f20217y.y(this.f20215x));
            this.f20165F0 = z10;
        }
        if (this.f20167G0) {
            if (this.f20217y.G()) {
                return true;
            }
            F0();
            this.f20167G0 = z10;
            q1();
            if (!this.f20163E0) {
                return z10;
            }
        }
        t0();
        if (this.f20217y.G()) {
            this.f20217y.u();
        }
        if (this.f20217y.G() || this.f20180Q0 || this.f20167G0) {
            return true;
        }
        return z10;
    }

    private int w0(String str) {
        int i10 = G.f7399a;
        if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = G.f7402d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i10 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = G.f7400b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private static boolean x0(String str, J0.r rVar) {
        return G.f7399a < 21 && rVar.f3466q.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private static boolean y0(String str) {
        if (G.f7399a >= 21 || !"OMX.SEC.mp3.dec".equals(str) || !"samsung".equals(G.f7401c)) {
            return false;
        }
        String str2 = G.f7400b;
        return str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01");
    }

    private static boolean z0(String str) {
        int i10 = G.f7399a;
        if (i10 <= 23 && "OMX.google.vorbis.decoder".equals(str)) {
            return true;
        }
        if (i10 != 19) {
            return false;
        }
        String str2 = G.f7400b;
        if ("hb2000".equals(str2) || "stvm8".equals(str2)) {
            return "OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d, androidx.media3.exoplayer.n0.b
    public void A(int i10, Object obj) throws ExoPlaybackException {
        if (i10 == 11) {
            this.f20166G = (p0.a) obj;
        } else {
            super.A(i10, obj);
        }
    }

    protected abstract boolean D1(long j10, long j11, h hVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, J0.r rVar) throws ExoPlaybackException;

    protected MediaCodecDecoderException E0(Throwable th, j jVar) {
        return new MediaCodecDecoderException(th, jVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void H1() {
        try {
            h hVar = this.f20187W;
            if (hVar != null) {
                hVar.a();
                this.f20186V0.f9998b++;
                u1(((j) C1466a.e(this.f20197l0)).f20293a);
            }
            this.f20187W = null;
            try {
                MediaCrypto mediaCrypto = this.f20168H;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f20168H = null;
                N1(null);
                K1();
            }
        } catch (Throwable th) {
            this.f20187W = null;
            try {
                MediaCrypto mediaCrypto2 = this.f20168H;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f20168H = null;
                N1(null);
                K1();
            }
        }
    }

    @Override // androidx.media3.exoplayer.p0
    public final long I(long j10, long j11) {
        return X0(this.f20216x0, j10, j11);
    }

    protected void J1() {
        L1();
        M1();
        this.f20218y0 = -9223372036854775807L;
        this.f20176M0 = false;
        this.f20175L0 = false;
        this.f20210u0 = false;
        this.f20212v0 = false;
        this.f20159C0 = false;
        this.f20161D0 = false;
        this.f20178O0 = -9223372036854775807L;
        this.f20179P0 = -9223372036854775807L;
        this.f20190X0 = -9223372036854775807L;
        this.f20173J0 = 0;
        this.f20174K0 = 0;
        this.f20171I0 = this.f20169H0 ? 1 : 0;
    }

    protected void K1() {
        J1();
        this.f20184U0 = null;
        this.f20195j0 = null;
        this.f20197l0 = null;
        this.f20189X = null;
        this.f20191Y = null;
        this.f20193Z = false;
        this.f20177N0 = false;
        this.f20194i0 = -1.0f;
        this.f20198m0 = 0;
        this.f20199n0 = false;
        this.f20200o0 = false;
        this.f20201p0 = false;
        this.f20202q0 = false;
        this.f20204r0 = false;
        this.f20206s0 = false;
        this.f20208t0 = false;
        this.f20214w0 = false;
        this.f20216x0 = false;
        this.f20169H0 = false;
        this.f20171I0 = 0;
    }

    @Override // androidx.media3.exoplayer.p0
    public void N(float f10, float f11) throws ExoPlaybackException {
        this.f20172J = f10;
        this.f20185V = f11;
        Y1(this.f20189X);
    }

    protected final boolean N0() throws ExoPlaybackException {
        boolean zO0 = O0();
        if (zO0) {
            q1();
        }
        return zO0;
    }

    protected boolean O0() {
        if (this.f20187W == null) {
            return false;
        }
        int i10 = this.f20174K0;
        if (i10 == 3 || this.f20200o0 || ((this.f20201p0 && !this.f20177N0) || (this.f20202q0 && this.f20176M0))) {
            H1();
            return true;
        }
        if (i10 == 2) {
            int i11 = G.f7399a;
            C1466a.g(i11 >= 23);
            if (i11 >= 23) {
                try {
                    Z1();
                } catch (ExoPlaybackException e10) {
                    M0.m.i("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
                    H1();
                    return true;
                }
            }
        }
        M0();
        return false;
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d, androidx.media3.exoplayer.q0
    public final int P() {
        return 8;
    }

    protected final void P1() {
        this.f20183T0 = true;
    }

    protected final h Q0() {
        return this.f20187W;
    }

    protected final void Q1(ExoPlaybackException exoPlaybackException) {
        this.f20184U0 = exoPlaybackException;
    }

    protected int R0(DecoderInputBuffer decoderInputBuffer) {
        return 0;
    }

    protected final j S0() {
        return this.f20197l0;
    }

    protected boolean T0() {
        return false;
    }

    protected boolean T1(j jVar) {
        return true;
    }

    protected abstract float U0(float f10, J0.r rVar, J0.r[] rVarArr);

    protected boolean U1() {
        return false;
    }

    protected final MediaFormat V0() {
        return this.f20191Y;
    }

    protected boolean V1(J0.r rVar) {
        return false;
    }

    protected abstract List<j> W0(l lVar, J0.r rVar, boolean z10) throws MediaCodecUtil.DecoderQueryException;

    protected abstract int W1(l lVar, J0.r rVar) throws MediaCodecUtil.DecoderQueryException;

    protected long X0(boolean z10, long j10, long j11) {
        return super.I(j10, j11);
    }

    protected long Y0() {
        return this.f20179P0;
    }

    protected abstract h.a Z0(j jVar, J0.r rVar, MediaCrypto mediaCrypto, float f10);

    protected final long a1() {
        return this.f20188W0.f20230c;
    }

    protected final void a2(long j10) throws ExoPlaybackException {
        J0.r rVarJ = this.f20188W0.f20231d.j(j10);
        if (rVarJ == null && this.f20192Y0 && this.f20191Y != null) {
            rVarJ = this.f20188W0.f20231d.i();
        }
        if (rVarJ != null) {
            this.f20160D = rVarJ;
        } else if (!this.f20193Z || this.f20160D == null) {
            return;
        }
        w1((J0.r) C1466a.e(this.f20160D), this.f20191Y);
        this.f20193Z = false;
        this.f20192Y0 = false;
    }

    protected final long b1() {
        return this.f20188W0.f20229b;
    }

    @Override // androidx.media3.exoplayer.q0
    public final int c(J0.r rVar) throws ExoPlaybackException {
        try {
            return W1(this.f20205s, rVar);
        } catch (MediaCodecUtil.DecoderQueryException e10) {
            throw U(e10, rVar, 4002);
        }
    }

    protected float c1() {
        return this.f20172J;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean d() {
        return this.f20181R0;
    }

    protected final p0.a d1() {
        return this.f20166G;
    }

    @Override // androidx.media3.exoplayer.p0
    public boolean e() {
        if (this.f20158C == null) {
            return false;
        }
        if (d0() || f1()) {
            return true;
        }
        return this.f20218y0 != -9223372036854775807L && W().c() < this.f20218y0;
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void e0() {
        this.f20158C = null;
        O1(e.f20227e);
        this.f20154A.clear();
        O0();
    }

    protected abstract void e1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException;

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void f0(boolean z10, boolean z11) throws ExoPlaybackException {
        this.f20186V0 = new Q0.b();
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void h0(long j10, boolean z10) throws ExoPlaybackException {
        this.f20180Q0 = false;
        this.f20181R0 = false;
        this.f20183T0 = false;
        if (this.f20163E0) {
            this.f20217y.k();
            this.f20215x.k();
            this.f20165F0 = false;
            this.f20156B.d();
        } else {
            N0();
        }
        if (this.f20188W0.f20231d.l() > 0) {
            this.f20182S0 = true;
        }
        this.f20188W0.f20231d.c();
        this.f20154A.clear();
    }

    @Override // androidx.media3.exoplayer.p0
    public void i(long j10, long j11) throws ExoPlaybackException {
        boolean z10 = false;
        if (this.f20183T0) {
            this.f20183T0 = false;
            C1();
        }
        ExoPlaybackException exoPlaybackException = this.f20184U0;
        if (exoPlaybackException != null) {
            this.f20184U0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f20181R0) {
                I1();
                return;
            }
            if (this.f20158C != null || F1(2)) {
                q1();
                if (this.f20163E0) {
                    C.a("bypassRender");
                    while (u0(j10, j11)) {
                    }
                    C.b();
                } else if (this.f20187W != null) {
                    long jC = W().c();
                    C.a("drainAndFeed");
                    while (J0(j10, j11) && S1(jC)) {
                    }
                    while (L0() && S1(jC)) {
                    }
                    C.b();
                } else {
                    this.f20186V0.f10000d += r0(j10);
                    F1(1);
                }
                this.f20186V0.c();
            }
        } catch (IllegalStateException e10) {
            if (!n1(e10)) {
                throw e10;
            }
            s1(e10);
            if (G.f7399a >= 21 && p1(e10)) {
                z10 = true;
            }
            if (z10) {
                H1();
            }
            MediaCodecDecoderException mediaCodecDecoderExceptionE0 = E0(e10, S0());
            throw V(mediaCodecDecoderExceptionE0, this.f20158C, z10, mediaCodecDecoderExceptionE0.f20152c == 1101 ? 4006 : 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void k0() {
        try {
            F0();
            H1();
        } finally {
            R1(null);
        }
    }

    protected final boolean k1() {
        return this.f20163E0;
    }

    protected final boolean l1(J0.r rVar) {
        return this.f20164F == null && V1(rVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // androidx.media3.exoplayer.AbstractC2345d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n0(J0.r[] rVarArr, long j10, long j11, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
        if (this.f20188W0.f20230c == -9223372036854775807L) {
            O1(new e(-9223372036854775807L, j10, j11));
            return;
        }
        if (this.f20154A.isEmpty()) {
            long j12 = this.f20178O0;
            if (j12 != -9223372036854775807L) {
                long j13 = this.f20190X0;
                if (j13 != -9223372036854775807L) {
                }
            }
            O1(new e(-9223372036854775807L, j10, j11));
            if (this.f20188W0.f20230c != -9223372036854775807L) {
                z1();
                return;
            }
            return;
        }
        this.f20154A.add(new e(this.f20178O0, j10, j11));
    }

    protected final void q1() throws ExoPlaybackException {
        J0.r rVar;
        if (this.f20187W != null || this.f20163E0 || (rVar = this.f20158C) == null) {
            return;
        }
        if (l1(rVar)) {
            h1(rVar);
            return;
        }
        N1(this.f20164F);
        if (this.f20162E == null || j1()) {
            try {
                DrmSession drmSession = this.f20162E;
                r1(this.f20168H, drmSession != null && drmSession.i((String) C1466a.i(rVar.f3463n)));
            } catch (DecoderInitializationException e10) {
                throw U(e10, rVar, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f20168H;
        if (mediaCrypto == null || this.f20187W != null) {
            return;
        }
        mediaCrypto.release();
        this.f20168H = null;
    }

    protected abstract void s1(Exception exc);

    protected abstract void t1(String str, h.a aVar, long j10, long j11);

    protected abstract void u1(String str);

    protected abstract Q0.c v0(j jVar, J0.r rVar, J0.r rVar2);

    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    protected Q0.c v1(Q0.m mVar) throws ExoPlaybackException {
        int i10;
        boolean z10 = true;
        this.f20182S0 = true;
        J0.r rVarK = (J0.r) C1466a.e(mVar.f10027b);
        String str = rVarK.f3463n;
        if (str == null) {
            throw U(new IllegalArgumentException("Sample MIME type is null."), rVarK, 4005);
        }
        if (Objects.equals(str, "video/av01") && !rVarK.f3466q.isEmpty()) {
            rVarK = rVarK.a().b0(null).K();
        }
        J0.r rVar = rVarK;
        R1(mVar.f10026a);
        this.f20158C = rVar;
        if (this.f20163E0) {
            this.f20167G0 = true;
            return null;
        }
        h hVar = this.f20187W;
        if (hVar == null) {
            this.f20195j0 = null;
            q1();
            return null;
        }
        j jVar = (j) C1466a.e(this.f20197l0);
        J0.r rVar2 = (J0.r) C1466a.e(this.f20189X);
        if (K0(jVar, rVar, this.f20162E, this.f20164F)) {
            H0();
            return new Q0.c(jVar.f20293a, rVar2, rVar, 0, 128);
        }
        boolean z11 = this.f20164F != this.f20162E;
        C1466a.g(!z11 || G.f7399a >= 23);
        Q0.c cVarV0 = v0(jVar, rVar2, rVar);
        int i11 = cVarV0.f10012d;
        if (i11 != 0) {
            i10 = 16;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (Y1(rVar)) {
                        this.f20189X = rVar;
                        if (z11 && !I0()) {
                            i10 = 2;
                        }
                    }
                } else if (Y1(rVar)) {
                    this.f20169H0 = true;
                    this.f20171I0 = 1;
                    int i12 = this.f20198m0;
                    if (i12 != 2 && (i12 != 1 || rVar.f3469t != rVar2.f3469t || rVar.f3470u != rVar2.f3470u)) {
                        z10 = false;
                    }
                    this.f20210u0 = z10;
                    this.f20189X = rVar;
                    if (z11 && !I0()) {
                        i10 = 2;
                    }
                }
            } else if (Y1(rVar)) {
                this.f20189X = rVar;
                if (!z11 ? !G0() : !I0()) {
                    i10 = 2;
                }
            }
            return (cVarV0.f10012d != 0 || (this.f20187W == hVar && this.f20174K0 != 3)) ? cVarV0 : new Q0.c(jVar.f20293a, rVar2, rVar, 0, i10);
        }
        H0();
        i10 = 0;
        if (cVarV0.f10012d != 0) {
        }
    }

    protected abstract void w1(J0.r rVar, MediaFormat mediaFormat) throws ExoPlaybackException;

    protected void y1(long j10) {
        this.f20190X0 = j10;
        while (!this.f20154A.isEmpty() && j10 >= this.f20154A.peek().f20228a) {
            O1((e) C1466a.e(this.f20154A.poll()));
            z1();
        }
    }

    public static class DecoderInitializationException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f20222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final j f20223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final DecoderInitializationException f20225e;

        public DecoderInitializationException(J0.r rVar, Throwable th, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + rVar, th, rVar.f3463n, z10, null, b(i10), null);
        }

        private static String b(int i10) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DecoderInitializationException c(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.f20221a, this.f20222b, this.f20223c, this.f20224d, decoderInitializationException);
        }

        private static String d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public DecoderInitializationException(J0.r rVar, Throwable th, boolean z10, j jVar) {
            this("Decoder init failed: " + jVar.f20293a + ", " + rVar, th, rVar.f3463n, z10, jVar, G.f7399a >= 21 ? d(th) : null, null);
        }

        private DecoderInitializationException(String str, Throwable th, String str2, boolean z10, j jVar, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.f20221a = str2;
            this.f20222b = z10;
            this.f20223c = jVar;
            this.f20224d = str3;
            this.f20225e = decoderInitializationException;
        }
    }

    protected void I1() throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void l0() {
    }

    @Override // androidx.media3.exoplayer.AbstractC2345d
    protected void m0() {
    }

    protected void z1() {
    }

    protected void A1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    protected void B1(J0.r rVar) throws ExoPlaybackException {
    }

    protected void x1(long j10) {
    }
}
