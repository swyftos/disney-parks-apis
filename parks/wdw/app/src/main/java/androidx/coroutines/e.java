package androidx.coroutines;

import android.os.CancellationSignal;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import h9.k;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import q9.b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/room/e;", ResidentOffersDataFactory.EMPTY_STRING, "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.room.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0087@¢\u0006\u0004\b\u000b\u0010\fJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0087@¢\u0006\u0004\b\u000f\u0010\u0010JL\u0010\u0016\u001a\r\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u00150\u0014\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/room/e$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "R", "Landroidx/room/f0;", "db", ResidentOffersDataFactory.EMPTY_STRING, "inTransaction", "Ljava/util/concurrent/Callable;", "callable", "e", "(Landroidx/room/f0;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "cancellationSignal", "d", "(Landroidx/room/f0;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tableNames", "Lpo0/i;", "Lkotlin/jvm/JvmSuppressWildcards;", "b", "(Landroidx/room/f0;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lpo0/i;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutinesRoom.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutinesRoom.android.kt\nandroidx/room/CoroutinesRoom$Companion\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,93:1\n318#2,11:94\n*S KotlinDebug\n*F\n+ 1 CoroutinesRoom.android.kt\nandroidx/room/CoroutinesRoom$Companion\n*L\n65#1:94,11\n*E\n"})
    public static final class Companion {

        /* JADX INFO: renamed from: androidx.room.e$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion", f = "CoroutinesRoom.android.kt", i = {0}, l = {48, 49}, m = "execute", n = {"callable"}, s = {"L$0"})
        static final class C0044a<R> extends ContinuationImpl {
            Object o;
            /* synthetic */ Object p;
            int r;

            C0044a(Continuation<? super C0044a> continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.p = obj;
                this.r |= Integer.MIN_VALUE;
                return Companion.this.e(null, false, null, this);
            }
        }

        /* JADX INFO: Add missing generic type declarations: [R] */
        /* JADX INFO: renamed from: androidx.room.e$a$b */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion$execute$2", f = "CoroutinesRoom.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b<R> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super R>, Object> {
            int o;
            final /* synthetic */ Callable<R> p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Callable<R> callable, Continuation<? super b> continuation) {
                super(2, continuation);
                this.p = callable;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.p.call();
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super R> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.room.e$a$c */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion", f = "CoroutinesRoom.android.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {64, 94}, m = "execute", n = {"db", "cancellationSignal", "callable", "db", "cancellationSignal", "callable", "context"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
        static final class c<R> extends ContinuationImpl {
            Object o;
            Object p;
            Object q;
            Object r;
            /* synthetic */ Object s;
            int u;

            c(Continuation<? super c> continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.s = obj;
                this.u |= Integer.MIN_VALUE;
                return Companion.this.d(null, false, null, null, this);
            }
        }

        /* JADX INFO: renamed from: androidx.room.e$a$d */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class d implements Function1<Throwable, Unit> {
            final /* synthetic */ CancellationSignal a;
            final /* synthetic */ f2 b;

            d(CancellationSignal cancellationSignal, f2 f2Var) {
                this.a = cancellationSignal;
                this.b = f2Var;
            }

            public final void a(Throwable th2) {
                CancellationSignal cancellationSignal = this.a;
                if (cancellationSignal != null) {
                    cancellationSignal.cancel();
                }
                f2.a.b(this.b, (CancellationException) null, 1, (Object) null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Throwable) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.room.e$a$e, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion$execute$4$job$1", f = "CoroutinesRoom.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ Callable<R> p;
            final /* synthetic */ n<R> q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            p0(Callable<R> callable, n<? super R> nVar, Continuation<? super p0> continuation) {
                super(2, continuation);
                this.p = callable;
                this.q = nVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new p0(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    this.q.resumeWith(Result.constructor-impl(this.p.call()));
                } catch (Throwable th2) {
                    n<R> nVar = this.q;
                    Result.Companion companion = Result.Companion;
                    nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(th2)));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object c(Callable callable, q9.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "it");
            return callable.call();
        }

        @Deprecated(message = "No longer called by generated implementation")
        @JvmStatic
        @NotNull
        public final <R> i<R> b(@NotNull f0 db, boolean inTransaction, @NotNull String[] tableNames, @NotNull final Callable<R> callable) {
            Intrinsics.checkNotNullParameter(db, "db");
            Intrinsics.checkNotNullParameter(tableNames, "tableNames");
            Intrinsics.checkNotNullParameter(callable, "callable");
            return k.a(db, inTransaction, tableNames, new Function1() { // from class: androidx.room.d
                public final Object invoke(Object obj) {
                    return e.Companion.c(callable, (b) obj);
                }
            });
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Deprecated(message = "No longer called by generated implementation")
        @JvmStatic
        @Nullable
        public final <R> Object d(@NotNull f0 f0Var, boolean z, @Nullable CancellationSignal cancellationSignal, @NotNull Callable<R> callable, @NotNull Continuation<? super R> continuation) {
            c cVar;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i = cVar.u;
                if ((i & Integer.MIN_VALUE) != 0) {
                    cVar.u = i - Integer.MIN_VALUE;
                } else {
                    cVar = new c(continuation);
                }
            } else {
                cVar = new c(continuation);
            }
            Object objE = cVar.s;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = cVar.u;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objE);
                if (f0Var.isOpenInternal$room_runtime() && f0Var.inTransaction()) {
                    return callable.call();
                }
                cVar.o = f0Var;
                cVar.p = cancellationSignal;
                cVar.q = callable;
                cVar.u = 1;
                objE = m9.c.e(f0Var, z, cVar);
                if (objE != coroutine_suspended) {
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
                return objE;
            }
            callable = (Callable) cVar.q;
            cancellationSignal = (CancellationSignal) cVar.p;
            f0Var = (f0) cVar.o;
            ResultKt.throwOnFailure(objE);
            CoroutineContext coroutineContext = (CoroutineContext) objE;
            cVar.o = f0Var;
            cVar.p = cancellationSignal;
            cVar.q = callable;
            cVar.r = coroutineContext;
            cVar.u = 2;
            p pVar = new p(IntrinsicsKt.intercepted(cVar), 1);
            pVar.C();
            pVar.v(new d(cancellationSignal, kotlinx.coroutines.i.d(f0Var.getCoroutineScope(), coroutineContext, (r0) null, new p0(callable, pVar, null), 2, (Object) null)));
            Object objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cVar);
            }
            return objU == coroutine_suspended ? coroutine_suspended : objU;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Deprecated(message = "No longer called by generated implementation")
        @JvmStatic
        @Nullable
        public final <R> Object e(@NotNull f0 f0Var, boolean z, @NotNull Callable<R> callable, @NotNull Continuation<? super R> continuation) {
            C0044a c0044a;
            if (continuation instanceof C0044a) {
                c0044a = (C0044a) continuation;
                int i = c0044a.r;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0044a.r = i - Integer.MIN_VALUE;
                } else {
                    c0044a = new C0044a(continuation);
                }
            } else {
                c0044a = new C0044a(continuation);
            }
            Object objE = c0044a.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0044a.r;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objE);
                if (f0Var.isOpenInternal$room_runtime() && f0Var.inTransaction()) {
                    return callable.call();
                }
                c0044a.o = callable;
                c0044a.r = 1;
                objE = m9.c.e(f0Var, z, c0044a);
                if (objE != coroutine_suspended) {
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
                return objE;
            }
            callable = (Callable) c0044a.o;
            ResultKt.throwOnFailure(objE);
            b bVar = new b(callable, null);
            c0044a.o = null;
            c0044a.r = 2;
            Object objG = kotlinx.coroutines.i.g((CoroutineContext) objE, bVar, c0044a);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        private Companion() {
        }
    }

    @Deprecated(message = "No longer called by generated implementation")
    @JvmStatic
    @NotNull
    public static final <R> i<R> a(@NotNull f0 f0Var, boolean z, @NotNull String[] strArr, @NotNull Callable<R> callable) {
        return INSTANCE.b(f0Var, z, strArr, callable);
    }

    @Deprecated(message = "No longer called by generated implementation")
    @JvmStatic
    @Nullable
    public static final <R> Object b(@NotNull f0 f0Var, boolean z, @Nullable CancellationSignal cancellationSignal, @NotNull Callable<R> callable, @NotNull Continuation<? super R> continuation) {
        return INSTANCE.d(f0Var, z, cancellationSignal, callable, continuation);
    }

    @Deprecated(message = "No longer called by generated implementation")
    @JvmStatic
    @Nullable
    public static final <R> Object c(@NotNull f0 f0Var, boolean z, @NotNull Callable<R> callable, @NotNull Continuation<? super R> continuation) {
        return INSTANCE.e(f0Var, z, callable, continuation);
    }
}
