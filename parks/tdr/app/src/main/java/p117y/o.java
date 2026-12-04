package p117y;

import java.util.ArrayList;
import p112x.q0;

/* JADX INFO: compiled from: SessionProcessorUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o {
    public static boolean a(q0 q0Var, int... iArr) {
        if (q0Var == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i5 : iArr) {
            arrayList.add(Integer.valueOf(i5));
        }
        return q0Var.d().containsAll(arrayList);
    }
}
