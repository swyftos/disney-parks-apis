package p002ab;

import Ca.e;
import Da.b;
import Ka.p;
import kotlin.n;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.d;
import p032kotlin.coroutines.jvm.internal.f;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0010\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR6\u0010\u0010\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0011"}, d2 = {"Lab/B;", "T", "Lab/e;", "Lza/G;", "b", "(LCa/e;)Ljava/lang/Object;", "value", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "a", "Lab/e;", "collector", "Lkotlin/Function2;", "LCa/e;", "", "LKa/p;", "action", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class B<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e<T> collector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p<e<? super T>, e<? super G>, Object> action;

    /* JADX INFO: compiled from: Share.kt */
    @f(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {418, 422}, m = "onSubscription")
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class a extends d {
        Object j;
        Object k;
        /* synthetic */ Object l;
        final /* synthetic */ B<T> m;
        int n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(B<T> b, e<? super a> eVar) {
            super(eVar);
            this.m = b;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return this.m.b(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (((p002ab.B) r7).b(r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(e<? super G> eVar) throws Throwable {
        a aVar;
        Throwable th;
        n nVar;
        B<T> b;
        e<T> eVar2;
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
        Object obj = aVar.l;
        Object objF = b.f();
        int i2 = aVar.n;
        if (i2 != 0) {
            if (i2 == 1) {
                nVar = (n) aVar.k;
                b = (B) aVar.j;
                try {
                    s.b(obj);
                    nVar.releaseIntercepted();
                    eVar2 = b.collector;
                    if (eVar2 instanceof B) {
                        return G.a;
                    }
                    aVar.j = null;
                    aVar.k = null;
                    aVar.n = 2;
                } catch (Throwable th2) {
                    th = th2;
                    nVar.releaseIntercepted();
                    throw th;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return G.a;
        }
        s.b(obj);
        n nVar2 = new n(this.collector, aVar.getContext());
        try {
            p<e<? super T>, e<? super G>, Object> pVar = this.action;
            aVar.j = this;
            aVar.k = nVar2;
            aVar.n = 1;
            if (pVar.invoke(nVar2, aVar) != objF) {
                b = this;
                nVar = nVar2;
                nVar.releaseIntercepted();
                eVar2 = b.collector;
                if (eVar2 instanceof B) {
                    return G.a;
                }
                aVar.j = null;
                aVar.k = null;
                aVar.n = 2;
            }
            return objF;
        } catch (Throwable th3) {
            th = th3;
            nVar = nVar2;
            nVar.releaseIntercepted();
            throw th;
        }
    }

    @Override // p002ab.e
    public Object emit(T t, e<? super G> eVar) {
        return this.collector.emit(t, eVar);
    }
}
