package K;

import androidx.camera.core.impl.D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p261u.C5151x;

/* JADX INFO: compiled from: DynamicRangeUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {
    private static C5151x a(List<C5151x> list) {
        if (list.isEmpty()) {
            return null;
        }
        C5151x c5151x = list.get(0);
        Integer numValueOf = Integer.valueOf(c5151x.b());
        Integer numValueOf2 = Integer.valueOf(c5151x.a());
        for (int i10 = 1; i10 < list.size(); i10++) {
            C5151x c5151x2 = list.get(i10);
            numValueOf = c(numValueOf, Integer.valueOf(c5151x2.b()));
            numValueOf2 = b(numValueOf2, Integer.valueOf(c5151x2.a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new C5151x(numValueOf.intValue(), numValueOf2.intValue());
    }

    private static Integer b(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    private static Integer c(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (!num2.equals(0)) {
            if (num.equals(2) && !num2.equals(1)) {
                return num2;
            }
            if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
                return null;
            }
        }
        return num;
    }

    public static C5151x d(Set<D<?>> set) {
        ArrayList arrayList = new ArrayList();
        Iterator<D<?>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().I());
        }
        return a(arrayList);
    }
}
