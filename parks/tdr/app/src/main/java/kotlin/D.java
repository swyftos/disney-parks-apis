package kotlin;

import Ca.e;
import Ca.i;
import Ca.j;
import Ka.p;
import Xa.J;
import Xa.K;
import Xa.L;
import Xa.N;
import Za.q;
import Za.u;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.collections.C1321q;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@p032kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H¤@¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u001b\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010%R6\u0010+\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120'\u0012\u0006\u0012\u0004\u0018\u00010(0&8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lbb/d;", "T", "Lbb/j;", "LCa/i;", "context", "", "capacity", "LZa/a;", "onBufferOverflow", "<init>", "(LCa/i;ILZa/a;)V", "Lab/d;", "b", "(LCa/i;ILZa/a;)Lab/d;", "g", "(LCa/i;ILZa/a;)Lbb/d;", "LZa/s;", "scope", "Lza/G;", "f", "(LZa/s;LCa/e;)Ljava/lang/Object;", "LXa/J;", "LZa/u;", "j", "(LXa/J;)LZa/u;", "Lab/e;", "collector", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "", "d", "()Ljava/lang/String;", "toString", "a", "LCa/i;", "I", "c", "LZa/a;", "Lkotlin/Function2;", "LCa/e;", "", "h", "()LKa/p;", "collectToFun", "i", "()I", "produceCapacity", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class d<T> implements j<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final i context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Za.a onBufferOverflow;

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {119}, m = "invokeSuspend")
    @p032kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements p<J, e<? super G>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ p002ab.e<T> l;
        final /* synthetic */ d<T> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p002ab.e<? super T> eVar, d<T> dVar, e<? super a> eVar2) {
            super(2, eVar2);
            this.l = eVar;
            this.m = dVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            a aVar = new a(this.l, this.m, eVar);
            aVar.k = obj;
            return aVar;
        }

        @Override // Ka.p
        public final Object invoke(J j, e<? super G> eVar) {
            return ((a) create(j, eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i = this.j;
            if (i == 0) {
                s.b(obj);
                J j = (J) this.k;
                p002ab.e<T> eVar = this.l;
                u<T> uVarJ = this.m.j(j);
                this.j = 1;
                if (p002ab.f.h(eVar, uVarJ, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return G.a;
        }
    }

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", l = {56}, m = "invokeSuspend")
    @p032kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "LZa/s;", "it", "Lza/G;", "<anonymous>", "(LZa/s;)V"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements p<Za.s<? super T>, e<? super G>, Object> {
        int j;
        /* synthetic */ Object k;
        final /* synthetic */ d<T> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d<T> dVar, e<? super b> eVar) {
            super(2, eVar);
            this.l = dVar;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Za.s<? super T> sVar, e<? super G> eVar) {
            return ((b) create(sVar, eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            b bVar = new b(this.l, eVar);
            bVar.k = obj;
            return bVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i = this.j;
            if (i == 0) {
                s.b(obj);
                Za.s<? super T> sVar = (Za.s) this.k;
                d<T> dVar = this.l;
                this.j = 1;
                if (dVar.f(sVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return G.a;
        }
    }

    public d(i iVar, int i, Za.a aVar) {
        this.context = iVar;
        this.capacity = i;
        this.onBufferOverflow = aVar;
    }

    static /* synthetic */ <T> Object e(d<T> dVar, p002ab.e<? super T> eVar, e<? super G> eVar2) {
        Object objB = K.b(new a(eVar, dVar, null), eVar2);
        return objB == Da.b.f() ? objB : G.a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // kotlin.j
    public p002ab.d<T> b(i context, int capacity, Za.a onBufferOverflow) {
        i iVarPlus = context.plus(this.context);
        if (onBufferOverflow == Za.a.SUSPEND) {
            int i = this.capacity;
            if (i != -3) {
                if (capacity == -3) {
                    capacity = i;
                } else if (i != -2) {
                    if (capacity == -2) {
                        capacity = i;
                    } else {
                        capacity += i;
                        if (capacity < 0) {
                            capacity = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            onBufferOverflow = this.onBufferOverflow;
        }
        return (C1346t.a(iVarPlus, this.context) && capacity == this.capacity && onBufferOverflow == this.onBufferOverflow) ? this : g(iVarPlus, capacity, onBufferOverflow);
    }

    @Override // p002ab.d
    public Object collect(p002ab.e<? super T> eVar, e<? super G> eVar2) {
        return e(this, eVar, eVar2);
    }

    protected String d() {
        return null;
    }

    protected abstract Object f(Za.s<? super T> sVar, e<? super G> eVar);

    protected abstract d<T> g(i context, int capacity, Za.a onBufferOverflow);

    public final p<Za.s<? super T>, e<? super G>, Object> h() {
        return new b(this, null);
    }

    public final int i() {
        int i = this.capacity;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    public u<T> j(J scope) {
        return q.d(scope, this.context, i(), this.onBufferOverflow, L.ATOMIC, null, h(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        if (this.context != j.a) {
            arrayList.add("context=" + this.context);
        }
        if (this.capacity != -3) {
            arrayList.add("capacity=" + this.capacity);
        }
        if (this.onBufferOverflow != Za.a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.onBufferOverflow);
        }
        return N.a(this) + '[' + C1321q.v0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
