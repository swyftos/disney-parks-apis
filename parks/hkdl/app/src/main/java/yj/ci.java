package yj;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ci {
    public final /* synthetic */ SafeContinuation a;

    public ci(SafeContinuation safeContinuation) {
        this.a = safeContinuation;
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "error");
        SafeContinuation safeContinuation = this.a;
        Result.Companion companion = Result.Companion;
        safeContinuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException(str))));
    }
}
