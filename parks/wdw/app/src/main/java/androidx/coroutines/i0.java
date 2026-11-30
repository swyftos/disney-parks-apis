package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.d3;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a8\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a8\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0080@¢\u0006\u0004\b\b\u0010\u0007\u001aC\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t¢\u0006\u0002\b\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a8\u0010\u0014\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0080@¢\u0006\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"R", "Landroidx/room/f0;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "block", "e", "(Landroidx/room/f0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/ExtensionFunctionType;", "transactionBlock", "d", "(Landroidx/room/f0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/ContinuationInterceptor;", "dispatcher", "Lkotlin/coroutines/CoroutineContext;", "c", "(Landroidx/room/f0;Lkotlin/coroutines/ContinuationInterceptor;)Lkotlin/coroutines/CoroutineContext;", "b", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/RoomDatabaseKt")
@SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabaseKt__RoomDatabase_androidKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,2191:1\n318#2,11:2192\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabaseKt__RoomDatabase_androidKt\n*L\n2077#1:2192,11\n*E\n"})
final /* synthetic */ class i0 {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Runnable {
        final /* synthetic */ n<R> a;
        final /* synthetic */ f0 b;
        final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super R>, Object> c;

        /* JADX INFO: renamed from: androidx.room.i0$a$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1", f = "RoomDatabase.android.kt", i = {}, l = {2087}, m = "invokeSuspend", n = {}, s = {})
        static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ f0 q;
            final /* synthetic */ n<R> r;
            final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super R>, Object> s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            p0(f0 f0Var, n<? super R> nVar, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super p0> continuation) {
                super(2, continuation);
                this.q = f0Var;
                this.r = nVar;
                this.s = function2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                p0 p0Var = new p0(this.q, this.r, this.s, continuation);
                p0Var.p = obj;
                return p0Var;
            }

            public final Object invokeSuspend(Object obj) {
                Continuation continuation;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ContinuationInterceptor continuationInterceptor = ((kotlinx.coroutines.p0) this.p).getCoroutineContext().get(ContinuationInterceptor.Key);
                    Intrinsics.checkNotNull(continuationInterceptor);
                    CoroutineContext coroutineContextC = i0.c(this.q, continuationInterceptor);
                    Continuation continuation2 = this.r;
                    Result.Companion companion = Result.Companion;
                    Function2<kotlinx.coroutines.p0, Continuation<? super R>, Object> function2 = this.s;
                    this.p = continuation2;
                    this.o = 1;
                    obj = i.g(coroutineContextC, function2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    continuation = continuation2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    continuation = (Continuation) this.p;
                    ResultKt.throwOnFailure(obj);
                }
                continuation.resumeWith(Result.constructor-impl(obj));
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(n<? super R> nVar, f0 f0Var, Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super R>, ? extends Object> function2) {
            this.a = nVar;
            this.b = f0Var;
            this.c = function2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                i.e(this.a.getContext().minusKey(ContinuationInterceptor.Key), new p0(this.b, this.a, this.c, null));
            } catch (Throwable th2) {
                this.a.cancel(th2);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2", f = "RoomDatabase.android.kt", i = {}, l = {2044}, m = "invokeSuspend", n = {}, s = {})
    static final class b<R> extends SuspendLambda implements Function1<Continuation<? super R>, Object> {
        int o;
        final /* synthetic */ f0 p;
        final /* synthetic */ Function1<Continuation<? super R>, Object> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f0 f0Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(1, continuation);
            this.p = f0Var;
            this.q = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.p.beginTransaction();
                    Function1<Continuation<? super R>, Object> function1 = this.q;
                    this.o = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.p.setTransactionSuccessful();
                this.p.endTransaction();
                return obj;
            } catch (Throwable th2) {
                this.p.endTransaction();
                throw th2;
            }
        }

        public final Object invoke(Continuation<? super R> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1", f = "RoomDatabase.android.kt", i = {}, l = {2058}, m = "invokeSuspend", n = {}, s = {})
    static final class c<R> extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ Function1<Continuation<? super R>, Object> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.q, continuation);
            cVar.p = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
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
            if (((p0) this.p).getCoroutineContext().get(w0.INSTANCE) == null) {
                throw new IllegalStateException("Expected a TransactionElement in the CoroutineContext but none was found.");
            }
            Function1<Continuation<? super R>, Object> function1 = this.q;
            this.o = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Nullable
    public static final <R> Object b(@NotNull f0 f0Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        if ((!f0Var.inCompatibilityMode() || !f0Var.isOpenInternal$room_runtime() || !f0Var.inTransaction()) && continuation.getContext().get(j0.a) != null) {
            return g0.f(f0Var, function1, continuation);
        }
        return function1.invoke(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineContext c(f0 f0Var, ContinuationInterceptor continuationInterceptor) {
        CoroutineContext coroutineContextPlus = continuationInterceptor.plus(new w0(continuationInterceptor));
        return coroutineContextPlus.plus(d3.a(f0Var.getSuspendingTransactionContext(), coroutineContextPlus));
    }

    private static final <R> Object d(f0 f0Var, Function2<? super p0, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        try {
            f0Var.getTransactionExecutor().execute(new a(pVar, f0Var, function2));
        } catch (RejectedExecutionException e) {
            pVar.cancel(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }

    @Nullable
    public static final <R> Object e(@NotNull f0 f0Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return g0.f(f0Var, new b(f0Var, function1, null), continuation);
    }

    @Nullable
    public static final <R> Object f(@NotNull f0 f0Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        c cVar = new c(function1, null);
        w0 w0Var = (w0) continuation.getContext().get(w0.INSTANCE);
        ContinuationInterceptor transactionDispatcher = w0Var != null ? w0Var.getTransactionDispatcher() : null;
        return transactionDispatcher != null ? i.g(transactionDispatcher, cVar, continuation) : d(f0Var, cVar, continuation);
    }
}
