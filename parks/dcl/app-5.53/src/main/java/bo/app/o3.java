package bo.app;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class o3 extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(String str, Throwable th) {
        super(str, th);
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(th, "innerException");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "message");
    }
}
