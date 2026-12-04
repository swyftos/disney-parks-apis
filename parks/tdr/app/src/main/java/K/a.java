package K;

import androidx.camera.core.impl.D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p098u.C1402x;

/* JADX INFO: compiled from: DynamicRangeUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {
    private static C1402x a(List<C1402x> list) {
        if (list.isEmpty()) {
            return null;
        }
        C1402x c1402x = list.get(0);
        Integer numValueOf = Integer.valueOf(c1402x.b());
        Integer numValueOf2 = Integer.valueOf(c1402x.a());
        for (int i5 = 1; i5 < list.size(); i5++) {
            C1402x c1402x2 = list.get(i5);
            numValueOf = c(numValueOf, Integer.valueOf(c1402x2.b()));
            numValueOf2 = b(numValueOf2, Integer.valueOf(c1402x2.a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new C1402x(numValueOf.intValue(), numValueOf2.intValue());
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

    public static C1402x d(Set<D<?>> set) {
        ArrayList arrayList = new ArrayList();
        Iterator<D<?>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().I());
        }
        return a(arrayList);
    }
}
