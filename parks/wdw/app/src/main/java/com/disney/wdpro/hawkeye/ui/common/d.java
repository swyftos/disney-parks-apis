package com.disney.wdpro.hawkeye.ui.common;

import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/common/d;", "", "", "throttleTime", "<init>", "(J)V", "Lkotlinx/coroutines/p0;", "Lkotlin/Function0;", "", "block", "Lkotlinx/coroutines/f2;", "d", "(Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/f2;", "coroutineScope", "onCancellation", "c", "(Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "Ljava/time/LocalDateTime;", "lastReceptionTime", "Ljava/time/LocalDateTime;", "pendingForExecution", "Lkotlinx/coroutines/f2;", "defaultCoroutineScope", "Lkotlinx/coroutines/p0;", "Lwo0/a;", "mutex", "Lwo0/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeThrottledExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeThrottledExecutor.kt\ncom/disney/wdpro/hawkeye/ui/common/HawkeyeThrottledExecutor\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,61:1\n116#2,11:62\n*S KotlinDebug\n*F\n+ 1 HawkeyeThrottledExecutor.kt\ncom/disney/wdpro/hawkeye/ui/common/HawkeyeThrottledExecutor\n*L\n33#1:62,11\n*E\n"})
public final class d {
    public static final int $stable = 8;

    @Nullable
    private volatile LocalDateTime lastReceptionTime;

    @Nullable
    private volatile f2 pendingForExecution;
    private final long throttleTime;

    @NotNull
    private p0 defaultCoroutineScope = q0.b();

    @NotNull
    private final wo0.a mutex = wo0.g.b(false, 1, (Object) null);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.common.HawkeyeThrottledExecutor", f = "HawkeyeThrottledExecutor.kt", i = {0, 0, 0, 0, 0}, l = {67}, m = "execute", n = {"coroutineScope", "block", "onCancellation", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class a extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= BluetoothController.ERROR;
            return d.this.c(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.common.HawkeyeThrottledExecutor$launchBlockWithDelay$1", f = "HawkeyeThrottledExecutor.kt", i = {0}, l = {54}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = d.this.new b(this.$block, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long unused = d.this.throttleTime;
                long j = d.this.throttleTime;
                this.L$0 = p0Var;
                this.label = 1;
                if (z0.b(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (q0.i(p0Var)) {
                this.$block.invoke();
            }
            d.this.lastReceptionTime = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public d(long j) {
        this.throttleTime = j;
    }

    private final f2 d(p0 p0Var, Function0<Unit> function0) {
        return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(function0, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object c(@NotNull p0 p0Var, @NotNull Function0<Unit> function0, @Nullable Function0<Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        a aVar;
        wo0.a aVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & BluetoothController.ERROR) != 0) {
                aVar.label = i - BluetoothController.ERROR;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar2 = this.mutex;
            aVar.L$0 = p0Var;
            aVar.L$1 = function0;
            aVar.L$2 = function1;
            aVar.L$3 = aVar2;
            aVar.I$0 = 0;
            aVar.label = 1;
            if (aVar2.q((Object) null, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wo0.a aVar3 = (wo0.a) aVar.L$3;
            function1 = (Function0) aVar.L$2;
            function0 = (Function0) aVar.L$1;
            p0 p0Var2 = (p0) aVar.L$0;
            ResultKt.throwOnFailure(obj);
            aVar2 = aVar3;
            p0Var = p0Var2;
        }
        try {
            Objects.toString(this.lastReceptionTime);
            if (this.lastReceptionTime == null) {
                this.lastReceptionTime = LocalDateTime.now();
                this.pendingForExecution = d(p0Var, function0);
            } else if (Duration.between(this.lastReceptionTime, LocalDateTime.now()).toMillis() < this.throttleTime) {
                f2 f2Var = this.pendingForExecution;
                if (f2Var != null) {
                    f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                }
                if (function1 != null) {
                    function1.invoke();
                }
                this.lastReceptionTime = LocalDateTime.now();
                this.pendingForExecution = d(p0Var, function0);
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar2.E((Object) null);
        }
    }
}
