package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mf extends wh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf(String message, Throwable throwable) {
        super(throwable, 0);
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
