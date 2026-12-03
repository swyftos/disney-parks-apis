package androidx.media3.exoplayer;

import N0.C0574a;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class ExoPlaybackException extends PlaybackException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f10065q = N0.G.y0(1001);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f10066r = N0.G.y0(1002);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f10067s = N0.G.y0(1003);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f10068t = N0.G.y0(1004);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f10069u = N0.G.y0(1005);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f10070v = N0.G.y0(1006);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10071j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f10072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final K0.r f10074m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f10075n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r.b f10076o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final boolean f10077p;

    private ExoPlaybackException(int i5, Throwable th, int i6) {
        this(i5, th, null, i6, null, -1, null, 4, false);
    }

    public static ExoPlaybackException b(Throwable th, String str, int i5, K0.r rVar, int i6, boolean z4, int i7) {
        if (rVar == null) {
            i6 = 4;
        }
        return new ExoPlaybackException(1, th, null, i7, str, i5, rVar, i6, z4);
    }

    public static ExoPlaybackException c(IOException iOException, int i5) {
        return new ExoPlaybackException(0, iOException, i5);
    }

    public static ExoPlaybackException d(RuntimeException runtimeException, int i5) {
        return new ExoPlaybackException(2, runtimeException, i5);
    }

    private static String e(int i5, String str, String str2, int i6, K0.r rVar, int i7) {
        String str3;
        if (i5 == 0) {
            str3 = "Source error";
        } else if (i5 != 1) {
            str3 = i5 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i6 + ", format=" + rVar + ", format_supported=" + N0.G.X(i7);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    ExoPlaybackException a(androidx.media3.exoplayer.source.r.b bVar) {
        return new ExoPlaybackException((String) N0.G.h(getMessage()), getCause(), this.f9838a, this.f10071j, this.f10072k, this.f10073l, this.f10074m, this.f10075n, bVar, this.f9839b, this.f10077p);
    }

    private ExoPlaybackException(int i5, Throwable th, String str, int i6, String str2, int i7, K0.r rVar, int i8, boolean z4) {
        this(e(i5, str, str2, i7, rVar, i8), th, i6, i5, str2, i7, rVar, i8, null, SystemClock.elapsedRealtime(), z4);
    }

    private ExoPlaybackException(String str, Throwable th, int i5, int i6, String str2, int i7, K0.r rVar, int i8, androidx.media3.exoplayer.source.r.b bVar, long j5, boolean z4) {
        super(str, th, i5, Bundle.EMPTY, j5);
        C0574a.a(!z4 || i6 == 1);
        C0574a.a(th != null || i6 == 3);
        this.f10071j = i6;
        this.f10072k = str2;
        this.f10073l = i7;
        this.f10074m = rVar;
        this.f10075n = i8;
        this.f10076o = bVar;
        this.f10077p = z4;
    }
}
