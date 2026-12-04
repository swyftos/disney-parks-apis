package U7;

import Ca.e;
import Ka.l;
import Ka.p;
import Xa.C0525a0;
import Xa.C0540i;
import Xa.InterfaceC0568w0;
import Xa.J;
import Xa.K;
import Xa.L;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p002ab.d;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.g;
import p079za.G;
import p079za.InterfaceC1967g;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00012\u001a\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a]\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00012\u001a\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lw8/a;", "T", "S", "Lab/d;", "Lw8/g;", "store", "defaultValue", "Lkotlin/Function2;", "reduce", "Landroidx/lifecycle/LiveData;", "a", "(Lab/d;Lw8/g;Ljava/lang/Object;LKa/p;)Landroidx/lifecycle/LiveData;", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C {

    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class a implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        a(l function) {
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

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"ya/C$b", "Landroidx/lifecycle/LiveData;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<S> extends LiveData<S> {

        /* JADX INFO: compiled from: FlowExt.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.utils.extensions.FlowExtKt$toLiveData$1$job$1", f = "FlowExt.kt", l = {37}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class a extends p032kotlin.coroutines.jvm.internal.l implements p<J, e<? super G>, Object> {
            int j;
            final /* synthetic */ d<T> k;
            final /* synthetic */ b l;
            final /* synthetic */ p<S, T, S> m;

            /* JADX INFO: renamed from: ya.C$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            static final class C0215a<T> implements p002ab.e {
                final /* synthetic */ b a;
                final /* synthetic */ p<S, T, S> b;

                /* JADX WARN: Multi-variable type inference failed */
                C0215a(b bVar, p<? super S, ? super T, ? extends S> pVar) {
                    this.a = bVar;
                    this.b = pVar;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;LCa/e<-Lza/G;>;)Ljava/lang/Object; */
                @Override // p002ab.e
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object emit(p066w8.a aVar, e eVar) {
                    b bVar = this.a;
                    bVar.p(this.b.invoke((S) bVar.e(), (T) aVar));
                    return G.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? extends T> dVar, b bVar, p<? super S, ? super T, ? extends S> pVar, e<? super a> eVar) {
                super(2, eVar);
                this.k = dVar;
                this.l = bVar;
                this.m = pVar;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final e<G> create(Object obj, e<?> eVar) {
                return new a(this.k, this.l, this.m, eVar);
            }

            @Override // Ka.p
            public final Object invoke(J j, e<? super G> eVar) {
                return ((a) create(j, eVar)).invokeSuspend(G.a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type Ca.e to ya.C$b$a for r5v4 'this'  Ca.e
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // p032kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = Da.b.f()
                    int r1 = r5.j
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    p079za.s.b(r6)
                    goto L2e
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L17:
                    p079za.s.b(r6)
                    ab.d<T> r6 = r5.k
                    ya.C$b$a$a r1 = new ya.C$b$a$a
                    ya.C$b r3 = r5.l
                    Ka.p<S, T, S> r4 = r5.m
                    r1.<init>(r3, r4)
                    r5.j = r2
                    java.lang.Object r5 = r6.collect(r1, r5)
                    if (r5 != r0) goto L2e
                    return r0
                L2e:
                    za.G r5 = p079za.G.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: ya.C.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        b(S s, g gVar, d<? extends T> dVar, p<? super S, ? super T, ? extends S> pVar) {
            if (s != null) {
                p(s);
            }
            final InterfaceC0568w0 interfaceC0568w0D = C0540i.d(K.a(C0525a0.c()), null, L.UNDISPATCHED, new a(dVar, this, pVar, null), 1, null);
            gVar.z(new Ka.a() { // from class: ya.D
                @Override // Ka.a
                public final Object invoke() {
                    return C.b.r(interfaceC0568w0D);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G r(InterfaceC0568w0 interfaceC0568w0) {
            InterfaceC0568w0.a.a(interfaceC0568w0, null, 1, null);
            return G.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"ya/C$c", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/m;", "owner", "Landroidx/lifecycle/u;", "observer", "Lza/G;", "i", "(Landroidx/lifecycle/m;Landroidx/lifecycle/u;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<S> extends LiveData<S> {
        final /* synthetic */ S l;

        /* JADX INFO: compiled from: FlowExt.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.utils.extensions.FlowExtKt$toNoRetainLiveData$1$job$1", f = "FlowExt.kt", l = {67}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class a extends p032kotlin.coroutines.jvm.internal.l implements p<J, e<? super G>, Object> {
            int j;
            final /* synthetic */ d<T> k;
            final /* synthetic */ c l;
            final /* synthetic */ p<S, T, S> m;
            final /* synthetic */ S n;

            /* JADX INFO: renamed from: ya.C$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            static final class C0216a<T> implements p002ab.e {
                final /* synthetic */ c a;
                final /* synthetic */ p<S, T, S> b;
                final /* synthetic */ S c;

                /* JADX WARN: Multi-variable type inference failed */
                C0216a(c cVar, p<? super S, ? super T, ? extends S> pVar, S s) {
                    this.a = cVar;
                    this.b = pVar;
                    this.c = s;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;LCa/e<-Lza/G;>;)Ljava/lang/Object; */
                @Override // p002ab.e
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object emit(p066w8.a aVar, e eVar) {
                    c cVar = this.a;
                    cVar.p(this.b.invoke((S) cVar.e(), (T) aVar));
                    this.a.p(this.c);
                    return G.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? extends T> dVar, c cVar, p<? super S, ? super T, ? extends S> pVar, S s, e<? super a> eVar) {
                super(2, eVar);
                this.k = dVar;
                this.l = cVar;
                this.m = pVar;
                this.n = s;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final e<G> create(Object obj, e<?> eVar) {
                return new a(this.k, this.l, this.m, this.n, eVar);
            }

            @Override // Ka.p
            public final Object invoke(J j, e<? super G> eVar) {
                return ((a) create(j, eVar)).invokeSuspend(G.a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type Ca.e to ya.C$c$a for r6v4 'this'  Ca.e
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // p032kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = Da.b.f()
                    int r1 = r6.j
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    p079za.s.b(r7)
                    goto L30
                Lf:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L17:
                    p079za.s.b(r7)
                    ab.d<T> r7 = r6.k
                    ya.C$c$a$a r1 = new ya.C$c$a$a
                    ya.C$c r3 = r6.l
                    Ka.p<S, T, S> r4 = r6.m
                    S r5 = r6.n
                    r1.<init>(r3, r4, r5)
                    r6.j = r2
                    java.lang.Object r6 = r7.collect(r1, r6)
                    if (r6 != r0) goto L30
                    return r0
                L30:
                    za.G r6 = p079za.G.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: ya.C.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        c(S s, g gVar, d<? extends T> dVar, p<? super S, ? super T, ? extends S> pVar) {
            this.l = s;
            if (s != null) {
                p(s);
            }
            final InterfaceC0568w0 interfaceC0568w0D = C0540i.d(K.a(C0525a0.c()), null, L.UNDISPATCHED, new a(dVar, this, pVar, s, null), 1, null);
            gVar.z(new Ka.a() { // from class: ya.F
                @Override // Ka.a
                public final Object invoke() {
                    return C.c.s(interfaceC0568w0D);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G s(InterfaceC0568w0 interfaceC0568w0) {
            InterfaceC0568w0.a.a(interfaceC0568w0, null, 1, null);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G u(Object obj, u uVar, Object obj2) {
            if (!C1346t.a(obj2, obj)) {
                uVar.b(obj2);
            }
            return G.a;
        }

        public void i(m owner, final u<? super S> observer) {
            C1346t.f(owner, "owner");
            C1346t.f(observer, "observer");
            final S s = this.l;
            super.i(owner, new a(new l() { // from class: ya.E
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C.c.u(s, observer, obj);
                }
            }));
        }
    }

    public static final <T extends p066w8.a, S> LiveData<S> a(d<? extends T> dVar, g store, S s, p<? super S, ? super T, ? extends S> reduce) {
        C1346t.f(dVar, "<this>");
        C1346t.f(store, "store");
        C1346t.f(reduce, "reduce");
        return new b(s, store, dVar, reduce);
    }

    public static /* synthetic */ LiveData b(d dVar, g gVar, Object obj, p pVar, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return a(dVar, gVar, obj, pVar);
    }

    public static final <T extends p066w8.a, S> LiveData<S> c(d<? extends T> dVar, g store, S s, p<? super S, ? super T, ? extends S> reduce) {
        C1346t.f(dVar, "<this>");
        C1346t.f(store, "store");
        C1346t.f(reduce, "reduce");
        return new c(s, store, dVar, reduce);
    }

    public static /* synthetic */ LiveData d(d dVar, g gVar, Object obj, p pVar, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return c(dVar, gVar, obj, pVar);
    }
}
