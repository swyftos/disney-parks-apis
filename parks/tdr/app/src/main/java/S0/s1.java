package S0;

import K0.C0400g;
import N0.C0574a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidContentTypeException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: MediaMetricsListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s1 implements InterfaceC0592b, t1.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f4115A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t1 f4117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PlaybackSession f4118c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f4124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PlaybackMetrics.Builder f4125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4126k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private PlaybackException f4129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f4130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f4131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f4132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private K0.r f4133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private K0.r f4134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private K0.r f4135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f4136u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4137v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f4138w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f4139x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f4140y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f4141z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final K0.E.c f4120e = new K0.E.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final K0.E.b f4121f = new K0.E.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<String, Long> f4123h = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, Long> f4122g = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4119d = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4127l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4128m = 0;

    /* JADX INFO: compiled from: MediaMetricsListener.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4143b;

        public a(int i5, int i6) {
            this.f4142a = i5;
            this.f4143b = i6;
        }
    }

    /* JADX INFO: compiled from: MediaMetricsListener.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K0.r f4144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4146c;

        public b(K0.r rVar, int i5, String str) {
            this.f4144a = rVar;
            this.f4145b = i5;
            this.f4146c = str;
        }
    }

    private s1(Context context, PlaybackSession playbackSession) {
        this.f4116a = context.getApplicationContext();
        this.f4118c = playbackSession;
        C0623q0 c0623q0 = new C0623q0();
        this.f4117b = c0623q0;
        c0623q0.e(this);
    }

    private static Pair<String, String> A0(String str) {
        String[] strArrA1 = N0.G.a1(str, "-");
        return Pair.create(strArrA1[0], strArrA1.length >= 2 ? strArrA1[1] : null);
    }

    private static int C0(Context context) {
        switch (N0.r.d(context).f()) {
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            default:
                return 1;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    private static int D0(K0.u uVar) {
        K0.u.h hVar = uVar.f1979b;
        if (hVar == null) {
            return 0;
        }
        int iW0 = N0.G.w0(hVar.f2071a, hVar.f2072b);
        if (iW0 == 0) {
            return 3;
        }
        if (iW0 != 1) {
            return iW0 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int E0(int i5) {
        if (i5 == 1) {
            return 2;
        }
        if (i5 != 2) {
            return i5 != 3 ? 1 : 4;
        }
        return 3;
    }

    private void F0(InterfaceC0592b.C0045b c0045b) {
        for (int i5 = 0; i5 < c0045b.d(); i5++) {
            int iB = c0045b.b(i5);
            InterfaceC0592b.a aVarC = c0045b.c(iB);
            if (iB == 0) {
                this.f4117b.f(aVarC);
            } else if (iB == 11) {
                this.f4117b.g(aVarC, this.f4126k);
            } else {
                this.f4117b.d(aVarC);
            }
        }
    }

    private void G0(long j5) {
        int iC0 = C0(this.f4116a);
        if (iC0 != this.f4128m) {
            this.f4128m = iC0;
            this.f4118c.reportNetworkEvent(C0.a().setNetworkType(iC0).setTimeSinceCreatedMillis(j5 - this.f4119d).build());
        }
    }

    private void H0(long j5) {
        PlaybackException playbackException = this.f4129n;
        if (playbackException == null) {
            return;
        }
        a aVarZ0 = z0(playbackException, this.f4116a, this.f4137v == 4);
        this.f4118c.reportPlaybackErrorEvent(Y0.a().setTimeSinceCreatedMillis(j5 - this.f4119d).setErrorCode(aVarZ0.f4142a).setSubErrorCode(aVarZ0.f4143b).setException(playbackException).build());
        this.f4115A = true;
        this.f4129n = null;
    }

    private void I0(K0.A a5, InterfaceC0592b.C0045b c0045b, long j5) {
        if (a5.Q() != 2) {
            this.f4136u = false;
        }
        if (a5.n() == null) {
            this.f4138w = false;
        } else if (c0045b.a(10)) {
            this.f4138w = true;
        }
        int iQ0 = Q0(a5);
        if (this.f4127l != iQ0) {
            this.f4127l = iQ0;
            this.f4115A = true;
            this.f4118c.reportPlaybackStateEvent(j1.a().setState(this.f4127l).setTimeSinceCreatedMillis(j5 - this.f4119d).build());
        }
    }

    private void J0(K0.A a5, InterfaceC0592b.C0045b c0045b, long j5) {
        if (c0045b.a(2)) {
            K0.I iG0 = a5.g0();
            boolean zC = iG0.c(2);
            boolean zC2 = iG0.c(1);
            boolean zC3 = iG0.c(3);
            if (zC || zC2 || zC3) {
                if (!zC) {
                    O0(j5, null, 0);
                }
                if (!zC2) {
                    K0(j5, null, 0);
                }
                if (!zC3) {
                    M0(j5, null, 0);
                }
            }
        }
        if (t0(this.f4130o)) {
            b bVar = this.f4130o;
            K0.r rVar = bVar.f4144a;
            if (rVar.f1915u != -1) {
                O0(j5, rVar, bVar.f4145b);
                this.f4130o = null;
            }
        }
        if (t0(this.f4131p)) {
            b bVar2 = this.f4131p;
            K0(j5, bVar2.f4144a, bVar2.f4145b);
            this.f4131p = null;
        }
        if (t0(this.f4132q)) {
            b bVar3 = this.f4132q;
            M0(j5, bVar3.f4144a, bVar3.f4145b);
            this.f4132q = null;
        }
    }

    private void K0(long j5, K0.r rVar, int i5) {
        if (N0.G.c(this.f4134s, rVar)) {
            return;
        }
        if (this.f4134s == null && i5 == 0) {
            i5 = 1;
        }
        this.f4134s = rVar;
        P0(0, j5, rVar, i5);
    }

    private void L0(K0.A a5, InterfaceC0592b.C0045b c0045b) {
        K0.m mVarX0;
        if (c0045b.a(0)) {
            InterfaceC0592b.a aVarC = c0045b.c(0);
            if (this.f4125j != null) {
                N0(aVarC.f4007b, aVarC.f4009d);
            }
        }
        if (c0045b.a(2) && this.f4125j != null && (mVarX0 = x0(a5.g0().a())) != null) {
            K0.a(N0.G.h(this.f4125j)).setDrmType(y0(mVarX0));
        }
        if (c0045b.a(1011)) {
            this.f4141z++;
        }
    }

    private void M0(long j5, K0.r rVar, int i5) {
        if (N0.G.c(this.f4135t, rVar)) {
            return;
        }
        if (this.f4135t == null && i5 == 0) {
            i5 = 1;
        }
        this.f4135t = rVar;
        P0(2, j5, rVar, i5);
    }

    @RequiresNonNull({"metricsBuilder"})
    private void N0(K0.E e5, androidx.media3.exoplayer.source.r.b bVar) {
        int iB;
        PlaybackMetrics.Builder builder = this.f4125j;
        if (bVar == null || (iB = e5.b(bVar.f11312a)) == -1) {
            return;
        }
        e5.f(iB, this.f4121f);
        e5.n(this.f4121f.f1572c, this.f4120e);
        builder.setStreamType(D0(this.f4120e.f1595c));
        K0.E.c cVar = this.f4120e;
        if (cVar.f1605m != -9223372036854775807L && !cVar.f1603k && !cVar.f1601i && !cVar.f()) {
            builder.setMediaDurationMillis(this.f4120e.d());
        }
        builder.setPlaybackType(this.f4120e.f() ? 2 : 1);
        this.f4115A = true;
    }

    private void O0(long j5, K0.r rVar, int i5) {
        if (N0.G.c(this.f4133r, rVar)) {
            return;
        }
        if (this.f4133r == null && i5 == 0) {
            i5 = 1;
        }
        this.f4133r = rVar;
        P0(1, j5, rVar, i5);
    }

    private void P0(int i5, long j5, K0.r rVar, int i6) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = C0624r0.a(i5).setTimeSinceCreatedMillis(j5 - this.f4119d);
        if (rVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(E0(i6));
            String str = rVar.f1907m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = rVar.f1908n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = rVar.f1904j;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i7 = rVar.f1903i;
            if (i7 != -1) {
                timeSinceCreatedMillis.setBitrate(i7);
            }
            int i8 = rVar.f1914t;
            if (i8 != -1) {
                timeSinceCreatedMillis.setWidth(i8);
            }
            int i9 = rVar.f1915u;
            if (i9 != -1) {
                timeSinceCreatedMillis.setHeight(i9);
            }
            int i10 = rVar.f1884B;
            if (i10 != -1) {
                timeSinceCreatedMillis.setChannelCount(i10);
            }
            int i11 = rVar.f1885C;
            if (i11 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i11);
            }
            String str4 = rVar.f1898d;
            if (str4 != null) {
                Pair<String, String> pairA0 = A0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairA0.first);
                Object obj = pairA0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f5 = rVar.f1916v;
            if (f5 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f5);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f4115A = true;
        this.f4118c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    private int Q0(K0.A a5) {
        int iQ = a5.Q();
        if (this.f4136u) {
            return 5;
        }
        if (this.f4138w) {
            return 13;
        }
        if (iQ == 4) {
            return 11;
        }
        if (iQ == 2) {
            int i5 = this.f4127l;
            if (i5 == 0 || i5 == 2 || i5 == 12) {
                return 2;
            }
            if (a5.w0()) {
                return a5.n0() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (iQ == 3) {
            if (a5.w0()) {
                return a5.n0() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (iQ != 1 || this.f4127l == 0) {
            return this.f4127l;
        }
        return 12;
    }

    @EnsuresNonNullIf(expression = {"#1"}, result = true)
    private boolean t0(b bVar) {
        return bVar != null && bVar.f4146c.equals(this.f4117b.a());
    }

    public static s1 u0(Context context) {
        MediaMetricsManager mediaMetricsManagerA = n1.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new s1(context, mediaMetricsManagerA.createPlaybackSession());
    }

    private void v0() {
        PlaybackMetrics.Builder builder = this.f4125j;
        if (builder != null && this.f4115A) {
            builder.setAudioUnderrunCount(this.f4141z);
            this.f4125j.setVideoFramesDropped(this.f4139x);
            this.f4125j.setVideoFramesPlayed(this.f4140y);
            Long l5 = this.f4122g.get(this.f4124i);
            this.f4125j.setNetworkTransferDurationMillis(l5 == null ? 0L : l5.longValue());
            Long l6 = this.f4123h.get(this.f4124i);
            this.f4125j.setNetworkBytesRead(l6 == null ? 0L : l6.longValue());
            this.f4125j.setStreamSource((l6 == null || l6.longValue() <= 0) ? 0 : 1);
            this.f4118c.reportPlaybackMetrics(this.f4125j.build());
        }
        this.f4125j = null;
        this.f4124i = null;
        this.f4141z = 0;
        this.f4139x = 0;
        this.f4140y = 0;
        this.f4133r = null;
        this.f4134s = null;
        this.f4135t = null;
        this.f4115A = false;
    }

    @SuppressLint({"SwitchIntDef"})
    private static int w0(int i5) {
        switch (N0.G.V(i5)) {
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

    private static K0.m x0(v5.t<K0.I.a> tVar) {
        K0.m mVar;
        v5.Y yK = tVar.k();
        while (yK.hasNext()) {
            K0.I.a aVar = (K0.I.a) yK.next();
            for (int i5 = 0; i5 < aVar.f1726a; i5++) {
                if (aVar.g(i5) && (mVar = aVar.b(i5).f1912r) != null) {
                    return mVar;
                }
            }
        }
        return null;
    }

    private static int y0(K0.m mVar) {
        for (int i5 = 0; i5 < mVar.f1840d; i5++) {
            UUID uuid = mVar.c(i5).f1842b;
            if (uuid.equals(C0400g.f1800d)) {
                return 3;
            }
            if (uuid.equals(C0400g.f1801e)) {
                return 2;
            }
            if (uuid.equals(C0400g.f1799c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a z0(PlaybackException playbackException, Context context, boolean z4) {
        int i5;
        boolean z5;
        if (playbackException.f9838a == 1001) {
            return new a(20, 0);
        }
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            z5 = exoPlaybackException.f10071j == 1;
            i5 = exoPlaybackException.f10075n;
        } else {
            i5 = 0;
            z5 = false;
        }
        Throwable th = (Throwable) C0574a.e(playbackException.getCause());
        if (!(th instanceof IOException)) {
            if (z5 && (i5 == 0 || i5 == 1)) {
                return new a(35, 0);
            }
            if (z5 && i5 == 3) {
                return new a(15, 0);
            }
            if (z5 && i5 == 2) {
                return new a(23, 0);
            }
            if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
                return new a(13, N0.G.W(((MediaCodecRenderer.DecoderInitializationException) th).f10872d));
            }
            if (th instanceof MediaCodecDecoderException) {
                return new a(14, ((MediaCodecDecoderException) th).f10800c);
            }
            if (th instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th instanceof AudioSink.InitializationException) {
                return new a(17, ((AudioSink.InitializationException) th).f10277a);
            }
            if (th instanceof AudioSink.WriteException) {
                return new a(18, ((AudioSink.WriteException) th).f10282a);
            }
            if (!(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(w0(errorCode), errorCode);
        }
        if (th instanceof HttpDataSource$InvalidResponseCodeException) {
            return new a(5, ((HttpDataSource$InvalidResponseCodeException) th).f9945d);
        }
        if ((th instanceof HttpDataSource$InvalidContentTypeException) || (th instanceof ParserException)) {
            return new a(z4 ? 10 : 11, 0);
        }
        boolean z6 = th instanceof HttpDataSource$HttpDataSourceException;
        if (z6 || (th instanceof UdpDataSource.UdpDataSourceException)) {
            if (N0.r.d(context).f() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th.getCause();
            if (cause instanceof UnknownHostException) {
                return new a(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new a(7, 0);
            }
            return (z6 && ((HttpDataSource$HttpDataSourceException) th).f9943c == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (playbackException.f9838a == 1002) {
            return new a(21, 0);
        }
        if (!(th instanceof DrmSession.DrmSessionException)) {
            if (!(th instanceof FileDataSource.FileDataSourceException) || !(th.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) C0574a.e(th.getCause())).getCause();
            return (N0.G.f3052a >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) C0574a.e(th.getCause());
        int i6 = N0.G.f3052a;
        if (i6 >= 21 && (th2 instanceof MediaDrm.MediaDrmStateException)) {
            int iW = N0.G.W(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
            return new a(w0(iW), iW);
        }
        if (i6 >= 23 && (th2 instanceof MediaDrmResetException)) {
            return new a(27, 0);
        }
        if (th2 instanceof NotProvisionedException) {
            return new a(24, 0);
        }
        if (th2 instanceof DeniedByServerException) {
            return new a(29, 0);
        }
        if (th2 instanceof UnsupportedDrmException) {
            return new a(23, 0);
        }
        return th2 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new a(28, 0) : new a(30, 0);
    }

    @Override // S0.InterfaceC0592b
    public void A(InterfaceC0592b.a aVar, PlaybackException playbackException) {
        this.f4129n = playbackException;
    }

    public LogSessionId B0() {
        return this.f4118c.getSessionId();
    }

    @Override // S0.InterfaceC0592b
    public void M(InterfaceC0592b.a aVar, K0.L l5) {
        b bVar = this.f4130o;
        if (bVar != null) {
            K0.r rVar = bVar.f4144a;
            if (rVar.f1915u == -1) {
                this.f4130o = new b(rVar.a().t0(l5.f1736a).Y(l5.f1737b).K(), bVar.f4145b, bVar.f4146c);
            }
        }
    }

    @Override // S0.InterfaceC0592b
    public void U(InterfaceC0592b.a aVar, int i5, long j5, long j6) {
        androidx.media3.exoplayer.source.r.b bVar = aVar.f4009d;
        if (bVar != null) {
            String strB = this.f4117b.b(aVar.f4007b, (androidx.media3.exoplayer.source.r.b) C0574a.e(bVar));
            Long l5 = this.f4123h.get(strB);
            Long l6 = this.f4122g.get(strB);
            this.f4123h.put(strB, Long.valueOf((l5 == null ? 0L : l5.longValue()) + j5));
            this.f4122g.put(strB, Long.valueOf((l6 != null ? l6.longValue() : 0L) + ((long) i5)));
        }
    }

    @Override // S0.InterfaceC0592b
    public void X(InterfaceC0592b.a aVar, Y0.j jVar) {
        if (aVar.f4009d == null) {
            return;
        }
        b bVar = new b((K0.r) C0574a.e(jVar.f5278c), jVar.f5279d, this.f4117b.b(aVar.f4007b, (androidx.media3.exoplayer.source.r.b) C0574a.e(aVar.f4009d)));
        int i5 = jVar.f5277b;
        if (i5 != 0) {
            if (i5 == 1) {
                this.f4131p = bVar;
                return;
            } else if (i5 != 2) {
                if (i5 != 3) {
                    return;
                }
                this.f4132q = bVar;
                return;
            }
        }
        this.f4130o = bVar;
    }

    @Override // S0.InterfaceC0592b
    public void j0(InterfaceC0592b.a aVar, Y0.i iVar, Y0.j jVar, IOException iOException, boolean z4) {
        this.f4137v = jVar.f5276a;
    }

    @Override // S0.t1.a
    public void m0(InterfaceC0592b.a aVar, String str, boolean z4) {
        androidx.media3.exoplayer.source.r.b bVar = aVar.f4009d;
        if ((bVar == null || !bVar.b()) && str.equals(this.f4124i)) {
            v0();
        }
        this.f4122g.remove(str);
        this.f4123h.remove(str);
    }

    @Override // S0.InterfaceC0592b
    public void o(K0.A a5, InterfaceC0592b.C0045b c0045b) {
        if (c0045b.d() == 0) {
            return;
        }
        F0(c0045b);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        L0(a5, c0045b);
        H0(jElapsedRealtime);
        J0(a5, c0045b, jElapsedRealtime);
        G0(jElapsedRealtime);
        I0(a5, c0045b, jElapsedRealtime);
        if (c0045b.a(1028)) {
            this.f4117b.c(c0045b.c(1028));
        }
    }

    @Override // S0.t1.a
    public void q(InterfaceC0592b.a aVar, String str) {
        androidx.media3.exoplayer.source.r.b bVar = aVar.f4009d;
        if (bVar == null || !bVar.b()) {
            v0();
            this.f4124i = str;
            this.f4125j = N0.a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.4.0");
            N0(aVar.f4007b, aVar.f4009d);
        }
    }

    @Override // S0.InterfaceC0592b
    public void y(InterfaceC0592b.a aVar, K0.A.e eVar, K0.A.e eVar2, int i5) {
        if (i5 == 1) {
            this.f4136u = true;
        }
        this.f4126k = i5;
    }

    @Override // S0.InterfaceC0592b
    public void z(InterfaceC0592b.a aVar, R0.b bVar) {
        this.f4139x += bVar.f3790g;
        this.f4140y += bVar.f3788e;
    }

    @Override // S0.t1.a
    public void V(InterfaceC0592b.a aVar, String str) {
    }

    @Override // S0.t1.a
    public void k0(InterfaceC0592b.a aVar, String str, String str2) {
    }
}
