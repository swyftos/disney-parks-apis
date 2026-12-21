package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings;

import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$updateSetting$1$1$1", f = "HawkeyeSettingsModalViewModel.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeSettingsModalViewModel$updateSetting$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MagicBandPlusHub $hub;
    final /* synthetic */ HawkeyePeripheralDeviceStatus $status;
    final /* synthetic */ Function3<MagicBandPlusHub, HawkeyePeripheralDeviceStatus, Continuation<? super Unit>, Object> $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeSettingsModalViewModel$updateSetting$1$1$1(Function3<? super MagicBandPlusHub, ? super HawkeyePeripheralDeviceStatus, ? super Continuation<? super Unit>, ? extends Object> function3, MagicBandPlusHub magicBandPlusHub, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, Continuation<? super HawkeyeSettingsModalViewModel$updateSetting$1$1$1> continuation) {
        super(2, continuation);
        this.$task = function3;
        this.$hub = magicBandPlusHub;
        this.$status = hawkeyePeripheralDeviceStatus;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HawkeyeSettingsModalViewModel$updateSetting$1$1$1(this.$task, this.$hub, this.$status, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function3<MagicBandPlusHub, HawkeyePeripheralDeviceStatus, Continuation<? super Unit>, Object> function3 = this.$task;
            MagicBandPlusHub magicBandPlusHub = this.$hub;
            HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = this.$status;
            this.label = 1;
            if (function3.invoke(magicBandPlusHub, hawkeyePeripheralDeviceStatus, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
