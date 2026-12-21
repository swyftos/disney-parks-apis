package androidx.p013lifecycle;

import Da.b;
import Ka.p;
import Xa.C2057k;
import Xa.InterfaceC2063n;
import Xa.InterfaceC2085y0;
import Xa.L;
import Xa.M;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;
import p314y0.e;
import p337za.G;
import p337za.r;
import p337za.s;

/* JADX INFO: compiled from: RepeatOnLifecycle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/lifecycle/m;", "<anonymous parameter 0>", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "h", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements InterfaceC2338k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2335h.a f19072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ N<InterfaceC2085y0> f19073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ L f19074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AbstractC2335h.a f19075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ InterfaceC2063n<G> f19076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ p091gb.a f19077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ p<L, Ca.e<? super G>, Object> f19078g;

    /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
    @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {171, 110}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a extends l implements p<L, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f19079j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f19080k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f19081l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ p091gb.a f19082m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ p<L, Ca.e<? super G>, Object> f19083n;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
        @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {111}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
        static final class C0223a extends l implements p<L, Ca.e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f19084j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f19085k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ p<L, Ca.e<? super G>, Object> f19086l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0223a(p<? super L, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super C0223a> eVar) {
                super(2, eVar);
                this.f19086l = pVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                C0223a c0223a = new C0223a(this.f19086l, eVar);
                c0223a.f19085k = obj;
                return c0223a;
            }

            @Override // Ka.p
            public final Object invoke(L l10, Ca.e<? super G> eVar) {
                return ((C0223a) create(l10, eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = b.f();
                int i10 = this.f19084j;
                if (i10 == 0) {
                    s.b(obj);
                    L l10 = (L) this.f19085k;
                    p<L, Ca.e<? super G>, Object> pVar = this.f19086l;
                    this.f19084j = 1;
                    if (pVar.invoke(l10, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return G.f62060a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p091gb.a aVar, p<? super L, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.f19082m = aVar;
            this.f19083n = pVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new a(this.f19082m, this.f19083n, eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, Ca.e<? super G> eVar) {
            return ((a) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p091gb.a aVar;
            p<L, Ca.e<? super G>, Object> pVar;
            Throwable th;
            p091gb.a aVar2;
            Object objF = b.f();
            int i10 = this.f19081l;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    aVar = this.f19082m;
                    pVar = this.f19083n;
                    this.f19079j = aVar;
                    this.f19080k = pVar;
                    this.f19081l = 1;
                    if (aVar.d(null, this) != objF) {
                    }
                    return objF;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (p091gb.a) this.f19079j;
                    try {
                        s.b(obj);
                        G g10 = G.f62060a;
                        aVar2.g(null);
                        return G.f62060a;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.g(null);
                        throw th;
                    }
                }
                pVar = (p) this.f19080k;
                p091gb.a aVar3 = (p091gb.a) this.f19079j;
                s.b(obj);
                aVar = aVar3;
                C0223a c0223a = new C0223a(pVar, null);
                this.f19079j = aVar;
                this.f19080k = null;
                this.f19081l = 2;
                if (M.b(c0223a, this) != objF) {
                    aVar2 = aVar;
                    G g11 = G.f62060a;
                    aVar2.g(null);
                    return G.f62060a;
                }
                return objF;
            } catch (Throwable th3) {
                p091gb.a aVar4 = aVar;
                th = th3;
                aVar2 = aVar4;
                aVar2.g(null);
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [T, Xa.y0] */
    @Override // androidx.p013lifecycle.InterfaceC2338k
    public final void h(InterfaceC2340m interfaceC2340m, AbstractC2335h.a event) {
        C4448t.f(interfaceC2340m, "<anonymous parameter 0>");
        C4448t.f(event, "event");
        if (event == this.f19072a) {
            this.f19073b.f47257a = C2057k.d(this.f19074c, null, null, new a(this.f19077f, this.f19078g, null), 3, null);
            return;
        }
        if (event == this.f19075d) {
            InterfaceC2085y0 interfaceC2085y0 = this.f19073b.f47257a;
            if (interfaceC2085y0 != null) {
                InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
            }
            this.f19073b.f47257a = null;
        }
        if (event == AbstractC2335h.a.ON_DESTROY) {
            InterfaceC2063n<G> interfaceC2063n = this.f19076e;
            r.Companion companion = r.INSTANCE;
            interfaceC2063n.resumeWith(r.b(G.f62060a));
        }
    }
}
