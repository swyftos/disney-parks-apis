package androidx.p005lifecycle;

import Ca.i;
import Da.b;
import Ka.p;
import Xa.J;
import Xa.K;
import Xa.L;
import Xa.g;
import Xa.l;
import Xa.w0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.t;
import p123z0.e;
import za.G;
import za.r;
import za.s;

/* JADX INFO: compiled from: RepeatOnLifecycle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/lifecycle/m;", "<anonymous parameter 0>", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "h", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements InterfaceC0865k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC0862h.a f9720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ N<w0> f9721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ J f9722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AbstractC0862h.a f9723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ l<G> f9724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ gb.a f9725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ p<J, Ca.e<? super G>, Object> f9726g;

    /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
    @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {171, 110}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a extends kotlin.coroutines.jvm.internal.l implements p<J, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f9727j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f9728k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f9729l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ gb.a f9730m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ p<J, Ca.e<? super G>, Object> f9731n;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
        @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {111}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
        static final class C0107a extends kotlin.coroutines.jvm.internal.l implements p<J, Ca.e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f9732j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f9733k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ p<J, Ca.e<? super G>, Object> f9734l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0107a(p<? super J, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super C0107a> eVar) {
                super(2, eVar);
                this.f9734l = pVar;
            }

            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                C0107a c0107a = new C0107a(this.f9734l, eVar);
                c0107a.f9733k = obj;
                return c0107a;
            }

            public final Object invoke(J j5, Ca.e<? super G> eVar) {
                return create(j5, eVar).invokeSuspend(G.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = b.f();
                int i5 = this.f9732j;
                if (i5 == 0) {
                    s.b(obj);
                    J j5 = (J) this.f9733k;
                    p<J, Ca.e<? super G>, Object> pVar = this.f9734l;
                    this.f9732j = 1;
                    if (pVar.invoke(j5, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return G.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(gb.a aVar, p<? super J, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.f9730m = aVar;
            this.f9731n = pVar;
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new a(this.f9730m, this.f9731n, eVar);
        }

        public final Object invoke(J j5, Ca.e<? super G> eVar) {
            return create(j5, eVar).invokeSuspend(G.a);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            gb.a aVar;
            p<J, Ca.e<? super G>, Object> pVar;
            Throwable th;
            gb.a aVar2;
            Object objF = b.f();
            int i5 = this.f9729l;
            try {
                if (i5 == 0) {
                    s.b(obj);
                    aVar = this.f9730m;
                    pVar = this.f9731n;
                    this.f9727j = aVar;
                    this.f9728k = pVar;
                    this.f9729l = 1;
                    if (aVar.d((Object) null, this) != objF) {
                    }
                    return objF;
                }
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (gb.a) this.f9727j;
                    try {
                        s.b(obj);
                        G g5 = G.a;
                        aVar2.g((Object) null);
                        return G.a;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.g((Object) null);
                        throw th;
                    }
                }
                pVar = (p) this.f9728k;
                gb.a aVar3 = (gb.a) this.f9727j;
                s.b(obj);
                aVar = aVar3;
                C0107a c0107a = new C0107a(pVar, null);
                this.f9727j = aVar;
                this.f9728k = null;
                this.f9729l = 2;
                if (K.b(c0107a, this) != objF) {
                    aVar2 = aVar;
                    G g6 = G.a;
                    aVar2.g((Object) null);
                    return G.a;
                }
                return objF;
            } catch (Throwable th3) {
                gb.a aVar4 = aVar;
                th = th3;
                aVar2 = aVar4;
                aVar2.g((Object) null);
                throw th;
            }
        }
    }

    @Override // androidx.p005lifecycle.InterfaceC0865k
    public final void h(InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar) {
        t.f(interfaceC0867m, "<anonymous parameter 0>");
        t.f(aVar, "event");
        if (aVar == this.f9720a) {
            this.f9721b.a = g.d(this.f9722c, (i) null, (L) null, new a(this.f9725f, this.f9726g, null), 3, (Object) null);
            return;
        }
        if (aVar == this.f9723d) {
            w0 w0Var = (w0) this.f9721b.a;
            if (w0Var != null) {
                w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
            }
            this.f9721b.a = null;
        }
        if (aVar == AbstractC0862h.a.ON_DESTROY) {
            l<G> lVar = this.f9724e;
            r.a aVar2 = r.b;
            lVar.resumeWith(r.b(G.a));
        }
    }
}
