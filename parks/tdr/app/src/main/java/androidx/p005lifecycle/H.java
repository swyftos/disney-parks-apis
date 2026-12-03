package androidx.p005lifecycle;

import Ka.l;
import kotlin.Metadata;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import p123z0.e;
import za.G;
import za.g;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a?\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a%\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"X", "Y", "Landroidx/lifecycle/LiveData;", "Lkotlin/Function1;", "transform", "b", "(Landroidx/lifecycle/LiveData;LKa/l;)Landroidx/lifecycle/LiveData;", "c", "a", "(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "lifecycle-livedata_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class H {

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"X", "kotlin.jvm.PlatformType", "value", "Lza/G;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a<X> extends v implements l<X, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r<X> f9662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ K f9663b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(r<X> rVar, K k5) {
            super(1);
            this.f9662a = rVar;
            this.f9663b = k5;
        }

        public final void a(X x4) {
            X xE = this.f9662a.e();
            if (this.f9663b.a || ((xE == null && x4 != null) || !(xE == null || t.a(xE, x4)))) {
                this.f9663b.a = false;
                this.f9662a.p(x4);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return G.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "x", "Lza/G;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class b<X> extends v implements l<X, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r<Y> f9664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<X, Y> f9665b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(r<Y> rVar, l<X, Y> lVar) {
            super(1);
            this.f9664a = rVar;
            this.f9665b = lVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void a(X x4) {
            this.f9664a.p((Y) this.f9665b.invoke(x4));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class c implements u, n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f9666a;

        c(l lVar) {
            t.f(lVar, "function");
            this.f9666a = lVar;
        }

        public final g<?> a() {
            return this.f9666a;
        }

        @Override // androidx.p005lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f9666a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof n)) {
                return t.a(a(), ((n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/lifecycle/H$d", "Landroidx/lifecycle/u;", "value", "Lza/G;", "b", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/LiveData;", "a", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "setLiveData", "(Landroidx/lifecycle/LiveData;)V", "liveData", "lifecycle-livedata_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class d<X> implements u<X> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private LiveData<Y> liveData;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<X, LiveData<Y>> f9668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r<Y> f9669c;

        /* JADX INFO: Add missing generic type declarations: [Y] */
        /* JADX INFO: compiled from: Transformations.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "y", "Lza/G;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
        static final class a<Y> extends v implements l<Y, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r<Y> f9670a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(r<Y> rVar) {
                super(1);
                this.f9670a = rVar;
            }

            public final void a(Y y4) {
                this.f9670a.p(y4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(obj);
                return G.a;
            }
        }

        d(l<X, LiveData<Y>> lVar, r<Y> rVar) {
            this.f9668b = lVar;
            this.f9669c = rVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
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
        @Override // androidx.p005lifecycle.u
        public void b(X value) {
            LiveData<Y> liveData = (LiveData) this.f9668b.invoke(value);
            Object obj = this.liveData;
            if (obj == liveData) {
                return;
            }
            if (obj != null) {
                r<Y> rVar = this.f9669c;
                t.c(obj);
                rVar.r(obj);
            }
            this.liveData = liveData;
            if (liveData != 0) {
                r<Y> rVar2 = this.f9669c;
                t.c(liveData);
                rVar2.q(liveData, new c(new a(this.f9669c)));
            }
        }
    }

    public static final <X> LiveData<X> a(LiveData<X> liveData) {
        t.f(liveData, "<this>");
        r rVar = new r();
        K k5 = new K();
        k5.a = true;
        if (liveData.h()) {
            rVar.p(liveData.e());
            k5.a = false;
        }
        rVar.q(liveData, new c(new a(rVar, k5)));
        return rVar;
    }

    public static final <X, Y> LiveData<Y> b(LiveData<X> liveData, l<X, Y> lVar) {
        t.f(liveData, "<this>");
        t.f(lVar, "transform");
        r rVar = new r();
        rVar.q(liveData, new c(new b(rVar, lVar)));
        return rVar;
    }

    public static final <X, Y> LiveData<Y> c(LiveData<X> liveData, l<X, LiveData<Y>> lVar) {
        t.f(liveData, "<this>");
        t.f(lVar, "transform");
        r rVar = new r();
        rVar.q(liveData, new d(lVar, rVar));
        return rVar;
    }
}
