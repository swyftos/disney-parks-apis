package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons;

import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: HawkeyeThrottledExecutor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\t*\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/commons/HawkeyeThrottledExecutor;", "", "throttleTime", "", "<init>", "(J)V", "lastReceptionTime", "Ljava/time/LocalDateTime;", "pendingForExecution", "Lkotlinx/coroutines/Job;", "defaultCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "execute", "", "coroutineScope", "block", "Lkotlin/Function0;", "onCancellation", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchBlockWithDelay", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeThrottledExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeThrottledExecutor.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/commons/HawkeyeThrottledExecutor\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,57:1\n116#2,11:58\n*S KotlinDebug\n*F\n+ 1 HawkeyeThrottledExecutor.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/commons/HawkeyeThrottledExecutor\n*L\n28#1:58,11\n*E\n"})
public final class HawkeyeThrottledExecutor {
    private volatile LocalDateTime lastReceptionTime;
    private volatile Job pendingForExecution;
    private final long throttleTime;
    private CoroutineScope defaultCoroutineScope = CoroutineScopeKt.MainScope();
    private final Mutex mutex = MutexKt.Mutex$default(false, 1, (Object) null);

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.HawkeyeThrottledExecutor$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeThrottledExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.HawkeyeThrottledExecutor", f = "HawkeyeThrottledExecutor.kt", i = {0, 0, 0, 0, 0}, l = {63}, m = "execute", n = {"this", "coroutineScope", "block", "onCancellation", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeThrottledExecutor.this.execute(null, null, null, this);
        }
    }

    public HawkeyeThrottledExecutor(long j) {
        this.throttleTime = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object execute(CoroutineScope coroutineScope, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.mutex;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = coroutineScope;
            anonymousClass1.L$2 = function0;
            anonymousClass1.L$3 = function1;
            anonymousClass1.L$4 = mutex;
            anonymousClass1.label = 1;
            if (mutex.lock((Object) null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) anonymousClass1.L$4;
            function1 = (Function0) anonymousClass1.L$3;
            function0 = (Function0) anonymousClass1.L$2;
            coroutineScope = (CoroutineScope) anonymousClass1.L$1;
            HawkeyeThrottledExecutor hawkeyeThrottledExecutor = (HawkeyeThrottledExecutor) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            this = hawkeyeThrottledExecutor;
        }
        try {
            DLog.d("Last reception time was: " + this.lastReceptionTime, new Object[0]);
            if (this.lastReceptionTime == null) {
                this.lastReceptionTime = LocalDateTime.now();
                this.pendingForExecution = this.launchBlockWithDelay(coroutineScope, function0);
                Unit unit = Unit.INSTANCE;
            } else {
                long millis = Duration.between(this.lastReceptionTime, LocalDateTime.now()).toMillis();
                DLog.d("The Duration was: " + millis, new Object[0]);
                if (millis > this.throttleTime) {
                    DLog.d("Execution of job cancelled", new Object[0]);
                    Job job = this.pendingForExecution;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    if (function1 != null) {
                        function1.invoke();
                    }
                    this.lastReceptionTime = LocalDateTime.now();
                    this.pendingForExecution = this.launchBlockWithDelay(coroutineScope, function0);
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    Boxing.boxInt(DLog.d("Skipped the consecutive connection", new Object[0]));
                }
            }
            return Unit.INSTANCE;
        } finally {
            mutex.unlock((Object) null);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.HawkeyeThrottledExecutor$launchBlockWithDelay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeThrottledExecutor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.HawkeyeThrottledExecutor$launchBlockWithDelay$1", f = "HawkeyeThrottledExecutor.kt", i = {0}, l = {DelegateType.OCI_CARD}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C05571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05571(Function0<Unit> function0, Continuation<? super C05571> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05571 c05571 = HawkeyeThrottledExecutor.this.new C05571(this.$block, continuation);
            c05571.L$0 = obj;
            return c05571;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                DLog.d("Delaying block execution by: " + HawkeyeThrottledExecutor.this.throttleTime, new Object[0]);
                long j = HawkeyeThrottledExecutor.this.throttleTime;
                this.L$0 = coroutineScope2;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            DLog.d("Execute block", new Object[0]);
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                this.$block.invoke();
            }
            HawkeyeThrottledExecutor.this.lastReceptionTime = null;
            return Unit.INSTANCE;
        }
    }

    private final Job launchBlockWithDelay(CoroutineScope coroutineScope, Function0<Unit> function0) {
        return BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C05571(function0, null), 3, (Object) null);
    }
}
