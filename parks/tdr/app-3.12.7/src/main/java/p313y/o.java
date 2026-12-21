package p313y;

import java.util.ArrayList;
import p300x.q0;

/* JADX INFO: compiled from: SessionProcessorUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o {
    public static boolean a(q0 q0Var, int... iArr) {
        if (q0Var == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return q0Var.d().containsAll(arrayList);
    }
}
