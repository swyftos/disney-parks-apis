package p002ab;

import Ca.e;
import Xa.C0572y0;
import java.util.NoSuchElementException;
import kotlin.i;
import kotlin.l;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.jvm.internal.N;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: Reduce.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\"\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, d2 = {"T", "Lab/d;", "a", "(Lab/d;LCa/e;)Ljava/lang/Object;", "b", "kotlinx-coroutines-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ab/m$a", "Lab/e;", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements e<T> {
        final /* synthetic */ N a;

        public a(N n) {
            this.a = n;
        }

        @Override // p002ab.e
        public Object emit(T t, e<? super G> eVar) {
            this.a.a = t;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "first")
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b<T> extends p032kotlin.coroutines.jvm.internal.d {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int m;

        b(e<? super b> eVar) {
            super(eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.m |= Integer.MIN_VALUE;
            return f.k(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ab/m$c", "Lab/e;", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements e<T> {
        final /* synthetic */ N a;

        public c(N n) {
            this.a = n;
        }

        @Override // p002ab.e
        public Object emit(T t, e<? super G> eVar) {
            this.a.a = t;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "firstOrNull")
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class d<T> extends p032kotlin.coroutines.jvm.internal.d {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int m;

        d(e<? super d> eVar) {
            super(eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.m |= Integer.MIN_VALUE;
            return f.l(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object a(p002ab.d<? extends T> dVar, e<? super T> eVar) {
        b bVar;
        N n;
        AbortFlowException e;
        e<? super Object> eVar2;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i = bVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.m = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.l;
        Object objF = Da.b.f();
        int i2 = bVar.m;
        if (i2 == 0) {
            s.b(obj);
            N n2 = new N();
            n2.a = (T) l.a;
            e<? super Object> aVar = new a<>(n2);
            try {
                bVar.j = n2;
                bVar.k = aVar;
                bVar.m = 1;
                if (dVar.collect(aVar, bVar) == objF) {
                    return objF;
                }
                n = n2;
            } catch (AbortFlowException e2) {
                n = n2;
                e = e2;
                eVar2 = aVar;
                i.a(e, eVar2);
                C0572y0.g(bVar.getContext());
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar2 = (a) bVar.k;
            n = (N) bVar.j;
            try {
                s.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                i.a(e, eVar2);
                C0572y0.g(bVar.getContext());
            }
        }
        T t = n.a;
        if (t != l.a) {
            return t;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object b(p002ab.d<? extends T> dVar, e<? super T> eVar) {
        d dVar2;
        N n;
        AbortFlowException e;
        e<? super Object> eVar2;
        if (eVar instanceof d) {
            dVar2 = (d) eVar;
            int i = dVar2.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar2.m = i - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(eVar);
            }
        } else {
            dVar2 = new d(eVar);
        }
        Object obj = dVar2.l;
        Object objF = Da.b.f();
        int i2 = dVar2.m;
        if (i2 == 0) {
            s.b(obj);
            N n2 = new N();
            e<? super Object> cVar = new c<>(n2);
            try {
                dVar2.j = n2;
                dVar2.k = cVar;
                dVar2.m = 1;
                if (dVar.collect(cVar, dVar2) == objF) {
                    return objF;
                }
                n = n2;
            } catch (AbortFlowException e2) {
                n = n2;
                e = e2;
                eVar2 = cVar;
                i.a(e, eVar2);
                C0572y0.g(dVar2.getContext());
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar2 = (c) dVar2.k;
            n = (N) dVar2.j;
            try {
                s.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                i.a(e, eVar2);
                C0572y0.g(dVar2.getContext());
            }
        }
        return n.a;
    }
}
