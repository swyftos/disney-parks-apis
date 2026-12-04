package p002ab;

import Ca.e;
import Da.b;
import kotlin.n;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.d;
import p032kotlin.coroutines.jvm.internal.f;
import p079za.G;
import p079za.s;

/* JADX INFO: renamed from: ab.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lab/a;", "T", "Lab/d;", "", "<init>", "()V", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "d", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0638a<T> implements d<T> {

    /* JADX INFO: renamed from: ab.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Flow.kt */
    @f(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {226}, m = "collect")
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class C0064a extends d {
        Object j;
        /* synthetic */ Object k;
        final /* synthetic */ AbstractC0638a<T> l;
        int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0064a(AbstractC0638a<T> abstractC0638a, e<? super C0064a> eVar) {
            super(eVar);
            this.l = abstractC0638a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return this.l.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p002ab.d
    public final Object collect(e<? super T> eVar, e<? super G> eVar2) throws Throwable {
        C0064a c0064a;
        n nVar;
        if (eVar2 instanceof C0064a) {
            c0064a = (C0064a) eVar2;
            int i = c0064a.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0064a.m = i - Integer.MIN_VALUE;
            } else {
                c0064a = new C0064a(this, eVar2);
            }
        } else {
            c0064a = new C0064a(this, eVar2);
        }
        Object obj = c0064a.k;
        Object objF = b.f();
        int i2 = c0064a.m;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nVar = (n) c0064a.j;
            try {
                s.b(obj);
                nVar.releaseIntercepted();
                return G.a;
            } catch (Throwable th) {
                th = th;
                nVar.releaseIntercepted();
                throw th;
            }
        }
        s.b(obj);
        n nVar2 = new n(eVar, c0064a.getContext());
        try {
            c0064a.j = nVar2;
            c0064a.m = 1;
            if (d(nVar2, c0064a) == objF) {
                return objF;
            }
            nVar = nVar2;
            nVar.releaseIntercepted();
            return G.a;
        } catch (Throwable th2) {
            th = th2;
            nVar = nVar2;
            nVar.releaseIntercepted();
            throw th;
        }
    }

    public abstract Object d(e<? super T> eVar, e<? super G> eVar2);
}
