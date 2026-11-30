package androidx.compose.material;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import androidx.compose.foundation.MutatePriority;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: InternalMutatorMutex.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0002J<\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000f0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0086@¢\u0006\u0002\u0010\u0015JU\u0010\u0016\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u000f2\u0006\u0010\u0018\u001a\u0002H\u00172\b\b\u0002\u0010\u0010\u001a\u00020\u00112'\u0010\u0012\u001a#\b\u0001\u0012\u0004\u0012\u0002H\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000f0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019¢\u0006\u0002\b\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u001eR$\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Landroidx/compose/material/InternalMutatorMutex;", "", "<init>", "()V", "currentMutator", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/material/InternalMutatorMutex$Mutator;", "Landroidx/compose/material/InternalAtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "tryMutateOrCancel", "", "mutator", "mutate", "R", "priority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mutateWith", "T", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryMutate", "", "Lkotlin/Function0;", "Mutator", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InternalMutatorMutex {
    public static final int $stable = 0;
    private final AtomicReference<Mutator> currentMutator;
    private final Mutex mutex;

    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0000J\u0006\u0010\u000f\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Landroidx/compose/material/InternalMutatorMutex$Mutator;", "", "priority", "Landroidx/compose/foundation/MutatePriority;", "job", "Lkotlinx/coroutines/Job;", "<init>", "(Landroidx/compose/foundation/MutatePriority;Lkotlinx/coroutines/Job;)V", "getPriority", "()Landroidx/compose/foundation/MutatePriority;", "getJob", "()Lkotlinx/coroutines/Job;", "canInterrupt", "", "other", "cancel", "", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Mutator {
        private final Job job;
        private final MutatePriority priority;

        public Mutator(MutatePriority r1, Job r2) {
            this.priority = r1;
            this.job = r2;
        }

        public final Job getJob() {
            return this.job;
        }

        public final MutatePriority getPriority() {
            return this.priority;
        }

        public final boolean canInterrupt(Mutator r1) {
            if (this.priority.compareTo(r1.priority) < 0) goto L6;
            return true;
        L6:
            return false;
        }

        public final void cancel() {
            Job.DefaultImpls.cancel$default(this.job, null, 1, null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.compose.material.InternalMutatorMutex$mutate$2, reason: invalid class name */
    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {179, 103}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass2<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
        final /* synthetic */ Function1<Continuation<? super R>, Object> $block;
        final /* synthetic */ MutatePriority $priority;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ InternalMutatorMutex this$0;

        AnonymousClass2(MutatePriority r1, InternalMutatorMutex r2, Function1<? super Continuation<? super R>, ? extends Object> r3, Continuation<? super AnonymousClass2> r4) {
            this.$priority = r1;
            this.this$0 = r2;
            this.$block = r3;
            super(2, r4);
        }

        public final Continuation<Unit> create(Object r4, Continuation<?> r5) {
            Continuation<Unit> r0 = new AnonymousClass2(this.$priority, this.this$0, this.$block, r5);
            r0.L$0 = r4;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super R> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
        public final Object invokeSuspend(Object r9) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L13;
            if (r1 != 2) goto L12;
            InternalMutatorMutex r2 = (InternalMutatorMutex) this.L$2;
            Mutex r3 = (Mutex) this.L$1;
            Mutator r8 = (Mutator) this.L$0;
            ResultKt.throwOnFailure(r9);     // Catch: Throwable -> L9
        L22:
            MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(InternalMutatorMutex.access$getCurrentMutator$p(r2), r8, null);     // Catch: Throwable -> L29
            r3.unlock(null);
            return r9;
        L9:
            Throwable th = th;
        L27:
            MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(InternalMutatorMutex.access$getCurrentMutator$p(r2), r8, null);     // Catch: Throwable -> L29
            throw th;     // Catch: Throwable -> L29
        L12:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L13:
            InternalMutatorMutex r4 = (InternalMutatorMutex) this.L$3;
            Function1<Continuation<? super R>, Object> r5 = (Function1) this.L$2;
            Mutex r6 = (Mutex) this.L$1;
            Mutator r7 = (Mutator) this.L$0;
            ResultKt.throwOnFailure(r9);
            InternalMutatorMutex r10 = r4;
            Mutator r11 = r7;
            Mutex r12 = r6;
        L35:
            this.L$0 = r11;     // Catch: Throwable -> L25
            this.L$1 = r12;     // Catch: Throwable -> L25
            this.L$2 = r10;     // Catch: Throwable -> L25
            this.L$3 = null;     // Catch: Throwable -> L25
            this.label = 2;     // Catch: Throwable -> L25
            Object r13 = r5.invoke(this);     // Catch: Throwable -> L25
            if (r13 != r0) goto L21;
        L20:
            return r0;
        L21:
            Mutex r14 = r12;
            r9 = r13;
            r8 = r11;
            r3 = r14;
            r2 = r10;
        L25:
            th = move-exception;
            th = th;
            r8 = r11;
            r2 = r10;
            goto L27
        L14:
            ResultKt.throwOnFailure(r9);
            CoroutineScope r15 = (CoroutineScope) this.L$0;
            MutatePriority r16 = this.$priority;
            Job r17 = r15.getCoroutineContext().get(Job.Key);
            Intrinsics.checkNotNull(r17);
            r11 = new Mutator(r16, r17);
            InternalMutatorMutex.access$tryMutateOrCancel(this.this$0, r11);
            r12 = InternalMutatorMutex.access$getMutex$p(this.this$0);
            Function1<Continuation<? super R>, Object> r18 = this.$block;
            r10 = this.this$0;
            this.L$0 = r11;
            this.L$1 = r12;
            this.L$2 = r18;
            this.L$3 = r10;
            this.label = 1;
            if (r12.lock(null, (Continuation) this) == r0) goto L20;
            r5 = r18;
        L29:
            th = move-exception;
            r1.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.compose.material.InternalMutatorMutex$mutateWith$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.InternalMutatorMutex$mutateWith$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {179, 142}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C02202<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
        final /* synthetic */ Function2<T, Continuation<? super R>, Object> $block;
        final /* synthetic */ MutatePriority $priority;
        final /* synthetic */ T $receiver;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ InternalMutatorMutex this$0;

        /* JADX WARN: Multi-variable type inference failed */
        C02202(MutatePriority r1, InternalMutatorMutex r2, Function2<? super T, ? super Continuation<? super R>, ? extends Object> r3, T r4, Continuation<? super C02202> r5) {
            this.$priority = r1;
            this.this$0 = r2;
            this.$block = r3;
            this.$receiver = r4;
            super(2, r5);
        }

        public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
            Continuation<Unit> r0 = new C02202(this.$priority, this.this$0, this.$block, this.$receiver, r8);
            r0.L$0 = r7;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super R> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
        public final Object invokeSuspend(Object r10) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L13;
            if (r1 != 2) goto L12;
            InternalMutatorMutex r2 = (InternalMutatorMutex) this.L$2;
            Mutex r3 = (Mutex) this.L$1;
            Mutator r9 = (Mutator) this.L$0;
            ResultKt.throwOnFailure(r10);     // Catch: Throwable -> L9
        L22:
            MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(InternalMutatorMutex.access$getCurrentMutator$p(r2), r9, null);     // Catch: Throwable -> L29
            r3.unlock(null);
            return r10;
        L9:
            Throwable th = th;
        L27:
            MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(InternalMutatorMutex.access$getCurrentMutator$p(r2), r9, null);     // Catch: Throwable -> L29
            throw th;     // Catch: Throwable -> L29
        L12:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L13:
            InternalMutatorMutex r4 = (InternalMutatorMutex) this.L$4;
            Object r5 = this.L$3;
            Function2 r6 = (Function2) this.L$2;
            Mutex r7 = (Mutex) this.L$1;
            Mutator r8 = (Mutator) this.L$0;
            ResultKt.throwOnFailure(r10);
            InternalMutatorMutex r11 = r4;
            Mutator r12 = r8;
            Mutex r13 = r7;
        L32:
            this.L$0 = r12;     // Catch: Throwable -> L25
            this.L$1 = r13;     // Catch: Throwable -> L25
            this.L$2 = r11;     // Catch: Throwable -> L25
            this.L$3 = null;     // Catch: Throwable -> L25
            this.L$4 = null;     // Catch: Throwable -> L25
            this.label = 2;     // Catch: Throwable -> L25
            Object r14 = r6.invoke(r5, this);     // Catch: Throwable -> L25
            if (r14 != r0) goto L21;
        L20:
            return r0;
        L21:
            Mutex r15 = r13;
            r10 = r14;
            r9 = r12;
            r3 = r15;
            r2 = r11;
        L25:
            th = move-exception;
            th = th;
            r9 = r12;
            r2 = r11;
            goto L27
        L14:
            ResultKt.throwOnFailure(r10);
            CoroutineScope r16 = (CoroutineScope) this.L$0;
            MutatePriority r17 = this.$priority;
            Job r18 = r16.getCoroutineContext().get(Job.Key);
            Intrinsics.checkNotNull(r18);
            r12 = new Mutator(r17, r18);
            InternalMutatorMutex.access$tryMutateOrCancel(this.this$0, r12);
            r13 = InternalMutatorMutex.access$getMutex$p(this.this$0);
            r6 = this.$block;
            Object r19 = this.$receiver;
            r11 = this.this$0;
            this.L$0 = r12;
            this.L$1 = r13;
            this.L$2 = r6;
            this.L$3 = r19;
            this.L$4 = r11;
            this.label = 1;
            if (r13.lock(null, (Continuation) this) == r0) goto L20;
            r5 = r19;
        L29:
            th = move-exception;
            r1.unlock(null);
            throw th;
        }
    }

    static {
    }

    public InternalMutatorMutex() {
        this.currentMutator = new AtomicReference(null);
        this.mutex = MutexKt.Mutex$default(false, 1, null);
    }

    public static final /* synthetic */ AtomicReference access$getCurrentMutator$p(InternalMutatorMutex r0) {
        return r0.currentMutator;
    }

    public static final /* synthetic */ Mutex access$getMutex$p(InternalMutatorMutex r0) {
        return r0.mutex;
    }

    public static final /* synthetic */ void access$tryMutateOrCancel(InternalMutatorMutex r0, Mutator r1) {
        r0.tryMutateOrCancel(r1);
    }

    private final void tryMutateOrCancel(Mutator r3) {
    L2:
        Mutator r0 = this.currentMutator.get();
        if (r0 == null) goto L10;
        if (r3.canInterrupt(r0) == true) goto L10;
        throw new CancellationException("Current mutation had a higher priority");
    L10:
        if (MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.currentMutator, r0, r3) == false) goto L2;
        if (r0 == null) goto L17;
        r0.cancel();
        return;
    }

    public static /* synthetic */ Object mutate$default(InternalMutatorMutex r0, MutatePriority r1, Function1 r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = MutatePriority.Default;
    L6:
        return r0.mutate(r1, r2, r3);
    }

    public final <R> Object mutate(MutatePriority r3, Function1<? super Continuation<? super R>, ? extends Object> r4, Continuation<? super R> r5) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(r3, this, r4, null), r5);
    }

    public static /* synthetic */ Object mutateWith$default(InternalMutatorMutex r0, Object r1, MutatePriority r2, Function2 r3, Continuation r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = MutatePriority.Default;
    L6:
        return r0.mutateWith(r1, r2, r3, r4);
    }

    public final <T, R> Object mutateWith(T r7, MutatePriority r8, Function2<? super T, ? super Continuation<? super R>, ? extends Object> r9, Continuation<? super R> r10) {
        return CoroutineScopeKt.coroutineScope(new C02202(r8, this, r9, r7, null), r10);
    }

    public final boolean tryMutate(Function0<Unit> r4) {
        boolean r0 = Mutex.DefaultImpls.tryLock$default(this.mutex, null, 1, null);
        if (r0 == true) goto L11;
        return r0;
    L11:
        r4.invoke();     // Catch: Throwable -> L7
        Mutex.DefaultImpls.unlock$default(this.mutex, null, 1, null);
        return r0;
    L7:
        th = move-exception;
        Mutex.DefaultImpls.unlock$default(this.mutex, null, 1, null);
        throw th;
    }
}
