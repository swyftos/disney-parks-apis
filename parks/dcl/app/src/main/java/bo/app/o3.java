package bo.app;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class o3 extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(String message, Throwable innerException) {
        super(message, innerException);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(innerException, "innerException");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
