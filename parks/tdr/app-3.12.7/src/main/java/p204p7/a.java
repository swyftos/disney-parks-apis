package p204p7;

import Tb.c;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p153l7.b;
import p191o7.a;

/* JADX INFO: compiled from: AsyncMiddleware.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\b2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lp7/a;", "Lo7/a;", "T", "Ll7/b;", "E", "Lm7/a;", "<init>", "()V", "LTb/c;", "Ll7/a;", "observable", "c", "(LTb/c;)LTb/c;", "Ln7/a;", "store", "Lza/G;", "b", "(Ln7/a;)V", "flux-utility-kotlin_main"}, k = 1, mv = {1, 4, 0})
public final class a<T extends p191o7.a, E extends b> extends p166m7.a<T, E> {
    @Override // p166m7.a
    public void b(p178n7.a<T> store) {
        C4448t.g(store, "store");
        T tA = store.a();
        tA.a(p217q7.a.REQUESTING);
        store.c(tA);
    }

    @Override // p166m7.a
    public c<p153l7.a<T, E>> c(c<p153l7.a<T, E>> observable) {
        C4448t.g(observable, "observable");
        c<p153l7.a<T, E>> cVarX = observable.x(gc.a.c());
        C4448t.b(cVarX, "observable.subscribeOn(Schedulers.io())");
        return cVarX;
    }
}
