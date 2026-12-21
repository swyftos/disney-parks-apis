package com.contentsquare.android.sdk;

import com.contentsquare.android.api.Currencies;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.k7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$terminateTelemetryService$1", f = "TelemetryManager.kt", i = {}, l = {Currencies.ERN}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTelemetryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$terminateTelemetryService$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n1855#2,2:279\n*S KotlinDebug\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$terminateTelemetryService$1\n*L\n231#1:279,2\n*E\n"})
public final class C0232k7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Iterator a;
    public int b;
    public final /* synthetic */ C0202h7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0232k7(C0202h7 c0202h7, Continuation<? super C0232k7> continuation) {
        super(2, continuation);
        this.c = c0202h7;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new C0232k7(this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new C0232k7(this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                it = this.c.j.iterator();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.a;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                InterfaceC0132a7 interfaceC0132a7 = (InterfaceC0132a7) it.next();
                this.a = it;
                this.b = 1;
                if (interfaceC0132a7.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            Q2.a(this.c.i, "Failed to stop agent when terminate Telemetry service", e);
        }
        return Unit.INSTANCE;
    }
}
