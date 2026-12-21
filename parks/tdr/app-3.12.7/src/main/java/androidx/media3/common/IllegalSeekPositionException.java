package androidx.media3.common;

import J0.E;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f19179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19181c;

    public IllegalSeekPositionException(E e10, int i10, long j10) {
        this.f19179a = e10;
        this.f19180b = i10;
        this.f19181c = j10;
    }
}
