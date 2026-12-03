package jp.tokyodisneyresort.portalapp.utils;

import Xa.C0525a0;
import Xa.C0540i;
import Xa.InterfaceC0568w0;
import androidx.lifecycle.LiveData;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p079za.InterfaceC1967g;

/* JADX INFO: compiled from: StoreMediatorLiveData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\r\u001a\u00020\u000b\"\u0004\b\u0001\u0010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0011\u001a\u00020\u000b\"\u0004\b\u0001\u0010\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/G0;", "T", "Landroidx/lifecycle/t;", "Lw8/g;", "store", "<init>", "(Lw8/g;)V", "S", "Lab/d;", "flow", "Lkotlin/Function1;", "Lza/G;", "reduce", "s", "(Lab/d;LKa/l;)V", "Landroidx/lifecycle/LiveData;", "liveData", "u", "(Landroidx/lifecycle/LiveData;LKa/l;)V", "l", "Lw8/g;", "getStore", "()Lw8/g;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class G0<T> extends androidx.lifecycle.t<T> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final p066w8.g store;

    /* JADX INFO: compiled from: StoreMediatorLiveData.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.utils.StoreMediatorLiveData$addFlowSource$job$1", f = "StoreMediatorLiveData.kt", l = {31}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends p032kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.J, Ca.e<? super p079za.G>, Object> {
        int j;
        final /* synthetic */ p002ab.d<S> k;
        final /* synthetic */ Ka.l<S, p079za.G> l;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.G0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StoreMediatorLiveData.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        static final class C0161a<T> implements p002ab.e {
            final /* synthetic */ Ka.l<S, p079za.G> a;

            /* JADX WARN: Multi-variable type inference failed */
            C0161a(Ka.l<? super S, p079za.G> lVar) {
                this.a = lVar;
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
            @Override // p002ab.e
            public final Object emit(S s, Ca.e<? super p079za.G> eVar) {
                this.a.invoke(s);
                return p079za.G.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p002ab.d<? extends S> dVar, Ka.l<? super S, p079za.G> lVar, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.k = dVar;
            this.l = lVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Object obj, Ca.e<?> eVar) {
            return new a(this.k, this.l, eVar);
        }

        @Override // Ka.p
        public final Object invoke(Xa.J j, Ca.e<? super p079za.G> eVar) {
            return ((a) create(j, eVar)).invokeSuspend(p079za.G.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type Ca.e to jp.tokyodisneyresort.portalapp.utils.G0$a for r4v4 'this'  Ca.e
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = Da.b.f()
                int r1 = r4.j
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p079za.s.b(r5)
                goto L2c
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p079za.s.b(r5)
                ab.d<S> r5 = r4.k
                jp.tokyodisneyresort.portalapp.utils.G0$a$a r1 = new jp.tokyodisneyresort.portalapp.utils.G0$a$a
                Ka.l<S, za.G> r3 = r4.l
                r1.<init>(r3)
                r4.j = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L2c
                return r0
            L2c:
                za.G r4 = p079za.G.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.tokyodisneyresort.portalapp.utils.G0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: StoreMediatorLiveData.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b implements androidx.lifecycle.u, InterfaceC1341n {
        private final /* synthetic */ Ka.l a;

        b(Ka.l function) {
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
            if ((obj instanceof androidx.lifecycle.u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    public G0(p066w8.g store) {
        C1346t.f(store, "store");
        this.store = store;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G t(InterfaceC0568w0 interfaceC0568w0) {
        InterfaceC0568w0.a.a(interfaceC0568w0, null, 1, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G v(LiveData liveData, Ka.l lVar) {
        liveData.n(new b(lVar));
        return p079za.G.a;
    }

    public final <S> void s(p002ab.d<? extends S> flow, Ka.l<? super S, p079za.G> reduce) {
        C1346t.f(flow, "flow");
        C1346t.f(reduce, "reduce");
        final InterfaceC0568w0 interfaceC0568w0D = C0540i.d(Xa.K.a(C0525a0.c()), null, Xa.L.UNDISPATCHED, new a(flow, reduce, null), 1, null);
        this.store.z(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.E0
            @Override // Ka.a
            public final Object invoke() {
                return G0.t(interfaceC0568w0D);
            }
        });
    }

    public final <S> void u(final LiveData<S> liveData, final Ka.l<? super S, p079za.G> reduce) {
        C1346t.f(liveData, "liveData");
        C1346t.f(reduce, "reduce");
        liveData.j(new b(reduce));
        this.store.z(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.F0
            @Override // Ka.a
            public final Object invoke() {
                return G0.v(liveData, reduce);
            }
        });
    }
}
