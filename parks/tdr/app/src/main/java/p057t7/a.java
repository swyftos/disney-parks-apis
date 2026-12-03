package p057t7;

import Tb.c;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p045p7.b;
import p054s7.a;

/* JADX INFO: compiled from: AsyncMiddleware.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\b2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lt7/a;", "Ls7/a;", "T", "Lp7/b;", "E", "Lq7/a;", "<init>", "()V", "LTb/c;", "Lp7/a;", "observable", "c", "(LTb/c;)LTb/c;", "Lr7/a;", "store", "Lza/G;", "b", "(Lr7/a;)V", "flux-utility-kotlin_main"}, k = 1, mv = {1, 4, 0})
public final class a<T extends p054s7.a, E extends b> extends p048q7.a<T, E> {
    @Override // p048q7.a
    public void b(p051r7.a<T> store) {
        t.g(store, "store");
        T tA = store.a();
        tA.a(p061u7.a.REQUESTING);
        store.c(tA);
    }

    @Override // p048q7.a
    public c<p045p7.a<T, E>> c(c<p045p7.a<T, E>> observable) {
        t.g(observable, "observable");
        c<p045p7.a<T, E>> cVarX = observable.x(gc.a.c());
        t.b(cVarX, "observable.subscribeOn(Schedulers.io())");
        return cVarX;
    }
}
