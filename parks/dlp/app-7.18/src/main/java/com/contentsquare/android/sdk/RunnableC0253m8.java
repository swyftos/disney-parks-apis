package com.contentsquare.android.sdk;

import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.m8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class RunnableC0253m8 implements Runnable {
    public final /* synthetic */ CancellableContinuation<Unit> a;

    public RunnableC0253m8(CancellableContinuationImpl cancellableContinuationImpl) {
        this.a = cancellableContinuationImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CancellableContinuation<Unit> cancellableContinuation = this.a;
        Result.Companion companion = Result.Companion;
        cancellableContinuation.resumeWith(Result.constructor-impl(Unit.INSTANCE));
    }
}
