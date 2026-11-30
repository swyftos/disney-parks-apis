package p008n1;

import androidx.collection.q0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0018\u0014B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u00060\u0016j\u0002`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030#0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R \u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030#0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0011\u0010,\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Ln1/e;", "Ln1/r1;", "Lkotlin/Function0;", "", "onNewAwaiters", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "cause", "j", "(Ljava/lang/Throwable;)V", "", "timeNanos", "l", "(J)V", "R", "Lkotlin/Function1;", "onFrame", "m", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function0;", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "b", "Ljava/lang/Object;", "lock", "c", "Ljava/lang/Throwable;", "failureCause", "Ln1/e$a;", "d", "Lv1/a;", "pendingAwaitersCountUnlocked", "Landroidx/collection/q0;", "Ln1/e$b;", "e", "Landroidx/collection/q0;", "awaiters", "f", "spareList", "", "k", "()Z", "hasAwaiters", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBroadcastFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$AtomicAwaitersCount\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 6 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,232:1\n25#2,5:233\n33#2:242\n33#2:262\n33#2:285\n1516#3:238\n1516#3:239\n174#4:240\n219#4:241\n177#4:243\n193#4,5:244\n216#4:249\n198#4,2:250\n178#4:252\n183#4,17:263\n219#4:280\n185#4:281\n216#4:282\n177#4:292\n193#4,5:293\n216#4:298\n198#4,2:299\n178#4:301\n318#5,9:253\n327#5,2:283\n287#6,6:286\n*S KotlinDebug\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock\n*L\n65#1:233,5\n80#1:242\n101#1:262\n133#1:285\n68#1:238\n69#1:239\n73#1:240\n73#1:241\n87#1:243\n87#1:244,5\n87#1:249\n87#1:250,2\n87#1:252\n108#1:263,17\n108#1:280\n108#1:281\n108#1:282\n138#1:292\n138#1:293,5\n138#1:298\n138#1:299,2\n138#1:301\n97#1:253,9\n97#1:283,2\n136#1:286,6\n*E\n"})
public final class e implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Function0<Unit> onNewAwaiters;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Throwable failureCause;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object lock = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v1.a pendingAwaitersCountUnlocked = a.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private q0<b<?>> awaiters = new q0<>(0, 1, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private q0<b<?>> spareList = new q0<>(0, 1, null);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0083@\u0018\u0000 \r2\u00020\u0001:\u0001\rB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u0088\u0001\u0005\u0092\u0001\u00020\u0004¨\u0006\u000e"}, d2 = {"Ln1/e$a;", "", "b", "()Lv1/a;", "Lv1/a;", "value", "c", "(Lv1/a;)Lv1/a;", "", "version", "count", "d", "(Lv1/a;II)I", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @JvmInline
    @SourceDebugExtension({"SMAP\nBroadcastFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$AtomicAwaitersCount\n*L\n1#1,232:1\n219#1:233\n193#1,5:234\n216#1:239\n198#1,2:240\n193#1,7:242\n219#1:249\n216#1:250\n193#1,5:251\n216#1:256\n198#1,2:257\n216#1,4:259\n*S KotlinDebug\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$AtomicAwaitersCount\n*L\n174#1:233\n177#1:234,5\n177#1:239\n177#1:240,2\n183#1:242,7\n184#1:249\n185#1:250\n189#1:251,5\n189#1:256\n189#1:257,2\n223#1:259,4\n*E\n"})
    private static final class a {
        @NotNull
        public static v1.a b() {
            return c(new v1.a(0));
        }

        private static v1.a c(v1.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int d(v1.a aVar, int i6, int i7) {
            return ((i6 & 15) << 27) | (134217727 & i7);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0016"}, d2 = {"Ln1/e$b;", "R", "", "Lkotlin/Function1;", "", "onFrame", "Lkotlinx/coroutines/n;", "continuation", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/n;)V", "", "a", "()V", "timeNanos", "b", "(J)V", "", "exception", "c", "(Ljava/lang/Throwable;)V", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/n;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBroadcastFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$FrameAwaiter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
    private static final class b<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private Function1<? super Long, ? extends R> onFrame;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private n<? super R> continuation;

        public b(@NotNull Function1<? super Long, ? extends R> function1, @NotNull n<? super R> nVar) {
            this.onFrame = function1;
            this.continuation = nVar;
        }

        public final void a() {
            this.onFrame = null;
            this.continuation = null;
        }

        public final void b(long timeNanos) {
            n<? super R> nVar;
            Object obj;
            Function1<? super Long, ? extends R> function1 = this.onFrame;
            if (function1 == null || (nVar = this.continuation) == null) {
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(function1.invoke(Long.valueOf(timeNanos)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            nVar.resumeWith(obj);
        }

        public final void c(@NotNull Throwable exception) {
            n<? super R> nVar = this.continuation;
            if (nVar != null) {
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(exception)));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBroadcastFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$withFrameNanos$2$2\n+ 2 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$AtomicAwaitersCount\n*L\n1#1,232:1\n189#2,9:233\n216#2:242\n198#2,2:243\n*S KotlinDebug\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$withFrameNanos$2$2\n*L\n116#1:233,9\n116#1:242\n116#1:243,2\n*E\n"})
    static final class c implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b<R> f19516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f19517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f19518c;

        c(b<R> bVar, e eVar, Ref.IntRef intRef) {
            this.f19516a = bVar;
            this.f19517b = eVar;
            this.f19518c = intRef;
        }

        public final void a(Throwable th) {
            int i6;
            this.f19516a.a();
            v1.a aVar = this.f19517b.pendingAwaitersCountUnlocked;
            int i7 = this.f19518c.element;
            do {
                i6 = aVar.get();
            } while (!aVar.compareAndSet(i6, ((i6 >>> 27) & 15) == i7 ? i6 - 1 : i6));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    public e(@Nullable Function0<Unit> function0) {
        this.onNewAwaiters = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(Throwable cause) {
        int i6;
        synchronized (this.lock) {
            try {
                if (this.failureCause != null) {
                    return;
                }
                this.failureCause = cause;
                q0<b<?>> q0Var = this.awaiters;
                Object[] objArr = q0Var.content;
                int i7 = q0Var._size;
                for (int i8 = 0; i8 < i7; i8++) {
                    ((b) objArr[i8]).c(cause);
                }
                this.awaiters.u();
                v1.a aVar = this.pendingAwaitersCountUnlocked;
                do {
                    i6 = aVar.get();
                } while (!aVar.compareAndSet(i6, a.d(aVar, ((i6 >>> 27) & 15) + 1, 0)));
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public <R> R fold(R r6, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) r1.a.a(this, r6, function2);
    }

    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        return (E) r1.a.b(this, key);
    }

    public final boolean k() {
        return (this.pendingAwaitersCountUnlocked.get() & 134217727) > 0;
    }

    public final void l(long timeNanos) {
        int i6;
        int i7;
        synchronized (this.lock) {
            try {
                q0<b<?>> q0Var = this.awaiters;
                this.awaiters = this.spareList;
                this.spareList = q0Var;
                v1.a aVar = this.pendingAwaitersCountUnlocked;
                do {
                    i6 = aVar.get();
                } while (!aVar.compareAndSet(i6, a.d(aVar, ((i6 >>> 27) & 15) + 1, 0)));
                int i8 = q0Var.get_size();
                for (i7 = 0; i7 < i8; i7++) {
                    q0Var.d(i7).b(timeNanos);
                }
                q0Var.u();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p008n1.r1
    @Nullable
    public <R> Object m(@NotNull Function1<? super Long, ? extends R> function1, @NotNull Continuation<? super R> continuation) {
        int i6;
        int i7;
        boolean z5 = true;
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        b bVar = new b(function1, pVar);
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        synchronized (this.lock) {
            Throwable th = this.failureCause;
            if (th != null) {
                Result.Companion companion = Result.Companion;
                pVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(th)));
            } else {
                v1.a aVar = this.pendingAwaitersCountUnlocked;
                do {
                    i6 = aVar.get();
                    i7 = i6 + 1;
                } while (!aVar.compareAndSet(i6, i7));
                if ((134217727 & i7) != 1) {
                    z5 = false;
                }
                intRef.element = (i7 >>> 27) & 15;
                this.awaiters.n(bVar);
                pVar.v(new c(bVar, this, intRef));
                if (z5 && this.onNewAwaiters != null) {
                    try {
                        this.onNewAwaiters.invoke();
                    } catch (Throwable th2) {
                        j(th2);
                    }
                }
            }
        }
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }

    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        return r1.a.c(this, key);
    }

    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return r1.a.d(this, coroutineContext);
    }
}
