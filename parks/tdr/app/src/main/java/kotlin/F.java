package kotlin;

import Ca.i;
import Da.b;
import Ka.p;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p002ab.d;
import p002ab.e;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@p032kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH¤@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0018\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016H\u0094@¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0096@¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lbb/f;", "S", "T", "Lbb/d;", "Lab/d;", "flow", "LCa/i;", "context", "", "capacity", "LZa/a;", "onBufferOverflow", "<init>", "(Lab/d;LCa/i;ILZa/a;)V", "Lab/e;", "collector", "newContext", "Lza/G;", "m", "(Lab/e;LCa/i;LCa/e;)Ljava/lang/Object;", "n", "(Lab/e;LCa/e;)Ljava/lang/Object;", "LZa/s;", "scope", "f", "(LZa/s;LCa/e;)Ljava/lang/Object;", "collect", "", "toString", "()Ljava/lang/String;", "d", "Lab/d;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class f<S, T> extends d<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    protected final d<S> flow;

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", l = {148}, m = "invokeSuspend")
    @p032kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lab/e;", "it", "Lza/G;", "<anonymous>", "(Lab/e;)V"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements p<e<? super T>, Ca.e<? super G>, Object> {
        int j;
        /* synthetic */ Object k;
        final /* synthetic */ f<S, T> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f<S, T> fVar, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.l = fVar;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e<? super T> eVar, Ca.e<? super G> eVar2) {
            return ((a) create(eVar, eVar2)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            a aVar = new a(this.l, eVar);
            aVar.k = obj;
            return aVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i = this.j;
            if (i == 0) {
                s.b(obj);
                e<? super T> eVar = (e) this.k;
                f<S, T> fVar = this.l;
                this.j = 1;
                if (fVar.n(eVar, this) == objF) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public f(d<? extends S> dVar, i iVar, int i, Za.a aVar) {
        super(iVar, i, aVar);
        this.flow = dVar;
    }

    static /* synthetic */ <S, T> Object k(f<S, T> fVar, e<? super T> eVar, Ca.e<? super G> eVar2) {
        if (fVar.capacity == -3) {
            i context = eVar2.getContext();
            i iVarJ = Xa.G.j(context, fVar.context);
            if (C1346t.a(iVarJ, context)) {
                Object objN = fVar.n(eVar, eVar2);
                return objN == b.f() ? objN : G.a;
            }
            Ca.f.Companion companion = Ca.f.INSTANCE;
            if (C1346t.a(iVarJ.get(companion), context.get(companion))) {
                Object objM = fVar.m(eVar, iVarJ, eVar2);
                return objM == b.f() ? objM : G.a;
            }
        }
        Object objCollect = super.collect(eVar, eVar2);
        return objCollect == b.f() ? objCollect : G.a;
    }

    static /* synthetic */ <S, T> Object l(f<S, T> fVar, Za.s<? super T> sVar, Ca.e<? super G> eVar) {
        Object objN = fVar.n(new r(sVar), eVar);
        return objN == b.f() ? objN : G.a;
    }

    private final Object m(e<? super T> eVar, i iVar, Ca.e<? super G> eVar2) {
        return e.c(iVar, e.d(eVar, eVar2.getContext()), null, new a(this, null), eVar2, 4, null);
    }

    @Override // kotlin.d, p002ab.d
    public Object collect(e<? super T> eVar, Ca.e<? super G> eVar2) {
        return k(this, eVar, eVar2);
    }

    @Override // kotlin.d
    protected Object f(Za.s<? super T> sVar, Ca.e<? super G> eVar) {
        return l(this, sVar, eVar);
    }

    protected abstract Object n(e<? super T> eVar, Ca.e<? super G> eVar2);

    @Override // kotlin.d
    public String toString() {
        return this.flow + " -> " + super.toString();
    }
}
