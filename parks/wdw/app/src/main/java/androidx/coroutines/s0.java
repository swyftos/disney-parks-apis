package androidx.coroutines;

import androidx.view.m0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import o.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00018\u0000H¦@¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0014\u0010&\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\u0082\u0001\u0002+,¨\u0006-"}, d2 = {"Landroidx/room/s0;", "T", "Landroidx/lifecycle/m0;", "Landroidx/room/f0;", "database", "Landroidx/room/n;", "container", ResidentOffersDataFactory.EMPTY_STRING, "inTransaction", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tableNames", "<init>", "(Landroidx/room/f0;Landroidx/room/n;Z[Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "()V", "c", "onActive", "onInactive", "a", "Landroidx/room/f0;", "d", "()Landroidx/room/f0;", "b", "Landroidx/room/n;", "Z", "e", "()Z", "Landroidx/room/r$b;", "Landroidx/room/r$b;", "observer", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "invalid", "computing", "registeredObserver", "Lkotlin/coroutines/CoroutineContext;", "h", "Lkotlin/coroutines/CoroutineContext;", "launchContext", "Landroidx/room/y;", "Landroidx/room/k0;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class s0<T> extends m0<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final f0 database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final n container;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean inTransaction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final r.b observer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean invalid;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean computing;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean registeredObserver;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final CoroutineContext launchContext;

    /* JADX INFO: renamed from: androidx.room.s0$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomTrackingLiveData$invalidated$1", f = "RoomTrackingLiveData.android.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ s0<T> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p0(s0<T> s0Var, Continuation<? super p0> continuation) {
            super(2, continuation);
            this.p = s0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p0(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                s0<T> s0Var = this.p;
                this.o = 1;
                if (s0Var.g(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/room/s0$b", "Landroidx/room/r$b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tables", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Ljava/util/Set;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends r.b {
        final /* synthetic */ s0<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String[] strArr, s0<T> s0Var) {
            super(strArr);
            this.b = s0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(s0 s0Var) {
            s0Var.f();
        }

        @Override // androidx.room.r.b
        public void c(Set<String> tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            c cVarH = c.h();
            final s0<T> s0Var = this.b;
            cVarH.b(new Runnable() { // from class: androidx.room.t0
                @Override // java.lang.Runnable
                public final void run() {
                    s0.b.e(s0Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.room.s0$c, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomTrackingLiveData$onActive$1", f = "RoomTrackingLiveData.android.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    static final class C0353c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ s0<T> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0353c(s0<T> s0Var, Continuation<? super C0353c> continuation) {
            super(2, continuation);
            this.p = s0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0353c(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                s0<T> s0Var = this.p;
                this.o = 1;
                if (s0Var.g(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.RoomTrackingLiveData", f = "RoomTrackingLiveData.android.kt", i = {0}, l = {82}, m = "refresh", n = {"computed"}, s = {"I$0"})
    static final class d extends ContinuationImpl {
        int o;
        /* synthetic */ Object p;
        final /* synthetic */ s0<T> q;
        int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(s0<T> s0Var, Continuation<? super d> continuation) {
            super(continuation);
            this.q = s0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return this.q.g(this);
        }
    }

    public /* synthetic */ s0(f0 f0Var, n nVar, boolean z, String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(f0Var, nVar, z, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        boolean zHasActiveObservers = hasActiveObservers();
        if (this.invalid.compareAndSet(false, true) && zHasActiveObservers) {
            i.d(this.database.getCoroutineScope(), this.launchContext, (r0) null, new p0(this, null), 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060 A[Catch: all -> 0x002c, Exception -> 0x002e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:12:0x0028, B:28:0x0060), top: B:45:0x0028, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x006b A[LOOP:0: B:26:0x0058->B:31:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:12:0x0028, B:26:0x0058, B:28:0x0060, B:35:0x0077, B:32:0x006d, B:33:0x0074), top: B:45:0x0028, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0056 -> B:26:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public final Object g(Continuation<? super Unit> continuation) {
        d dVar;
        int i;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.r = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object objC = dVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            if (this.registeredObserver.compareAndSet(false, true)) {
                this.database.getInvalidationTracker().k(this.observer);
            }
            if (this.computing.compareAndSet(false, true)) {
                objC = null;
                i = 0;
                while (this.invalid.compareAndSet(true, false)) {
                    dVar.o = 1;
                    dVar.r = 1;
                    objC = c(dVar);
                    if (objC == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = 1;
                }
                if (i != 0) {
                    postValue(objC);
                }
                this.computing.set(false);
            } else {
                i = 0;
            }
            if (i != 0) {
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = dVar.o;
        try {
            try {
                ResultKt.throwOnFailure(objC);
                while (this.invalid.compareAndSet(true, false)) {
                    dVar.o = 1;
                    dVar.r = 1;
                    objC = c(dVar);
                    if (objC == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = 1;
                }
                if (i != 0) {
                    postValue(objC);
                }
                this.computing.set(false);
                if (i != 0 || !this.invalid.get()) {
                    return Unit.INSTANCE;
                }
                if (this.computing.compareAndSet(false, true)) {
                    objC = null;
                    i = 0;
                    while (this.invalid.compareAndSet(true, false)) {
                        dVar.o = 1;
                        dVar.r = 1;
                        objC = c(dVar);
                        if (objC == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = 1;
                    }
                    if (i != 0) {
                        postValue(objC);
                    }
                    this.computing.set(false);
                } else {
                    i = 0;
                }
                if (i != 0) {
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                throw new RuntimeException("Exception while computing database live data.", e);
            }
        } catch (Throwable th2) {
            this.computing.set(false);
            throw th2;
        }
    }

    @Nullable
    public abstract Object c(@NotNull Continuation<? super T> continuation);

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    protected final f0 getDatabase() {
        return this.database;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    protected final boolean getInTransaction() {
        return this.inTransaction;
    }

    @Override // androidx.view.m0
    protected void onActive() {
        super.onActive();
        this.container.c(this);
        i.d(this.database.getCoroutineScope(), this.launchContext, (r0) null, new C0353c(this, null), 2, (Object) null);
    }

    @Override // androidx.view.m0
    protected void onInactive() {
        super.onInactive();
        this.container.d(this);
    }

    private s0(f0 f0Var, n nVar, boolean z, String[] strArr) {
        this.database = f0Var;
        this.container = nVar;
        this.inTransaction = z;
        this.observer = new b(strArr, this);
        this.invalid = new AtomicBoolean(true);
        this.computing = new AtomicBoolean(false);
        this.registeredObserver = new AtomicBoolean(false);
        this.launchContext = f0Var.inCompatibilityMode() ? z ? f0Var.getTransactionContext$room_runtime() : f0Var.getQueryContext() : EmptyCoroutineContext.INSTANCE;
    }
}
