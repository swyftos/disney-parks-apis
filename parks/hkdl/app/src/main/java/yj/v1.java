package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class v1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ r2 a;
    public final /* synthetic */ c9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(r2 r2Var, c9 c9Var) {
        super(0);
        this.a = r2Var;
        this.b = c9Var;
    }

    public final Object invoke() {
        hj hjVar = this.a.c;
        if (hjVar != null) {
            hjVar.dismiss();
        }
        this.b.invoke();
        return Unit.INSTANCE;
    }
}
