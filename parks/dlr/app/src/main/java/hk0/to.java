package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class to extends ip {
    public final String c;
    public final Throwable d;

    public to(String str) {
        this(str, (Throwable) null, 6);
    }

    @Override // hk0.ip, java.lang.Throwable
    public final Throwable getCause() {
        return this.d;
    }

    @Override // hk0.ip, java.lang.Throwable
    public final String getMessage() {
        return this.c;
    }

    public /* synthetic */ to(String str, Throwable th, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : th, (i & 4) != 0 ? rn.UNKNOWN : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to(String str, Throwable th, rn setupErrorTag) {
        super(str, th);
        Intrinsics.checkNotNullParameter(setupErrorTag, "setupErrorTag");
        this.c = str;
        this.d = th;
    }

    public to(Throwable th) {
        this(th.getMessage(), th, 4);
    }
}
