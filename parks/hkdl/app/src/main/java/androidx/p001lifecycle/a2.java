package androidx.p001lifecycle;

import com.baidu.location.LocationConst;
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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0081@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"R", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/u$b;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "dispatchNeeded", "Lkotlinx/coroutines/l0;", "lifecycleDispatcher", "Lkotlin/Function0;", "block", "a", "(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;ZLkotlinx/coroutines/l0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,175:1\n127#1,8:176\n127#1,8:184\n127#1,8:192\n127#1,8:200\n43#1,5:208\n127#1,8:213\n43#1,5:221\n127#1,8:226\n127#1,8:234\n127#1,8:242\n127#1,8:250\n351#2,11:258\n*S KotlinDebug\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n47#1:176,8\n57#1:184,8\n66#1:192,8\n75#1:200,8\n86#1:208,5\n86#1:213,8\n86#1:221,5\n86#1:226,8\n95#1:234,8\n104#1:242,8\n113#1:250,8\n148#1:258,11\n*E\n"})
public final class a2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f8376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f8377b;

        a(u uVar, c cVar) {
            this.f8376a = uVar;
            this.f8377b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f8376a.a(this.f8377b);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l0 f8378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u f8379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f8380c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ u f8381a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f8382b;

            a(u uVar, c cVar) {
                this.f8381a = uVar;
                this.f8382b = cVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f8381a.d(this.f8382b);
            }
        }

        b(l0 l0Var, u uVar, c cVar) {
            this.f8378a = l0Var;
            this.f8379b = uVar;
            this.f8380c = cVar;
        }

        public final void a(Throwable th) {
            l0 l0Var = this.f8378a;
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
            if (l0Var.isDispatchNeeded(emptyCoroutineContext)) {
                this.f8378a.dispatch(emptyCoroutineContext, new a(this.f8379b, this.f8380c));
            } else {
                this.f8379b.d(this.f8380c);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/a2$c", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u.b f8383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u f8384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n<R> f8385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<R> f8386d;

        /* JADX WARN: Multi-variable type inference failed */
        c(u.b bVar, u uVar, n<? super R> nVar, Function0<? extends R> function0) {
            this.f8383a = bVar;
            this.f8384b = uVar;
            this.f8385c = nVar;
            this.f8386d = function0;
        }

        @Override // androidx.p001lifecycle.b0
        public void onStateChanged(e0 source, u.a event) {
            Object obj;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event != u.a.INSTANCE.d(this.f8383a)) {
                if (event == u.a.ON_DESTROY) {
                    this.f8384b.d(this);
                    n<R> nVar = this.f8385c;
                    Result.Companion companion = Result.Companion;
                    nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(new z())));
                    return;
                }
                return;
            }
            this.f8384b.d(this);
            n<R> nVar2 = this.f8385c;
            Function0<R> function0 = this.f8386d;
            try {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(function0.invoke());
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            nVar2.resumeWith(obj);
        }
    }

    @PublishedApi
    public static final <R> Object a(u uVar, u.b bVar, boolean z6, l0 l0Var, Function0<? extends R> function0, Continuation<? super R> continuation) {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.D();
        c cVar = new c(bVar, uVar, pVar, function0);
        if (z6) {
            l0Var.dispatch(EmptyCoroutineContext.INSTANCE, new a(uVar, cVar));
        } else {
            uVar.a(cVar);
        }
        pVar.u(new b(l0Var, uVar, cVar));
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objV;
    }
}
