package androidx.media3.common;

import M0.G;
import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class PlaybackException extends Exception {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f19184d = G.y0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f19185e = G.y0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19186f = G.y0(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f19187g = G.y0(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f19188h = G.y0(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f19189i = G.y0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f19192c;

    protected PlaybackException(String str, Throwable th, int i10, Bundle bundle, long j10) {
        super(str, th);
        this.f19190a = i10;
        this.f19192c = bundle;
        this.f19191b = j10;
    }
}
