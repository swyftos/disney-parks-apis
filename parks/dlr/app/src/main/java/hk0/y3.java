package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class y3 extends ip {
    public final String c;
    public final Throwable d;

    /* JADX WARN: Multi-variable type inference failed */
    public y3(Exception exc) {
        this(null, exc, 0 == true ? 1 : 0, 4);
    }

    @Override // hk0.ip, java.lang.Throwable
    public final Throwable getCause() {
        return this.d;
    }

    @Override // hk0.ip, java.lang.Throwable
    public final String getMessage() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y3(String str) {
        this(str, null, 0 == true ? 1 : 0, 6);
    }

    public /* synthetic */ y3(String str, Exception exc, w2 w2Var, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : exc, (i & 4) != 0 ? w2.UNKNOWN : w2Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(String str, Throwable th, w2 processingErrorTag) {
        super(str, th);
        Intrinsics.checkNotNullParameter(processingErrorTag, "processingErrorTag");
        this.c = str;
        this.d = th;
    }
}
