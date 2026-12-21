package androidx.media3.exoplayer;

import M0.C1466a;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class ExoPlaybackException extends PlaybackException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19417q = M0.G.y0(1001);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f19418r = M0.G.y0(1002);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f19419s = M0.G.y0(1003);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f19420t = M0.G.y0(1004);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f19421u = M0.G.y0(1005);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f19422v = M0.G.y0(1006);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f19424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J0.r f19426m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f19427n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r.b f19428o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final boolean f19429p;

    private ExoPlaybackException(int i10, Throwable th, int i11) {
        this(i10, th, null, i11, null, -1, null, 4, false);
    }

    public static ExoPlaybackException b(Throwable th, String str, int i10, J0.r rVar, int i11, boolean z10, int i12) {
        if (rVar == null) {
            i11 = 4;
        }
        return new ExoPlaybackException(1, th, null, i12, str, i10, rVar, i11, z10);
    }

    public static ExoPlaybackException c(IOException iOException, int i10) {
        return new ExoPlaybackException(0, iOException, i10);
    }

    public static ExoPlaybackException d(RuntimeException runtimeException, int i10) {
        return new ExoPlaybackException(2, runtimeException, i10);
    }

    private static String e(int i10, String str, String str2, int i11, J0.r rVar, int i12) {
        String str3;
        if (i10 == 0) {
            str3 = "Source error";
        } else if (i10 != 1) {
            str3 = i10 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i11 + ", format=" + rVar + ", format_supported=" + M0.G.X(i12);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    ExoPlaybackException a(androidx.media3.exoplayer.source.r.b bVar) {
        return new ExoPlaybackException((String) M0.G.h(getMessage()), getCause(), this.f19190a, this.f19423j, this.f19424k, this.f19425l, this.f19426m, this.f19427n, bVar, this.f19191b, this.f19429p);
    }

    private ExoPlaybackException(int i10, Throwable th, String str, int i11, String str2, int i12, J0.r rVar, int i13, boolean z10) {
        this(e(i10, str, str2, i12, rVar, i13), th, i11, i10, str2, i12, rVar, i13, null, SystemClock.elapsedRealtime(), z10);
    }

    private ExoPlaybackException(String str, Throwable th, int i10, int i11, String str2, int i12, J0.r rVar, int i13, androidx.media3.exoplayer.source.r.b bVar, long j10, boolean z10) {
        super(str, th, i10, Bundle.EMPTY, j10);
        C1466a.a(!z10 || i11 == 1);
        C1466a.a(th != null || i11 == 3);
        this.f19423j = i11;
        this.f19424k = str2;
        this.f19425l = i12;
        this.f19426m = rVar;
        this.f19427n = i13;
        this.f19428o = bVar;
        this.f19429p = z10;
    }
}
