package ra;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import oo0.t;
import oo0.v;
import org.jetbrains.annotations.NotNull;
import po0.k;
import ua.u;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168$X¤\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lra/a;", "T", "Lra/d;", "Lsa/h;", "tracker", "<init>", "(Lsa/h;)V", "value", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Ljava/lang/Object;)Z", "Landroidx/work/e;", "constraints", "Lpo0/i;", "Lqa/b;", "a", "(Landroidx/work/e;)Lpo0/i;", "Lua/u;", "workSpec", "b", "(Lua/u;)Z", "Lsa/h;", ResidentOffersDataFactory.EMPTY_STRING, "e", "()I", "getReason$annotations", "()V", "reason", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a<T> implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final sa.h<T> tracker;

    /* JADX INFO: renamed from: ra.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Loo0/v;", "Lqa/b;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Loo0/v;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", f = "ContraintControllers.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    static final class C0297a extends SuspendLambda implements Function2<v<? super p003qa.b>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ a<T> q;

        /* JADX INFO: renamed from: ra.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "T", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class C0298a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a<T> l;
            final /* synthetic */ b p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0298a(a<T> aVar, b bVar) {
                super(0);
                this.l = aVar;
                this.p = bVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m63invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m63invoke() {
                ((a) this.l).tracker.f(this.p);
            }
        }

        /* JADX INFO: renamed from: ra.a$a$b */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ra/a$a$b", "Lqa/a;", "newValue", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/Object;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class b implements p003qa.a<T> {
            final /* synthetic */ a<T> a;
            final /* synthetic */ v<p003qa.b> b;

            /* JADX WARN: Multi-variable type inference failed */
            b(a<T> aVar, v<? super p003qa.b> vVar) {
                this.a = aVar;
                this.b = vVar;
            }

            @Override // p003qa.a
            public void a(T newValue) {
                this.b.n().e(this.a.f(newValue) ? new p003qa.b.ConstraintsNotMet(this.a.e()) : qa.b.a.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0297a(a<T> aVar, Continuation<? super C0297a> continuation) {
            super(2, continuation);
            this.q = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0297a c0297a = new C0297a(this.q, continuation);
            c0297a.p = obj;
            return c0297a;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                v vVar = (v) this.p;
                b bVar = new b(this.q, vVar);
                ((a) this.q).tracker.c(bVar);
                C0298a c0298a = new C0298a(this.q, bVar);
                this.o = 1;
                if (t.b(vVar, c0298a, this) == coroutine_suspended) {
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

        public final Object invoke(v<? super p003qa.b> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull sa.h<T> hVar) {
        Intrinsics.checkNotNullParameter(hVar, "tracker");
        this.tracker = hVar;
    }

    @Override // ra.d
    @NotNull
    public po0.i<p003qa.b> a(@NotNull androidx.p000work.e constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return k.f(new C0297a(this, null));
    }

    @Override // ra.d
    public boolean b(@NotNull u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return c(workSpec) && f(this.tracker.e());
    }

    protected abstract int e();

    protected abstract boolean f(T value);
}
