package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: HawkeyeAssetUpdateStateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateStateMachineImpl;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateStateMachine;", "uploadNewMbpThemeAssets", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;Lcom/disney/wdpro/analytics/CrashHelper;)V", "currentState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateState;", "getCurrentState", "()Lkotlinx/coroutines/flow/StateFlow;", "_currentState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "start", "", "mbpHub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "assetUpdateConfig", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMbpAssetUpdateConfig;", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMbpAssetUpdateConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeAssetUpdateStateMachineImpl implements HawkeyeAssetUpdateStateMachine {
    private final MutableStateFlow<HawkeyeAssetUpdateState> _currentState;
    private final CrashHelper crashHelper;
    private final HawkeyeUploadNewMbpThemeToBandUseCase uploadNewMbpThemeAssets;

    public HawkeyeAssetUpdateStateMachineImpl(HawkeyeUploadNewMbpThemeToBandUseCase hawkeyeUploadNewMbpThemeToBandUseCase, CrashHelper crashHelper) {
        Intrinsics.checkNotNullParameter(hawkeyeUploadNewMbpThemeToBandUseCase, "uploadNewMbpThemeAssets");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        this.uploadNewMbpThemeAssets = hawkeyeUploadNewMbpThemeToBandUseCase;
        this.crashHelper = crashHelper;
        this._currentState = StateFlowKt.MutableStateFlow(HawkeyeAssetUpdateState.NOT_STARTED);
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeAssetUpdateStateMachine
    public StateFlow<HawkeyeAssetUpdateState> getCurrentState() {
        return this._currentState;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeAssetUpdateStateMachineImpl$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeAssetUpdateStateMachine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeAssetUpdateStateMachineImpl$start$2", f = "HawkeyeAssetUpdateStateMachine.kt", i = {0, 0, 1, 2, 3, 4}, l = {DelegateType.UP_COMING_CRUISES_ADD_RESERVATION, DelegateType.PROHIBITED_ITEMS_CARD, DelegateType.OCI_CARD, DelegateType.PORT_ARRIVAL_CARD, 55}, m = "invokeSuspend", n = {"crashHelper$iv", "slotMap", "crashHelper$iv", "crashHelper$iv", "crashHelper$iv", "$this$onFailure$iv"}, s = {"L$0", "L$4", "L$0", "L$0", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nHawkeyeAssetUpdateStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssetUpdateStateMachine.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateStateMachineImpl$start$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,59:1\n27#2,2:60\n29#2,3:68\n1187#3,2:62\n1261#3,4:64\n71#4,2:71\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssetUpdateStateMachine.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateStateMachineImpl$start$2\n*L\n39#1:60,2\n39#1:68,3\n40#1:62,2\n40#1:64,4\n54#1:71,2\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeMbpAssetUpdateConfig $assetUpdateConfig;
        final /* synthetic */ MagicBandPlusHub $mbpHub;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig, MagicBandPlusHub magicBandPlusHub, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$assetUpdateConfig = hawkeyeMbpAssetUpdateConfig;
            this.$mbpHub = magicBandPlusHub;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyeAssetUpdateStateMachineImpl.this.new AnonymousClass2(this.$assetUpdateConfig, this.$mbpHub, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:43:0x0104 A[Catch: Exception -> 0x0047, TryCatch #0 {Exception -> 0x0047, blocks: (B:19:0x0042, B:41:0x00fe, B:43:0x0104, B:47:0x0119, B:49:0x011d, B:54:0x0138, B:55:0x013d), top: B:64:0x0042 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0116  */
        /* JADX WARN: Code duplicated, block: B:46:0x0117  */
        /* JADX WARN: Code duplicated, block: B:47:0x0119 A[Catch: Exception -> 0x0047, TryCatch #0 {Exception -> 0x0047, blocks: (B:19:0x0042, B:41:0x00fe, B:43:0x0104, B:47:0x0119, B:49:0x011d, B:54:0x0138, B:55:0x013d), top: B:64:0x0042 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x011d A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:19:0x0042, B:41:0x00fe, B:43:0x0104, B:47:0x0119, B:49:0x011d, B:54:0x0138, B:55:0x013d), top: B:64:0x0042 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0138 A[Catch: Exception -> 0x0047, TRY_ENTER, TryCatch #0 {Exception -> 0x0047, blocks: (B:19:0x0042, B:41:0x00fe, B:43:0x0104, B:47:0x0119, B:49:0x011d, B:54:0x0138, B:55:0x013d), top: B:64:0x0042 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x014c  */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x012d, code lost:
        
            if (r15.emit(r1, r14) == r0) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0168, code lost:
        
            if (r15.emit(r1, r14) == r0) goto L61;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v8, types: [com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.disney.wdpro.analytics.CrashHelper] */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v29 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result.Success failure;
            HawkeyeAssetUpdateStateMachineImpl hawkeyeAssetUpdateStateMachineImpl;
            HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig;
            Map linkedHashMap;
            CrashHelper crashHelper;
            MagicBandPlusHub magicBandPlusHub;
            HawkeyeAssetUpdateStateMachineImpl hawkeyeAssetUpdateStateMachineImpl2;
            CrashHelper crashHelper2;
            Result result;
            MutableStateFlow mutableStateFlow;
            HawkeyeAssetUpdateState hawkeyeAssetUpdateState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CrashHelper crashHelper3 = HawkeyeAssetUpdateStateMachineImpl.this.crashHelper;
                    hawkeyeMbpAssetUpdateConfig = this.$assetUpdateConfig;
                    HawkeyeAssetUpdateStateMachineImpl hawkeyeAssetUpdateStateMachineImpl3 = HawkeyeAssetUpdateStateMachineImpl.this;
                    MagicBandPlusHub magicBandPlusHub2 = this.$mbpHub;
                    List<HawkeyeMbpAsset> assetList = hawkeyeMbpAssetUpdateConfig.getAssetList();
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(assetList, 10)), 16));
                    for (HawkeyeMbpAsset hawkeyeMbpAsset : assetList) {
                        Pair pair = TuplesKt.to(Boxing.boxInt(Integer.parseInt(hawkeyeMbpAsset.getSlotId())), hawkeyeMbpAsset.getPayload());
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    MutableStateFlow mutableStateFlow2 = hawkeyeAssetUpdateStateMachineImpl3._currentState;
                    HawkeyeAssetUpdateState hawkeyeAssetUpdateState2 = HawkeyeAssetUpdateState.UPLOADING;
                    this.L$0 = crashHelper3;
                    this.L$1 = hawkeyeMbpAssetUpdateConfig;
                    this.L$2 = hawkeyeAssetUpdateStateMachineImpl3;
                    this.L$3 = magicBandPlusHub2;
                    this.L$4 = linkedHashMap;
                    this.label = 1;
                    if (mutableStateFlow2.emit(hawkeyeAssetUpdateState2, this) != coroutine_suspended) {
                        crashHelper = crashHelper3;
                        magicBandPlusHub = magicBandPlusHub2;
                        hawkeyeAssetUpdateStateMachineImpl2 = hawkeyeAssetUpdateStateMachineImpl3;
                    }
                    return coroutine_suspended;
                }
                if (r1 == 1) {
                    Map map = (Map) this.L$4;
                    magicBandPlusHub = (MagicBandPlusHub) this.L$3;
                    HawkeyeAssetUpdateStateMachineImpl hawkeyeAssetUpdateStateMachineImpl4 = (HawkeyeAssetUpdateStateMachineImpl) this.L$2;
                    hawkeyeMbpAssetUpdateConfig = (HawkeyeMbpAssetUpdateConfig) this.L$1;
                    crashHelper = (CrashHelper) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        linkedHashMap = map;
                        hawkeyeAssetUpdateStateMachineImpl2 = hawkeyeAssetUpdateStateMachineImpl4;
                    } catch (Exception e) {
                        e = e;
                        r1 = crashHelper;
                        r1.recordHandledException(e);
                        failure = new Result.Failure(e);
                    }
                } else {
                    if (r1 == 2) {
                        hawkeyeAssetUpdateStateMachineImpl2 = (HawkeyeAssetUpdateStateMachineImpl) this.L$1;
                        crashHelper2 = (CrashHelper) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            result = (Result) obj;
                            if (result instanceof Result.Success) {
                                mutableStateFlow = hawkeyeAssetUpdateStateMachineImpl2._currentState;
                                hawkeyeAssetUpdateState = HawkeyeAssetUpdateState.SUCCESS;
                                this.L$0 = crashHelper2;
                                this.L$1 = null;
                                this.label = 3;
                                if (mutableStateFlow.emit(hawkeyeAssetUpdateState, this) == coroutine_suspended) {
                                    r1 = crashHelper2;
                                    failure = new Result.Success(Unit.INSTANCE);
                                    hawkeyeAssetUpdateStateMachineImpl = HawkeyeAssetUpdateStateMachineImpl.this;
                                    if (failure instanceof Result.Failure) {
                                        ((Result.Failure) failure).getException();
                                        MutableStateFlow mutableStateFlow3 = hawkeyeAssetUpdateStateMachineImpl._currentState;
                                        HawkeyeAssetUpdateState hawkeyeAssetUpdateState3 = HawkeyeAssetUpdateState.FAILURE;
                                        this.L$0 = failure;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.label = 5;
                                    }
                                }
                            } else if (result instanceof Result.Failure) {
                                MutableStateFlow mutableStateFlow4 = hawkeyeAssetUpdateStateMachineImpl2._currentState;
                                HawkeyeAssetUpdateState hawkeyeAssetUpdateState4 = HawkeyeAssetUpdateState.FAILURE;
                                this.L$0 = crashHelper2;
                                this.L$1 = null;
                                this.label = 4;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } catch (Exception e2) {
                            e = e2;
                            r1 = crashHelper2;
                            r1.recordHandledException(e);
                            failure = new Result.Failure(e);
                        }
                        return coroutine_suspended;
                    }
                    if (r1 == 3 || r1 == 4) {
                        CrashHelper crashHelper4 = (CrashHelper) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r1 = crashHelper4;
                        failure = new Result.Success(Unit.INSTANCE);
                        hawkeyeAssetUpdateStateMachineImpl = HawkeyeAssetUpdateStateMachineImpl.this;
                        if (failure instanceof Result.Failure) {
                            ((Result.Failure) failure).getException();
                            MutableStateFlow mutableStateFlow5 = hawkeyeAssetUpdateStateMachineImpl._currentState;
                            HawkeyeAssetUpdateState hawkeyeAssetUpdateState5 = HawkeyeAssetUpdateState.FAILURE;
                            this.L$0 = failure;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 5;
                        }
                    } else {
                        if (r1 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                }
                return Unit.INSTANCE;
                ?? r15 = hawkeyeAssetUpdateStateMachineImpl2.uploadNewMbpThemeAssets;
                String newAssetVersion = hawkeyeMbpAssetUpdateConfig.getNewAssetVersion();
                this.L$0 = crashHelper;
                this.L$1 = hawkeyeAssetUpdateStateMachineImpl2;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                obj = r15.invoke(magicBandPlusHub, newAssetVersion, linkedHashMap, this);
                if (obj != coroutine_suspended) {
                    crashHelper2 = crashHelper;
                    result = (Result) obj;
                    if (result instanceof Result.Success) {
                        mutableStateFlow = hawkeyeAssetUpdateStateMachineImpl2._currentState;
                        hawkeyeAssetUpdateState = HawkeyeAssetUpdateState.SUCCESS;
                        this.L$0 = crashHelper2;
                        this.L$1 = null;
                        this.label = 3;
                        if (mutableStateFlow.emit(hawkeyeAssetUpdateState, this) == coroutine_suspended) {
                            r1 = crashHelper2;
                            failure = new Result.Success(Unit.INSTANCE);
                            hawkeyeAssetUpdateStateMachineImpl = HawkeyeAssetUpdateStateMachineImpl.this;
                            if (failure instanceof Result.Failure) {
                                ((Result.Failure) failure).getException();
                                MutableStateFlow mutableStateFlow6 = hawkeyeAssetUpdateStateMachineImpl._currentState;
                                HawkeyeAssetUpdateState hawkeyeAssetUpdateState6 = HawkeyeAssetUpdateState.FAILURE;
                                this.L$0 = failure;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.label = 5;
                            }
                            return Unit.INSTANCE;
                        }
                    } else if (result instanceof Result.Failure) {
                        MutableStateFlow mutableStateFlow7 = hawkeyeAssetUpdateStateMachineImpl2._currentState;
                        HawkeyeAssetUpdateState hawkeyeAssetUpdateState7 = HawkeyeAssetUpdateState.FAILURE;
                        this.L$0 = crashHelper2;
                        this.L$1 = null;
                        this.label = 4;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
            return coroutine_suspended;
        }
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeAssetUpdateStateMachine
    public Object start(MagicBandPlusHub magicBandPlusHub, HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(hawkeyeMbpAssetUpdateConfig, magicBandPlusHub, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
