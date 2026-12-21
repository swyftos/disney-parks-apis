package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.dlog.DLog;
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
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: HawkeyeFirmwareUpdateStateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ.\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001cJ\b\u0010\u001e\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateStateMachineImpl;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateStateMachine;", "headless", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "firmwareImageUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/GetFirmwareImageUseCase;", "connectWithRetry", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/HawkeyeConnectToRetryUseCase;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/GetFirmwareImageUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/HawkeyeConnectToRetryUseCase;)V", "_currentState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateState;", "currentState", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentState", "()Lkotlinx/coroutines/flow/StateFlow;", "mbpConfiguration", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;", "start", "", "mbpHub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "firmwareVersion", "", "firmwareUrl", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listenToConnection", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectedWhenAvailable", "handleFailure", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeFirmwareUpdateStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeFirmwareUpdateStateMachine.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateStateMachineImpl\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,128:1\n62#2,2:129\n80#2,2:131\n*S KotlinDebug\n*F\n+ 1 HawkeyeFirmwareUpdateStateMachine.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateStateMachineImpl\n*L\n117#1:129,2\n119#1:131,2\n*E\n"})
public final class HawkeyeFirmwareUpdateStateMachineImpl implements HawkeyeFirmwareUpdateStateMachine {
    private final MutableStateFlow<HawkeyeFirmwareUpdateState> _currentState;
    private final HawkeyeConnectToRetryUseCase connectWithRetry;
    private final StateFlow<HawkeyeFirmwareUpdateState> currentState;
    private final GetFirmwareImageUseCase firmwareImageUseCase;
    private final HawkeyeHeadless headless;
    private HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus mbpConfiguration;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$connectedWhenAvailable$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeFirmwareUpdateStateMachine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {0}, l = {116}, m = "connectedWhenAvailable", n = {"this"}, s = {"L$0"})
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
            return HawkeyeFirmwareUpdateStateMachineImpl.this.connectedWhenAvailable(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareUpdateStateMachine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {0, 0, 1}, l = {99, 108}, m = "listenToConnection", n = {"this", "mbpHub", "this"}, s = {"L$0", "L$1", "L$0"})
    static final class C05701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05701(Continuation<? super C05701> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeFirmwareUpdateStateMachineImpl.this.listenToConnection(null, this);
        }
    }

    public HawkeyeFirmwareUpdateStateMachineImpl(HawkeyeHeadless hawkeyeHeadless, GetFirmwareImageUseCase getFirmwareImageUseCase, HawkeyeConnectToRetryUseCase hawkeyeConnectToRetryUseCase) {
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "headless");
        Intrinsics.checkNotNullParameter(getFirmwareImageUseCase, "firmwareImageUseCase");
        Intrinsics.checkNotNullParameter(hawkeyeConnectToRetryUseCase, "connectWithRetry");
        this.headless = hawkeyeHeadless;
        this.firmwareImageUseCase = getFirmwareImageUseCase;
        this.connectWithRetry = hawkeyeConnectToRetryUseCase;
        MutableStateFlow<HawkeyeFirmwareUpdateState> MutableStateFlow = StateFlowKt.MutableStateFlow(HawkeyeFirmwareUpdateState.NOT_STARTED);
        this._currentState = MutableStateFlow;
        this.currentState = MutableStateFlow;
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachine
    public StateFlow<HawkeyeFirmwareUpdateState> getCurrentState() {
        return this.currentState;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$start$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareUpdateStateMachine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$start$2", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {0}, l = {70, 81, 85}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
    static final class C05712 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $firmwareUrl;
        final /* synthetic */ String $firmwareVersion;
        final /* synthetic */ HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus $mbpConfiguration;
        final /* synthetic */ MagicBandPlusHub $mbpHub;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05712(HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlus, String str, String str2, MagicBandPlusHub magicBandPlusHub, Continuation<? super C05712> continuation) {
            super(2, continuation);
            this.$mbpConfiguration = magicBandPlus;
            this.$firmwareVersion = str;
            this.$firmwareUrl = str2;
            this.$mbpHub = magicBandPlusHub;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05712 c05712 = HawkeyeFirmwareUpdateStateMachineImpl.this.new C05712(this.$mbpConfiguration, this.$firmwareVersion, this.$firmwareUrl, this.$mbpHub, continuation);
            c05712.L$0 = obj;
            return c05712;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:23:0x0097  */
        /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e2  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00b3, code lost:
        
            if (r12.listenToConnection(r13, r11) == r0) goto L25;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:28:0x00ba, please report this as an issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            CoroutineScope coroutineScope;
            C05712 c05712;
            Result.Failure mAResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                HawkeyeFirmwareUpdateStateMachineImpl.this.mbpConfiguration = this.$mbpConfiguration;
                HawkeyeFirmwareUpdateStateMachineImpl.this._currentState.tryEmit(HawkeyeFirmwareUpdateState.IMAGE_DOWNLOAD);
                GetFirmwareImageUseCase getFirmwareImageUseCase = HawkeyeFirmwareUpdateStateMachineImpl.this.firmwareImageUseCase;
                String str = this.$firmwareVersion;
                String str2 = this.$firmwareUrl;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = getFirmwareImageUseCase.invoke(str, str2, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                c05712 = this;
                mAResult = ResultExtKt.toMAResult((HawkeyeResult) obj);
                if (mAResult instanceof Result.Success) {
                    DLog.d("*** StateMachine: firmware update returned success", new Object[0]);
                    HawkeyeFirmwareUpdateStateMachineImpl.this._currentState.tryEmit(HawkeyeFirmwareUpdateState.APPLYING);
                    HawkeyeFirmwareUpdateStateMachineImpl hawkeyeFirmwareUpdateStateMachineImpl = HawkeyeFirmwareUpdateStateMachineImpl.this;
                    MagicBandPlusHub magicBandPlusHub = c05712.$mbpHub;
                    c05712.label = 3;
                } else {
                    if (mAResult instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DLog.e("*** StateMachine: " + mAResult.getException().getMessage(), new Object[0]);
                    HawkeyeFirmwareUpdateStateMachineImpl.this.handleFailure();
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            CoroutineScope coroutineScope2 = coroutineScope;
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                byte[] bArr = (byte[]) success.getData();
                HawkeyeFirmwareUpdateStateMachineImpl.this._currentState.tryEmit(HawkeyeFirmwareUpdateState.UPLOADING);
                HawkeyeHeadless hawkeyeHeadless = HawkeyeFirmwareUpdateStateMachineImpl.this.headless;
                MagicBandPlusHub magicBandPlusHub2 = this.$mbpHub;
                String str3 = this.$firmwareVersion;
                this.L$0 = null;
                this.label = 2;
                c05712 = this;
                obj = hawkeyeHeadless.updateFirmware(magicBandPlusHub2, coroutineScope2, str3, bArr, c05712);
                if (obj != coroutine_suspended) {
                    mAResult = ResultExtKt.toMAResult((HawkeyeResult) obj);
                    if (mAResult instanceof Result.Success) {
                        DLog.d("*** StateMachine: firmware update returned success", new Object[0]);
                        HawkeyeFirmwareUpdateStateMachineImpl.this._currentState.tryEmit(HawkeyeFirmwareUpdateState.APPLYING);
                        HawkeyeFirmwareUpdateStateMachineImpl hawkeyeFirmwareUpdateStateMachineImpl2 = HawkeyeFirmwareUpdateStateMachineImpl.this;
                        MagicBandPlusHub magicBandPlusHub3 = c05712.$mbpHub;
                        c05712.label = 3;
                    } else {
                        if (mAResult instanceof Result.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        DLog.e("*** StateMachine: " + mAResult.getException().getMessage(), new Object[0]);
                        HawkeyeFirmwareUpdateStateMachineImpl.this.handleFailure();
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            DLog.d(((Result.Failure) success).getException().toString(), new Object[0]);
            HawkeyeFirmwareUpdateStateMachineImpl.this._currentState.setValue(HawkeyeFirmwareUpdateState.DOWNLOAD_FAILURE);
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachine
    public Object start(MagicBandPlusHub magicBandPlusHub, String str, String str2, HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlus, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C05712(magicBandPlus, str, str2, magicBandPlusHub, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        if (r7.connectedWhenAvailable(r8, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object listenToConnection(MagicBandPlusHub magicBandPlusHub, Continuation<? super Unit> continuation) {
        C05701 c05701;
        if (continuation instanceof C05701) {
            c05701 = (C05701) continuation;
            int i = c05701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05701.label = i - Integer.MIN_VALUE;
            } else {
                c05701 = new C05701(continuation);
            }
        } else {
            c05701 = new C05701(continuation);
        }
        Object obj = c05701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05701.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(Dispatchers.getDefault(), magicBandPlusHub, null);
                c05701.L$0 = this;
                c05701.L$1 = magicBandPlusHub;
                c05701.label = 1;
                if (TimeoutKt.withTimeout(40000L, anonymousClass2, c05701) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                magicBandPlusHub = (MagicBandPlusHub) c05701.L$1;
                this = (HawkeyeFirmwareUpdateStateMachineImpl) c05701.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            c05701.L$0 = this;
            c05701.L$1 = null;
            c05701.label = 2;
        } catch (Exception unused) {
            this._currentState.tryEmit(HawkeyeFirmwareUpdateState.FAILURE);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeFirmwareUpdateStateMachine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$2", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BleGattConnectionState>, Object> {
        final /* synthetic */ CoroutineDispatcher $dispatcher;
        final /* synthetic */ MagicBandPlusHub $mbpHub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CoroutineDispatcher coroutineDispatcher, MagicBandPlusHub magicBandPlusHub, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$dispatcher = coroutineDispatcher;
            this.$mbpHub = magicBandPlusHub;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$dispatcher, this.$mbpHub, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BleGattConnectionState> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeFirmwareUpdateStateMachine.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$2$1", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BleGattConnectionState>, Object> {
            final /* synthetic */ MagicBandPlusHub $mbpHub;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MagicBandPlusHub magicBandPlusHub, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$mbpHub = magicBandPlusHub;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$mbpHub, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BleGattConnectionState> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: HawkeyeFirmwareUpdateStateMachine.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$2$1$1", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00161 extends SuspendLambda implements Function2<BleGattConnectionState, Continuation<? super Boolean>, Object> {
                /* synthetic */ Object L$0;
                int label;

                C00161(Continuation<? super C00161> continuation) {
                    super(2, continuation);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00161 c00161 = new C00161(continuation);
                    c00161.L$0 = obj;
                    return c00161;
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
                C00161 c00161 = new C00161(null);
                this.label = 1;
                Object objFirst = FlowKt.first(connectionStatus, c00161, this);
                return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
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
            CoroutineDispatcher coroutineDispatcher = this.$dispatcher;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mbpHub, null);
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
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
            this._currentState.tryEmit(HawkeyeFirmwareUpdateState.RECONNECTING);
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
            this = (HawkeyeFirmwareUpdateStateMachineImpl) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        Result.Success success = (Result) objInvoke;
        if (success instanceof Result.Success) {
            this._currentState.tryEmit(HawkeyeFirmwareUpdateState.SUCCESS);
        }
        if (success instanceof Result.Failure) {
            ((Result.Failure) success).getException();
            this._currentState.tryEmit(HawkeyeFirmwareUpdateState.FAILURE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFailure() {
        this._currentState.tryEmit(HawkeyeFirmwareUpdateState.FAILURE);
    }
}
