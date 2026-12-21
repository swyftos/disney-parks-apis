package com.contentsquare.android.sdk;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.i8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0213i8 {
    public final /* synthetic */ Continuation<InterfaceC0183f8> a;

    public C0213i8(SafeContinuation safeContinuation) {
        this.a = safeContinuation;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "error");
        Continuation<InterfaceC0183f8> continuation = this.a;
        Result.Companion companion = Result.Companion;
        continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException(str))));
    }

    public final void a(@NotNull C0203h8.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "result");
        this.a.resumeWith(Result.constructor-impl(aVar));
    }
}
