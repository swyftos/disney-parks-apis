package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeConnectionException;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006JI\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\u00020\nX\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\n\u0002\u0010\u000b\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionWithNoRetryStrategy;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionRetryStrategy;", "agtLogger", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "timeOutMillis", "", "(Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;J)V", "deviceReadinessObserver", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/DeviceReadinessObserver;", "timeoutMillis", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/TimeoutMillis;", "J", "waitForConnection", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "T", "agtPeripheral", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "onConnectionSuccess", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConnectionWithNoRetryStrategy implements ConnectionRetryStrategy {
    private final DeviceReadinessObserver deviceReadinessObserver;
    private final long timeoutMillis;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithNoRetryStrategy$waitForConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithNoRetryStrategy", f = "ConnectionRetryStrategies.kt", i = {0, 0}, l = {88, 91}, m = "waitForConnection", n = {"agtPeripheral", "onConnectionSuccess"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ConnectionWithNoRetryStrategy.this.waitForConnection(null, null, this);
        }
    }

    public ConnectionWithNoRetryStrategy(HawkeyeAGTLogger agtLogger, long j) {
        Intrinsics.checkNotNullParameter(agtLogger, "agtLogger");
        this.deviceReadinessObserver = new DeviceReadinessObserver(agtLogger);
        this.timeoutMillis = TimeoutMillis.m9724constructorimpl(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (r11 == r1) goto L23;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionRetryStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> Object waitForConnection(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Function2<? super HawkeyeAGTPeripheral, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super HawkeyeResult<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                function2 = (Function2) anonymousClass1.L$1;
                hawkeyeAGTPeripheral = (HawkeyeAGTPeripheral) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            }
            return new HawkeyeResult.Success(objWithTimeoutOrNull);
        }
        ResultKt.throwOnFailure(objWithTimeoutOrNull);
        long j = this.timeoutMillis;
        ConnectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1 connectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1 = new ConnectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1(this, hawkeyeAGTPeripheral, null);
        anonymousClass1.L$0 = hawkeyeAGTPeripheral;
        anonymousClass1.L$1 = function2;
        anonymousClass1.label = 1;
        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, connectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1, anonymousClass1);
        if (objWithTimeoutOrNull != coroutine_suspended) {
        }
        return coroutine_suspended;
        DeviceReadinessData deviceReadinessData = (DeviceReadinessData) objWithTimeoutOrNull;
        if (ConnectionRetryStrategiesKt.isReadyForOperation(deviceReadinessData)) {
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
            objWithTimeoutOrNull = function2.invoke(hawkeyeAGTPeripheral, anonymousClass1);
        } else {
            return new HawkeyeResult.Failure(new HawkeyeConnectionException("We couldn't connect to the device, state ended in: " + deviceReadinessData));
        }
    }
}
