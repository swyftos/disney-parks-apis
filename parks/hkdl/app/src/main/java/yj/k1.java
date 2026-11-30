package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ r2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(r2 r2Var) {
        super(0);
        this.a = r2Var;
    }

    public final Object invoke() {
        hj hjVar = this.a.c;
        if (hjVar != null) {
            hjVar.dismiss();
        }
        return Unit.INSTANCE;
    }
}
