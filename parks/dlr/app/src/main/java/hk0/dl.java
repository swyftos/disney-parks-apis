package hk0;

import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dl implements ee {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ j2 b;

    public dl(m0 m0Var, j2 j2Var) {
        this.a = m0Var;
        this.b = j2Var;
    }

    @Override // hk0.ee
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Objects.toString(it);
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter(args, "args");
        kh khVar = this.a.c;
        dk dkVar = new dk(this.b);
        synchronized (khVar) {
            try {
                Iterator it2 = khVar.a.keySet().iterator();
                while (it2.hasNext()) {
                    ((hi) it2.next()).d.set(fj.WAITING);
                }
                dkVar.invoke();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
