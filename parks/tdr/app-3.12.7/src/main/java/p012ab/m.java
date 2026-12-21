package p012ab;

import Ca.e;
import Xa.A0;
import java.util.NoSuchElementException;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import p026bb.i;
import p026bb.l;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.N;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: Reduce.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\"\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, d2 = {"T", "Lab/d;", "a", "(Lab/d;LCa/e;)Ljava/lang/Object;", "b", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ab/m$a", "Lab/e;", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ N f14899a;

        public a(N n10) {
            this.f14899a = n10;
        }

        @Override // p012ab.e
        public Object emit(T t10, e<? super G> eVar) {
            this.f14899a.f47257a = t10;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "first")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b<T> extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f14900j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f14901k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f14902l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f14903m;

        b(e<? super b> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f14902l = obj;
            this.f14903m |= Integer.MIN_VALUE;
            return f.k(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ab/m$c", "Lab/e;", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ N f14904a;

        public c(N n10) {
            this.f14904a = n10;
        }

        @Override // p012ab.e
        public Object emit(T t10, e<? super G> eVar) {
            this.f14904a.f47257a = t10;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "firstOrNull")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d<T> extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f14905j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f14906k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f14907l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f14908m;

        d(e<? super d> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f14907l = obj;
            this.f14908m |= Integer.MIN_VALUE;
            return f.l(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object a(p012ab.d<? extends T> dVar, e<? super T> eVar) {
        b bVar;
        N n10;
        AbortFlowException e10;
        e<? super Object> eVar2;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f14903m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f14903m = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f14902l;
        Object objF = Da.b.f();
        int i11 = bVar.f14903m;
        if (i11 == 0) {
            s.b(obj);
            N n11 = new N();
            n11.f47257a = (T) l.f22885a;
            e<? super Object> aVar = new a<>(n11);
            try {
                bVar.f14900j = n11;
                bVar.f14901k = aVar;
                bVar.f14903m = 1;
                if (dVar.collect(aVar, bVar) == objF) {
                    return objF;
                }
                n10 = n11;
            } catch (AbortFlowException e11) {
                n10 = n11;
                e10 = e11;
                eVar2 = aVar;
                i.a(e10, eVar2);
                A0.g(bVar.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar2 = (a) bVar.f14901k;
            n10 = (N) bVar.f14900j;
            try {
                s.b(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                i.a(e10, eVar2);
                A0.g(bVar.getContext());
            }
        }
        T t10 = n10.f47257a;
        if (t10 != l.f22885a) {
            return t10;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object b(p012ab.d<? extends T> dVar, e<? super T> eVar) {
        d dVar2;
        N n10;
        AbortFlowException e10;
        e<? super Object> eVar2;
        if (eVar instanceof d) {
            dVar2 = (d) eVar;
            int i10 = dVar2.f14908m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar2.f14908m = i10 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(eVar);
            }
        } else {
            dVar2 = new d(eVar);
        }
        Object obj = dVar2.f14907l;
        Object objF = Da.b.f();
        int i11 = dVar2.f14908m;
        if (i11 == 0) {
            s.b(obj);
            N n11 = new N();
            e<? super Object> cVar = new c<>(n11);
            try {
                dVar2.f14905j = n11;
                dVar2.f14906k = cVar;
                dVar2.f14908m = 1;
                if (dVar.collect(cVar, dVar2) == objF) {
                    return objF;
                }
                n10 = n11;
            } catch (AbortFlowException e11) {
                n10 = n11;
                e10 = e11;
                eVar2 = cVar;
                i.a(e10, eVar2);
                A0.g(dVar2.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar2 = (c) dVar2.f14906k;
            n10 = (N) dVar2.f14905j;
            try {
                s.b(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                i.a(e10, eVar2);
                A0.g(dVar2.getContext());
            }
        }
        return n10.f47257a;
    }
}
