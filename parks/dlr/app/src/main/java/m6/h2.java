package m6;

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
import com.google.common.collect.d3;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h2 implements m6.b, i2.a {
    private int A;
    private boolean B;
    private final Context a;
    private final i2 c;
    private final PlaybackSession d;
    private String j;
    private PlaybackMetrics.Builder k;
    private int l;
    private e6.x o;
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
    private final Executor b = h6.a.a();
    private final e6.d0.c f = new e6.d0.c();
    private final e6.d0.b g = new e6.d0.b();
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
        u1Var.f(this);
    }

    private boolean G0(b bVar) {
        return bVar != null && bVar.c.equals(this.c.getActiveSessionId());
    }

    public static h2 H0(Context context) {
        MediaMetricsManager mediaMetricsManagerA = b2.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new h2(context, mediaMetricsManagerA.createPlaybackSession());
    }

    private void I0() {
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
            this.b.execute(new Runnable() { // from class: m6.c2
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
    private static int J0(int i) {
        switch (h6.q0.c0(i)) {
            case 6002:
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

    private static DrmInitData K0(com.google.common.collect.v0<e6.h0.a> v0Var) {
        DrmInitData drmInitData;
        d3 d3VarJ = v0Var.j();
        while (d3VarJ.hasNext()) {
            e6.h0.a aVar = (e6.h0.a) d3VarJ.next();
            for (int i = 0; i < aVar.a; i++) {
                if (aVar.g(i) && (drmInitData = aVar.b(i).s) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    private static int L0(DrmInitData drmInitData) {
        for (int i = 0; i < drmInitData.d; i++) {
            UUID uuid = drmInitData.e(i).b;
            if (uuid.equals(e6.f.d)) {
                return 3;
            }
            if (uuid.equals(e6.f.e)) {
                return 2;
            }
            if (uuid.equals(e6.f.c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a M0(e6.x xVar, Context context, boolean z) {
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
        Throwable th2 = (Throwable) com.google.common.base.s.s(xVar.getCause());
        if (!(th2 instanceof IOException)) {
            if (z2 && (i == 0 || i == 1)) {
                return new a(35, 0);
            }
            if (z2 && i == 3) {
                return new a(15, 0);
            }
            if (z2 && i == 2) {
                return new a(23, 0);
            }
            if (th2 instanceof u6.s.c) {
                return new a(13, h6.q0.d0(((u6.s.c) th2).d));
            }
            if (th2 instanceof u6.o) {
                return new a(14, ((u6.o) th2).c);
            }
            if (th2 instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th2 instanceof n6.v.c) {
                return new a(17, ((n6.v.c) th2).a);
            }
            if (th2 instanceof n6.v.f) {
                return new a(18, ((n6.v.f) th2).a);
            }
            if (!(th2 instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th2).getErrorCode();
            return new a(J0(errorCode), errorCode);
        }
        if (th2 instanceof j6.s) {
            return new a(5, ((j6.s) th2).d);
        }
        if ((th2 instanceof j6.r) || (th2 instanceof e6.w)) {
            return new a(z ? 10 : 11, 0);
        }
        boolean z3 = th2 instanceof j6.q;
        if (z3 || (th2 instanceof j6.y.a)) {
            if (h6.y.e(context).g() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th2.getCause();
            if (cause instanceof UnknownHostException) {
                return new a(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new a(7, 0);
            }
            return (z3 && ((j6.q) th2).c == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (xVar.a == 1002) {
            return new a(21, 0);
        }
        if (!(th2 instanceof q6.m.a)) {
            if (!(th2 instanceof j6.o.a) || !(th2.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) com.google.common.base.s.s(th2.getCause())).getCause();
            return ((cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th3 = (Throwable) com.google.common.base.s.s(th2.getCause());
        if (th3 instanceof MediaDrm.MediaDrmStateException) {
            int iD0 = h6.q0.d0(((MediaDrm.MediaDrmStateException) th3).getDiagnosticInfo());
            return new a(J0(iD0), iD0);
        }
        if (th3 instanceof MediaDrmResetException) {
            return new a(27, 0);
        }
        if (th3 instanceof NotProvisionedException) {
            return new a(24, 0);
        }
        if (th3 instanceof DeniedByServerException) {
            return new a(29, 0);
        }
        if (th3 instanceof q6.l0) {
            return new a(23, 0);
        }
        return th3 instanceof q6.h.e ? new a(28, 0) : new a(30, 0);
    }

    private static Pair<String, String> N0(String str) {
        String[] strArrS1 = h6.q0.s1(str, "-");
        return Pair.create(strArrS1[0], strArrS1.length >= 2 ? strArrS1[1] : null);
    }

    private static int P0(Context context) {
        switch (h6.y.e(context).g()) {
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

    private static int Q0(e6.r rVar) {
        e6.r.h hVar = rVar.b;
        if (hVar == null) {
            return 0;
        }
        int iD0 = h6.q0.D0(hVar.a, hVar.b);
        if (iD0 == 0) {
            return 3;
        }
        if (iD0 != 1) {
            return iD0 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int R0(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 3;
    }

    private void S0(m6.b.C0256b c0256b) {
        for (int i = 0; i < c0256b.d(); i++) {
            int iB = c0256b.b(i);
            m6.b.a aVarC = c0256b.c(iB);
            if (iB == 0) {
                this.c.e(aVarC);
            } else if (iB == 11) {
                this.c.c(aVarC, this.l);
            } else {
                this.c.d(aVarC);
            }
        }
    }

    private void T0(long j) {
        int iP0 = P0(this.a);
        if (iP0 != this.n) {
            this.n = iP0;
            final NetworkEvent networkEventBuild = w1.a().setNetworkType(iP0).setTimeSinceCreatedMillis(j - this.e).build();
            this.b.execute(new Runnable() { // from class: m6.f2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.reportNetworkEvent(networkEventBuild);
                }
            });
        }
    }

    private void U0(long j) {
        e6.x xVar = this.o;
        if (xVar == null) {
            return;
        }
        a aVarM0 = M0(xVar, this.a, this.w == 4);
        final PlaybackErrorEvent playbackErrorEventBuild = y1.a().setTimeSinceCreatedMillis(j - this.e).setErrorCode(aVarM0.a).setSubErrorCode(aVarM0.b).setException(xVar).build();
        this.b.execute(new Runnable() { // from class: m6.g2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d.reportPlaybackErrorEvent(playbackErrorEventBuild);
            }
        });
        this.B = true;
        this.o = null;
    }

    private void V0(e6.z zVar, m6.b.C0256b c0256b, long j) {
        if (zVar.getPlaybackState() != 2) {
            this.v = false;
        }
        if (zVar.getPlayerError() == null) {
            this.x = false;
        } else if (c0256b.a(10)) {
            this.x = true;
        }
        int iD1 = d1(zVar);
        if (this.m != iD1) {
            this.m = iD1;
            this.B = true;
            final PlaybackStateEvent playbackStateEventBuild = z1.a().setState(this.m).setTimeSinceCreatedMillis(j - this.e).build();
            this.b.execute(new Runnable() { // from class: m6.d2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.reportPlaybackStateEvent(playbackStateEventBuild);
                }
            });
        }
    }

    private void W0(e6.z zVar, m6.b.C0256b c0256b, long j) {
        if (c0256b.a(2)) {
            e6.h0 h0VarD = zVar.d();
            boolean zC = h0VarD.c(2);
            boolean zC2 = h0VarD.c(1);
            boolean zC3 = h0VarD.c(3);
            if (zC || zC2 || zC3) {
                if (!zC) {
                    b1(j, null, 0);
                }
                if (!zC2) {
                    X0(j, null, 0);
                }
                if (!zC3) {
                    Z0(j, null, 0);
                }
            }
        }
        if (G0(this.p)) {
            b bVar = this.p;
            androidx.media3.common.a aVar = bVar.a;
            if (aVar.w != -1) {
                b1(j, aVar, bVar.b);
                this.p = null;
            }
        }
        if (G0(this.q)) {
            b bVar2 = this.q;
            X0(j, bVar2.a, bVar2.b);
            this.q = null;
        }
        if (G0(this.r)) {
            b bVar3 = this.r;
            Z0(j, bVar3.a, bVar3.b);
            this.r = null;
        }
    }

    private void X0(long j, androidx.media3.common.a aVar, int i) {
        if (Objects.equals(this.t, aVar)) {
            return;
        }
        if (this.t == null && i == 0) {
            i = 1;
        }
        this.t = aVar;
        c1(0, j, aVar, i);
    }

    private void Y0(e6.z zVar, m6.b.C0256b c0256b) {
        DrmInitData drmInitDataK0;
        if (c0256b.a(0)) {
            m6.b.a aVarC = c0256b.c(0);
            if (this.k != null) {
                a1(aVarC.b, aVarC.d);
            }
        }
        if (c0256b.a(2) && this.k != null && (drmInitDataK0 = K0(zVar.d().a())) != null) {
            a2.a(h6.q0.i(this.k)).setDrmType(L0(drmInitDataK0));
        }
        if (c0256b.a(1011)) {
            this.A++;
        }
    }

    private void Z0(long j, androidx.media3.common.a aVar, int i) {
        if (Objects.equals(this.u, aVar)) {
            return;
        }
        if (this.u == null && i == 0) {
            i = 1;
        }
        this.u = aVar;
        c1(2, j, aVar, i);
    }

    private void a1(e6.d0 d0Var, b7.d0.b bVar) {
        int iB;
        PlaybackMetrics.Builder builder = this.k;
        if (bVar == null || (iB = d0Var.b(bVar.a)) == -1) {
            return;
        }
        d0Var.f(iB, this.g);
        d0Var.n(this.g.c, this.f);
        builder.setStreamType(Q0(this.f.c));
        e6.d0.c cVar = this.f;
        if (cVar.m != -9223372036854775807L && !cVar.k && !cVar.i && !cVar.f()) {
            builder.setMediaDurationMillis(this.f.d());
        }
        builder.setPlaybackType(this.f.f() ? 2 : 1);
        this.B = true;
    }

    private void b1(long j, androidx.media3.common.a aVar, int i) {
        if (Objects.equals(this.s, aVar)) {
            return;
        }
        if (this.s == null && i == 0) {
            i = 1;
        }
        this.s = aVar;
        c1(1, j, aVar, i);
    }

    private void c1(int i, long j, androidx.media3.common.a aVar, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = v1.a(i).setTimeSinceCreatedMillis(j - this.e);
        if (aVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(R0(i2));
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
                Pair<String, String> pairN0 = N0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairN0.first);
                Object obj = pairN0.second;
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
        this.b.execute(new Runnable() { // from class: m6.e2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d.reportTrackChangeEvent(trackChangeEventBuild);
            }
        });
    }

    private int d1(e6.z zVar) {
        int playbackState = zVar.getPlaybackState();
        if (this.v) {
            return 5;
        }
        if (this.x) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i = this.m;
            if (i == 0 || i == 2 || i == 12) {
                return 2;
            }
            if (zVar.getPlayWhenReady()) {
                return zVar.getPlaybackSuppressionReason() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (zVar.getPlayWhenReady()) {
                return zVar.getPlaybackSuppressionReason() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.m == 0) {
            return this.m;
        }
        return 12;
    }

    @Override // m6.b
    public void B(m6.b.a aVar, b7.b0 b0Var) {
        if (aVar.d == null) {
            return;
        }
        b bVar = new b((androidx.media3.common.a) com.google.common.base.s.s(b0Var.c), b0Var.d, this.c.a(aVar.b, (b7.d0.b) com.google.common.base.s.s(aVar.d)));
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

    public LogSessionId O0() {
        return this.d.getSessionId();
    }

    @Override // m6.i2.a
    public void T(m6.b.a aVar, String str, boolean z) {
        b7.d0.b bVar = aVar.d;
        if ((bVar == null || !bVar.b()) && str.equals(this.j)) {
            I0();
        }
        this.h.remove(str);
        this.i.remove(str);
    }

    @Override // m6.b
    public void b0(m6.b.a aVar, e6.x xVar) {
        this.o = xVar;
    }

    @Override // m6.i2.a
    public void c(m6.b.a aVar, String str) {
    }

    @Override // m6.b
    public void d(m6.b.a aVar, b7.y yVar, b7.b0 b0Var, IOException iOException, boolean z) {
        this.w = b0Var.a;
    }

    @Override // m6.b
    public void g0(m6.b.a aVar, l6.c cVar) {
        this.y += cVar.g;
        this.z += cVar.e;
    }

    @Override // m6.b
    public void h(e6.z zVar, m6.b.C0256b c0256b) {
        if (c0256b.d() == 0) {
            return;
        }
        S0(c0256b);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Y0(zVar, c0256b);
        U0(jElapsedRealtime);
        W0(zVar, c0256b, jElapsedRealtime);
        T0(jElapsedRealtime);
        V0(zVar, c0256b, jElapsedRealtime);
        if (c0256b.a(1028)) {
            this.c.b(c0256b.c(1028));
        }
    }

    @Override // m6.i2.a
    public void i(m6.b.a aVar, String str, String str2) {
    }

    @Override // m6.b
    public void m(m6.b.a aVar, e6.z.e eVar, e6.z.e eVar2, int i) {
        if (i == 1) {
            this.v = true;
        }
        this.l = i;
    }

    @Override // m6.i2.a
    public void m0(m6.b.a aVar, String str) {
        b7.d0.b bVar = aVar.d;
        if (bVar == null || !bVar.b()) {
            I0();
            this.j = str;
            this.k = x1.a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.9.2");
            a1(aVar.b, aVar.d);
        }
    }

    @Override // m6.b
    public void o(m6.b.a aVar, e6.m0 m0Var) {
        b bVar = this.p;
        if (bVar != null) {
            androidx.media3.common.a aVar2 = bVar.a;
            if (aVar2.w == -1) {
                this.p = new b(aVar2.b().F0(m0Var.a).h0(m0Var.b).P(), bVar.b, bVar.c);
            }
        }
    }

    @Override // m6.b
    public void p(m6.b.a aVar, int i, long j, long j2) {
        b7.d0.b bVar = aVar.d;
        if (bVar != null) {
            String strA = this.c.a(aVar.b, (b7.d0.b) com.google.common.base.s.s(bVar));
            Long l = this.i.get(strA);
            Long l2 = this.h.get(strA);
            this.i.put(strA, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            this.h.put(strA, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }
}
