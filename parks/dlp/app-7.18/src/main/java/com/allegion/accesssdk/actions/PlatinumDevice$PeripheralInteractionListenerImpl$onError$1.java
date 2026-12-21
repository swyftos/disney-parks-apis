package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.enums.PayloadState;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.DeviceAccessibleDelegate;
import com.allegion.accesssdk.models.responses.AccessResponse;
import com.allegion.accesssdk.utilities.StringHelper;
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
@DebugMetadata(c = "com.allegion.accesssdk.actions.PlatinumDevice$PeripheralInteractionListenerImpl$onError$1", f = "PlatinumDevice.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PlatinumDevice$PeripheralInteractionListenerImpl$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Exception $exception;
    int label;
    final /* synthetic */ PlatinumDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlatinumDevice$PeripheralInteractionListenerImpl$onError$1(PlatinumDevice platinumDevice, Exception exc, Continuation<? super PlatinumDevice$PeripheralInteractionListenerImpl$onError$1> continuation) {
        super(2, continuation);
        this.this$0 = platinumDevice;
        this.$exception = exc;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PlatinumDevice$PeripheralInteractionListenerImpl$onError$1(this.this$0, this.$exception, continuation);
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
        DeviceAccessibleDelegate delegate2 = this.this$0.getDelegate();
        if (delegate2 != null) {
            Exception exc = this.$exception;
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            delegate2.onPayloadError(new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_perform_ble_operation_error_description), companion.getString(R.string.ble_operation_exception_caught_failure_reason), companion.getString(R.string.reattempt_device_operation_or_reauthenticate_recovery_suggestion), null, 32, null));
        }
        return Unit.INSTANCE;
    }
}
