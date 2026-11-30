package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q3 extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;
    public final /* synthetic */ o p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(o7 o7Var, o oVar) {
        super(0);
        this.l = o7Var;
        this.p = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb = new StringBuilder("Transit from ");
        o oVar = (o) this.l.H.r();
        sb.append(oVar != null ? oVar.a : null);
        sb.append(" to ");
        sb.append(this.p.a);
        return sb.toString();
    }
}
