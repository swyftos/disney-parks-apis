package jp.tokyodisneyresort.portalapp.utils;

import Xa.C2042c0;
import Xa.C2057k;
import Xa.InterfaceC2085y0;
import androidx.p013lifecycle.LiveData;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: StoreMediatorLiveData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\r\u001a\u00020\u000b\"\u0004\b\u0001\u0010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0011\u001a\u00020\u000b\"\u0004\b\u0001\u0010\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/I0;", "T", "Landroidx/lifecycle/t;", "Lv8/h;", "store", "<init>", "(Lv8/h;)V", "S", "Lab/d;", "flow", "Lkotlin/Function1;", "Lza/G;", "reduce", "s", "(Lab/d;LKa/l;)V", "Landroidx/lifecycle/LiveData;", "liveData", "u", "(Landroidx/lifecycle/LiveData;LKa/l;)V", "l", "Lv8/h;", "getStore", "()Lv8/h;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I0<T> extends androidx.p013lifecycle.t<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final p283v8.h store;

    /* JADX INFO: compiled from: StoreMediatorLiveData.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.utils.StoreMediatorLiveData$addFlowSource$job$1", f = "StoreMediatorLiveData.kt", l = {31}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.L, Ca.e<? super p337za.G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f46824j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ p012ab.d<S> f46825k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Ka.l<S, p337za.G> f46826l;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.I0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StoreMediatorLiveData.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0430a<T> implements p012ab.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ka.l<S, p337za.G> f46827a;

            /* JADX WARN: Multi-variable type inference failed */
            C0430a(Ka.l<? super S, p337za.G> lVar) {
                this.f46827a = lVar;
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
            @Override // p012ab.e
            public final Object emit(S s10, Ca.e<? super p337za.G> eVar) {
                this.f46827a.invoke(s10);
                return p337za.G.f62060a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p012ab.d<? extends S> dVar, Ka.l<? super S, p337za.G> lVar, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.f46825k = dVar;
            this.f46826l = lVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Object obj, Ca.e<?> eVar) {
            return new a(this.f46825k, this.f46826l, eVar);
        }

        @Override // Ka.p
        public final Object invoke(Xa.L l10, Ca.e<? super p337za.G> eVar) {
            return ((a) create(l10, eVar)).invokeSuspend(p337za.G.f62060a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type Ca.e to jp.tokyodisneyresort.portalapp.utils.I0$a for r4v4 'this'  Ca.e
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p144kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = Da.b.f()
                int r1 = r4.f46824j
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p337za.s.b(r5)
                goto L2c
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p337za.s.b(r5)
                ab.d<S> r5 = r4.f46825k
                jp.tokyodisneyresort.portalapp.utils.I0$a$a r1 = new jp.tokyodisneyresort.portalapp.utils.I0$a$a
                Ka.l<S, za.G> r3 = r4.f46826l
                r1.<init>(r3)
                r4.f46824j = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L2c
                return r0
            L2c:
                za.G r4 = p337za.G.f62060a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.tokyodisneyresort.portalapp.utils.I0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: StoreMediatorLiveData.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements androidx.p013lifecycle.u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Ka.l f46828a;

        b(Ka.l function) {
            C4448t.f(function, "function");
            this.f46828a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f46828a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f46828a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.p013lifecycle.u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    public I0(p283v8.h store) {
        C4448t.f(store, "store");
        this.store = store;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G t(InterfaceC2085y0 interfaceC2085y0) {
        InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G v(LiveData liveData, Ka.l lVar) {
        liveData.n(new b(lVar));
        return p337za.G.f62060a;
    }

    public final <S> void s(p012ab.d<? extends S> flow, Ka.l<? super S, p337za.G> reduce) {
        C4448t.f(flow, "flow");
        C4448t.f(reduce, "reduce");
        final InterfaceC2085y0 interfaceC2085y0D = C2057k.d(Xa.M.a(C2042c0.c()), null, Xa.N.UNDISPATCHED, new a(flow, reduce, null), 1, null);
        this.store.z(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.G0
            @Override // Ka.a
            public final Object invoke() {
                return I0.t(interfaceC2085y0D);
            }
        });
    }

    public final <S> void u(final LiveData<S> liveData, final Ka.l<? super S, p337za.G> reduce) {
        C4448t.f(liveData, "liveData");
        C4448t.f(reduce, "reduce");
        liveData.j(new b(reduce));
        this.store.z(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.H0
            @Override // Ka.a
            public final Object invoke() {
                return I0.v(liveData, reduce);
            }
        });
    }
}
