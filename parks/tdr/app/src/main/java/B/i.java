package B;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p098u.O;
import p112x.InterfaceC1463y;

/* JADX INFO: compiled from: SupportedOutputSizesSorter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1463y f145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rational f148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f149e;

    public i(InterfaceC1463y interfaceC1463y, Size size) {
        this.f145a = interfaceC1463y;
        this.f146b = interfaceC1463y.a();
        this.f147c = interfaceC1463y.d();
        Rational rationalH = size != null ? h(size) : i(interfaceC1463y);
        this.f148d = rationalH;
        this.f149e = new j(interfaceC1463y, rationalH);
    }

    private static LinkedHashMap<Rational, List<Size>> a(List<Size> list, J.a aVar, Rational rational) {
        return b(o(list), aVar, rational);
    }

    private static LinkedHashMap<Rational, List<Size>> b(Map<Rational, List<Size>> map, J.a aVar, Rational rational) {
        boolean z4 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z4 = false;
        }
        Rational rationalN = n(aVar.b(), z4);
        if (aVar.a() == 0) {
            Rational rationalN2 = n(aVar.b(), z4);
            for (Rational rational2 : new ArrayList(map.keySet())) {
                if (!rational2.equals(rationalN2)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList<Rational> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, new p117y.a.C0229a(rationalN, rational));
        LinkedHashMap<Rational, List<Size>> linkedHashMap = new LinkedHashMap<>();
        for (Rational rational3 : arrayList) {
            linkedHashMap.put(rational3, map.get(rational3));
        }
        return linkedHashMap;
    }

    private List<Size> c(List<Size> list, J.c cVar, int i5) {
        if (cVar.a() != 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(this.f145a.e(i5));
        Collections.sort(arrayList, new p117y.d(true));
        return arrayList;
    }

    private static void d(LinkedHashMap<Rational, List<Size>> linkedHashMap, Size size) {
        int iB = F.c.b(size);
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            List<Size> list = linkedHashMap.get(it.next());
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (F.c.b(size2) <= iB) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    private static List<Size> e(List<Size> list, J.b bVar, int i5, int i6, int i7) {
        if (bVar == null) {
            return list;
        }
        List<Size> listA = bVar.a(new ArrayList(list), p117y.c.a(p117y.c.b(i5), i6, i7 == 1));
        if (list.containsAll(listA)) {
            return listA;
        }
        throw new IllegalArgumentException("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
    }

    private static void f(LinkedHashMap<Rational, List<Size>> linkedHashMap, J.d dVar) {
        if (dVar == null) {
            return;
        }
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            g(linkedHashMap.get(it.next()), dVar);
        }
    }

    private static void g(List<Size> list, J.d dVar) {
        if (list.isEmpty()) {
            return;
        }
        int iB = dVar.b();
        if (dVar.equals(J.d.f1358c)) {
            return;
        }
        Size sizeA = dVar.a();
        if (iB == 0) {
            s(list, sizeA);
            return;
        }
        if (iB == 1) {
            q(list, sizeA, true);
            return;
        }
        if (iB == 2) {
            q(list, sizeA, false);
        } else if (iB == 3) {
            r(list, sizeA, true);
        } else {
            if (iB != 4) {
                return;
            }
            r(list, sizeA, false);
        }
    }

    private Rational h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational i(InterfaceC1463y interfaceC1463y) {
        List<Size> listG = interfaceC1463y.g(256);
        if (listG.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(listG, new p117y.d());
        return new Rational(size.getWidth(), size.getHeight());
    }

    private List<Size> j(List<Pair<Integer, Size[]>> list, int i5) {
        List<Size> listL = l(list, i5);
        if (listL == null) {
            listL = this.f145a.g(i5);
        }
        ArrayList arrayList = new ArrayList(listL);
        Collections.sort(arrayList, new p117y.d(true));
        if (arrayList.isEmpty()) {
            O.l("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i5 + ".");
        }
        return arrayList;
    }

    static List<Rational> k(List<Size> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p117y.a.f21396a);
        arrayList.add(p117y.a.f21398c);
        for (Size size : list) {
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        arrayList.add(rational);
                        break;
                    }
                } while (!p117y.a.a(size, (Rational) it.next()));
            }
        }
        return arrayList;
    }

    private List<Size> l(List<Pair<Integer, Size[]>> list, int i5) {
        Size[] sizeArr;
        if (list != null) {
            for (Pair<Integer, Size[]> pair : list) {
                if (((Integer) pair.first).intValue() == i5) {
                    sizeArr = (Size[]) pair.second;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    static Rational n(int i5, boolean z4) {
        if (i5 == -1) {
            return null;
        }
        if (i5 == 0) {
            return z4 ? p117y.a.f21396a : p117y.a.f21397b;
        }
        if (i5 == 1) {
            return z4 ? p117y.a.f21398c : p117y.a.f21399d;
        }
        O.c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i5);
        return null;
    }

    static Map<Rational, List<Size>> o(List<Size> list) {
        HashMap map = new HashMap();
        Iterator<Rational> it = k(list).iterator();
        while (it.hasNext()) {
            map.put(it.next(), new ArrayList());
        }
        for (Size size : list) {
            for (Rational rational : map.keySet()) {
                if (p117y.a.a(size, rational)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public static List<Size> p(J.c cVar, List<Size> list, Size size, int i5, Rational rational, int i6, int i7) {
        LinkedHashMap<Rational, List<Size>> linkedHashMapA = a(list, cVar.b(), rational);
        if (size != null) {
            d(linkedHashMapA, size);
        }
        f(linkedHashMapA, cVar.d());
        ArrayList arrayList = new ArrayList();
        Iterator<List<Size>> it = linkedHashMapA.values().iterator();
        while (it.hasNext()) {
            for (Size size2 : it.next()) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        return e(arrayList, cVar.c(), i5, i6, i7);
    }

    static void q(List<Size> list, Size size, boolean z4) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z4) {
            list.addAll(arrayList);
        }
    }

    private static void r(List<Size> list, Size size, boolean z4) {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            Size size2 = list.get(i5);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z4) {
            list.addAll(arrayList);
        }
    }

    private static void s(List<Size> list, Size size) {
        boolean zContains = list.contains(size);
        list.clear();
        if (zContains) {
            list.add(size);
        }
    }

    public List<Size> m(D<?> d5) {
        q qVar = (q) d5;
        List<Size> listJ = qVar.J(null);
        if (listJ != null) {
            return listJ;
        }
        J.c cVarY = qVar.y(null);
        List<Size> listJ2 = j(qVar.k(null), d5.n());
        if (cVarY == null) {
            return this.f149e.f(listJ2, d5);
        }
        Size sizeI = ((q) d5).i(null);
        int iG = qVar.G(0);
        if (!d5.U(false)) {
            listJ2 = c(listJ2, cVarY, d5.n());
        }
        return p(qVar.l(), listJ2, sizeI, iG, this.f148d, this.f146b, this.f147c);
    }
}
