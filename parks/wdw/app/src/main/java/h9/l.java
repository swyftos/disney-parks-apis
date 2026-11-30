package h9;

import android.database.SQLException;
import androidx.coroutines.a1;
import androidx.coroutines.z0;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ExceptionsKt;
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
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001eBQ\u0012@\u0010\b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003j\b\u0012\u0002\b\u0003\u0018\u0001`\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJM\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2-\u0010\u0012\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019JM\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2-\u0010\u0012\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0011H\u0096@¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dRQ\u0010\b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003j\b\u0012\u0002\b\u0003\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00060%j\u0002`&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010)R\u0014\u0010+\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010$¨\u0006,"}, d2 = {"Lh9/l;", "Landroidx/room/a1;", "Lh9/q;", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/room/coroutines/TransactionWrapper;", "transactionWrapper", "Lq9/b;", "delegate", "<init>", "(Lkotlin/jvm/functions/Function2;Lq9/b;)V", "R", "Landroidx/room/a1$a;", "type", "Landroidx/room/z0;", "Lkotlin/ExtensionFunctionType;", "block", "g", "(Landroidx/room/a1$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ResidentOffersDataFactory.EMPTY_STRING, "sql", "Lq9/d;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function2;", "getTransactionWrapper", "()Lkotlin/jvm/functions/Function2;", "Lq9/b;", "f", "()Lq9/b;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/room/concurrent/AtomicInt;", "Ljava/util/concurrent/atomic/AtomicInteger;", "nestedTransactionCount", "Landroidx/room/a1$a;", "currentTransactionType", "rawConnection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPassthroughConnectionPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassthroughConnectionPool.kt\nandroidx/room/coroutines/PassthroughConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
final class l implements a1, q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Function2<Function1<? super Continuation<Object>, ? extends Object>, Continuation<Object>, Object> transactionWrapper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final q9.b delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private AtomicInteger nestedTransactionCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private a1.a currentTransactionType;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lh9/l$a;", "T", "Landroidx/room/z0;", "Lh9/q;", "<init>", "(Lh9/l;)V", "R", ResidentOffersDataFactory.EMPTY_STRING, "sql", "Lkotlin/Function1;", "Lq9/d;", "block", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lq9/b;", "a", "()Lq9/b;", "rawConnection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a<T> implements z0<T>, q {
        public a() {
        }

        @Override // h9.q
        @NotNull
        /* JADX INFO: renamed from: a */
        public q9.b getDelegate() {
            return l.this.getDelegate();
        }

        @Override // androidx.coroutines.w
        @Nullable
        public <R> Object b(@NotNull String str, @NotNull Function1<? super q9.d, ? extends R> function1, @NotNull Continuation<? super R> continuation) {
            return l.this.b(str, function1, continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a1.a.values().length];
            try {
                iArr[a1.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a1.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a1.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection", f = "PassthroughConnectionPool.kt", i = {0}, l = {SignalFilter.MAX_RSSI}, m = "transaction", n = {"success"}, s = {"I$0"})
    static final class c<R> extends ContinuationImpl {
        int o;
        /* synthetic */ Object p;
        int r;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return l.this.g(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection", f = "PassthroughConnectionPool.kt", i = {0, 0}, l = {89, 91}, m = "usePrepared", n = {"sql", "block"}, s = {"L$0", "L$1"})
    static final class d<R> extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return l.this.b(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection$usePrepared$2", f = "PassthroughConnectionPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPassthroughConnectionPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassthroughConnectionPool.kt\nandroidx/room/coroutines/PassthroughConnection$usePrepared$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
    static final class e extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {
        int o;
        final /* synthetic */ String q;
        final /* synthetic */ Function1<q9.d, R> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(String str, Function1<? super q9.d, ? extends R> function1, Continuation<? super e> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return l.this.new e(this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            q9.d dVarC0 = l.this.f().C0(this.q);
            try {
                Object objInvoke = this.r.invoke(dVarC0);
                AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
                return objInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(dVarC0, th2);
                    throw th3;
                }
            }
        }

        public final Object invoke(Continuation<Object> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection$withTransaction$2", f = "PassthroughConnectionPool.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {
        int o;
        final /* synthetic */ a1.a q;
        final /* synthetic */ Function2<z0<R>, Continuation<? super R>, Object> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(a1.a aVar, Function2<? super z0<R>, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super f> continuation) {
            super(1, continuation);
            this.q = aVar;
            this.r = function2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return l.this.new f(this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            l lVar = l.this;
            a1.a aVar = this.q;
            Function2<z0<R>, Continuation<? super R>, Object> function2 = this.r;
            this.o = 1;
            Object objG = lVar.g(aVar, function2, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(Continuation<Object> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public l(@Nullable Function2<? super Function1<? super Continuation<Object>, ? extends Object>, ? super Continuation<Object>, ? extends Object> function2, @NotNull q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "delegate");
        this.transactionWrapper = function2;
        this.delegate = bVar;
        this.nestedTransactionCount = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:58:0x00c6 A[Catch: SQLException -> 0x00c9, TryCatch #0 {SQLException -> 0x00c9, blocks: (B:56:0x00be, B:58:0x00c6, B:61:0x00cb), top: B:67:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <R> Object g(a1.a aVar, Function2<? super z0<R>, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) throws Throwable {
        c cVar;
        h9.c.a aVar2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.r = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objInvoke = cVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.r;
        int i3 = 1;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                int i4 = b.a[aVar.ordinal()];
                if (i4 == 1) {
                    q9.a.a(this.delegate, "BEGIN DEFERRED TRANSACTION");
                } else if (i4 == 2) {
                    q9.a.a(this.delegate, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    q9.a.a(this.delegate, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (this.nestedTransactionCount.incrementAndGet() > 0) {
                    this.currentTransactionType = aVar;
                }
                a aVar3 = new a();
                cVar.o = 1;
                cVar.r = 1;
                objInvoke = function2.invoke(aVar3, cVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = cVar.o;
                ResultKt.throwOnFailure(objInvoke);
            }
            if (this.nestedTransactionCount.decrementAndGet() == 0) {
                this.currentTransactionType = null;
            }
            if (i3 != 0) {
                q9.a.a(this.delegate, "END TRANSACTION");
                return objInvoke;
            }
            q9.a.a(this.delegate, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th2) {
            try {
                if (th2 instanceof h9.c.a) {
                    Object objA = th2.a();
                    if (this.nestedTransactionCount.decrementAndGet() == 0) {
                        this.currentTransactionType = null;
                    }
                    q9.a.a(this.delegate, "ROLLBACK TRANSACTION");
                    return objA;
                }
                try {
                    throw th2;
                } catch (Throwable th3) {
                    aVar2 = th2;
                    th = th3;
                    if (this.nestedTransactionCount.decrementAndGet() == 0) {
                        this.currentTransactionType = null;
                    }
                    q9.a.a(this.delegate, "ROLLBACK TRANSACTION");
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                aVar2 = null;
            }
            try {
                if (this.nestedTransactionCount.decrementAndGet() == 0) {
                    this.currentTransactionType = null;
                }
                q9.a.a(this.delegate, "ROLLBACK TRANSACTION");
                throw th;
            } catch (SQLException e2) {
                if (aVar2 == null) {
                    throw e2;
                }
                ExceptionsKt.addSuppressed(aVar2, e2);
                throw th;
            }
        }
    }

    @Override // h9.q
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public q9.b getDelegate() {
        return this.delegate;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.coroutines.w
    @Nullable
    public <R> Object b(@NotNull String str, @NotNull Function1<? super q9.d, ? extends R> function1, @NotNull Continuation<? super R> continuation) {
        d dVar;
        Function2<Function1<? super Continuation<Object>, ? extends Object>, Continuation<Object>, Object> function2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.s = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objD = dVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            dVar.o = str;
            dVar.p = function1;
            dVar.s = 1;
            objD = d(dVar);
            if (objD != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
            return objD;
        }
        function1 = (Function1) dVar.p;
        str = (String) dVar.o;
        ResultKt.throwOnFailure(objD);
        if (((Boolean) objD).booleanValue() && (function2 = this.transactionWrapper) != null) {
            e eVar = new e(str, function1, null);
            dVar.o = null;
            dVar.p = null;
            dVar.s = 2;
            Object objInvoke = function2.invoke(eVar, dVar);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
        q9.d dVarC0 = this.delegate.C0(str);
        try {
            Object objInvoke2 = function1.invoke(dVarC0);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return objInvoke2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    @Override // androidx.coroutines.a1
    @Nullable
    public <R> Object c(@NotNull a1.a aVar, @NotNull Function2<? super z0<R>, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        Function2<Function1<? super Continuation<Object>, ? extends Object>, Continuation<Object>, Object> function3 = this.transactionWrapper;
        if (function3 == null) {
            return g(aVar, function2, continuation);
        }
        Object objInvoke = function3.invoke(new f(aVar, function2, null), continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objInvoke;
    }

    @Override // androidx.coroutines.a1
    @Nullable
    public Object d(@NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(this.currentTransactionType != null || this.delegate.p());
    }

    @NotNull
    public final q9.b f() {
        return this.delegate;
    }
}
