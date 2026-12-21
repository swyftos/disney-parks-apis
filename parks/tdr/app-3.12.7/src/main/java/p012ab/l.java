package p012ab;

import Ca.e;
import Ka.p;
import Xa.A0;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import p026bb.i;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.K;
import p144kotlin.jvm.internal.r;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aG\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\u0007\u0010\b\u001aG\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"T", "Lab/d;", "Lkotlin/Function2;", "LCa/e;", "", "", "predicate", "a", "(Lab/d;LKa/p;)Lab/d;", "b", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ab/l$a", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements p012ab.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p012ab.d f14876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f14877b;

        public a(p012ab.d dVar, p pVar) {
            this.f14876a = dVar;
            this.f14877b = pVar;
        }

        @Override // p012ab.d
        public Object collect(e<? super T> eVar, e<? super G> eVar2) {
            Object objCollect = this.f14876a.collect(new b(new K(), eVar, this.f14877b), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.f62060a;
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b<T> implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ K f14878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e<T> f14879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<T, e<? super Boolean>, Object> f14880c;

        /* JADX INFO: compiled from: Limit.kt */
        @f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {34, 35, 37}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a extends p144kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f14881j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f14882k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            /* synthetic */ Object f14883l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ b<T> f14884m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            int f14885n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(b<? super T> bVar, e<? super a> eVar) {
                super(eVar);
                this.f14884m = bVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f14883l = obj;
                this.f14885n |= Integer.MIN_VALUE;
                return this.f14884m.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(K k10, e<? super T> eVar, p<? super T, ? super e<? super Boolean>, ? extends Object> pVar) {
            this.f14878a = k10;
            this.f14879b = eVar;
            this.f14880c = pVar;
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
        @Override // p012ab.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, e<? super G> eVar) {
            a aVar;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f14885n;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f14885n = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, eVar);
                }
            } else {
                aVar = new a(this, eVar);
            }
            Object objInvoke = aVar.f14883l;
            Object objF = Da.b.f();
            int i11 = aVar.f14885n;
            if (i11 != 0) {
                if (i11 == 1) {
                    s.b(objInvoke);
                    return G.f62060a;
                }
                if (i11 == 2) {
                    t10 = (T) aVar.f14882k;
                    this = (b) aVar.f14881j;
                    s.b(objInvoke);
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return G.f62060a;
                    }
                    this.f14878a.f47254a = true;
                    e<T> eVar2 = this.f14879b;
                    aVar.f14881j = null;
                    aVar.f14882k = null;
                    aVar.f14885n = 3;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(objInvoke);
                }
                return G.f62060a;
            }
            s.b(objInvoke);
            if (this.f14878a.f47254a) {
                e<T> eVar3 = this.f14879b;
                aVar.f14885n = 1;
            } else {
                p<T, e<? super Boolean>, Object> pVar = this.f14880c;
                aVar.f14881j = this;
                aVar.f14882k = t10;
                aVar.f14885n = 2;
                objInvoke = pVar.invoke(t10, aVar);
                if (objInvoke != objF) {
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return G.f62060a;
                    }
                    this.f14878a.f47254a = true;
                    e<T> eVar4 = this.f14879b;
                    aVar.f14881j = null;
                    aVar.f14882k = null;
                    aVar.f14885n = 3;
                }
            }
            return objF;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ab/l$c", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements p012ab.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p012ab.d f14886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f14887b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", l = {120}, m = "collect")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a extends p144kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            /* synthetic */ Object f14888j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f14889k;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f14891m;

            public a(e eVar) {
                super(eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f14888j = obj;
                this.f14889k |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(p012ab.d dVar, p pVar) {
            this.f14886a = dVar;
            this.f14887b = pVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p012ab.d
        public Object collect(e<? super T> eVar, e<? super G> eVar2) {
            a aVar;
            d dVar;
            if (eVar2 instanceof a) {
                aVar = (a) eVar2;
                int i10 = aVar.f14889k;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f14889k = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar2);
                }
            } else {
                aVar = new a(eVar2);
            }
            Object obj = aVar.f14888j;
            Object objF = Da.b.f();
            int i11 = aVar.f14889k;
            if (i11 == 0) {
                s.b(obj);
                p012ab.d dVar2 = this.f14886a;
                d dVar3 = new d(this.f14887b, eVar);
                try {
                    aVar.f14891m = dVar3;
                    aVar.f14889k = 1;
                    if (dVar2.collect(dVar3, aVar) == objF) {
                        return objF;
                    }
                } catch (AbortFlowException e10) {
                    e = e10;
                    dVar = dVar3;
                    i.a(e, dVar);
                    A0.g(aVar.getContext());
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) aVar.f14891m;
                try {
                    s.b(obj);
                } catch (AbortFlowException e11) {
                    e = e11;
                    i.a(e, dVar);
                    A0.g(aVar.getContext());
                }
            }
            return G.f62060a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ab/l$d", "Lab/e;", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f14892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f14893b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", f = "Limit.kt", l = {132, 133}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a extends p144kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f14894j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f14895k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f14896l;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f14898n;

            public a(e eVar) {
                super(eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f14895k = obj;
                this.f14896l |= Integer.MIN_VALUE;
                return d.this.emit(null, this);
            }
        }

        public d(p pVar, e eVar) {
            this.f14892a = pVar;
            this.f14893b = eVar;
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
        @Override // p012ab.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object emit(T t10, e<? super G> eVar) {
            a aVar;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f14896l;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f14896l = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar);
                }
            } else {
                aVar = new a(eVar);
            }
            Object objInvoke = aVar.f14895k;
            Object objF = Da.b.f();
            int i11 = aVar.f14896l;
            boolean z10 = true;
            if (i11 == 0) {
                s.b(objInvoke);
                p pVar = this.f14892a;
                aVar.f14894j = this;
                aVar.f14898n = t10;
                aVar.f14896l = 1;
                r.c(6);
                objInvoke = pVar.invoke(t10, aVar);
                r.c(7);
                if (objInvoke != objF) {
                }
                return objF;
            }
            if (i11 == 1) {
                t10 = (T) aVar.f14898n;
                this = (d) aVar.f14894j;
                s.b(objInvoke);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (d) aVar.f14894j;
                s.b(objInvoke);
            }
            if (z10) {
                return G.f62060a;
            }
            throw new AbortFlowException(this);
            if (((Boolean) objInvoke).booleanValue()) {
                e eVar2 = this.f14893b;
                aVar.f14894j = this;
                aVar.f14898n = null;
                aVar.f14896l = 2;
            } else {
                z10 = false;
            }
            if (z10) {
                return G.f62060a;
            }
            throw new AbortFlowException(this);
        }
    }

    public static final <T> p012ab.d<T> a(p012ab.d<? extends T> dVar, p<? super T, ? super e<? super Boolean>, ? extends Object> pVar) {
        return new a(dVar, pVar);
    }

    public static final <T> p012ab.d<T> b(p012ab.d<? extends T> dVar, p<? super T, ? super e<? super Boolean>, ? extends Object> pVar) {
        return new c(dVar, pVar);
    }
}
