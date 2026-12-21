package p311xa;

import Ca.e;
import Ka.l;
import Ka.p;
import Xa.C2042c0;
import Xa.C2057k;
import Xa.InterfaceC2085y0;
import Xa.L;
import Xa.M;
import Xa.N;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.u;
import p012ab.d;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p283v8.h;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00012\u001a\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a]\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00012\u001a\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lv8/a;", "T", "S", "Lab/d;", "Lv8/h;", "store", "defaultValue", "Lkotlin/Function2;", "reduce", "Landroidx/lifecycle/LiveData;", "a", "(Lab/d;Lv8/h;Ljava/lang/Object;LKa/p;)Landroidx/lifecycle/LiveData;", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class D {

    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f60530a;

        a(l function) {
            C4448t.f(function, "function");
            this.f60530a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f60530a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f60530a.invoke(obj);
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

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"xa/D$b", "Landroidx/lifecycle/LiveData;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b<S> extends LiveData<S> {

        /* JADX INFO: compiled from: FlowExt.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.utils.extensions.FlowExtKt$toLiveData$1$job$1", f = "FlowExt.kt", l = {37}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends p144kotlin.coroutines.jvm.internal.l implements p<L, e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60531j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ d<T> f60532k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ b f60533l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ p<S, T, S> f60534m;

            /* JADX INFO: renamed from: xa.D$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class C0572a<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ b f60535a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ p<S, T, S> f60536b;

                /* JADX WARN: Multi-variable type inference failed */
                C0572a(b bVar, p<? super S, ? super T, ? extends S> pVar) {
                    this.f60535a = bVar;
                    this.f60536b = pVar;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;LCa/e<-Lza/G;>;)Ljava/lang/Object; */
                @Override // p012ab.e
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object emit(p283v8.a aVar, e eVar) {
                    b bVar = this.f60535a;
                    bVar.p(this.f60536b.invoke(bVar.e(), aVar));
                    return G.f62060a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? extends T> dVar, b bVar, p<? super S, ? super T, ? extends S> pVar, e<? super a> eVar) {
                super(2, eVar);
                this.f60532k = dVar;
                this.f60533l = bVar;
                this.f60534m = pVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final e<G> create(Object obj, e<?> eVar) {
                return new a(this.f60532k, this.f60533l, this.f60534m, eVar);
            }

            @Override // Ka.p
            public final Object invoke(L l10, e<? super G> eVar) {
                return ((a) create(l10, eVar)).invokeSuspend(G.f62060a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type Ca.e to xa.D$b$a for r5v4 'this'  Ca.e
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // p144kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = Da.b.f()
                    int r1 = r5.f60531j
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    p337za.s.b(r6)
                    goto L2e
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L17:
                    p337za.s.b(r6)
                    ab.d<T> r6 = r5.f60532k
                    xa.D$b$a$a r1 = new xa.D$b$a$a
                    xa.D$b r3 = r5.f60533l
                    Ka.p<S, T, S> r4 = r5.f60534m
                    r1.<init>(r3, r4)
                    r5.f60531j = r2
                    java.lang.Object r5 = r6.collect(r1, r5)
                    if (r5 != r0) goto L2e
                    return r0
                L2e:
                    za.G r5 = p337za.G.f62060a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: xa.D.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        b(S s10, h hVar, d<? extends T> dVar, p<? super S, ? super T, ? extends S> pVar) {
            if (s10 != null) {
                p(s10);
            }
            final InterfaceC2085y0 interfaceC2085y0D = C2057k.d(M.a(C2042c0.c()), null, N.UNDISPATCHED, new a(dVar, this, pVar, null), 1, null);
            hVar.z(new Ka.a() { // from class: xa.E
                @Override // Ka.a
                public final Object invoke() {
                    return D.b.r(interfaceC2085y0D);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G r(InterfaceC2085y0 interfaceC2085y0) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
            return G.f62060a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"xa/D$c", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/m;", "owner", "Landroidx/lifecycle/u;", "observer", "Lza/G;", "i", "(Landroidx/lifecycle/m;Landroidx/lifecycle/u;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c<S> extends LiveData<S> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ S f60537l;

        /* JADX INFO: compiled from: FlowExt.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.utils.extensions.FlowExtKt$toNoRetainLiveData$1$job$1", f = "FlowExt.kt", l = {67}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends p144kotlin.coroutines.jvm.internal.l implements p<L, e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60538j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ d<T> f60539k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ c f60540l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ p<S, T, S> f60541m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ S f60542n;

            /* JADX INFO: renamed from: xa.D$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class C0573a<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ c f60543a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ p<S, T, S> f60544b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ S f60545c;

                /* JADX WARN: Multi-variable type inference failed */
                C0573a(c cVar, p<? super S, ? super T, ? extends S> pVar, S s10) {
                    this.f60543a = cVar;
                    this.f60544b = pVar;
                    this.f60545c = s10;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;LCa/e<-Lza/G;>;)Ljava/lang/Object; */
                @Override // p012ab.e
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object emit(p283v8.a aVar, e eVar) {
                    c cVar = this.f60543a;
                    cVar.p(this.f60544b.invoke(cVar.e(), aVar));
                    this.f60543a.p(this.f60545c);
                    return G.f62060a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? extends T> dVar, c cVar, p<? super S, ? super T, ? extends S> pVar, S s10, e<? super a> eVar) {
                super(2, eVar);
                this.f60539k = dVar;
                this.f60540l = cVar;
                this.f60541m = pVar;
                this.f60542n = s10;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final e<G> create(Object obj, e<?> eVar) {
                return new a(this.f60539k, this.f60540l, this.f60541m, this.f60542n, eVar);
            }

            @Override // Ka.p
            public final Object invoke(L l10, e<? super G> eVar) {
                return ((a) create(l10, eVar)).invokeSuspend(G.f62060a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type Ca.e to xa.D$c$a for r6v4 'this'  Ca.e
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // p144kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = Da.b.f()
                    int r1 = r6.f60538j
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    p337za.s.b(r7)
                    goto L30
                Lf:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L17:
                    p337za.s.b(r7)
                    ab.d<T> r7 = r6.f60539k
                    xa.D$c$a$a r1 = new xa.D$c$a$a
                    xa.D$c r3 = r6.f60540l
                    Ka.p<S, T, S> r4 = r6.f60541m
                    S r5 = r6.f60542n
                    r1.<init>(r3, r4, r5)
                    r6.f60538j = r2
                    java.lang.Object r6 = r7.collect(r1, r6)
                    if (r6 != r0) goto L30
                    return r0
                L30:
                    za.G r6 = p337za.G.f62060a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: xa.D.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        c(S s10, h hVar, d<? extends T> dVar, p<? super S, ? super T, ? extends S> pVar) {
            this.f60537l = s10;
            if (s10 != null) {
                p(s10);
            }
            final InterfaceC2085y0 interfaceC2085y0D = C2057k.d(M.a(C2042c0.c()), null, N.UNDISPATCHED, new a(dVar, this, pVar, s10, null), 1, null);
            hVar.z(new Ka.a() { // from class: xa.G
                @Override // Ka.a
                public final Object invoke() {
                    return D.c.s(interfaceC2085y0D);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G s(InterfaceC2085y0 interfaceC2085y0) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G u(Object obj, u uVar, Object obj2) {
            if (!C4448t.a(obj2, obj)) {
                uVar.b(obj2);
            }
            return G.f62060a;
        }

        @Override // androidx.p013lifecycle.LiveData
        public void i(InterfaceC2340m owner, final u<? super S> observer) {
            C4448t.f(owner, "owner");
            C4448t.f(observer, "observer");
            final S s10 = this.f60537l;
            super.i(owner, new a(new l() { // from class: xa.F
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return D.c.u(s10, observer, obj);
                }
            }));
        }
    }

    public static final <T extends p283v8.a, S> LiveData<S> a(d<? extends T> dVar, h store, S s10, p<? super S, ? super T, ? extends S> reduce) {
        C4448t.f(dVar, "<this>");
        C4448t.f(store, "store");
        C4448t.f(reduce, "reduce");
        return new b(s10, store, dVar, reduce);
    }

    public static /* synthetic */ LiveData b(d dVar, h hVar, Object obj, p pVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        return a(dVar, hVar, obj, pVar);
    }

    public static final <T extends p283v8.a, S> LiveData<S> c(d<? extends T> dVar, h store, S s10, p<? super S, ? super T, ? extends S> reduce) {
        C4448t.f(dVar, "<this>");
        C4448t.f(store, "store");
        C4448t.f(reduce, "reduce");
        return new c(s10, store, dVar, reduce);
    }

    public static /* synthetic */ LiveData d(d dVar, h hVar, Object obj, p pVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        return c(dVar, hVar, obj, pVar);
    }
}
