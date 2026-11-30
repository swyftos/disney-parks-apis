package g6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import com.baidu.platform.comapi.map.NodeType;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h2 implements g6.b, i2.a {
    private int A;
    private boolean B;
    private final Context a;
    private final i2 c;
    private final PlaybackSession d;
    private String j;
    private PlaybackMetrics.Builder k;
    private int l;
    private x5.x o;
    private b p;
    private b q;
    private b r;
    private androidx.media3.common.a s;
    private androidx.media3.common.a t;
    private androidx.media3.common.a u;
    private boolean v;
    private int w;
    private boolean x;
    private int y;
    private int z;
    private final Executor b = z5.c.a();
    private final x5.d0.c f = new x5.d0.c();
    private final x5.d0.b g = new x5.d0.b();
    private final HashMap<String, Long> i = new HashMap<>();
    private final HashMap<String, Long> h = new HashMap<>();
    private final long e = SystemClock.elapsedRealtime();
    private int m = 0;
    private int n = 0;

    private static final class a {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    private static final class b {
        public final androidx.media3.common.a a;
        public final int b;
        public final String c;

        public b(androidx.media3.common.a aVar, int i, String str) {
            this.a = aVar;
            this.b = i;
            this.c = str;
        }
    }

    private h2(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        u1 u1Var = new u1();
        this.c = u1Var;
        u1Var.g(this);
    }

    private void A(long j, androidx.media3.common.a aVar, int i) {
        if (Objects.equals(this.t, aVar)) {
            return;
        }
        if (this.t == null && i == 0) {
            i = 1;
        }
        this.t = aVar;
        F(0, j, aVar, i);
    }

    private void B(x5.z zVar, g6.b.C0176b c0176b) {
        DrmInitData drmInitDataN;
        if (c0176b.a(0)) {
            g6.b.a aVarC = c0176b.c(0);
            if (this.k != null) {
                D(aVarC.b, aVarC.d);
            }
        }
        if (c0176b.a(2) && this.k != null && (drmInitDataN = n(zVar.m().a())) != null) {
            a2.a(z5.t0.i(this.k)).setDrmType(o(drmInitDataN));
        }
        if (c0176b.a(1011)) {
            this.A++;
        }
    }

    private void C(long j, androidx.media3.common.a aVar, int i) {
        if (Objects.equals(this.u, aVar)) {
            return;
        }
        if (this.u == null && i == 0) {
            i = 1;
        }
        this.u = aVar;
        F(2, j, aVar, i);
    }

    private void D(x5.d0 d0Var, z6.d0.b bVar) {
        int iB;
        PlaybackMetrics.Builder builder = this.k;
        if (bVar == null || (iB = d0Var.b(bVar.a)) == -1) {
            return;
        }
        d0Var.f(iB, this.g);
        d0Var.n(this.g.c, this.f);
        builder.setStreamType(t(this.f.c));
        x5.d0.c cVar = this.f;
        if (cVar.m != -9223372036854775807L && !cVar.k && !cVar.i && !cVar.f()) {
            builder.setMediaDurationMillis(this.f.d());
        }
        builder.setPlaybackType(this.f.f() ? 2 : 1);
        this.B = true;
    }

    private void E(long j, androidx.media3.common.a aVar, int i) {
        if (Objects.equals(this.s, aVar)) {
            return;
        }
        if (this.s == null && i == 0) {
            i = 1;
        }
        this.s = aVar;
        F(1, j, aVar, i);
    }

    private void F(int i, long j, androidx.media3.common.a aVar, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = v1.a(i).setTimeSinceCreatedMillis(j - this.e);
        if (aVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(u(i2));
            String str = aVar.n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = aVar.o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = aVar.k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = aVar.j;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = aVar.v;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = aVar.w;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i10 = aVar.G;
            if (i10 != -1) {
                timeSinceCreatedMillis.setChannelCount(i10);
            }
            int i11 = aVar.H;
            if (i11 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i11);
            }
            String str4 = aVar.d;
            if (str4 != null) {
                Pair<String, String> pairQ = q(str4);
                timeSinceCreatedMillis.setLanguage((String) pairQ.first);
                Object obj = pairQ.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = aVar.z;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.B = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: g6.e2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d.reportTrackChangeEvent(trackChangeEventBuild);
            }
        });
    }

    private int G(x5.z zVar) {
        int iI0 = zVar.i0();
        if (this.v) {
            return 5;
        }
        if (this.x) {
            return 13;
        }
        if (iI0 == 4) {
            return 11;
        }
        if (iI0 == 2) {
            int i = this.m;
            if (i == 0 || i == 2 || i == 12) {
                return 2;
            }
            if (zVar.r()) {
                return zVar.S() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (iI0 == 3) {
            if (zVar.r()) {
                return zVar.S() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (iI0 != 1 || this.m == 0) {
            return this.m;
        }
        return 12;
    }

    private boolean j(b bVar) {
        return bVar != null && bVar.c.equals(this.c.e());
    }

    public static h2 k(Context context) {
        MediaMetricsManager mediaMetricsManagerA = b2.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new h2(context, mediaMetricsManagerA.createPlaybackSession());
    }

    private void l() {
        PlaybackMetrics.Builder builder = this.k;
        if (builder != null && this.B) {
            builder.setAudioUnderrunCount(this.A);
            this.k.setVideoFramesDropped(this.y);
            this.k.setVideoFramesPlayed(this.z);
            Long l = this.h.get(this.j);
            this.k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = this.i.get(this.j);
            this.k.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.k.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.k.build();
            this.b.execute(new Runnable() { // from class: g6.c2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.reportPlaybackMetrics(playbackMetricsBuild);
                }
            });
        }
        this.k = null;
        this.j = null;
        this.A = 0;
        this.y = 0;
        this.z = 0;
        this.s = null;
        this.t = null;
        this.u = null;
        this.B = false;
    }

    @SuppressLint({"SwitchIntDef"})
    private static int m(int i) {
        switch (z5.t0.c0(i)) {
            case NodeType.E_TRAFFIC_UGC /* 6002 */:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    private static DrmInitData n(com.google.common.collect.j0<x5.h0.a> j0Var) {
        DrmInitData drmInitData;
        com.google.common.collect.b2 b2VarH = j0Var.h();
        while (b2VarH.hasNext()) {
            x5.h0.a aVar = (x5.h0.a) b2VarH.next();
            for (int i = 0; i < aVar.a; i++) {
                if (aVar.h(i) && (drmInitData = aVar.b(i).s) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    private static int o(DrmInitData drmInitData) {
        for (int i = 0; i < drmInitData.d; i++) {
            UUID uuid = drmInitData.e(i).b;
            if (uuid.equals(x5.f.d)) {
                return 3;
            }
            if (uuid.equals(x5.f.e)) {
                return 2;
            }
            if (uuid.equals(x5.f.c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a p(x5.x xVar, Context context, boolean z) {
        int i;
        boolean z2;
        if (xVar.a == 1001) {
            return new a(20, 0);
        }
        if (xVar instanceof androidx.media3.exoplayer.m) {
            androidx.media3.exoplayer.m mVar = (androidx.media3.exoplayer.m) xVar;
            z2 = mVar.j == 1;
            i = mVar.n;
        } else {
            i = 0;
            z2 = false;
        }
        c6.u uVar = (Throwable) com.google.common.base.p.s(xVar.getCause());
        if (!(uVar instanceof IOException)) {
            if (z2 && (i == 0 || i == 1)) {
                return new a(35, 0);
            }
            if (z2 && i == 3) {
                return new a(15, 0);
            }
            if (z2 && i == 2) {
                return new a(23, 0);
            }
            if (uVar instanceof q6.s.c) {
                return new a(13, z5.t0.d0(((q6.s.c) uVar).d));
            }
            if (uVar instanceof q6.o) {
                return new a(14, ((q6.o) uVar).c);
            }
            if (uVar instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (uVar instanceof h6.v.c) {
                return new a(17, ((h6.v.c) uVar).a);
            }
            if (uVar instanceof h6.v.f) {
                return new a(18, ((h6.v.f) uVar).a);
            }
            if (!(uVar instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) uVar).getErrorCode();
            return new a(m(errorCode), errorCode);
        }
        if (uVar instanceof c6.u) {
            return new a(5, uVar.d);
        }
        if ((uVar instanceof c6.t) || (uVar instanceof x5.w)) {
            return new a(z ? 10 : 11, 0);
        }
        boolean z3 = uVar instanceof c6.s;
        if (z3 || (uVar instanceof c6.e0.a)) {
            if (z5.a0.e(context).g() == 1) {
                return new a(3, 0);
            }
            Throwable cause = uVar.getCause();
            if (cause instanceof UnknownHostException) {
                return new a(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new a(7, 0);
            }
            return (z3 && ((c6.s) uVar).c == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (xVar.a == 1002) {
            return new a(21, 0);
        }
        if (!(uVar instanceof l6.m.a)) {
            if (!(uVar instanceof c6.q.b) || !(uVar.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) com.google.common.base.p.s(uVar.getCause())).getCause();
            return ((cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) com.google.common.base.p.s(uVar.getCause());
        if (th2 instanceof MediaDrm.MediaDrmStateException) {
            int iD0 = z5.t0.d0(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
            return new a(m(iD0), iD0);
        }
        if (th2 instanceof MediaDrmResetException) {
            return new a(27, 0);
        }
        if (th2 instanceof NotProvisionedException) {
            return new a(24, 0);
        }
        if (th2 instanceof DeniedByServerException) {
            return new a(29, 0);
        }
        if (th2 instanceof l6.l0) {
            return new a(23, 0);
        }
        return th2 instanceof l6.h.e ? new a(28, 0) : new a(30, 0);
    }

    private static Pair<String, String> q(String str) {
        String[] strArrV1 = z5.t0.v1(str, "-");
        return Pair.create(strArrV1[0], strArrV1.length >= 2 ? strArrV1[1] : null);
    }

    private static int s(Context context) {
        switch (z5.a0.e(context).g()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    private static int t(x5.r rVar) {
        x5.r.h hVar = rVar.b;
        if (hVar == null) {
            return 0;
        }
        int iD0 = z5.t0.D0(hVar.a, hVar.b);
        if (iD0 == 0) {
            return 3;
        }
        if (iD0 != 1) {
            return iD0 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int u(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 3;
    }

    private void v(g6.b.C0176b c0176b) {
        for (int i = 0; i < c0176b.d(); i++) {
            int iB = c0176b.b(i);
            g6.b.a aVarC = c0176b.c(iB);
            if (iB == 0) {
                this.c.f(aVarC);
            } else if (iB == 11) {
                this.c.d(aVarC, this.l);
            } else {
                this.c.c(aVarC);
            }
        }
    }

    private void w(long j) {
        int iS = s(this.a);
        if (iS != this.n) {
            this.n = iS;
            final NetworkEvent networkEventBuild = w1.a().setNetworkType(iS).setTimeSinceCreatedMillis(j - this.e).build();
            this.b.execute(new Runnable() { // from class: g6.f2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.reportNetworkEvent(networkEventBuild);
                }
            });
        }
    }

    private void x(long j) {
        Exception exc = this.o;
        if (exc == null) {
            return;
        }
        a aVarP = p(exc, this.a, this.w == 4);
        final PlaybackErrorEvent playbackErrorEventBuild = y1.a().setTimeSinceCreatedMillis(j - this.e).setErrorCode(aVarP.a).setSubErrorCode(aVarP.b).setException(exc).build();
        this.b.execute(new Runnable() { // from class: g6.g2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d.reportPlaybackErrorEvent(playbackErrorEventBuild);
            }
        });
        this.B = true;
        this.o = null;
    }

    private void y(x5.z zVar, g6.b.C0176b c0176b, long j) {
        if (zVar.i0() != 2) {
            this.v = false;
        }
        if (zVar.a() == null) {
            this.x = false;
        } else if (c0176b.a(10)) {
            this.x = true;
        }
        int iG = G(zVar);
        if (this.m != iG) {
            this.m = iG;
            this.B = true;
            final PlaybackStateEvent playbackStateEventBuild = z1.a().setState(this.m).setTimeSinceCreatedMillis(j - this.e).build();
            this.b.execute(new Runnable() { // from class: g6.d2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.reportPlaybackStateEvent(playbackStateEventBuild);
                }
            });
        }
    }

    private void z(x5.z zVar, g6.b.C0176b c0176b, long j) {
        if (c0176b.a(2)) {
            x5.h0 h0VarM = zVar.m();
            boolean zC = h0VarM.c(2);
            boolean zC2 = h0VarM.c(1);
            boolean zC3 = h0VarM.c(3);
            if (zC || zC2 || zC3) {
                if (!zC) {
                    E(j, null, 0);
                }
                if (!zC2) {
                    A(j, null, 0);
                }
                if (!zC3) {
                    C(j, null, 0);
                }
            }
        }
        if (j(this.p)) {
            b bVar = this.p;
            androidx.media3.common.a aVar = bVar.a;
            if (aVar.w != -1) {
                E(j, aVar, bVar.b);
                this.p = null;
            }
        }
        if (j(this.q)) {
            b bVar2 = this.q;
            A(j, bVar2.a, bVar2.b);
            this.q = null;
        }
        if (j(this.r)) {
            b bVar3 = this.r;
            C(j, bVar3.a, bVar3.b);
            this.r = null;
        }
    }

    @Override // g6.i2.a
    public void a(g6.b.a aVar, String str, boolean z) {
        z6.d0.b bVar = aVar.d;
        if ((bVar == null || !bVar.b()) && str.equals(this.j)) {
            l();
        }
        this.h.remove(str);
        this.i.remove(str);
    }

    @Override // g6.i2.a
    public void b(g6.b.a aVar, String str) {
    }

    @Override // g6.i2.a
    public void c(g6.b.a aVar, String str) {
        z6.d0.b bVar = aVar.d;
        if (bVar == null || !bVar.b()) {
            l();
            this.j = str;
            this.k = x1.a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.9.2");
            D(aVar.b, aVar.d);
        }
    }

    @Override // g6.i2.a
    public void d(g6.b.a aVar, String str, String str2) {
    }

    @Override // g6.b
    public void onBandwidthEstimate(g6.b.a aVar, int i, long j, long j2) {
        z6.d0.b bVar = aVar.d;
        if (bVar != null) {
            String strB = this.c.b(aVar.b, (z6.d0.b) com.google.common.base.p.s(bVar));
            Long l = this.i.get(strB);
            Long l2 = this.h.get(strB);
            this.i.put(strB, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            this.h.put(strB, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // g6.b
    public void onDownstreamFormatChanged(g6.b.a aVar, z6.b0 b0Var) {
        if (aVar.d == null) {
            return;
        }
        b bVar = new b((androidx.media3.common.a) com.google.common.base.p.s(b0Var.c), b0Var.d, this.c.b(aVar.b, (z6.d0.b) com.google.common.base.p.s(aVar.d)));
        int i = b0Var.b;
        if (i != 0) {
            if (i == 1) {
                this.q = bVar;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.r = bVar;
                return;
            }
        }
        this.p = bVar;
    }

    @Override // g6.b
    public void onEvents(x5.z zVar, g6.b.C0176b c0176b) {
        if (c0176b.d() == 0) {
            return;
        }
        v(c0176b);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        B(zVar, c0176b);
        x(jElapsedRealtime);
        z(zVar, c0176b, jElapsedRealtime);
        w(jElapsedRealtime);
        y(zVar, c0176b, jElapsedRealtime);
        if (c0176b.a(1028)) {
            this.c.a(c0176b.c(1028));
        }
    }

    @Override // g6.b
    public void onLoadError(g6.b.a aVar, z6.y yVar, z6.b0 b0Var, IOException iOException, boolean z) {
        this.w = b0Var.a;
    }

    @Override // g6.b
    public void onPlayerError(g6.b.a aVar, x5.x xVar) {
        this.o = xVar;
    }

    @Override // g6.b
    public void onPositionDiscontinuity(g6.b.a aVar, x5.z.e eVar, x5.z.e eVar2, int i) {
        if (i == 1) {
            this.v = true;
        }
        this.l = i;
    }

    @Override // g6.b
    public void onVideoDisabled(g6.b.a aVar, f6.c cVar) {
        this.y += cVar.g;
        this.z += cVar.e;
    }

    @Override // g6.b
    public void onVideoSizeChanged(g6.b.a aVar, x5.m0 m0Var) {
        b bVar = this.p;
        if (bVar != null) {
            androidx.media3.common.a aVar2 = bVar.a;
            if (aVar2.w == -1) {
                this.p = new b(aVar2.b().F0(m0Var.a).h0(m0Var.b).P(), bVar.b, bVar.c);
            }
        }
    }

    public LogSessionId r() {
        return this.d.getSessionId();
    }
}
