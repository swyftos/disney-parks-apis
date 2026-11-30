package ak;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class v1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ r2 l;
    public final /* synthetic */ c9 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(r2 r2Var, c9 c9Var) {
        super(0);
        this.l = r2Var;
        this.p = c9Var;
    }

    public final Object invoke() {
        hj hjVar = this.l.c;
        if (hjVar != null) {
            hjVar.dismiss();
        }
        this.p.invoke();
        return Unit.INSTANCE;
    }
}
