package hk0;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v9 extends Lambda implements Function0 {
    public final /* synthetic */ yi l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(yi yiVar) {
        super(0);
        this.l = yiVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        yi yiVar = this.l;
        if (!yiVar.m.isEmpty()) {
            Iterator it = yiVar.m.iterator();
            while (it.hasNext()) {
                yiVar.e().p(((el) it.next()).b);
            }
            yiVar.m.clear();
        }
        return Unit.INSTANCE;
    }
}
