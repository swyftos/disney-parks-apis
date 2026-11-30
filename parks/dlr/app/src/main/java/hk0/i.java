package hk0;

import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i implements ee {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ hi b;
    public final /* synthetic */ q9 c;

    public i(m0 m0Var, hi hiVar, q9 q9Var) {
        this.a = m0Var;
        this.b = hiVar;
        this.c = q9Var;
    }

    @Override // hk0.ee
    public final void accept(Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        m0 m0Var = this.a;
        hi hiVar = this.b;
        fj fjVar = fj.WAITING;
        dp dpVar = new dp(this.c, error);
        synchronized (m0Var.c) {
            try {
                if (a0.d1.a(hiVar.d, fj.PENDING, fjVar)) {
                    dpVar.invoke();
                } else {
                    Objects.toString(hiVar.d.get());
                    Object[] args = new Object[0];
                    Intrinsics.checkNotNullParameter(args, "args");
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
