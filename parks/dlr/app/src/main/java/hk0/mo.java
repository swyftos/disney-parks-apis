package hk0;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mo extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo(o7 o7Var) {
        super(0);
        this.l = o7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList = this.l.P;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof in) {
                arrayList2.add(obj);
            }
        }
        ArrayList<in> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((in) obj2).d) {
                arrayList3.add(obj2);
            }
        }
        o7 o7Var = this.l;
        for (in inVar : arrayList3) {
            ql qlVar = (ql) o7Var.g.getValue();
            String str = inVar.a;
            z zVar = z.RECORDING;
            qlVar.getClass();
        }
        return Unit.INSTANCE;
    }
}
