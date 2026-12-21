package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui;

import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionStatus;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$connectToMbpDevice$1$1$connectionStatus$1", f = "MagicBandLandingViewModel.kt", i = {}, l = {549}, m = "invokeSuspend", n = {}, s = {})
final class MagicBandLandingViewModel$connectToMbpDevice$1$1$connectionStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeMBPlusConnectionStatus>, Object> {
    final /* synthetic */ HawkeyeDevice $device;
    final /* synthetic */ String $vid;
    int label;
    final /* synthetic */ MagicBandLandingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MagicBandLandingViewModel$connectToMbpDevice$1$1$connectionStatus$1(MagicBandLandingViewModel magicBandLandingViewModel, String str, HawkeyeDevice hawkeyeDevice, Continuation<? super MagicBandLandingViewModel$connectToMbpDevice$1$1$connectionStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = magicBandLandingViewModel;
        this.$vid = str;
        this.$device = hawkeyeDevice;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MagicBandLandingViewModel$connectToMbpDevice$1$1$connectionStatus$1(this.this$0, this.$vid, this.$device, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeMBPlusConnectionStatus> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        HawkeyeMBPlusConnectionUseCase hawkeyeMBPlusConnectionUseCase = this.this$0.connectionUseCase;
        String str = this.$vid;
        HawkeyeDevice hawkeyeDevice = this.$device;
        MagicBandPlusHub magicBandPlusHub = this.this$0.magicBandPlusHub;
        long j = MagicBandLandingViewModel.CONNECTION_TIMEOUT_IN_MILLIS;
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this.this$0);
        this.label = 1;
        Object objInvoke = hawkeyeMBPlusConnectionUseCase.invoke(str, hawkeyeDevice, magicBandPlusHub, j, viewModelScope, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }
}
