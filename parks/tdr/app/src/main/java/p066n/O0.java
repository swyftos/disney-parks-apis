package p066n;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p070o.q;
import p098u.C1395p;
import p098u.InterfaceC1393n;
import p112x.InterfaceC1463y;

/* JADX INFO: compiled from: CameraSelectionOptimizer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class O0 {
    private static String a(q qVar, Integer num, List<String> list) throws CameraAccessExceptionCompat {
        if (num != null && list.contains("0") && list.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) qVar.c("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
            } else if (num.intValue() == 0 && ((Integer) qVar.c("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
        }
        return null;
    }

    static List<String> b(C1277v c1277v, C1395p c1395p) throws InitializationException {
        String strA;
        try {
            ArrayList arrayList = new ArrayList();
            List<String> listAsList = Arrays.asList(c1277v.c().d());
            if (c1395p == null) {
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
            } else {
                try {
                    strA = a(c1277v.c(), c1395p.d(), listAsList);
                } catch (IllegalStateException unused) {
                    strA = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : listAsList) {
                    if (!str.equals(strA)) {
                        arrayList2.add(c1277v.f(str));
                    }
                }
                Iterator<InterfaceC1393n> it2 = c1395p.b(arrayList2).iterator();
                while (it2.hasNext()) {
                    arrayList.add(((InterfaceC1463y) it2.next()).b());
                }
            }
            return arrayList;
        } catch (CameraAccessExceptionCompat e5) {
            throw new InitializationException(Q0.a(e5));
        } catch (CameraUnavailableException e6) {
            throw new InitializationException(e6);
        }
    }
}
