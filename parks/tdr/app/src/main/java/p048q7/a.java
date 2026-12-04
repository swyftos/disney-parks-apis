package p048q7;

import Tb.c;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p045p7.b;

/* JADX INFO: compiled from: Middleware.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0\f2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lq7/a;", "T", "Lp7/b;", "E", "", "<init>", "()V", "Lr7/a;", "store", "Lza/G;", "b", "(Lr7/a;)V", "LTb/c;", "Lp7/a;", "observable", "c", "(LTb/c;)LTb/c;", "actionData", "a", "(Lr7/a;Lp7/a;)Lp7/a;", "flux-framework-kotlin_main"}, k = 1, mv = {1, 4, 0})
public class a<T, E extends b> {
    public p045p7.a<T, E> a(p051r7.a<T> store, p045p7.a<T, E> actionData) {
        t.g(store, "store");
        t.g(actionData, "actionData");
        return actionData;
    }

    public void b(p051r7.a<T> store) {
        t.g(store, "store");
    }

    public c<p045p7.a<T, E>> c(c<p045p7.a<T, E>> observable) {
        throw null;
    }
}
