package androidx.p013lifecycle;

import Ka.l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p144kotlin.jvm.internal.K;
import p314y0.e;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a?\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a%\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"X", "Y", "Landroidx/lifecycle/LiveData;", "Lkotlin/Function1;", "transform", "b", "(Landroidx/lifecycle/LiveData;LKa/l;)Landroidx/lifecycle/LiveData;", "c", "a", "(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "lifecycle-livedata_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class H {

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"X", "kotlin.jvm.PlatformType", "value", "Lza/G;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a<X> extends AbstractC4450v implements l<X, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r<X> f19014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ K f19015b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(r<X> rVar, K k10) {
            super(1);
            this.f19014a = rVar;
            this.f19015b = k10;
        }

        public final void a(X x10) {
            X xE = this.f19014a.e();
            if (this.f19015b.f47254a || ((xE == null && x10 != null) || !(xE == null || C4448t.a(xE, x10)))) {
                this.f19015b.f47254a = false;
                this.f19014a.p(x10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a(obj);
            return G.f62060a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "x", "Lza/G;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class b<X> extends AbstractC4450v implements l<X, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r<Y> f19016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<X, Y> f19017b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(r<Y> rVar, l<X, Y> lVar) {
            super(1);
            this.f19016a = rVar;
            this.f19017b = lVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void a(X x10) {
            this.f19016a.p((Y) this.f19017b.invoke(x10));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a(obj);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class c implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f19018a;

        c(l function) {
            C4448t.f(function, "function");
            this.f19018a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f19018a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f19018a.invoke(obj);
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

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/lifecycle/H$d", "Landroidx/lifecycle/u;", "value", "Lza/G;", "b", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/LiveData;", "a", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "setLiveData", "(Landroidx/lifecycle/LiveData;)V", "liveData", "lifecycle-livedata_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class d<X> implements u<X> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private LiveData<Y> liveData;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<X, LiveData<Y>> f19020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r<Y> f19021c;

        /* JADX INFO: Add missing generic type declarations: [Y] */
        /* JADX INFO: compiled from: Transformations.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "y", "Lza/G;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
        static final class a<Y> extends AbstractC4450v implements l<Y, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r<Y> f19022a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(r<Y> rVar) {
                super(1);
                this.f19022a = rVar;
            }

            public final void a(Y y10) {
                this.f19022a.p(y10);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Object obj) {
                a(obj);
                return G.f62060a;
            }
        }

        d(l<X, LiveData<Y>> lVar, r<Y> rVar) {
            this.f19020b = lVar;
            this.f19021c = rVar;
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
        @Override // androidx.p013lifecycle.u
        public void b(X value) {
            LiveData<Y> liveData = (LiveData) this.f19020b.invoke(value);
            Object obj = this.liveData;
            if (obj == liveData) {
                return;
            }
            if (obj != null) {
                r<Y> rVar = this.f19021c;
                C4448t.c(obj);
                rVar.r(obj);
            }
            this.liveData = liveData;
            if (liveData != 0) {
                r<Y> rVar2 = this.f19021c;
                C4448t.c(liveData);
                rVar2.q(liveData, new c(new a(this.f19021c)));
            }
        }
    }

    public static final <X> LiveData<X> a(LiveData<X> liveData) {
        C4448t.f(liveData, "<this>");
        r rVar = new r();
        K k10 = new K();
        k10.f47254a = true;
        if (liveData.h()) {
            rVar.p(liveData.e());
            k10.f47254a = false;
        }
        rVar.q(liveData, new c(new a(rVar, k10)));
        return rVar;
    }

    public static final <X, Y> LiveData<Y> b(LiveData<X> liveData, l<X, Y> transform) {
        C4448t.f(liveData, "<this>");
        C4448t.f(transform, "transform");
        r rVar = new r();
        rVar.q(liveData, new c(new b(rVar, transform)));
        return rVar;
    }

    public static final <X, Y> LiveData<Y> c(LiveData<X> liveData, l<X, LiveData<Y>> transform) {
        C4448t.f(liveData, "<this>");
        C4448t.f(transform, "transform");
        r rVar = new r();
        rVar.q(liveData, new d(transform, rVar));
        return rVar;
    }
}
