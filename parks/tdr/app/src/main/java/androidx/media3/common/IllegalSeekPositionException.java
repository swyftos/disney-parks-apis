package androidx.media3.common;

import K0.E;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f9827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9829c;

    public IllegalSeekPositionException(E e5, int i5, long j5) {
        this.f9827a = e5;
        this.f9828b = i5;
        this.f9829c = j5;
    }
}
