package com.contentsquare.android.sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TelemetryEventAgent", f = "TelemetryEventAgent.kt", i = {0}, l = {97}, m = "storeOnDisk", n = {"this"}, s = {"L$0"})
public final class C0162d7 extends ContinuationImpl {
    public C0152c7 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C0152c7 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0162d7(C0152c7 c0152c7, Continuation<? super C0162d7> continuation) {
        super(continuation);
        this.c = c0152c7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(this);
    }
}
