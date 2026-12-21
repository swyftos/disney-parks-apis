package p311xa;

import Ka.l;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.r;
import androidx.p013lifecycle.u;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p144kotlin.jvm.internal.K;
import p144kotlin.jvm.internal.N;
import p337za.G;
import p337za.InterfaceC5828g;
import p337za.q;
import p337za.v;
import p337za.w;

/* JADX INFO: compiled from: LiveDataExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a;\u0010\n\u001a\u00020\b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\f\u001a\u00020\b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\f\u0010\u000b\u001a9\u0010\u000e\u001a\u00020\b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u000e\u0010\u000b\u001aC\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110\u0002\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aG\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00110\u0002\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0013\u001ag\u0010\u001a\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00190\u0002\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\n\"\u0004\b\u0002\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"", "T", "Landroidx/lifecycle/LiveData;", "E", "(Landroidx/lifecycle/LiveData;)Ljava/lang/Object;", "Landroidx/lifecycle/m;", "owner", "Lkotlin/Function1;", "Lza/G;", "observer", "B", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/m;LKa/l;)V", "z", "", "D", "A", "other", "Lza/q;", "j", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "u", "C", "a", "b", "c", "Lza/v;", "k", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "y", "(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "detectUpdate", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class A0 {

    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0005R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"xa/A0$a", "Landroidx/lifecycle/LiveData;", "", "Lza/G;", "k", "()V", "l", "Z", "getIgnore", "()Z", "setIgnore", "(Z)V", "ignore", "Landroidx/lifecycle/u;", "m", "Landroidx/lifecycle/u;", "getObserver", "()Landroidx/lifecycle/u;", "observer", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends LiveData<Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private boolean ignore;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private final u<T> observer = new u() { // from class: xa.z0
            @Override // androidx.p013lifecycle.u
            public final void b(Object obj) {
                A0.a.r(this.f60697a, obj);
            }
        };

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ LiveData<T> f60521n;

        a(boolean z10, LiveData<T> liveData) {
            this.f60521n = liveData;
            this.ignore = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(a aVar, Object obj) {
            if (!aVar.ignore) {
                aVar.p(Boolean.valueOf(obj != null));
            }
            aVar.ignore = false;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.p013lifecycle.LiveData
        protected void k() {
            super.k();
            this.ignore = this.f60521n.e() != null;
            this.f60521n.j(this.observer);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.p013lifecycle.LiveData
        protected void l() {
            super.l();
            this.f60521n.n(this.observer);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"xa/A0$b", "Landroidx/lifecycle/u;", "value", "Lza/G;", "b", "(Ljava/lang/Object;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l<T, Boolean> f60522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LiveData<T> f60523b;

        /* JADX WARN: Multi-variable type inference failed */
        b(l<? super T, Boolean> lVar, LiveData<T> liveData) {
            this.f60522a = lVar;
            this.f60523b = liveData;
        }

        @Override // androidx.p013lifecycle.u
        public void b(T value) {
            if (value == null || !this.f60522a.invoke(value).booleanValue()) {
                return;
            }
            this.f60523b.n(this);
        }
    }

    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f60524a;

        c(l function) {
            C4448t.f(function, "function");
            this.f60524a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f60524a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f60524a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    public static final class d implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f60525a;

        public d(l function) {
            C4448t.f(function, "function");
            this.f60525a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f60525a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f60525a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(l lVar, Object obj) {
        if (obj != null) {
            lVar.invoke(obj);
        }
    }

    public static final <T> void B(LiveData<T> liveData, InterfaceC2340m owner, final l<? super T, G> observer) {
        C4448t.f(liveData, "<this>");
        C4448t.f(owner, "owner");
        C4448t.f(observer, "observer");
        liveData.i(owner, new u() { // from class: xa.y0
            @Override // androidx.p013lifecycle.u
            public final void b(Object obj) {
                A0.C(observer, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final <T> void D(LiveData<T> liveData, InterfaceC2340m owner, l<? super T, Boolean> observer) {
        C4448t.f(liveData, "<this>");
        C4448t.f(owner, "owner");
        C4448t.f(observer, "observer");
        liveData.i(owner, new b(observer, liveData));
    }

    public static final <T> T E(LiveData<T> liveData) {
        C4448t.f(liveData, "<this>");
        T tE = liveData.e();
        if (tE != null) {
            return tE;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public static final <A, B> LiveData<q<A, B>> j(LiveData<A> liveData, LiveData<B> other) {
        C4448t.f(liveData, "<this>");
        C4448t.f(other, "other");
        final r rVar = new r();
        final N n10 = new N();
        final N n11 = new N();
        rVar.q(liveData, new c(new l() { // from class: xa.u0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A0.r(rVar, n10, n11, obj);
            }
        }));
        rVar.q(other, new c(new l() { // from class: xa.v0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A0.s(rVar, n11, n10, obj);
            }
        }));
        return rVar;
    }

    public static final <A, B, C> LiveData<v<A, B, C>> k(LiveData<A> a10, LiveData<B> b10, LiveData<C> c10) {
        C4448t.f(a10, "a");
        C4448t.f(b10, "b");
        C4448t.f(c10, "c");
        final r rVar = new r();
        rVar.q(a10, new c(new l() { // from class: xa.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A0.q(rVar, obj);
            }
        }));
        rVar.q(b10, new c(new l() { // from class: xa.s0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A0.o(rVar, obj);
            }
        }));
        rVar.q(c10, new c(new l() { // from class: xa.t0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A0.p(rVar, obj);
            }
        }));
        return rVar;
    }

    private static final <A, B, C> v<A, B, C> l(v<? extends A, ? extends B, ? extends C> vVar, A a10) {
        return vVar == null ? new v<>(a10, null, null) : v.e(vVar, a10, null, null, 6, null);
    }

    private static final <B, A, C> v<A, B, C> m(v<? extends A, ? extends B, ? extends C> vVar, B b10) {
        return vVar == null ? new v<>(null, b10, null) : v.e(vVar, null, b10, null, 5, null);
    }

    private static final <C, A, B> v<A, B, C> n(v<? extends A, ? extends B, ? extends C> vVar, C c10) {
        return vVar == null ? new v<>(null, null, c10) : v.e(vVar, null, null, c10, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G o(r rVar, Object obj) {
        rVar.p(m((v) rVar.e(), obj));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G p(r rVar, Object obj) {
        rVar.p(n((v) rVar.e(), obj));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G q(r rVar, Object obj) {
        rVar.p(l((v) rVar.e(), obj));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G r(r rVar, N n10, N n11, Object obj) {
        if (obj == 0 && rVar.e() != 0) {
            rVar.p(null);
        }
        n10.f47257a = obj;
        t(rVar, obj, n11.f47257a);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G s(r rVar, N n10, N n11, Object obj) {
        if (obj == 0 && rVar.e() != 0) {
            rVar.p(null);
        }
        n10.f47257a = obj;
        t(rVar, n11.f47257a, obj);
        return G.f62060a;
    }

    private static final <A, B> void t(r<q<A, B>> rVar, A a10, B b10) {
        if (a10 == null || b10 == null) {
            return;
        }
        rVar.p(w.a(a10, b10));
    }

    public static final <A, B> LiveData<q<A, B>> u(LiveData<A> liveData, LiveData<B> other) {
        C4448t.f(liveData, "<this>");
        C4448t.f(other, "other");
        final r rVar = new r();
        final N n10 = new N();
        final N n11 = new N();
        final K k10 = new K();
        final K k11 = new K();
        rVar.q(liveData, new c(new l() { // from class: xa.w0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A0.v(k10, n10, n11, k11, rVar, obj);
            }
        }));
        rVar.q(other, new c(new l() { // from class: xa.x0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A0.w(k11, n11, n10, k10, rVar, obj);
            }
        }));
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G v(K k10, N n10, N n11, K k11, r rVar, Object obj) {
        k10.f47254a = true;
        n10.f47257a = obj;
        x(k10, k11, rVar, obj, n11.f47257a);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G w(K k10, N n10, N n11, K k11, r rVar, Object obj) {
        k10.f47254a = true;
        n10.f47257a = obj;
        x(k11, k10, rVar, n11.f47257a, obj);
        return G.f62060a;
    }

    private static final <A, B> void x(K k10, K k11, r<q<A, B>> rVar, A a10, B b10) {
        if (k10.f47254a && k11.f47254a) {
            rVar.p(w.a(a10, b10));
        }
    }

    public static final <T> LiveData<Boolean> y(LiveData<T> liveData) {
        C4448t.f(liveData, "<this>");
        return new a(liveData.e() != null, liveData);
    }

    public static final <T> void z(LiveData<T> liveData, InterfaceC2340m owner, final l<? super T, G> observer) {
        C4448t.f(liveData, "<this>");
        C4448t.f(owner, "owner");
        C4448t.f(observer, "observer");
        liveData.i(owner, new u() { // from class: xa.q0
            @Override // androidx.p013lifecycle.u
            public final void b(Object obj) {
                A0.A(observer, obj);
            }
        });
    }
}
