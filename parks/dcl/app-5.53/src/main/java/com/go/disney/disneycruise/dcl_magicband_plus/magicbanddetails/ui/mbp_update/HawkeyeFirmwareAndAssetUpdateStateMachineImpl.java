package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeConfiguration$HawkeyeMediaTypeConfiguration;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.GetFirmwareImageUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.HawkeyeConnectToRetryUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.result.ResultExtKt;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u001dJ.\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0082@¢\u0006\u0002\u0010#J&\u0010$\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0082@¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010'J\u001a\u0010)\u001a\u00020\u00182\n\u0010*\u001a\u00060+j\u0002`,H\u0082@¢\u0006\u0002\u0010-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateStateMachineImpl;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateStateMachine;", "uploadNewMbpThemeAssets", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;", "getFirmwareImageUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/GetFirmwareImageUseCase;", "headless", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "connectWithRetry", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/HawkeyeConnectToRetryUseCase;", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/GetFirmwareImageUseCase;Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;Lcom/disney/wdpro/analytics/CrashHelper;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/HawkeyeConnectToRetryUseCase;)V", "_currentStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateState;", "currentStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "mbpConfiguration", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;", "start", "", "mbpHub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "updateConfig", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveToAssetInstall", "firmwareVersion", "", "firmwareImage", "", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveToFirmwareUpdate", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listenToConnection", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectedWhenAvailable", "failureAndTrackError", "failure", "Lcom/disney/wdpro/ma/support/core/result/Result$Failure;", "Lcom/disney/wdpro/ma/support/core/result/MAFailure;", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeFirmwareAndAssetUpdateStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeFirmwareAndAssetUpdateStateMachine.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateStateMachineImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,148:1\n1187#2,2:149\n1261#2,4:151\n62#3,2:155\n80#3,2:157\n*S KotlinDebug\n*F\n+ 1 HawkeyeFirmwareAndAssetUpdateStateMachine.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateStateMachineImpl\n*L\n88#1:149,2\n88#1:151,4\n136#1:155,2\n138#1:157,2\n*E\n"})
public final class HawkeyeFirmwareAndAssetUpdateStateMachineImpl implements HawkeyeFirmwareAndAssetUpdateStateMachine {
    private final MutableStateFlow<HawkeyeFirmwareAndAssetUpdateState> _currentStateFlow;
    private final HawkeyeConnectToRetryUseCase connectWithRetry;
    private final CrashHelper crashHelper;
    private final StateFlow<HawkeyeFirmwareAndAssetUpdateState> currentStateFlow;
    private final GetFirmwareImageUseCase getFirmwareImageUseCase;
    private final HawkeyeHeadless headless;
    private HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus mbpConfiguration;
    private final HawkeyeUploadNewMbpThemeToBandUseCase uploadNewMbpThemeAssets;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$connectedWhenAvailable$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0}, l = {135}, m = "connectedWhenAvailable", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this.connectedWhenAvailable(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$listenToConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0, 0, 1}, l = {120, 127}, m = "listenToConnection", n = {"this", "mbpHub", "this"}, s = {"L$0", "L$1", "L$0"})
    static final class C05661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05661(Continuation<? super C05661> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this.listenToConnection(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$moveToAssetInstall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {86, 89, 95, 96}, m = "moveToAssetInstall", n = {"this", "mbpHub", "updateConfig", "firmwareVersion", "firmwareImage", "this", "mbpHub", "firmwareVersion", "firmwareImage"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
    static final class C05671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C05671(Continuation<? super C05671> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this.moveToAssetInstall(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0, 0, 0}, l = {62, 71}, m = "start", n = {"this", "mbpHub", "updateConfig"}, s = {"L$0", "L$1", "L$2"})
    static final class C05691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05691(Continuation<? super C05691> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this.start(null, null, null, this);
        }
    }

    public HawkeyeFirmwareAndAssetUpdateStateMachineImpl(HawkeyeUploadNewMbpThemeToBandUseCase hawkeyeUploadNewMbpThemeToBandUseCase, GetFirmwareImageUseCase getFirmwareImageUseCase, HawkeyeHeadless hawkeyeHeadless, CrashHelper crashHelper, HawkeyeConnectToRetryUseCase hawkeyeConnectToRetryUseCase) {
        Intrinsics.checkNotNullParameter(hawkeyeUploadNewMbpThemeToBandUseCase, "uploadNewMbpThemeAssets");
        Intrinsics.checkNotNullParameter(getFirmwareImageUseCase, "getFirmwareImageUseCase");
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "headless");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(hawkeyeConnectToRetryUseCase, "connectWithRetry");
        this.uploadNewMbpThemeAssets = hawkeyeUploadNewMbpThemeToBandUseCase;
        this.getFirmwareImageUseCase = getFirmwareImageUseCase;
        this.headless = hawkeyeHeadless;
        this.crashHelper = crashHelper;
        this.connectWithRetry = hawkeyeConnectToRetryUseCase;
        MutableStateFlow<HawkeyeFirmwareAndAssetUpdateState> MutableStateFlow = StateFlowKt.MutableStateFlow(HawkeyeFirmwareAndAssetUpdateState.NOT_STARTED);
        this._currentStateFlow = MutableStateFlow;
        this.currentStateFlow = MutableStateFlow;
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachine
    public StateFlow<HawkeyeFirmwareAndAssetUpdateState> getCurrentStateFlow() {
        return this.currentStateFlow;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b6, code lost:
    
        if (r1.moveToAssetInstall(r8, r3, r4, r5, r6) == r0) goto L29;
     */
    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object start(MagicBandPlusHub magicBandPlusHub, HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate, HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlus, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C05691 c05691;
        if (continuation instanceof C05691) {
            c05691 = (C05691) continuation;
            int i = c05691.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05691.label = i - Integer.MIN_VALUE;
            } else {
                c05691 = new C05691(continuation);
            }
        } else {
            c05691 = new C05691(continuation);
        }
        C05691 c05692 = c05691;
        Object objInvoke = c05692.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05692.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            this.mbpConfiguration = magicBandPlus;
            this._currentStateFlow.tryEmit(HawkeyeFirmwareAndAssetUpdateState.DOWNLOADING_FIRMWARE);
            GetFirmwareImageUseCase getFirmwareImageUseCase = this.getFirmwareImageUseCase;
            String firmwareVersion = assetAndFirmwareUpdate.getFirmwareConfig().getFirmwareVersion();
            String firmwareFileUrl = assetAndFirmwareUpdate.getFirmwareConfig().getFirmwareFileUrl();
            c05692.L$0 = this;
            c05692.L$1 = magicBandPlusHub;
            c05692.L$2 = assetAndFirmwareUpdate;
            c05692.label = 1;
            objInvoke = getFirmwareImageUseCase.invoke(firmwareVersion, firmwareFileUrl, c05692);
            if (objInvoke != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            assetAndFirmwareUpdate = (HawkeyeUpdateType.AssetAndFirmwareUpdate) c05692.L$2;
            magicBandPlusHub = (MagicBandPlusHub) c05692.L$1;
            this = (HawkeyeFirmwareAndAssetUpdateStateMachineImpl) c05692.L$0;
            ResultKt.throwOnFailure(objInvoke);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        return Unit.INSTANCE;
        HawkeyeFirmwareAndAssetUpdateStateMachineImpl hawkeyeFirmwareAndAssetUpdateStateMachineImpl = this;
        HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate2 = assetAndFirmwareUpdate;
        Result.Failure failure = (Result) objInvoke;
        if (failure instanceof Result.Failure) {
            hawkeyeFirmwareAndAssetUpdateStateMachineImpl.crashHelper.recordHandledException(failure.getException());
            hawkeyeFirmwareAndAssetUpdateStateMachineImpl._currentStateFlow.tryEmit(HawkeyeFirmwareAndAssetUpdateState.DOWNLOAD_FAILURE);
            return Unit.INSTANCE;
        }
        if (!(failure instanceof Result.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        String firmwareVersion2 = assetAndFirmwareUpdate2.getFirmwareConfig().getFirmwareVersion();
        byte[] bArr = (byte[]) ((Result.Success) failure).getData();
        c05692.L$0 = null;
        c05692.L$1 = null;
        c05692.L$2 = null;
        c05692.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x0103  */
    /* JADX WARN: Code duplicated, block: B:38:0x0119  */
    /* JADX WARN: Code duplicated, block: B:40:0x011d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0131  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0113, code lost:
    
        if (r12.failureAndTrackError((com.disney.wdpro.ma.support.core.result.Result.Failure) r14, r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012b, code lost:
    
        if (r12.moveToFirmwareUpdate(r11, r10, r9, r0) == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object moveToAssetInstall(MagicBandPlusHub magicBandPlusHub, HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate, String str, byte[] bArr, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C05671 c05671;
        MagicBandPlusHub magicBandPlusHub2;
        String str2;
        HawkeyeFirmwareAndAssetUpdateStateMachineImpl hawkeyeFirmwareAndAssetUpdateStateMachineImpl;
        byte[] bArr2;
        Result result;
        if (continuation instanceof C05671) {
            c05671 = (C05671) continuation;
            int i = c05671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05671.label = i - Integer.MIN_VALUE;
            } else {
                c05671 = new C05671(continuation);
            }
        } else {
            c05671 = new C05671(continuation);
        }
        Object objInvoke = c05671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05671.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            MutableStateFlow<HawkeyeFirmwareAndAssetUpdateState> mutableStateFlow = this._currentStateFlow;
            HawkeyeFirmwareAndAssetUpdateState hawkeyeFirmwareAndAssetUpdateState = HawkeyeFirmwareAndAssetUpdateState.INSTALLING_ASSETS;
            c05671.L$0 = this;
            c05671.L$1 = magicBandPlusHub;
            c05671.L$2 = assetAndFirmwareUpdate;
            c05671.L$3 = str;
            c05671.L$4 = bArr;
            c05671.label = 1;
            if (mutableStateFlow.emit(hawkeyeFirmwareAndAssetUpdateState, c05671) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    ResultKt.throwOnFailure(objInvoke);
                    return Unit.INSTANCE;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
                return Unit.INSTANCE;
            }
            bArr2 = (byte[]) c05671.L$3;
            str2 = (String) c05671.L$2;
            magicBandPlusHub2 = (MagicBandPlusHub) c05671.L$1;
            hawkeyeFirmwareAndAssetUpdateStateMachineImpl = (HawkeyeFirmwareAndAssetUpdateStateMachineImpl) c05671.L$0;
            ResultKt.throwOnFailure(objInvoke);
            result = (Result) objInvoke;
            if (result instanceof Result.Failure) {
                c05671.L$0 = null;
                c05671.L$1 = null;
                c05671.L$2 = null;
                c05671.L$3 = null;
                c05671.label = 3;
            } else {
                if (result instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                c05671.L$0 = null;
                c05671.L$1 = null;
                c05671.L$2 = null;
                c05671.L$3 = null;
                c05671.label = 4;
            }
            return coroutine_suspended;
        }
        bArr = (byte[]) c05671.L$4;
        str = (String) c05671.L$3;
        assetAndFirmwareUpdate = (HawkeyeUpdateType.AssetAndFirmwareUpdate) c05671.L$2;
        magicBandPlusHub = (MagicBandPlusHub) c05671.L$1;
        this = (HawkeyeFirmwareAndAssetUpdateStateMachineImpl) c05671.L$0;
        ResultKt.throwOnFailure(objInvoke);
        List<HawkeyeMbpAsset> assetList = assetAndFirmwareUpdate.getAssetConfig().getAssetList();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(assetList, 10)), 16));
        for (HawkeyeMbpAsset hawkeyeMbpAsset : assetList) {
            Pair pair = TuplesKt.to(Boxing.boxInt(Integer.parseInt(hawkeyeMbpAsset.getSlotId())), hawkeyeMbpAsset.getPayload());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        HawkeyeUploadNewMbpThemeToBandUseCase hawkeyeUploadNewMbpThemeToBandUseCase = this.uploadNewMbpThemeAssets;
        String newAssetVersion = assetAndFirmwareUpdate.getAssetConfig().getNewAssetVersion();
        c05671.L$0 = this;
        c05671.L$1 = magicBandPlusHub;
        c05671.L$2 = str;
        c05671.L$3 = bArr;
        c05671.L$4 = null;
        c05671.label = 2;
        objInvoke = hawkeyeUploadNewMbpThemeToBandUseCase.invoke(magicBandPlusHub, newAssetVersion, linkedHashMap, c05671);
        if (objInvoke != coroutine_suspended) {
            magicBandPlusHub2 = magicBandPlusHub;
            str2 = str;
            hawkeyeFirmwareAndAssetUpdateStateMachineImpl = this;
            bArr2 = bArr;
            result = (Result) objInvoke;
            if (result instanceof Result.Failure) {
                c05671.L$0 = null;
                c05671.L$1 = null;
                c05671.L$2 = null;
                c05671.L$3 = null;
                c05671.label = 3;
            } else {
                if (result instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                c05671.L$0 = null;
                c05671.L$1 = null;
                c05671.L$2 = null;
                c05671.L$3 = null;
                c05671.label = 4;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$moveToFirmwareUpdate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$moveToFirmwareUpdate$2", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0}, l = {105, 107, 108, 111}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
    static final class C05682 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $firmwareImage;
        final /* synthetic */ String $firmwareVersion;
        final /* synthetic */ MagicBandPlusHub $mbpHub;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05682(MagicBandPlusHub magicBandPlusHub, String str, byte[] bArr, Continuation<? super C05682> continuation) {
            super(2, continuation);
            this.$mbpHub = magicBandPlusHub;
            this.$firmwareVersion = str;
            this.$firmwareImage = bArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05682 c05682 = HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this.new C05682(this.$mbpHub, this.$firmwareVersion, this.$firmwareImage, continuation);
            c05682.L$0 = obj;
            return c05682;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:23:0x006e  */
        /* JADX WARN: Code duplicated, block: B:26:0x007b  */
        /* JADX WARN: Code duplicated, block: B:28:0x007f  */
        /* JADX WARN: Code duplicated, block: B:33:0x009a  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
        
            if (r10.this$0.failureAndTrackError(r11, r10) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0094, code lost:
        
            if (r11.listenToConnection(r12, r10) == r0) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            CoroutineScope coroutineScope;
            C05682 c05682;
            Result.Failure mAResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                MutableStateFlow mutableStateFlow = HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this._currentStateFlow;
                HawkeyeFirmwareAndAssetUpdateState hawkeyeFirmwareAndAssetUpdateState = HawkeyeFirmwareAndAssetUpdateState.UPLOADING_FIRMWARE;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (mutableStateFlow.emit(hawkeyeFirmwareAndAssetUpdateState, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                c05682 = this;
                mAResult = ResultExtKt.toMAResult((HawkeyeResult) obj);
                if (mAResult instanceof Result.Failure) {
                    c05682.label = 3;
                } else if (mAResult instanceof Result.Success) {
                    HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this._currentStateFlow.setValue(HawkeyeFirmwareAndAssetUpdateState.APPLYING_FIRMWARE);
                    HawkeyeFirmwareAndAssetUpdateStateMachineImpl hawkeyeFirmwareAndAssetUpdateStateMachineImpl = HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this;
                    MagicBandPlusHub magicBandPlusHub = c05682.$mbpHub;
                    c05682.label = 4;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            CoroutineScope coroutineScope2 = coroutineScope;
            HawkeyeHeadless hawkeyeHeadless = HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this.headless;
            MagicBandPlusHub magicBandPlusHub2 = this.$mbpHub;
            String str = this.$firmwareVersion;
            byte[] bArr = this.$firmwareImage;
            this.L$0 = null;
            this.label = 2;
            c05682 = this;
            obj = hawkeyeHeadless.updateFirmware(magicBandPlusHub2, coroutineScope2, str, bArr, c05682);
            if (obj != coroutine_suspended) {
                mAResult = ResultExtKt.toMAResult((HawkeyeResult) obj);
                if (mAResult instanceof Result.Failure) {
                    c05682.label = 3;
                } else if (mAResult instanceof Result.Success) {
                    HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this._currentStateFlow.setValue(HawkeyeFirmwareAndAssetUpdateState.APPLYING_FIRMWARE);
                    HawkeyeFirmwareAndAssetUpdateStateMachineImpl hawkeyeFirmwareAndAssetUpdateStateMachineImpl2 = HawkeyeFirmwareAndAssetUpdateStateMachineImpl.this;
                    MagicBandPlusHub magicBandPlusHub3 = c05682.$mbpHub;
                    c05682.label = 4;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return coroutine_suspended;
        }
    }

    private final Object moveToFirmwareUpdate(MagicBandPlusHub magicBandPlusHub, String str, byte[] bArr, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C05682(magicBandPlusHub, str, bArr, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r7.connectedWhenAvailable(r8, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object listenToConnection(MagicBandPlusHub magicBandPlusHub, Continuation<? super Unit> continuation) {
        C05661 c05661;
        if (continuation instanceof C05661) {
            c05661 = (C05661) continuation;
            int i = c05661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05661.label = i - Integer.MIN_VALUE;
            } else {
                c05661 = new C05661(continuation);
            }
        } else {
            c05661 = new C05661(continuation);
        }
        Object obj = c05661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05661.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(magicBandPlusHub, null);
                c05661.L$0 = this;
                c05661.L$1 = magicBandPlusHub;
                c05661.label = 1;
                if (TimeoutKt.withTimeout(40000L, anonymousClass2, c05661) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                magicBandPlusHub = (MagicBandPlusHub) c05661.L$1;
                this = (HawkeyeFirmwareAndAssetUpdateStateMachineImpl) c05661.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            c05661.L$0 = this;
            c05661.L$1 = null;
            c05661.label = 2;
        } catch (Exception unused) {
            this._currentStateFlow.tryEmit(HawkeyeFirmwareAndAssetUpdateState.FAILURE);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$listenToConnection$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$listenToConnection$2", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BleGattConnectionState>, Object> {
        final /* synthetic */ MagicBandPlusHub $mbpHub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MagicBandPlusHub magicBandPlusHub, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mbpHub = magicBandPlusHub;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$mbpHub, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BleGattConnectionState> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$listenToConnection$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$listenToConnection$2$1", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<BleGattConnectionState, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(BleGattConnectionState bleGattConnectionState, Continuation<? super Boolean> continuation) {
                return create(bleGattConnectionState, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                BleGattConnectionState.Disconnected disconnected = (BleGattConnectionState) this.L$0;
                return Boxing.boxBoolean((disconnected instanceof BleGattConnectionState.Disconnected) && disconnected.getStatus() == null);
            }
        }

        public final Object invokeSuspend(Object obj) {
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
            SharedFlow connectionStatus = this.$mbpHub.getConnectionStatus();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.label = 1;
            Object objFirst = FlowKt.first(connectionStatus, anonymousClass1, this);
            return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object connectedWhenAvailable(MagicBandPlusHub magicBandPlusHub, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            this._currentStateFlow.tryEmit(HawkeyeFirmwareAndAssetUpdateState.RECONNECTING);
            HawkeyeConnectToRetryUseCase hawkeyeConnectToRetryUseCase = this.connectWithRetry;
            HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlus = this.mbpConfiguration;
            if (magicBandPlus == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpConfiguration");
                magicBandPlus = null;
            }
            int bandConnectionTimeoutInSeconds = magicBandPlus.getBandConnectionTimeoutInSeconds();
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objInvoke = hawkeyeConnectToRetryUseCase.invoke(magicBandPlusHub, bandConnectionTimeoutInSeconds, anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (HawkeyeFirmwareAndAssetUpdateStateMachineImpl) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        Result.Success success = (Result) objInvoke;
        if (success instanceof Result.Success) {
            this._currentStateFlow.tryEmit(HawkeyeFirmwareAndAssetUpdateState.SUCCESS);
        }
        if (success instanceof Result.Failure) {
            ((Result.Failure) success).getException();
            this._currentStateFlow.tryEmit(HawkeyeFirmwareAndAssetUpdateState.FAILURE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object failureAndTrackError(Result.Failure failure, Continuation<? super Unit> continuation) {
        this.crashHelper.recordHandledException(failure.getException());
        Object objEmit = this._currentStateFlow.emit(HawkeyeFirmwareAndAssetUpdateState.FAILURE, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
