package p002ab;

import Ca.e;
import Ka.p;
import Xa.C0572y0;
import kotlin.i;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.jvm.internal.K;
import p032kotlin.jvm.internal.r;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aG\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\u0007\u0010\b\u001aG\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"T", "Lab/d;", "Lkotlin/Function2;", "LCa/e;", "", "", "predicate", "a", "(Lab/d;LKa/p;)Lab/d;", "b", "kotlinx-coroutines-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ab/l$a", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements p002ab.d<T> {
        final /* synthetic */ p002ab.d a;
        final /* synthetic */ p b;

        public a(p002ab.d dVar, p pVar) {
            this.a = dVar;
            this.b = pVar;
        }

        @Override // p002ab.d
        public Object collect(e<? super T> eVar, e<? super G> eVar2) {
            Object objCollect = this.a.collect(new b(new K(), eVar, this.b), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.a;
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b<T> implements e {
        final /* synthetic */ K a;
        final /* synthetic */ e<T> b;
        final /* synthetic */ p<T, e<? super Boolean>, Object> c;

        /* JADX INFO: compiled from: Limit.kt */
        @f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {34, 35, 37}, m = "emit")
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        static final class a extends p032kotlin.coroutines.jvm.internal.d {
            Object j;
            Object k;
            /* synthetic */ Object l;
            final /* synthetic */ b<T> m;
            int n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(b<? super T> bVar, e<? super a> eVar) {
                super(eVar);
                this.m = bVar;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.l = obj;
                this.n |= Integer.MIN_VALUE;
                return this.m.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(K k, e<? super T> eVar, p<? super T, ? super e<? super Boolean>, ? extends Object> pVar) {
            this.a = k;
            this.b = eVar;
            this.c = pVar;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0073  */
        /* JADX WARN: Code duplicated, block: B:35:0x008a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r6.emit(r7, r0) == r1) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        
            if (r6.emit(r7, r0) == r1) goto L32;
         */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t, e<? super G> eVar) {
            a aVar;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i = aVar.n;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.n = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, eVar);
                }
            } else {
                aVar = new a(this, eVar);
            }
            Object objInvoke = aVar.l;
            Object objF = Da.b.f();
            int i2 = aVar.n;
            if (i2 != 0) {
                if (i2 == 1) {
                    s.b(objInvoke);
                    return G.a;
                }
                if (i2 == 2) {
                    t = (T) aVar.k;
                    this = (b) aVar.j;
                    s.b(objInvoke);
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return G.a;
                    }
                    this.a.a = true;
                    e<T> eVar2 = this.b;
                    aVar.j = null;
                    aVar.k = null;
                    aVar.n = 3;
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(objInvoke);
                }
                return G.a;
            }
            s.b(objInvoke);
            if (this.a.a) {
                e<T> eVar3 = this.b;
                aVar.n = 1;
            } else {
                p<T, e<? super Boolean>, Object> pVar = this.c;
                aVar.j = this;
                aVar.k = t;
                aVar.n = 2;
                objInvoke = pVar.invoke(t, aVar);
                if (objInvoke != objF) {
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return G.a;
                    }
                    this.a.a = true;
                    e<T> eVar4 = this.b;
                    aVar.j = null;
                    aVar.k = null;
                    aVar.n = 3;
                }
            }
            return objF;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ab/l$c", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements p002ab.d<T> {
        final /* synthetic */ p002ab.d a;
        final /* synthetic */ p b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", l = {120}, m = "collect")
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a extends p032kotlin.coroutines.jvm.internal.d {
            /* synthetic */ Object j;
            int k;
            Object m;

            public a(e eVar) {
                super(eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.j = obj;
                this.k |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(p002ab.d dVar, p pVar) {
            this.a = dVar;
            this.b = pVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p002ab.d
        public Object collect(e<? super T> eVar, e<? super G> eVar2) {
            a aVar;
            d dVar;
            if (eVar2 instanceof a) {
                aVar = (a) eVar2;
                int i = aVar.k;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.k = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar2);
                }
            } else {
                aVar = new a(eVar2);
            }
            Object obj = aVar.j;
            Object objF = Da.b.f();
            int i2 = aVar.k;
            if (i2 == 0) {
                s.b(obj);
                p002ab.d dVar2 = this.a;
                d dVar3 = new d(this.b, eVar);
                try {
                    aVar.m = dVar3;
                    aVar.k = 1;
                    if (dVar2.collect(dVar3, aVar) == objF) {
                        return objF;
                    }
                } catch (AbortFlowException e) {
                    e = e;
                    dVar = dVar3;
                    i.a(e, dVar);
                    C0572y0.g(aVar.getContext());
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) aVar.m;
                try {
                    s.b(obj);
                } catch (AbortFlowException e2) {
                    e = e2;
                    i.a(e, dVar);
                    C0572y0.g(aVar.getContext());
                }
            }
            return G.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ab/l$d", "Lab/e;", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d<T> implements e<T> {
        final /* synthetic */ p a;
        final /* synthetic */ e b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", f = "Limit.kt", l = {132, 133}, m = "emit")
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a extends p032kotlin.coroutines.jvm.internal.d {
            Object j;
            /* synthetic */ Object k;
            int l;
            Object n;

            public a(e eVar) {
                super(eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.k = obj;
                this.l |= Integer.MIN_VALUE;
                return d.this.emit(null, this);
            }
        }

        public d(p pVar, e eVar) {
            this.a = pVar;
            this.b = eVar;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0077  */
        /* JADX WARN: Code duplicated, block: B:28:0x007a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
        
            if (r7.emit(r6, r0) == r1) goto L23;
         */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object emit(T t, e<? super G> eVar) {
            a aVar;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i = aVar.l;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.l = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar);
                }
            } else {
                aVar = new a(eVar);
            }
            Object objInvoke = aVar.k;
            Object objF = Da.b.f();
            int i2 = aVar.l;
            boolean z = true;
            if (i2 == 0) {
                s.b(objInvoke);
                p pVar = this.a;
                aVar.j = this;
                aVar.n = t;
                aVar.l = 1;
                r.c(6);
                objInvoke = pVar.invoke(t, aVar);
                r.c(7);
                if (objInvoke != objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                t = (T) aVar.n;
                this = (d) aVar.j;
                s.b(objInvoke);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (d) aVar.j;
                s.b(objInvoke);
            }
            if (z) {
                return G.a;
            }
            throw new AbortFlowException(this);
            if (((Boolean) objInvoke).booleanValue()) {
                e eVar2 = this.b;
                aVar.j = this;
                aVar.n = null;
                aVar.l = 2;
            } else {
                z = false;
            }
            if (z) {
                return G.a;
            }
            throw new AbortFlowException(this);
        }
    }

    public static final <T> p002ab.d<T> a(p002ab.d<? extends T> dVar, p<? super T, ? super e<? super Boolean>, ? extends Object> pVar) {
        return new a(dVar, pVar);
    }

    public static final <T> p002ab.d<T> b(p002ab.d<? extends T> dVar, p<? super T, ? super e<? super Boolean>, ? extends Object> pVar) {
        return new c(dVar, pVar);
    }
}
