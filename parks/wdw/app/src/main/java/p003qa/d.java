package p003qa;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.p000work.a0;
import androidx.p000work.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import oo0.t;
import oo0.y;
import org.jetbrains.annotations.NotNull;
import po0.k;
import ua.u;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lqa/d;", "Lra/d;", "Landroid/net/ConnectivityManager;", "connManager", ResidentOffersDataFactory.EMPTY_STRING, "timeoutMs", "<init>", "(Landroid/net/ConnectivityManager;J)V", "Landroidx/work/e;", "constraints", "Lpo0/i;", "Lqa/b;", "a", "(Landroidx/work/e;)Lpo0/i;", "Lua/u;", "workSpec", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lua/u;)Z", "b", "Landroid/net/ConnectivityManager;", "J", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d implements ra.d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ConnectivityManager connManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long timeoutMs;

    /* JADX INFO: renamed from: qa.d$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Loo0/v;", "Lqa/b;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Loo0/v;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", f = "WorkConstraintsTracker.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    static final class v extends SuspendLambda implements Function2<oo0.v<? super p003qa.b>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ e q;
        final /* synthetic */ d r;

        /* JADX INFO: renamed from: qa.d$a$a */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Unit> l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function0<Unit> function0) {
                super(0);
                this.l = function0;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m61invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m61invoke() {
                this.l.invoke();
            }
        }

        /* JADX INFO: renamed from: qa.d$a$b */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqa/b;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lqa/b;)V"}, k = 3, mv = {1, 8, 0})
        static final class b extends Lambda implements Function1<p003qa.b, Unit> {
            final /* synthetic */ f2 l;
            final /* synthetic */ oo0.v<p003qa.b> p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(f2 f2Var, oo0.v<? super p003qa.b> vVar) {
                super(1);
                this.l = f2Var;
                this.p = vVar;
            }

            public final void a(p003qa.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "it");
                f2.a.b(this.l, (CancellationException) null, 1, (Object) null);
                this.p.e(bVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((p003qa.b) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: qa.d$a$c */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1$timeoutJob$1", f = "WorkConstraintsTracker.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ d p;
            final /* synthetic */ oo0.v<p003qa.b> q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(d dVar, oo0.v<? super p003qa.b> vVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.p = dVar;
                this.q = vVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.p.timeoutMs;
                    this.o = 1;
                    if (z0.b(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                a0.e().a(i.a, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after " + this.p.timeoutMs + " ms");
                this.q.e(new p003qa.b.ConstraintsNotMet(7));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(e eVar, d dVar, Continuation<? super v> continuation) {
            super(2, continuation);
            this.q = eVar;
            this.r = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            v vVar = new v(this.q, this.r, continuation);
            vVar.p = obj;
            return vVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                oo0.v vVar = (oo0.v) this.p;
                NetworkRequest networkRequestD = this.q.d();
                if (networkRequestD == null) {
                    y.a.a(vVar.n(), (Throwable) null, 1, (Object) null);
                    return Unit.INSTANCE;
                }
                b bVar = new b(i.d(vVar, (CoroutineContext) null, (r0) null, new c(this.r, vVar, null), 3, (Object) null), vVar);
                a aVar = new a(Build.VERSION.SDK_INT >= 30 ? g.a.c(this.r.connManager, networkRequestD, bVar) : p003qa.c.INSTANCE.a(this.r.connManager, networkRequestD, bVar));
                this.o = 1;
                if (t.b(vVar, aVar, this) == coroutine_suspended) {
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

        public final Object invoke(oo0.v<? super p003qa.b> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public d(@NotNull ConnectivityManager connectivityManager, long j) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connManager");
        this.connManager = connectivityManager;
        this.timeoutMs = j;
    }

    @Override // ra.d
    @NotNull
    public po0.i<b> a(@NotNull e constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return k.f(new v(constraints, this, null));
    }

    @Override // ra.d
    public boolean b(@NotNull u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        if (c(workSpec)) {
            throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // ra.d
    public boolean c(@NotNull u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.constraints.d() != null;
    }

    public /* synthetic */ d(ConnectivityManager connectivityManager, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(connectivityManager, (i & 2) != 0 ? 1000L : j);
    }
}
