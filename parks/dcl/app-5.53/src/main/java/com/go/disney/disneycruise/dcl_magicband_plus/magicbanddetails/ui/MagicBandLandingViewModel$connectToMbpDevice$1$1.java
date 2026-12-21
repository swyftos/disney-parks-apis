package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui;

import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionStatus;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.model.HawkeyeMbpInfoWithDetails;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.DecideFirmwareUpdateTypeKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$connectToMbpDevice$1$1", f = "MagicBandLandingViewModel.kt", i = {0, 1, 2, 3, 3}, l = {548, 1053, 585, 1064}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "connectionStatus", "connectionStatus", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$0", "L$0", "L$1"})
@Instrumented
@SourceDebugExtension({"SMAP\nMagicBandLandingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicBandLandingViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandLandingViewModel$connectToMbpDevice$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,1047:1\n116#2,11:1048\n116#2,11:1059\n*S KotlinDebug\n*F\n+ 1 MagicBandLandingViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandLandingViewModel$connectToMbpDevice$1$1\n*L\n564#1:1048,11\n590#1:1059,11\n*E\n"})
final class MagicBandLandingViewModel$connectToMbpDevice$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HawkeyeDevice $device;
    final /* synthetic */ HawkeyeMbpInfoWithDetails $mbpDevice;
    final /* synthetic */ String $vid;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MagicBandLandingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MagicBandLandingViewModel$connectToMbpDevice$1$1(MagicBandLandingViewModel magicBandLandingViewModel, String str, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, HawkeyeDevice hawkeyeDevice, Continuation<? super MagicBandLandingViewModel$connectToMbpDevice$1$1> continuation) {
        super(2, continuation);
        this.this$0 = magicBandLandingViewModel;
        this.$vid = str;
        this.$mbpDevice = hawkeyeMbpInfoWithDetails;
        this.$device = hawkeyeDevice;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MagicBandLandingViewModel$connectToMbpDevice$1$1 magicBandLandingViewModel$connectToMbpDevice$1$1 = new MagicBandLandingViewModel$connectToMbpDevice$1$1(this.this$0, this.$vid, this.$mbpDevice, this.$device, continuation);
        magicBandLandingViewModel$connectToMbpDevice$1$1.L$0 = obj;
        return magicBandLandingViewModel$connectToMbpDevice$1$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:37:0x0142  */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        CoroutineScope coroutineScope;
        HawkeyeMBPlusConnectionStatus hawkeyeMBPlusConnectionStatus;
        Mutex mutex;
        MagicBandLandingViewModel magicBandLandingViewModel;
        Mutex mutex2;
        MagicBandLandingViewModel magicBandLandingViewModel2;
        HawkeyeMBPlusConnectionStatus hawkeyeMBPlusConnectionStatus2;
        MagicBandLandingViewModel magicBandLandingViewModel3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            CoroutineDispatcher io = Dispatchers.getIO();
            MagicBandLandingViewModel$connectToMbpDevice$1$1$connectionStatus$1 magicBandLandingViewModel$connectToMbpDevice$1$1$connectionStatus$1 = new MagicBandLandingViewModel$connectToMbpDevice$1$1$connectionStatus$1(this.this$0, this.$vid, this.$device, null);
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = BuildersKt.withContext(io, magicBandLandingViewModel$connectToMbpDevice$1$1$connectionStatus$1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    HawkeyeMBPlusConnectionStatus hawkeyeMBPlusConnectionStatus3 = (HawkeyeMBPlusConnectionStatus) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    hawkeyeMBPlusConnectionStatus = hawkeyeMBPlusConnectionStatus3;
                    mutex2 = this.this$0.hubMutex;
                    magicBandLandingViewModel2 = this.this$0;
                    this.L$0 = hawkeyeMBPlusConnectionStatus;
                    this.L$1 = mutex2;
                    this.L$2 = magicBandLandingViewModel2;
                    this.label = 4;
                    if (mutex2.lock((Object) null, this) != coroutine_suspended) {
                        hawkeyeMBPlusConnectionStatus2 = hawkeyeMBPlusConnectionStatus;
                        magicBandLandingViewModel3 = magicBandLandingViewModel2;
                    }
                    return coroutine_suspended;
                }
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                magicBandLandingViewModel3 = (MagicBandLandingViewModel) this.L$2;
                mutex2 = (Mutex) this.L$1;
                hawkeyeMBPlusConnectionStatus2 = (HawkeyeMBPlusConnectionStatus) this.L$0;
                ResultKt.throwOnFailure(obj);
                try {
                    magicBandLandingViewModel3.magicBandPlusHub = ((HawkeyeMBPlusConnectionStatus.Connected) hawkeyeMBPlusConnectionStatus2).getHub();
                    Unit unit = Unit.INSTANCE;
                    return Unit.INSTANCE;
                } finally {
                    mutex2.unlock((Object) null);
                }
            }
            magicBandLandingViewModel = (MagicBandLandingViewModel) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
            try {
                magicBandLandingViewModel.magicBandPlusHub = null;
                Unit unit2 = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mutex.unlock((Object) null);
            }
        }
        coroutineScope = (CoroutineScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        hawkeyeMBPlusConnectionStatus = (HawkeyeMBPlusConnectionStatus) obj;
        if (hawkeyeMBPlusConnectionStatus instanceof HawkeyeMBPlusConnectionStatus.Connected) {
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                LogInstrumentation.d("MagicBandLandingViewModel", "Context not active");
                this.this$0.updateUIToNotConnectedState();
                Mutex mutex3 = this.this$0.hubMutex;
                MagicBandLandingViewModel magicBandLandingViewModel4 = this.this$0;
                this.L$0 = mutex3;
                this.L$1 = magicBandLandingViewModel4;
                this.label = 2;
                if (mutex3.lock((Object) null, this) != coroutine_suspended) {
                    mutex = mutex3;
                    magicBandLandingViewModel = magicBandLandingViewModel4;
                    magicBandLandingViewModel.magicBandPlusHub = null;
                    Unit unit3 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                }
            } else {
                HawkeyeMBPlusConnectionStatus.Connected connected = (HawkeyeMBPlusConnectionStatus.Connected) hawkeyeMBPlusConnectionStatus;
                MagicBandPlusHub hub = connected.getHub();
                LogInstrumentation.d("MagicBandLandingViewModel", "mbpHub:: " + hub + " :: vid:: " + this.$vid + " :: magicBandPlusHub:: " + this.this$0.magicBandPlusHub);
                HawkeyePeripheralDeviceStatus deviceStatus = connected.getDeviceStatus();
                StringBuilder sb = new StringBuilder();
                sb.append("connection device status:: ");
                sb.append(deviceStatus);
                LogInstrumentation.d("MagicBandLandingViewModel", sb.toString());
                this.this$0.updateType = DecideFirmwareUpdateTypeKt.decideFirmwareUpdateType(connected.getDeviceStatus().getVersions(), this.this$0.firmwareUpdateData);
                this.this$0.checkAndReportBandUpdate(this.$mbpDevice);
                MagicBandLandingViewModel magicBandLandingViewModel5 = this.this$0;
                HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.$mbpDevice;
                HawkeyePeripheralDeviceStatus deviceStatus2 = connected.getDeviceStatus();
                this.L$0 = hawkeyeMBPlusConnectionStatus;
                this.label = 3;
                if (magicBandLandingViewModel5.updateMagicBandPlusInformation(hawkeyeMbpInfoWithDetails, hub, deviceStatus2, this) != coroutine_suspended) {
                    mutex2 = this.this$0.hubMutex;
                    magicBandLandingViewModel2 = this.this$0;
                    this.L$0 = hawkeyeMBPlusConnectionStatus;
                    this.L$1 = mutex2;
                    this.L$2 = magicBandLandingViewModel2;
                    this.label = 4;
                    if (mutex2.lock((Object) null, this) != coroutine_suspended) {
                        hawkeyeMBPlusConnectionStatus2 = hawkeyeMBPlusConnectionStatus;
                        magicBandLandingViewModel3 = magicBandLandingViewModel2;
                        magicBandLandingViewModel3.magicBandPlusHub = ((HawkeyeMBPlusConnectionStatus.Connected) hawkeyeMBPlusConnectionStatus2).getHub();
                        Unit unit4 = Unit.INSTANCE;
                    }
                }
            }
            return coroutine_suspended;
        }
        if (!(hawkeyeMBPlusConnectionStatus instanceof HawkeyeMBPlusConnectionStatus.NotConnected)) {
            throw new NoWhenBranchMatchedException();
        }
        HawkeyeDevice hawkeyeDevice = this.$device;
        ((HawkeyeMBPlusConnectionStatus.NotConnected) hawkeyeMBPlusConnectionStatus).getException().printStackTrace();
        LogInstrumentation.d("MagicBandLandingViewModel", "updateUIToNotConnectedState:Device " + hawkeyeDevice + " with exception:: " + Unit.INSTANCE);
        this.this$0.setBatteryStatusToNotConnected();
        this.this$0.updateUIToNotConnectedState();
        return Unit.INSTANCE;
    }
}
