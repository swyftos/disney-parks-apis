package androidx.view;

import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0081@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"R", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/u$b;", f.KEY_TRACK_STATE, ResidentOffersDataFactory.EMPTY_STRING, "dispatchNeeded", "Lkotlinx/coroutines/l0;", "lifecycleDispatcher", "Lkotlin/Function0;", "block", "a", "(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;ZLkotlinx/coroutines/l0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,175:1\n127#1,8:176\n127#1,8:184\n127#1,8:192\n127#1,8:200\n43#1,5:208\n127#1,8:213\n43#1,5:221\n127#1,8:226\n127#1,8:234\n127#1,8:242\n127#1,8:250\n351#2,11:258\n*S KotlinDebug\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n47#1:176,8\n57#1:184,8\n66#1:192,8\n75#1:200,8\n86#1:208,5\n86#1:213,8\n86#1:221,5\n86#1:226,8\n95#1:234,8\n104#1:242,8\n113#1:250,8\n148#1:258,11\n*E\n"})
public final class a2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Runnable {
        final /* synthetic */ u a;
        final /* synthetic */ c b;

        a(u uVar, c cVar) {
            this.a = uVar;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a(this.b);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function1<Throwable, Unit> {
        final /* synthetic */ l0 a;
        final /* synthetic */ u b;
        final /* synthetic */ c c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Runnable {
            final /* synthetic */ u a;
            final /* synthetic */ c b;

            a(u uVar, c cVar) {
                this.a = uVar;
                this.b = cVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(this.b);
            }
        }

        b(l0 l0Var, u uVar, c cVar) {
            this.a = l0Var;
            this.b = uVar;
            this.c = cVar;
        }

        public final void a(Throwable th2) {
            l0 l0Var = this.a;
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
            if (l0Var.isDispatchNeeded(emptyCoroutineContext)) {
                this.a.dispatch(emptyCoroutineContext, new a(this.b, this.c));
            } else {
                this.b.d(this.c);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/a2$c", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", "event", ResidentOffersDataFactory.EMPTY_STRING, "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements b0 {
        final /* synthetic */ u.b a;
        final /* synthetic */ u b;
        final /* synthetic */ n<R> c;
        final /* synthetic */ Function0<R> d;

        /* JADX WARN: Multi-variable type inference failed */
        c(u.b bVar, u uVar, n<? super R> nVar, Function0<? extends R> function0) {
            this.a = bVar;
            this.b = uVar;
            this.c = nVar;
            this.d = function0;
        }

        @Override // androidx.view.b0
        public void onStateChanged(e0 source, u.a event) {
            Object obj;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event != u.a.INSTANCE.d(this.a)) {
                if (event == u.a.ON_DESTROY) {
                    this.b.d(this);
                    n<R> nVar = this.c;
                    Result.Companion companion = Result.Companion;
                    nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(new z())));
                    return;
                }
                return;
            }
            this.b.d(this);
            n<R> nVar2 = this.c;
            Function0<R> function0 = this.d;
            try {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(function0.invoke());
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            nVar2.resumeWith(obj);
        }
    }

    @PublishedApi
    @Nullable
    public static final <R> Object a(@NotNull u uVar, @NotNull u.b bVar, boolean z, @NotNull l0 l0Var, @NotNull Function0<? extends R> function0, @NotNull Continuation<? super R> continuation) {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        c cVar = new c(bVar, uVar, pVar, function0);
        if (z) {
            l0Var.dispatch(EmptyCoroutineContext.INSTANCE, new a(uVar, cVar));
        } else {
            uVar.a(cVar);
        }
        pVar.v(new b(l0Var, uVar, cVar));
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }
}
