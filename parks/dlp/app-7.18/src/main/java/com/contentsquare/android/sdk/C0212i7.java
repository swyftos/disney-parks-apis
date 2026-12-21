package com.contentsquare.android.sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.i7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$flushTelemetryService$1", f = "TelemetryManager.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
public final class C0212i7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ C0202h7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0212i7(C0202h7 c0202h7, Continuation<? super C0212i7> continuation) {
        super(2, continuation);
        this.b = c0202h7;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new C0212i7(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new C0212i7(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0202h7 c0202h7 = this.b;
                this.a = 1;
                if (C0202h7.a(c0202h7, "forced", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            C0282p7 c0282p7 = this.b.a;
            c0282p7.a.clear();
            c0282p7.b.clear();
            c0282p7.c = new JSONObject();
            c0282p7.d = new JSONObject();
            c0282p7.e = new JSONObject();
            c0282p7.f = new JSONObject();
            this.b.i.d("Flush & stop Telemetry service");
        } catch (Exception e) {
            Q2.a(this.b.i, "Failed to process report when flush Telemetry service", e);
        }
        return Unit.INSTANCE;
    }
}
