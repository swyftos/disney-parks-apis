package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ag extends Lambda implements Function0<Unit> {
    public final /* synthetic */ mg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(mg mgVar) {
        super(0);
        this.a = mgVar;
    }

    public final Object invoke() {
        hj hjVar = this.a.d;
        if (hjVar != null) {
            hjVar.dismiss();
        }
        return Unit.INSTANCE;
    }
}
