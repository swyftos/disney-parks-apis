package d9;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0003\u000f\f\u0012B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ld9/b1;", "", "", "cancelPreviousInEqualPriority", "<init>", "(Z)V", "", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "b", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/b1$c;", "a", "Ld9/b1$c;", "holder", "c", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final c holder;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Ld9/b1$a;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Ld9/b1;", "runner", "<init>", "(Ld9/b1;)V", "a", "Ld9/b1;", "()Ld9/b1;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a extends CancellationException {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final b1 runner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull b1 b1Var) {
            super("Cancelled isolated runner");
            Intrinsics.checkNotNullParameter(b1Var, "runner");
            this.runner = b1Var;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final b1 getRunner() {
            return this.runner;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Ld9/b1$c;", "", "Ld9/b1;", "singleRunner", "", "cancelPreviousInEqualPriority", "<init>", "(Ld9/b1;Z)V", "", "priority", "Lkotlinx/coroutines/f2;", "job", "b", "(ILkotlinx/coroutines/f2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Lkotlinx/coroutines/f2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/b1;", "Z", "Lgn0/a;", "c", "Lgn0/a;", "mutex", "d", "Lkotlinx/coroutines/f2;", "previous", "e", "I", "previousPriority", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSingleRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleRunner.kt\nandroidx/paging/SingleRunner$Holder\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,125:1\n120#2,10:126\n120#2,10:136\n*S KotlinDebug\n*F\n+ 1 SingleRunner.kt\nandroidx/paging/SingleRunner$Holder\n*L\n94#1:126,10\n113#1:136,10\n*E\n"})
    private static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final b1 singleRunner;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean cancelPreviousInEqualPriority;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final gn0.a mutex;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        private f2 previous;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int previousPriority;

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", i = {0, 0, 0}, l = {131}, m = "onFinish", n = {"this", "job", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
        static final class a extends ContinuationImpl {
            Object o;
            Object p;
            Object q;
            /* synthetic */ Object r;
            int t;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.r = obj;
                this.t |= Integer.MIN_VALUE;
                return c.this.a(null, this);
            }
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {131, 102}, m = "tryEnqueue", n = {"this", "job", "$this$withLock_u24default$iv", "priority", "this", "job", "$this$withLock_u24default$iv", "priority"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
        static final class b extends ContinuationImpl {
            Object o;
            Object p;
            Object q;
            int r;
            /* synthetic */ Object s;
            int u;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.s = obj;
                this.u |= Integer.MIN_VALUE;
                return c.this.b(0, null, this);
            }
        }

        public c(@NotNull b1 b1Var, boolean z) {
            Intrinsics.checkNotNullParameter(b1Var, "singleRunner");
            this.singleRunner = b1Var;
            this.cancelPreviousInEqualPriority = z;
            this.mutex = gn0.g.b(false, 1, (Object) null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object a(@NotNull f2 f2Var, @NotNull Continuation<? super Unit> continuation) {
            a aVar;
            gn0.a aVar2;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.t;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.t = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.r;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.t;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar2 = this.mutex;
                aVar.o = this;
                aVar.p = f2Var;
                aVar.q = aVar2;
                aVar.t = 1;
                if (aVar2.q((Object) null, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gn0.a aVar3 = (gn0.a) aVar.q;
                f2Var = (f2) aVar.p;
                c cVar = (c) aVar.o;
                ResultKt.throwOnFailure(obj);
                aVar2 = aVar3;
                this = cVar;
            }
            try {
                if (f2Var == this.previous) {
                    this.previous = null;
                }
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                aVar2.u((Object) null);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object b(int i, @NotNull f2 f2Var, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
            b bVar;
            gn0.a aVar;
            c cVar;
            int i2;
            gn0.a aVar2;
            int i3;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i4 = bVar.u;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    bVar.u = i4 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            } else {
                bVar = new b(continuation);
            }
            Object obj = bVar.s;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = bVar.u;
            boolean z = true;
            try {
                if (i5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    aVar = this.mutex;
                    bVar.o = this;
                    bVar.p = f2Var;
                    bVar.q = aVar;
                    bVar.r = i;
                    bVar.u = 1;
                    if (aVar.q((Object) null, bVar) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = bVar.r;
                    aVar2 = (gn0.a) bVar.q;
                    f2Var = (f2) bVar.p;
                    cVar = (c) bVar.o;
                    try {
                        ResultKt.throwOnFailure(obj);
                        aVar = aVar2;
                        i = i2;
                        this = cVar;
                        this.previous = f2Var;
                        this.previousPriority = i;
                        aVar2 = aVar;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                        aVar2.u((Object) null);
                        return boolBoxBoolean;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.u((Object) null);
                        throw th;
                    }
                }
                i = bVar.r;
                gn0.a aVar3 = (gn0.a) bVar.q;
                f2Var = (f2) bVar.p;
                c cVar2 = (c) bVar.o;
                ResultKt.throwOnFailure(obj);
                aVar = aVar3;
                this = cVar2;
                f2 f2Var2 = this.previous;
                if (f2Var2 == null || !f2Var2.isActive() || (i3 = this.previousPriority) < i || (i3 == i && this.cancelPreviousInEqualPriority)) {
                    if (f2Var2 != null) {
                        f2Var2.cancel(new a(this.singleRunner));
                    }
                    if (f2Var2 != null) {
                        bVar.o = this;
                        bVar.p = f2Var;
                        bVar.q = aVar;
                        bVar.r = i;
                        bVar.u = 2;
                        if (f2Var2.join(bVar) != coroutine_suspended) {
                            cVar = this;
                            i2 = i;
                            aVar2 = aVar;
                            aVar = aVar2;
                            i = i2;
                            this = cVar;
                        }
                        return coroutine_suspended;
                    }
                    this.previous = f2Var;
                    this.previousPriority = i;
                } else {
                    z = false;
                }
                aVar2 = aVar;
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(z);
                aVar2.u((Object) null);
                return boolBoxBoolean2;
            } catch (Throwable th3) {
                th = th3;
                aVar2 = aVar;
                aVar2.u((Object) null);
                throw th;
            }
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SingleRunner", f = "SingleRunner.kt", i = {0}, l = {49}, m = "runInIsolation", n = {"this"}, s = {"L$0"})
    static final class d extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return b1.this.b(0, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.SingleRunner$runInIsolation$2", f = "SingleRunner.kt", i = {0, 1}, l = {53, 59, 61, 61}, m = "invokeSuspend", n = {"myJob", "myJob"}, s = {"L$0", "L$0"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ int r;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.r = i;
            this.s = function1;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            e eVar = b1.this.new e(this.r, this.s, continuation);
            eVar.p = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
        
            if (r8 == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.f2] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v8, types: [kotlinx.coroutines.f2] */
        /* JADX WARN: Type inference failed for: r3v2, types: [d9.b1$c] */
        /* JADX WARN: Type inference failed for: r8v0, types: [d9.b1$e, java.lang.Object, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r8v1, types: [d9.b1$e, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v15, types: [d9.b1$c] */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            f2 f2Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.o;
            int i = 4;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    f2 f2Var2 = ((kotlinx.coroutines.p0) this.p).getCoroutineContext().get(f2.f0);
                    if (f2Var2 == null) {
                        throw new IllegalStateException("Internal error. coroutineScope should've created a job.");
                    }
                    f2 f2Var3 = f2Var2;
                    c cVar = b1.this.holder;
                    int i2 = this.r;
                    this.p = f2Var3;
                    this.o = 1;
                    Object objB = cVar.b(i2, f2Var3, this);
                    if (objB != coroutine_suspended) {
                        f2Var = f2Var3;
                        obj = objB;
                    }
                    r1 = f2Var;
                    return coroutine_suspended;
                }
                if (r1 == 1) {
                    f2 f2Var4 = (f2) this.p;
                    ResultKt.throwOnFailure(obj);
                    f2Var = f2Var4;
                } else if (r1 == 2) {
                    f2 f2Var5 = (f2) this.p;
                    ResultKt.throwOnFailure(obj);
                    r1 = f2Var5;
                    r1 = f2Var;
                    ?? r10 = b1.this.holder;
                    i = 0;
                    this.p = null;
                    this.o = 3;
                    this = r10.a(r1, this);
                } else {
                    if (r1 != 3) {
                        if (r1 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) this.p;
                        ResultKt.throwOnFailure(obj);
                        throw th2;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                if (((Boolean) obj).booleanValue()) {
                    Function1<Continuation<? super Unit>, Object> function1 = this.s;
                    this.p = f2Var;
                    this.o = 2;
                    if (function1.invoke((Object) this) != coroutine_suspended) {
                        r1 = f2Var;
                        ?? r11 = b1.this.holder;
                        i = 0;
                        this.p = null;
                        this.o = 3;
                        this = r11.a(r1, this);
                    }
                    r1 = f2Var;
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                ?? r3 = b1.this.holder;
                this.p = th3;
                this.o = i;
                if (r3.a(r1, this) != coroutine_suspended) {
                    throw th3;
                }
            }
        }

        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b1() {
        this(false, 1, null);
    }

    public static /* synthetic */ Object c(b1 b1Var, int i, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return b1Var.b(i, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [d9.b1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Nullable
    public final Object b(int i, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.r = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.r;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                e eVar = new e(i, function1, null);
                dVar.o = this;
                dVar.r = 1;
                Object objG = kotlinx.coroutines.q0.g(eVar, dVar);
                this = objG;
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b1 b1Var = (b1) dVar.o;
                ResultKt.throwOnFailure(obj);
                this = b1Var;
            }
        } catch (a e2) {
            if (e2.getRunner() != this) {
                throw e2;
            }
        }
        return Unit.INSTANCE;
    }

    public b1(boolean z) {
        this.holder = new c(this, z);
    }

    public /* synthetic */ b1(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
