package ka;

import kn0.t;
import kn0.v;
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
import ln0.k;
import na.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168$X¤\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lka/a;", "T", "Lka/d;", "Lla/h;", "tracker", "<init>", "(Lla/h;)V", "value", "", "f", "(Ljava/lang/Object;)Z", "Landroidx/work/e;", "constraints", "Lln0/i;", "Lja/b;", "a", "(Landroidx/work/e;)Lln0/i;", "Lna/u;", "workSpec", "c", "(Lna/u;)Z", "Lla/h;", "", "e", "()I", "getReason$annotations", "()V", "reason", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a<T> implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final la.h<T> tracker;

    /* JADX INFO: renamed from: ka.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkn0/v;", "Lja/b;", "", "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", f = "ContraintControllers.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    static final class C0205a extends SuspendLambda implements Function2<v<? super p002ja.b>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ a<T> l;

        /* JADX INFO: renamed from: ka.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class C0206a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a<T> a;
            final /* synthetic */ b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0206a(a<T> aVar, b bVar) {
                super(0);
                this.a = aVar;
                this.b = bVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m44invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m44invoke() {
                ((a) this.a).tracker.f(this.b);
            }
        }

        /* JADX INFO: renamed from: ka.a$a$b */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ka/a$a$b", "Lja/a;", "newValue", "", "a", "(Ljava/lang/Object;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class b implements p002ja.a<T> {
            final /* synthetic */ a<T> a;
            final /* synthetic */ v<p002ja.b> b;

            /* JADX WARN: Multi-variable type inference failed */
            b(a<T> aVar, v<? super p002ja.b> vVar) {
                this.a = aVar;
                this.b = vVar;
            }

            @Override // p002ja.a
            public void a(T newValue) {
                this.b.V().d(this.a.f(newValue) ? new p002ja.b.ConstraintsNotMet(this.a.e()) : ja.b.a.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0205a(a<T> aVar, Continuation<? super C0205a> continuation) {
            super(2, continuation);
            this.l = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0205a c0205a = new C0205a(this.l, continuation);
            c0205a.k = obj;
            return c0205a;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                v vVar = (v) this.k;
                b bVar = new b(this.l, vVar);
                ((a) this.l).tracker.c(bVar);
                C0206a c0206a = new C0206a(this.l, bVar);
                this.j = 1;
                if (t.b(vVar, c0206a, this) == coroutine_suspended) {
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

        public final Object invoke(v<? super p002ja.b> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(la.h<T> hVar) {
        Intrinsics.checkNotNullParameter(hVar, "tracker");
        this.tracker = hVar;
    }

    @Override // ka.d
    public ln0.i<p002ja.b> a(androidx.p000work.e constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return k.f(new C0205a(this, null));
    }

    @Override // ka.d
    public boolean c(u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return b(workSpec) && f(this.tracker.e());
    }

    protected abstract int e();

    protected abstract boolean f(T value);
}
