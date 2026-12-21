package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.hawkeye.headless.agt.HandshakeStage;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBleTokenStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeConnectionRetryStrategyType;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResultKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.result.ResultExtKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: HawkeyeMBPlusConnectionUsecase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086B¢\u0006\u0002\u0010\u0012J.\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionUseCase;", "", "headlessApi", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;)V", "invoke", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionStatus;", "vid", "", "device", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "hub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "connectionTimeOutInMillis", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;JLkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectToDevice", "coroutineScope", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;Lkotlinx/coroutines/CoroutineScope;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMagicBandPlusInformation", "mbpHub", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sanitizeBatteryStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "obtainedStatus", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeMBPlusConnectionUsecase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPlusConnectionUsecase.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionUseCase\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n38#2,2:149\n1#3:151\n*S KotlinDebug\n*F\n+ 1 HawkeyeMBPlusConnectionUsecase.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionUseCase\n*L\n136#1:149,2\n*E\n"})
public final class HawkeyeMBPlusConnectionUseCase {
    private final HawkeyeHeadless headlessApi;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase$connectToDevice$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeMBPlusConnectionUsecase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase", f = "HawkeyeMBPlusConnectionUsecase.kt", i = {0, 0, 0}, l = {79, 82}, m = "connectToDevice", n = {"this", "vid", "connectionTimeOutInMillis"}, s = {"L$0", "L$1", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMBPlusConnectionUseCase.this.connectToDevice(null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase$invoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMBPlusConnectionUsecase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase", f = "HawkeyeMBPlusConnectionUsecase.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {DelegateType.PAST_CRUISES_TITLE, DelegateType.PAST_VOYAGE_STATEROOM_DETAIL, DelegateType.OCI_CARD, 54, 63}, m = "invoke", n = {"this", "vid", "device", "hub", "scope", "connectionTimeOutInMillis", "this", "vid", "device", "hub", "scope", "connectionStatus", "connectionTimeOutInMillis"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
    static final class C05421 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C05421(Continuation<? super C05421> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMBPlusConnectionUseCase.this.invoke(null, null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase$sanitizeBatteryStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMBPlusConnectionUsecase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase", f = "HawkeyeMBPlusConnectionUsecase.kt", i = {0}, l = {135}, m = "sanitizeBatteryStatus", n = {"obtainedStatus"}, s = {"L$0"})
    static final class C05431 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05431(Continuation<? super C05431> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMBPlusConnectionUseCase.this.sanitizeBatteryStatus(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase$updateMagicBandPlusInformation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMBPlusConnectionUsecase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase", f = "HawkeyeMBPlusConnectionUsecase.kt", i = {0, 0, 0, 1, 1, 1, 2, 2}, l = {102, 104, 108}, m = "updateMagicBandPlusInformation", n = {"this", "vid", "mbpHub", "this", "vid", "mbpHub", "vid", "mbpHub"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C05441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05441(Continuation<? super C05441> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMBPlusConnectionUseCase.this.updateMagicBandPlusInformation(null, null, this);
        }
    }

    @Inject
    public HawkeyeMBPlusConnectionUseCase(HawkeyeHeadless hawkeyeHeadless) {
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "headlessApi");
        this.headlessApi = hawkeyeHeadless;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:44:0x013a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0162 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object invoke(String str, HawkeyeDevice hawkeyeDevice, MagicBandPlusHub magicBandPlusHub, long j, CoroutineScope coroutineScope, Continuation<? super HawkeyeMBPlusConnectionStatus> continuation) throws NoWhenBranchMatchedException {
        C05421 c05421;
        HawkeyeDevice hawkeyeDevice2;
        long j2;
        HawkeyeMBPlusConnectionUseCase hawkeyeMBPlusConnectionUseCase;
        CoroutineScope coroutineScope2;
        String str2;
        MagicBandPlusHub magicBandPlusHub2;
        HawkeyeDevice hawkeyeDevice3;
        CoroutineScope coroutineScope3;
        BleGattConnectionState bleGattConnectionState;
        long j3;
        Object objConnectToDevice;
        MagicBandPlusHub magicBandPlusHub3 = magicBandPlusHub;
        if (continuation instanceof C05421) {
            c05421 = (C05421) continuation;
            int i = c05421.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05421.label = i - Integer.MIN_VALUE;
            } else {
                c05421 = new C05421(continuation);
            }
        } else {
            c05421 = new C05421(continuation);
        }
        C05421 c05422 = c05421;
        Object objFirst = c05422.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05422.label;
        if (i2 != 0) {
            if (i2 == 1) {
                long j4 = c05422.J$0;
                CoroutineScope coroutineScope4 = (CoroutineScope) c05422.L$4;
                MagicBandPlusHub magicBandPlusHub4 = (MagicBandPlusHub) c05422.L$3;
                HawkeyeDevice hawkeyeDevice4 = (HawkeyeDevice) c05422.L$2;
                str2 = (String) c05422.L$1;
                hawkeyeMBPlusConnectionUseCase = (HawkeyeMBPlusConnectionUseCase) c05422.L$0;
                ResultKt.throwOnFailure(objFirst);
                j2 = j4;
                coroutineScope2 = coroutineScope4;
                magicBandPlusHub3 = magicBandPlusHub4;
                hawkeyeDevice2 = hawkeyeDevice4;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        ResultKt.throwOnFailure(objFirst);
                        return objFirst;
                    }
                    if (i2 == 4) {
                        ResultKt.throwOnFailure(objFirst);
                        return objFirst;
                    }
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objFirst);
                    return objFirst;
                }
                j3 = c05422.J$0;
                bleGattConnectionState = (BleGattConnectionState) c05422.L$5;
                coroutineScope3 = (CoroutineScope) c05422.L$4;
                magicBandPlusHub2 = (MagicBandPlusHub) c05422.L$3;
                hawkeyeDevice3 = (HawkeyeDevice) c05422.L$2;
                str2 = (String) c05422.L$1;
                hawkeyeMBPlusConnectionUseCase = (HawkeyeMBPlusConnectionUseCase) c05422.L$0;
                ResultKt.throwOnFailure(objFirst);
            }
            HandshakeStage handshakeStage = (HandshakeStage) objFirst;
            DLog.d("Connection Status: " + bleGattConnectionState + " and handshake is: " + handshakeStage, new Object[0]);
            if (!Intrinsics.areEqual(bleGattConnectionState, BleGattConnectionState.Connected.INSTANCE) && handshakeStage == HandshakeStage.READY) {
                c05422.L$0 = null;
                c05422.L$1 = null;
                c05422.L$2 = null;
                c05422.L$3 = null;
                c05422.L$4 = null;
                c05422.L$5 = null;
                c05422.label = 3;
                Object objUpdateMagicBandPlusInformation = hawkeyeMBPlusConnectionUseCase.updateMagicBandPlusInformation(str2, magicBandPlusHub2, c05422);
                if (objUpdateMagicBandPlusInformation != coroutine_suspended) {
                    return objUpdateMagicBandPlusInformation;
                }
            } else {
                DLog.d("connectToDevice due to handshake", new Object[0]);
                c05422.L$0 = null;
                c05422.L$1 = null;
                c05422.L$2 = null;
                c05422.L$3 = null;
                c05422.L$4 = null;
                c05422.L$5 = null;
                c05422.label = 4;
                String str3 = str2;
                HawkeyeMBPlusConnectionUseCase hawkeyeMBPlusConnectionUseCase2 = hawkeyeMBPlusConnectionUseCase;
                objConnectToDevice = hawkeyeMBPlusConnectionUseCase2.connectToDevice(str3, hawkeyeDevice3, coroutineScope3, j3, c05422);
                if (objConnectToDevice != coroutine_suspended) {
                    return objConnectToDevice;
                }
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(objFirst);
        DLog.d("Connecting to device with id " + str, new Object[0]);
        if (magicBandPlusHub3 != null) {
            DLog.d("Hub not null", new Object[0]);
            SharedFlow connectionStatus = magicBandPlusHub3.getConnectionStatus();
            c05422.L$0 = this;
            c05422.L$1 = str;
            hawkeyeDevice2 = hawkeyeDevice;
            c05422.L$2 = hawkeyeDevice2;
            c05422.L$3 = magicBandPlusHub3;
            c05422.L$4 = coroutineScope;
            j2 = j;
            c05422.J$0 = j2;
            c05422.label = 1;
            objFirst = FlowKt.first(connectionStatus, c05422);
            if (objFirst != coroutine_suspended) {
                hawkeyeMBPlusConnectionUseCase = this;
                coroutineScope2 = coroutineScope;
                str2 = str;
            }
        } else {
            DLog.d("connectToDevice hub is null", new Object[0]);
            c05422.label = 5;
            Object objConnectToDevice2 = connectToDevice(str, hawkeyeDevice, coroutineScope, j, c05422);
            if (objConnectToDevice2 != coroutine_suspended) {
                return objConnectToDevice2;
            }
        }
        return coroutine_suspended;
        BleGattConnectionState bleGattConnectionState2 = (BleGattConnectionState) objFirst;
        SharedFlow handshakeStage2 = magicBandPlusHub3.getHandshakeStage();
        c05422.L$0 = hawkeyeMBPlusConnectionUseCase;
        c05422.L$1 = str2;
        c05422.L$2 = hawkeyeDevice2;
        c05422.L$3 = magicBandPlusHub3;
        c05422.L$4 = coroutineScope2;
        c05422.L$5 = bleGattConnectionState2;
        c05422.J$0 = j2;
        c05422.label = 2;
        objFirst = FlowKt.first(handshakeStage2, c05422);
        if (objFirst != coroutine_suspended) {
            magicBandPlusHub2 = magicBandPlusHub3;
            hawkeyeDevice3 = hawkeyeDevice2;
            coroutineScope3 = coroutineScope2;
            bleGattConnectionState = bleGattConnectionState2;
            j3 = j2;
            HandshakeStage handshakeStage3 = (HandshakeStage) objFirst;
            DLog.d("Connection Status: " + bleGattConnectionState + " and handshake is: " + handshakeStage3, new Object[0]);
            if (!Intrinsics.areEqual(bleGattConnectionState, BleGattConnectionState.Connected.INSTANCE)) {
                DLog.d("connectToDevice due to handshake", new Object[0]);
                c05422.L$0 = null;
                c05422.L$1 = null;
                c05422.L$2 = null;
                c05422.L$3 = null;
                c05422.L$4 = null;
                c05422.L$5 = null;
                c05422.label = 4;
                String str4 = str2;
                HawkeyeMBPlusConnectionUseCase hawkeyeMBPlusConnectionUseCase3 = hawkeyeMBPlusConnectionUseCase;
                objConnectToDevice = hawkeyeMBPlusConnectionUseCase3.connectToDevice(str4, hawkeyeDevice3, coroutineScope3, j3, c05422);
                if (objConnectToDevice != coroutine_suspended) {
                    return objConnectToDevice;
                }
            } else {
                DLog.d("connectToDevice due to handshake", new Object[0]);
                c05422.L$0 = null;
                c05422.L$1 = null;
                c05422.L$2 = null;
                c05422.L$3 = null;
                c05422.L$4 = null;
                c05422.L$5 = null;
                c05422.label = 4;
                String str5 = str2;
                HawkeyeMBPlusConnectionUseCase hawkeyeMBPlusConnectionUseCase4 = hawkeyeMBPlusConnectionUseCase;
                objConnectToDevice = hawkeyeMBPlusConnectionUseCase4.connectToDevice(str5, hawkeyeDevice3, coroutineScope3, j3, c05422);
                if (objConnectToDevice != coroutine_suspended) {
                    return objConnectToDevice;
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object connectToDevice(String str, HawkeyeDevice hawkeyeDevice, CoroutineScope coroutineScope, long j, Continuation<? super HawkeyeMBPlusConnectionStatus> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        long j2;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objConnect$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objConnect$default);
            HawkeyeHeadless hawkeyeHeadless = this.headlessApi;
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = str;
            anonymousClass2.J$0 = j;
            anonymousClass2.label = 1;
            objConnect$default = HawkeyeHeadless.DefaultImpls.connect$default(hawkeyeHeadless, coroutineScope, hawkeyeDevice, j, (HawkeyeConnectionRetryStrategyType) null, anonymousClass2, 8, (Object) null);
            if (objConnect$default != coroutine_suspended) {
                j2 = j;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objConnect$default);
            return objConnect$default;
        }
        long j3 = anonymousClass2.J$0;
        String str2 = (String) anonymousClass2.L$1;
        HawkeyeMBPlusConnectionUseCase hawkeyeMBPlusConnectionUseCase = (HawkeyeMBPlusConnectionUseCase) anonymousClass2.L$0;
        ResultKt.throwOnFailure(objConnect$default);
        str = str2;
        this = hawkeyeMBPlusConnectionUseCase;
        j2 = j3;
        Result.Success mAResult = ResultExtKt.toMAResult((HawkeyeResult) objConnect$default);
        if (mAResult instanceof Result.Success) {
            DLog.d("Connected successfully to device, timeout: " + j2, new Object[0]);
            MagicBandPlusHub magicBandPlusHub = (MagicBandPlusHub) mAResult.getData();
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.label = 2;
            Object objUpdateMagicBandPlusInformation = this.updateMagicBandPlusInformation(str, magicBandPlusHub, anonymousClass2);
            return objUpdateMagicBandPlusInformation == coroutine_suspended ? coroutine_suspended : objUpdateMagicBandPlusInformation;
        }
        if (!(mAResult instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        Result.Failure failure = (Result.Failure) mAResult;
        DLog.d("Failed to connect " + failure.getException(), new Object[0]);
        return new HawkeyeMBPlusConnectionStatus.NotConnected(str, failure.getException());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00aa, code lost:
    
        if (r12 == r1) goto L29;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00cf, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateMagicBandPlusInformation(String str, MagicBandPlusHub magicBandPlusHub, Continuation<? super HawkeyeMBPlusConnectionStatus> continuation) throws NoWhenBranchMatchedException {
        C05441 c05441;
        HawkeyeMBPlusConnectionUseCase hawkeyeMBPlusConnectionUseCase;
        MagicBandPlusHub magicBandPlusHub2;
        Result.Success mAResult;
        if (continuation instanceof C05441) {
            c05441 = (C05441) continuation;
            int i = c05441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05441.label = i - Integer.MIN_VALUE;
            } else {
                c05441 = new C05441(continuation);
            }
        } else {
            c05441 = new C05441(continuation);
        }
        Object deviceStatus = c05441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05441.label;
        if (i2 != 0) {
            if (i2 == 1) {
                magicBandPlusHub = (MagicBandPlusHub) c05441.L$2;
                str = (String) c05441.L$1;
                this = (HawkeyeMBPlusConnectionUseCase) c05441.L$0;
                ResultKt.throwOnFailure(deviceStatus);
            } else if (i2 == 2) {
                magicBandPlusHub2 = (MagicBandPlusHub) c05441.L$2;
                str = (String) c05441.L$1;
                hawkeyeMBPlusConnectionUseCase = (HawkeyeMBPlusConnectionUseCase) c05441.L$0;
                ResultKt.throwOnFailure(deviceStatus);
                mAResult = ResultExtKt.toMAResult((HawkeyeResult) deviceStatus);
                if (mAResult instanceof Result.Success) {
                    HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) mAResult.getData();
                    c05441.L$0 = str;
                    c05441.L$1 = magicBandPlusHub2;
                    c05441.L$2 = null;
                    c05441.label = 3;
                    deviceStatus = hawkeyeMBPlusConnectionUseCase.sanitizeBatteryStatus(hawkeyePeripheralDeviceStatus, magicBandPlusHub2, c05441);
                } else {
                    if (mAResult instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Result.Failure failure = (Result.Failure) mAResult;
                    DLog.d("Device status returned failure: " + failure.getException(), new Object[0]);
                    return new HawkeyeMBPlusConnectionStatus.NotConnected(str, failure.getException());
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                magicBandPlusHub2 = (MagicBandPlusHub) c05441.L$1;
                str = (String) c05441.L$0;
                ResultKt.throwOnFailure(deviceStatus);
            }
            HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = (HawkeyePeripheralDeviceStatus) deviceStatus;
            DLog.d("Device status returned success " + hawkeyePeripheralDeviceStatus2, new Object[0]);
            return new HawkeyeMBPlusConnectionStatus.Connected(str, magicBandPlusHub2, hawkeyePeripheralDeviceStatus2);
        }
        ResultKt.throwOnFailure(deviceStatus);
        c05441.L$0 = this;
        c05441.L$1 = str;
        c05441.L$2 = magicBandPlusHub;
        c05441.label = 1;
        if (DelayKt.delay(3000L, c05441) != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeHeadless hawkeyeHeadless = this.headlessApi;
        c05441.L$0 = this;
        c05441.L$1 = str;
        c05441.L$2 = magicBandPlusHub;
        c05441.label = 2;
        deviceStatus = hawkeyeHeadless.getDeviceStatus(magicBandPlusHub, c05441);
        if (deviceStatus != coroutine_suspended) {
            MagicBandPlusHub magicBandPlusHub3 = magicBandPlusHub;
            hawkeyeMBPlusConnectionUseCase = this;
            magicBandPlusHub2 = magicBandPlusHub3;
            mAResult = ResultExtKt.toMAResult((HawkeyeResult) deviceStatus);
            if (mAResult instanceof Result.Success) {
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus3 = (HawkeyePeripheralDeviceStatus) mAResult.getData();
                c05441.L$0 = str;
                c05441.L$1 = magicBandPlusHub2;
                c05441.L$2 = null;
                c05441.label = 3;
                deviceStatus = hawkeyeMBPlusConnectionUseCase.sanitizeBatteryStatus(hawkeyePeripheralDeviceStatus3, magicBandPlusHub2, c05441);
            } else {
                if (mAResult instanceof Result.Failure) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure2 = (Result.Failure) mAResult;
                DLog.d("Device status returned failure: " + failure2.getException(), new Object[0]);
                return new HawkeyeMBPlusConnectionStatus.NotConnected(str, failure2.getException());
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sanitizeBatteryStatus(HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, MagicBandPlusHub magicBandPlusHub, Continuation<? super HawkeyePeripheralDeviceStatus> continuation) {
        C05431 c05431;
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatusCopy$default;
        if (continuation instanceof C05431) {
            c05431 = (C05431) continuation;
            int i = c05431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05431.label = i - Integer.MIN_VALUE;
            } else {
                c05431 = new C05431(continuation);
            }
        } else {
            c05431 = new C05431(continuation);
        }
        Object deviceBatteryStatus = c05431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05431.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(deviceBatteryStatus);
            if (hawkeyePeripheralDeviceStatus.getBatteryStatus().getChargePercentage() != 0) {
                return hawkeyePeripheralDeviceStatus;
            }
            HawkeyeHeadless hawkeyeHeadless = this.headlessApi;
            c05431.L$0 = hawkeyePeripheralDeviceStatus;
            c05431.label = 1;
            deviceBatteryStatus = hawkeyeHeadless.getDeviceBatteryStatus(magicBandPlusHub, c05431);
            if (deviceBatteryStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) c05431.L$0;
            ResultKt.throwOnFailure(deviceBatteryStatus);
        }
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
        HawkeyeResult.Failure failure = (HawkeyeResult) deviceBatteryStatus;
        if (failure instanceof HawkeyeResult.Failure) {
            DLog.d("error getting battery status: " + failure.getException(), new Object[0]);
        }
        HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus = (HawkeyePeripheralBatteryStatus) HawkeyeResultKt.getData(failure);
        if (hawkeyePeripheralBatteryStatus != null) {
            if (hawkeyePeripheralBatteryStatus.getChargePercentage() == 0) {
                hawkeyePeripheralBatteryStatus = null;
            }
            HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus2 = hawkeyePeripheralBatteryStatus;
            if (hawkeyePeripheralBatteryStatus2 != null && (hawkeyePeripheralDeviceStatusCopy$default = HawkeyePeripheralDeviceStatus.copy$default(hawkeyePeripheralDeviceStatus2, (String) null, hawkeyePeripheralBatteryStatus2, (HawkeyePeripheralDeviceStatus.DeviceVersions) null, (HawkeyePeripheralBleTokenStatus) null, (HawkeyePeripheralDeviceStatus.DeviceTogglesStatus) null, 29, (Object) null)) != null) {
                return hawkeyePeripheralDeviceStatusCopy$default;
            }
        }
        return hawkeyePeripheralDeviceStatus2;
    }
}
