package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.enums.PayloadState;
import com.allegion.accesssdk.interfaces.DeviceAccessibleDelegate;
import com.allegion.accesssdk.models.responses.AccessResponse;
import kotlin.Metadata;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.allegion.accesssdk.actions.PlatinumDevice$PeripheralInteractionListenerImpl$onDisconnectPeripheral$1", f = "PlatinumDevice.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PlatinumDevice$PeripheralInteractionListenerImpl$onDisconnectPeripheral$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PlatinumDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlatinumDevice$PeripheralInteractionListenerImpl$onDisconnectPeripheral$1(PlatinumDevice platinumDevice, Continuation<? super PlatinumDevice$PeripheralInteractionListenerImpl$onDisconnectPeripheral$1> continuation) {
        super(2, continuation);
        this.this$0 = platinumDevice;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PlatinumDevice$PeripheralInteractionListenerImpl$onDisconnectPeripheral$1(this.this$0, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DeviceAccessibleDelegate delegate = this.this$0.getDelegate();
        if (delegate != null) {
            delegate.onPayloadStateChanged(new AccessResponse(this.this$0, PayloadState.IDLE));
        }
        return Unit.INSTANCE;
    }
}
