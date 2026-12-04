package com.contentsquare.android.sdk;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.i8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0183i8 {
    public final /* synthetic */ Continuation<InterfaceC0153f8> a;

    public C0183i8(SafeContinuation safeContinuation) {
        this.a = safeContinuation;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "error");
        Continuation<InterfaceC0153f8> continuation = this.a;
        Result.Companion companion = Result.Companion;
        continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException(str))));
    }

    public final void a(@NotNull C0173h8.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "result");
        this.a.resumeWith(Result.constructor-impl(aVar));
    }
}
