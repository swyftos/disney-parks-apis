package U7;

import Ka.l;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p032kotlin.jvm.internal.K;
import p032kotlin.jvm.internal.N;
import p079za.G;
import p079za.InterfaceC1967g;
import p079za.q;
import p079za.v;
import p079za.w;

/* JADX INFO: renamed from: ya.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LiveDataExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a;\u0010\n\u001a\u00020\b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\f\u001a\u00020\b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\f\u0010\u000b\u001a9\u0010\u000e\u001a\u00020\b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u000e\u0010\u000b\u001aC\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110\u0002\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aG\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00110\u0002\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0013\u001ag\u0010\u001a\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00190\u0002\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\n\"\u0004\b\u0002\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"", "T", "Landroidx/lifecycle/LiveData;", "E", "(Landroidx/lifecycle/LiveData;)Ljava/lang/Object;", "Landroidx/lifecycle/m;", "owner", "Lkotlin/Function1;", "Lza/G;", "observer", "B", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/m;LKa/l;)V", "z", "", "D", "A", "other", "Lza/q;", "j", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "u", "C", "a", "b", "c", "Lza/v;", "k", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "y", "(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "detectUpdate", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1960z0 {

    /* JADX INFO: renamed from: ya.z0$a */
    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0005R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"ya/z0$a", "Landroidx/lifecycle/LiveData;", "", "Lza/G;", "k", "()V", "l", "Z", "getIgnore", "()Z", "setIgnore", "(Z)V", "ignore", "Landroidx/lifecycle/u;", "m", "Landroidx/lifecycle/u;", "getObserver", "()Landroidx/lifecycle/u;", "observer", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends LiveData<Boolean> {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private boolean ignore;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private final u<T> observer = new u() { // from class: ya.y0
            public final void b(Object obj) {
                C1960z0.a.r(this.a, obj);
            }
        };
        final /* synthetic */ LiveData<T> n;

        a(boolean z, LiveData<T> liveData) {
            this.n = liveData;
            this.ignore = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(a aVar, Object obj) {
            if (!aVar.ignore) {
                aVar.p(Boolean.valueOf(obj != null));
            }
            aVar.ignore = false;
        }

        protected void k() {
            super.k();
            this.ignore = this.n.e() != null;
            this.n.j(this.observer);
        }

        protected void l() {
            super.l();
            this.n.n(this.observer);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ya.z0$b */
    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ya/z0$b", "Landroidx/lifecycle/u;", "value", "Lza/G;", "b", "(Ljava/lang/Object;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements u<T> {
        final /* synthetic */ l<T, Boolean> a;
        final /* synthetic */ LiveData<T> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(l<? super T, Boolean> lVar, LiveData<T> liveData) {
            this.a = lVar;
            this.b = liveData;
        }

        public void b(T value) {
            if (value == null || !this.a.invoke(value).booleanValue()) {
                return;
            }
            this.b.n(this);
        }
    }

    /* JADX INFO: renamed from: ya.z0$c */
    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        c(l function) {
            C1346t.f(function, "function");
            this.a = function;
        }

        @Override // p032kotlin.jvm.internal.InterfaceC1341n
        public final InterfaceC1967g<?> a() {
            return this.a;
        }

        public final /* synthetic */ void b(Object obj) {
            this.a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: renamed from: ya.z0$d */
    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 176)
    public static final class d implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        public d(l function) {
            C1346t.f(function, "function");
            this.a = function;
        }

        @Override // p032kotlin.jvm.internal.InterfaceC1341n
        public final InterfaceC1967g<?> a() {
            return this.a;
        }

        public final /* synthetic */ void b(Object obj) {
            this.a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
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

    public static final <T> void B(LiveData<T> liveData, m owner, final l<? super T, G> observer) {
        C1346t.f(liveData, "<this>");
        C1346t.f(owner, "owner");
        C1346t.f(observer, "observer");
        liveData.i(owner, new u() { // from class: ya.x0
            public final void b(Object obj) {
                C1960z0.C(observer, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final <T> void D(LiveData<T> liveData, m owner, l<? super T, Boolean> observer) {
        C1346t.f(liveData, "<this>");
        C1346t.f(owner, "owner");
        C1346t.f(observer, "observer");
        liveData.i(owner, new b(observer, liveData));
    }

    public static final <T> T E(LiveData<T> liveData) {
        C1346t.f(liveData, "<this>");
        T t = (T) liveData.e();
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public static final <A, B> LiveData<q<A, B>> j(LiveData<A> liveData, LiveData<B> other) {
        C1346t.f(liveData, "<this>");
        C1346t.f(other, "other");
        final r rVar = new r();
        final N n = new N();
        final N n2 = new N();
        rVar.q(liveData, new c(new l() { // from class: ya.t0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1960z0.r(rVar, n, n2, obj);
            }
        }));
        rVar.q(other, new c(new l() { // from class: ya.u0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1960z0.s(rVar, n2, n, obj);
            }
        }));
        return rVar;
    }

    public static final <A, B, C> LiveData<v<A, B, C>> k(LiveData<A> a2, LiveData<B> b2, LiveData<C> c2) {
        C1346t.f(a2, "a");
        C1346t.f(b2, "b");
        C1346t.f(c2, "c");
        final r rVar = new r();
        rVar.q(a2, new c(new l() { // from class: ya.q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1960z0.q(rVar, obj);
            }
        }));
        rVar.q(b2, new c(new l() { // from class: ya.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1960z0.o(rVar, obj);
            }
        }));
        rVar.q(c2, new c(new l() { // from class: ya.s0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1960z0.p(rVar, obj);
            }
        }));
        return rVar;
    }

    private static final <A, B, C> v<A, B, C> l(v<? extends A, ? extends B, ? extends C> vVar, A a2) {
        return vVar == null ? new v<>(a2, null, null) : v.e(vVar, a2, null, null, 6, null);
    }

    private static final <B, A, C> v<A, B, C> m(v<? extends A, ? extends B, ? extends C> vVar, B b2) {
        return vVar == null ? new v<>(null, b2, null) : v.e(vVar, null, b2, null, 5, null);
    }

    private static final <C, A, B> v<A, B, C> n(v<? extends A, ? extends B, ? extends C> vVar, C c2) {
        return vVar == null ? new v<>(null, null, c2) : v.e(vVar, null, null, c2, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o(r rVar, Object obj) {
        rVar.p(m((v) rVar.e(), obj));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p(r rVar, Object obj) {
        rVar.p(n((v) rVar.e(), obj));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(r rVar, Object obj) {
        rVar.p(l((v) rVar.e(), obj));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G r(r rVar, N n, N n2, Object obj) {
        if (obj == 0 && rVar.e() != null) {
            rVar.p((Object) null);
        }
        n.a = obj;
        t(rVar, obj, n2.a);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G s(r rVar, N n, N n2, Object obj) {
        if (obj == 0 && rVar.e() != null) {
            rVar.p((Object) null);
        }
        n.a = obj;
        t(rVar, n2.a, obj);
        return G.a;
    }

    private static final <A, B> void t(r<q<A, B>> rVar, A a2, B b2) {
        if (a2 == null || b2 == null) {
            return;
        }
        rVar.p(w.a(a2, b2));
    }

    public static final <A, B> LiveData<q<A, B>> u(LiveData<A> liveData, LiveData<B> other) {
        C1346t.f(liveData, "<this>");
        C1346t.f(other, "other");
        final r rVar = new r();
        final N n = new N();
        final N n2 = new N();
        final K k = new K();
        final K k2 = new K();
        rVar.q(liveData, new c(new l() { // from class: ya.v0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1960z0.v(k, n, n2, k2, rVar, obj);
            }
        }));
        rVar.q(other, new c(new l() { // from class: ya.w0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1960z0.w(k2, n2, n, k, rVar, obj);
            }
        }));
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G v(K k, N n, N n2, K k2, r rVar, Object obj) {
        k.a = true;
        n.a = obj;
        x(k, k2, rVar, obj, n2.a);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G w(K k, N n, N n2, K k2, r rVar, Object obj) {
        k.a = true;
        n.a = obj;
        x(k2, k, rVar, n2.a, obj);
        return G.a;
    }

    private static final <A, B> void x(K k, K k2, r<q<A, B>> rVar, A a2, B b2) {
        if (k.a && k2.a) {
            rVar.p(w.a(a2, b2));
        }
    }

    public static final <T> LiveData<Boolean> y(LiveData<T> liveData) {
        C1346t.f(liveData, "<this>");
        return new a(liveData.e() != null, liveData);
    }

    public static final <T> void z(LiveData<T> liveData, m owner, final l<? super T, G> observer) {
        C1346t.f(liveData, "<this>");
        C1346t.f(owner, "owner");
        C1346t.f(observer, "observer");
        liveData.i(owner, new u() { // from class: ya.p0
            public final void b(Object obj) {
                C1960z0.A(observer, obj);
            }
        });
    }
}
