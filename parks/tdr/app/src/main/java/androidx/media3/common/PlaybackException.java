package androidx.media3.common;

import N0.G;
import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class PlaybackException extends Exception {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f9832d = G.y0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f9833e = G.y0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f9834f = G.y0(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f9835g = G.y0(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f9836h = G.y0(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f9837i = G.y0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f9840c;

    protected PlaybackException(String str, Throwable th, int i5, Bundle bundle, long j5) {
        super(str, th);
        this.f9838a = i5;
        this.f9840c = bundle;
        this.f9839b = j5;
    }
}
