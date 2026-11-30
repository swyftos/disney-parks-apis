package hk0;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mk extends Lambda implements Function0 {
    public final /* synthetic */ String l;
    public final /* synthetic */ o7 p;
    public final /* synthetic */ Set q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk(String str, o7 o7Var, Set set) {
        super(0);
        this.l = str;
        this.p = o7Var;
        this.q = set;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb = new StringBuilder("Cannot execute ");
        sb.append(this.l);
        sb.append(", current state is ");
        o oVar = (o) this.p.H.r();
        sb.append(oVar != null ? oVar.a : null);
        sb.append(", expected states are ");
        sb.append(this.q);
        return sb.toString();
    }
}
