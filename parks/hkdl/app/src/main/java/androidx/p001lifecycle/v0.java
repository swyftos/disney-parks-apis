package androidx.p001lifecycle;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0002\b\u0006H\u0087@¢\u0006\u0004\b\b\u0010\t\u001aC\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0002\b\u0006H\u0087@¢\u0006\u0004\b\n\u0010\t\u001aK\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0002\b\u0006H\u0087@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"T", "Landroidx/lifecycle/u;", "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Landroidx/lifecycle/u;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/lifecycle/u$b;", "minState", "c", "(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-common"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "PausingDispatcherKt")
public final class v0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.jvm.kt", i = {0}, l = {213}, m = "invokeSuspend", n = {"controller"}, s = {"L$0"}, v = 1)
    static final class a<T> extends SuspendLambda implements Function2<p0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8561j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f8562k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ u f8563l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ u.b f8564m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2<p0, Continuation<? super T>, Object> f8565n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(u uVar, u.b bVar, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8563l = uVar;
            this.f8564m = bVar;
            this.f8565n = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8563l, this.f8564m, this.f8565n, continuation);
            aVar.f8562k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            w wVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8561j;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wVar = (w) this.f8562k;
                try {
                    ResultKt.throwOnFailure(obj);
                    wVar.b();
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    wVar.b();
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            f2 f2Var = ((p0) this.f8562k).getCoroutineContext().get(f2.x0);
            if (f2Var == null) {
                throw new IllegalStateException("when[State] methods should have a parent job");
            }
            u0 u0Var = new u0();
            w wVar2 = new w(this.f8563l, this.f8564m, u0Var.dispatchQueue, f2Var);
            try {
                Function2<p0, Continuation<? super T>, Object> function2 = this.f8565n;
                this.f8562k = wVar2;
                this.f8561j = 1;
                obj = i.g(u0Var, function2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                wVar = wVar2;
                wVar.b();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                wVar = wVar2;
                wVar.b();
                throw th;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super T> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Deprecated(message = "whenResumed has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withResumed for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object a(u uVar, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return c(uVar, u.b.RESUMED, function2, continuation);
    }

    @Deprecated(message = "whenStarted has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStarted for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object b(u uVar, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return c(uVar, u.b.STARTED, function2, continuation);
    }

    @Deprecated(message = "whenStateAtLeast has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStateAtLeast for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object c(u uVar, u.b bVar, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return i.g(g1.c().getImmediate(), new a(uVar, bVar, function2, null), continuation);
    }
}
