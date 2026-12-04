package B;

import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p112x.InterfaceC1463y;

/* JADX INFO: compiled from: SupportedOutputSizesSorterLegacy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rational f152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f153d;

    j(InterfaceC1463y interfaceC1463y, Rational rational) {
        this.f150a = interfaceC1463y.a();
        this.f151b = interfaceC1463y.d();
        this.f152c = rational;
        boolean z4 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z4 = false;
        }
        this.f153d = z4;
    }

    private static Size a(Size size, int i5, int i6, int i7) {
        return (size == null || !e(i5, i6, i7)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    private static Rational b(Size size, List<Size> list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : i.k(list)) {
            if (p117y.a.a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational c(q qVar, List<Size> list) {
        if (qVar.B()) {
            return i.n(qVar.E(), this.f153d);
        }
        Size sizeD = d(qVar);
        if (sizeD != null) {
            return b(sizeD, list);
        }
        return null;
    }

    private Size d(q qVar) {
        return a(qVar.O(null), qVar.G(0), this.f151b, this.f150a);
    }

    private static boolean e(int i5, int i6, int i7) {
        int iA = p117y.c.a(p117y.c.b(i5), i7, 1 == i6);
        return iA == 90 || iA == 270;
    }

    List<Size> f(List<Size> list, D<?> d5) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList<Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new p117y.d(true));
        ArrayList arrayList2 = new ArrayList();
        q qVar = (q) d5;
        Size sizeI = qVar.i(null);
        Size size = (Size) arrayList.get(0);
        if (sizeI == null || F.c.b(size) < F.c.b(sizeI)) {
            sizeI = size;
        }
        Size sizeD = d(qVar);
        Size size2 = F.c.f868c;
        int iB = F.c.b(size2);
        if (F.c.b(sizeI) < iB) {
            size2 = F.c.f866a;
        } else if (sizeD != null && F.c.b(sizeD) < iB) {
            size2 = sizeD;
        }
        for (Size size3 : arrayList) {
            if (F.c.b(size3) <= F.c.b(sizeI) && F.c.b(size3) >= F.c.b(size2) && !arrayList2.contains(size3)) {
                arrayList2.add(size3);
            }
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + sizeI + "\ninitial size list: " + arrayList);
        }
        Rational rationalC = c(qVar, arrayList2);
        if (sizeD == null) {
            sizeD = qVar.K(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalC == null) {
            arrayList3.addAll(arrayList2);
            if (sizeD != null) {
                i.q(arrayList3, sizeD, true);
                return arrayList3;
            }
        } else {
            Map<Rational, List<Size>> mapO = i.o(arrayList2);
            if (sizeD != null) {
                Iterator<Rational> it = mapO.keySet().iterator();
                while (it.hasNext()) {
                    i.q(mapO.get(it.next()), sizeD, true);
                }
            }
            ArrayList arrayList4 = new ArrayList(mapO.keySet());
            Collections.sort(arrayList4, new p117y.a.C0229a(rationalC, this.f152c));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                for (Size size4 : mapO.get((Rational) it2.next())) {
                    if (!arrayList3.contains(size4)) {
                        arrayList3.add(size4);
                    }
                }
            }
        }
        return arrayList3;
    }
}
