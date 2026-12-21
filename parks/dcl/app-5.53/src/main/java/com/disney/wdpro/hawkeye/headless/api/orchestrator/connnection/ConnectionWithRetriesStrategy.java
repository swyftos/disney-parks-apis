package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeConnectionException;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB \u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0002\u0010\bJI\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0011\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0016H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0019JI\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0011\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0016H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0004\u001a\u00020\u000eX\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\n\u0002\u0010\u000f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionWithRetriesStrategy;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionRetryStrategy;", "retries", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType$WithRetry;", "timeoutMillis", "", "agtLogger", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "(IJLcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "deviceReadinessObserver", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/DeviceReadinessObserver;", "I", "retryCounter", "", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/TimeoutMillis;", "J", "retryConnection", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "T", "agtPeripheral", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "onConnectionSuccess", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForConnection", "Companion", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConnectionWithRetriesStrategy implements ConnectionRetryStrategy {
    private final HawkeyeAGTLogger agtLogger;
    private final DeviceReadinessObserver deviceReadinessObserver;
    private final int retries;
    private int retryCounter;
    private final long timeoutMillis;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy$retryConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy", f = "ConnectionRetryStrategies.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {140, 143, 145, 148, 150}, m = "retryConnection", n = {"this", "agtPeripheral", "onConnectionSuccess", "this", "agtPeripheral", "onConnectionSuccess", "this", "agtPeripheral", "onConnectionSuccess"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ConnectionWithRetriesStrategy.this.retryConnection(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy$waitForConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy", f = "ConnectionRetryStrategies.kt", i = {}, l = {115}, m = "waitForConnection", n = {}, s = {})
    static final class C00521<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00521(Continuation<? super C00521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ConnectionWithRetriesStrategy.this.waitForConnection(null, null, this);
        }
    }

    public /* synthetic */ ConnectionWithRetriesStrategy(int i, long j, HawkeyeAGTLogger hawkeyeAGTLogger, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, hawkeyeAGTLogger);
    }

    private ConnectionWithRetriesStrategy(int i, long j, HawkeyeAGTLogger hawkeyeAGTLogger) {
        this.retries = i;
        this.agtLogger = hawkeyeAGTLogger;
        this.timeoutMillis = TimeoutMillis.m9724constructorimpl(j);
        this.deviceReadinessObserver = new DeviceReadinessObserver(hawkeyeAGTLogger);
        this.retryCounter = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionRetryStrategy
    public <T> Object waitForConnection(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Function2<? super HawkeyeAGTPeripheral, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super HawkeyeResult<? extends T>> continuation) {
        C00521 c00521;
        if (continuation instanceof C00521) {
            c00521 = (C00521) continuation;
            int i = c00521.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00521.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00521 = new C00521(continuation);
            }
        } else {
            c00521 = new C00521(continuation);
        }
        Object objWithTimeoutOrNull = c00521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00521.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long j = this.timeoutMillis;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(hawkeyeAGTPeripheral, function2, null);
            c00521.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass2, c00521);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        HawkeyeResult hawkeyeResult = (HawkeyeResult) objWithTimeoutOrNull;
        return hawkeyeResult == null ? new HawkeyeResult.Failure(new HawkeyeConnectionException(null, 1, null)) : hawkeyeResult;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy$waitForConnection$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy$waitForConnection$2", f = "ConnectionRetryStrategies.kt", i = {}, l = {117, 120, 123}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeResult<? extends T>>, Object> {
        final /* synthetic */ HawkeyeAGTPeripheral $agtPeripheral;
        final /* synthetic */ Function2<HawkeyeAGTPeripheral, Continuation<? super T>, Object> $onConnectionSuccess;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Function2<? super HawkeyeAGTPeripheral, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$agtPeripheral = hawkeyeAGTPeripheral;
            this.$onConnectionSuccess = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConnectionWithRetriesStrategy.this.new AnonymousClass2(this.$agtPeripheral, this.$onConnectionSuccess, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<? extends T>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
        
            if (r6 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        
            if (r6 == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceReadinessObserver deviceReadinessObserver = ConnectionWithRetriesStrategy.this.deviceReadinessObserver;
                HawkeyeAGTPeripheral hawkeyeAGTPeripheral = this.$agtPeripheral;
                this.label = 1;
                obj = deviceReadinessObserver.observe(hawkeyeAGTPeripheral, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return new HawkeyeResult.Success(obj);
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (HawkeyeResult) obj;
            }
            ResultKt.throwOnFailure(obj);
            if (!ConnectionRetryStrategiesKt.isReadyForOperation((DeviceReadinessData) obj)) {
                ConnectionWithRetriesStrategy.this.agtLogger.log(new HawkeyeAGTLogEvent.RetryStrategyEvent("Connection failed, retrying..."));
                ConnectionWithRetriesStrategy connectionWithRetriesStrategy = ConnectionWithRetriesStrategy.this;
                HawkeyeAGTPeripheral hawkeyeAGTPeripheral2 = this.$agtPeripheral;
                Function2<HawkeyeAGTPeripheral, Continuation<? super T>, Object> function2 = this.$onConnectionSuccess;
                this.label = 3;
                obj = connectionWithRetriesStrategy.retryConnection(hawkeyeAGTPeripheral2, function2, this);
            } else {
                Function2<HawkeyeAGTPeripheral, Continuation<? super T>, Object> function3 = this.$onConnectionSuccess;
                HawkeyeAGTPeripheral hawkeyeAGTPeripheral3 = this.$agtPeripheral;
                this.label = 2;
                obj = function3.invoke(hawkeyeAGTPeripheral3, this);
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0107 A[PHI: r11 r12 r13 r14
  0x0107: PHI (r11v7 kotlin.jvm.functions.Function2<? super com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object>) = 
  (r11v6 kotlin.jvm.functions.Function2<? super com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object>)
  (r11v17 kotlin.jvm.functions.Function2<? super com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object>)
 binds: [B:35:0x0104, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r12v4 com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral) = 
  (r12v3 com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral)
  (r12v10 com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral)
 binds: [B:35:0x0104, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r13v5 com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy) = 
  (r13v4 com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy)
  (r13v11 com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy)
 binds: [B:35:0x0104, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r14v12 java.lang.Object) = (r14v11 java.lang.Object), (r14v1 java.lang.Object) binds: [B:35:0x0104, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0110  */
    /* JADX WARN: Code duplicated, block: B:44:0x0125  */
    /* JADX WARN: Code duplicated, block: B:47:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x011c, code lost:
    
        if (r14 == r1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object retryConnection(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Function2<? super HawkeyeAGTPeripheral, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super HawkeyeResult<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
        ConnectionWithRetriesStrategy connectionWithRetriesStrategy;
        Function2<? super HawkeyeAGTPeripheral, ? super Continuation<? super T>, ? extends Object> function3;
        Object objRetryConnection;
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
        Object objObserve = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objObserve);
            this.agtLogger.log(new HawkeyeAGTLogEvent.RetryStrategyEvent("Retries left: " + this.retryCounter));
            int i3 = this.retryCounter;
            if (i3 == 0) {
                return new HawkeyeResult.Failure(new HawkeyeConnectionException("Maximum connection retries achieved. Retried " + this.retries + " times"));
            }
            this.retryCounter = i3 - 1;
            long duration = DurationKt.toDuration(5L, DurationUnit.SECONDS);
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = hawkeyeAGTPeripheral;
            anonymousClass1.L$2 = function2;
            anonymousClass1.label = 1;
            if (DelayKt.delay-VtjQ1oo(duration, anonymousClass1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            function2 = (Function2) anonymousClass1.L$2;
            hawkeyeAGTPeripheral = (HawkeyeAGTPeripheral) anonymousClass1.L$1;
            this = (ConnectionWithRetriesStrategy) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objObserve);
        } else {
            if (i2 == 2) {
                function3 = (Function2) anonymousClass1.L$2;
                hawkeyeAGTPeripheral = (HawkeyeAGTPeripheral) anonymousClass1.L$1;
                connectionWithRetriesStrategy = (ConnectionWithRetriesStrategy) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objObserve);
                DeviceReadinessObserver deviceReadinessObserver = connectionWithRetriesStrategy.deviceReadinessObserver;
                anonymousClass1.L$0 = connectionWithRetriesStrategy;
                anonymousClass1.L$1 = hawkeyeAGTPeripheral;
                anonymousClass1.L$2 = function3;
                anonymousClass1.label = 3;
                objObserve = deviceReadinessObserver.observe(hawkeyeAGTPeripheral, anonymousClass1);
                if (objObserve != coroutine_suspended) {
                    if (ConnectionRetryStrategiesKt.isReadyForOperation((DeviceReadinessData) objObserve)) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 4;
                        objObserve = function3.invoke(hawkeyeAGTPeripheral, anonymousClass1);
                    } else {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 5;
                        objRetryConnection = connectionWithRetriesStrategy.retryConnection(hawkeyeAGTPeripheral, function3, anonymousClass1);
                        if (objRetryConnection != coroutine_suspended) {
                            return objRetryConnection;
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                function3 = (Function2) anonymousClass1.L$2;
                hawkeyeAGTPeripheral = (HawkeyeAGTPeripheral) anonymousClass1.L$1;
                connectionWithRetriesStrategy = (ConnectionWithRetriesStrategy) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objObserve);
                if (ConnectionRetryStrategiesKt.isReadyForOperation((DeviceReadinessData) objObserve)) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 4;
                    objObserve = function3.invoke(hawkeyeAGTPeripheral, anonymousClass1);
                } else {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 5;
                    objRetryConnection = connectionWithRetriesStrategy.retryConnection(hawkeyeAGTPeripheral, function3, anonymousClass1);
                    if (objRetryConnection != coroutine_suspended) {
                        return objRetryConnection;
                    }
                }
                return coroutine_suspended;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objObserve);
                return objObserve;
            }
            ResultKt.throwOnFailure(objObserve);
        }
        return new HawkeyeResult.Success(objObserve);
        this.agtLogger.log(new HawkeyeAGTLogEvent.RetryStrategyEvent("Attempting to connect again"));
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = hawkeyeAGTPeripheral;
        anonymousClass1.L$2 = function2;
        anonymousClass1.label = 2;
        if (hawkeyeAGTPeripheral.connect(anonymousClass1) != coroutine_suspended) {
            Function2<? super HawkeyeAGTPeripheral, ? super Continuation<? super T>, ? extends Object> function4 = function2;
            connectionWithRetriesStrategy = this;
            function3 = function4;
            DeviceReadinessObserver deviceReadinessObserver2 = connectionWithRetriesStrategy.deviceReadinessObserver;
            anonymousClass1.L$0 = connectionWithRetriesStrategy;
            anonymousClass1.L$1 = hawkeyeAGTPeripheral;
            anonymousClass1.L$2 = function3;
            anonymousClass1.label = 3;
            objObserve = deviceReadinessObserver2.observe(hawkeyeAGTPeripheral, anonymousClass1);
            if (objObserve != coroutine_suspended) {
                if (ConnectionRetryStrategiesKt.isReadyForOperation((DeviceReadinessData) objObserve)) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 4;
                    objObserve = function3.invoke(hawkeyeAGTPeripheral, anonymousClass1);
                } else {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 5;
                    objRetryConnection = connectionWithRetriesStrategy.retryConnection(hawkeyeAGTPeripheral, function3, anonymousClass1);
                    if (objRetryConnection != coroutine_suspended) {
                        return objRetryConnection;
                    }
                }
            }
        }
        return coroutine_suspended;
    }
}
