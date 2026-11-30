package b2;

import a0.d1;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B1\b\u0002\u0012&\u0010\b\u001a\"\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\u0005j\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006`\u0007¢\u0006\u0004\b\t\u0010\nJ]\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\f21\u0010\u0014\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000fH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0019\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u0088\u0001\b\u0092\u0001\"\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\u0005j\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006`\u0007¨\u0006\u001a"}, d2 = {"Lb2/o;", "T", "", "a", "()Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lb2/o$a;", "Landroidx/compose/ui/AtomicReference;", "currentSessionHolder", "b", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/util/concurrent/atomic/AtomicReference;", "R", "Lkotlin/Function1;", "Lkotlinx/coroutines/p0;", "sessionInitializer", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "data", "Lkotlin/coroutines/Continuation;", "session", "d", "(Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Object;", "currentSession", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class o<T> {

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lb2/o$a;", "T", "", "Lkotlinx/coroutines/f2;", "job", "value", "<init>", "(Lkotlinx/coroutines/f2;Ljava/lang/Object;)V", "a", "Lkotlinx/coroutines/f2;", "()Lkotlinx/coroutines/f2;", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final f2 job;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final T value;

        public a(@NotNull f2 f2Var, T t5) {
            this.job = f2Var;
            this.value = t5;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final f2 getJob() {
            return this.job;
        }

        public final T b() {
            return this.value;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", f = "SessionMutex.kt", i = {0, 1}, l = {61, 63}, m = "invokeSuspend", n = {"newSession", "newSession"}, s = {"L$0", "L$0"})
    static final class b<R> extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8448o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f8449p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<p0, T> f8450q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ AtomicReference<a<T>> f8451r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super R>, Object> f8452s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super p0, ? extends T> function1, AtomicReference<a<T>> atomicReference, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8450q = function1;
            this.f8451r = atomicReference;
            this.f8452s = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f8450q, this.f8451r, this.f8452s, continuation);
            bVar.f8449p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            a<T> aVar;
            f2 job;
            a<T> aVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8448o;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p0 p0Var = (p0) this.f8449p;
                    aVar = new a<>(i2.m(p0Var.getCoroutineContext()), this.f8450q.invoke(p0Var));
                    a<T> andSet = this.f8451r.getAndSet(aVar);
                    if (andSet != null && (job = andSet.getJob()) != null) {
                        this.f8449p = aVar;
                        this.f8448o = 1;
                        if (i2.g(job, this) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i6 != 1) {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (a) this.f8449p;
                    try {
                        ResultKt.throwOnFailure(obj);
                        d1.a(this.f8451r, aVar2, null);
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        d1.a(this.f8451r, aVar2, null);
                        throw th;
                    }
                }
                aVar = (a) this.f8449p;
                ResultKt.throwOnFailure(obj);
                Function2<T, Continuation<? super R>, Object> function2 = this.f8452s;
                T tB = aVar.b();
                this.f8449p = aVar;
                this.f8448o = 2;
                obj = function2.invoke(tB, this);
                if (obj != coroutine_suspended) {
                    aVar2 = aVar;
                    d1.a(this.f8451r, aVar2, null);
                    return obj;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                aVar2 = aVar;
                d1.a(this.f8451r, aVar2, null);
                throw th;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static <T> AtomicReference<a<T>> a() {
        return b(new AtomicReference(null));
    }

    private static <T> AtomicReference<a<T>> b(AtomicReference<a<T>> atomicReference) {
        return atomicReference;
    }

    @Nullable
    public static final T c(AtomicReference<a<T>> atomicReference) {
        a<T> aVar = atomicReference.get();
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    @Nullable
    public static final <R> Object d(AtomicReference<a<T>> atomicReference, @NotNull Function1<? super p0, ? extends T> function1, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        return q0.g(new b(function1, atomicReference, function2, null), continuation);
    }
}
