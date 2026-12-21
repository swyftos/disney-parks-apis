package K;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p261u.O;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;
import p313y.q;

/* JADX INFO: compiled from: ResolutionsMerger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final double f4355h = Math.sqrt(2.3703703703703702d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f4356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rational f4357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rational f4358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<D<?>> f4359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B.i f4360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC5676y f4361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<D<?>, List<Size>> f4362g;

    /* JADX INFO: compiled from: ResolutionsMerger.java */
    private static class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rational f4363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f4364b;

        a(Rational rational, boolean z10) {
            this.f4363a = rational;
            this.f4364b = z10;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            float fC = b.c(rational, this.f4363a);
            float fC2 = b.c(rational2, this.f4363a);
            return this.f4364b ? Float.compare(fC2, fC) : Float.compare(fC, fC2);
        }
    }

    b(InterfaceC5677z interfaceC5677z, Set<D<?>> set) {
        this(q.m(interfaceC5677z.d().d()), interfaceC5677z.k(), set);
    }

    private static boolean A(Collection<Size> collection, Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (!y(it.next(), size)) {
                return true;
            }
        }
        return false;
    }

    private boolean B(Rational rational, Size size) {
        if (this.f4357b.equals(rational) || p313y.a.a(size, rational)) {
            return false;
        }
        return b(this.f4357b.floatValue(), rational.floatValue(), N(size).floatValue());
    }

    private boolean C(Size size, Size size2) {
        return B(N(size), size2);
    }

    private boolean D() {
        Iterator<Size> it = l().iterator();
        while (it.hasNext()) {
            if (!p313y.a.a(it.next(), this.f4358c)) {
                return true;
            }
        }
        return false;
    }

    private static List<Size> E(List<Size> list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    static Rect F(Rect rect) {
        return new Rect(rect.top, rect.left, rect.bottom, rect.right);
    }

    private List<Size> G(List<Size> list, boolean z10) {
        Map<Rational, List<Size>> mapX = x(list);
        ArrayList arrayList = new ArrayList(mapX.keySet());
        K(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Rational rational : arrayList) {
            if (!rational.equals(p313y.a.f60728c) && !rational.equals(p313y.a.f60726a)) {
                List<Size> list2 = mapX.get(rational);
                Objects.requireNonNull(list2);
                arrayList2.addAll(I(rational, list2, z10));
            }
        }
        return arrayList2;
    }

    private List<Size> H(List<Size> list) {
        ArrayList arrayList = new ArrayList();
        if (D()) {
            arrayList.addAll(I(this.f4357b, list, false));
        }
        arrayList.addAll(I(this.f4358c, list, false));
        arrayList.addAll(G(list, false));
        if (arrayList.isEmpty()) {
            O.l("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(G(list, true));
        }
        O.a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        return arrayList;
    }

    private List<Size> I(Rational rational, List<Size> list, boolean z10) {
        List<Size> listG = g(rational, list);
        L(listG);
        HashSet hashSet = new HashSet(listG);
        Iterator<D<?>> it = this.f4359d.iterator();
        while (it.hasNext()) {
            List<Size> listV = v(it.next());
            if (!z10) {
                listV = d(rational, listV);
            }
            if (listV.isEmpty()) {
                return new ArrayList();
            }
            listG = f(listV, listG);
            hashSet.retainAll(p(listV, listG));
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : listG) {
            if (!hashSet.contains(size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private boolean J() {
        boolean z10;
        J.c cVarY;
        Iterator<D<?>> it = this.f4359d.iterator();
        while (true) {
            z10 = false;
            if (!it.hasNext()) {
                break;
            }
            D<?> next = it.next();
            if (!next.U(false) && (next instanceof androidx.camera.core.impl.q) && (cVarY = ((androidx.camera.core.impl.q) next).y(null)) != null) {
                z10 = true;
                if (cVarY.a() == 1) {
                    break;
                }
            }
        }
        return z10;
    }

    private void K(List<Rational> list) {
        Collections.sort(list, new a(M(this.f4356a), true));
    }

    static void L(List<Size> list) {
        Collections.sort(list, new p313y.d(true));
    }

    private static Rational M(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    private static Rational N(Size size) {
        Rational rational = p313y.a.f60726a;
        if (p313y.a.a(size, rational)) {
            return rational;
        }
        Rational rational2 = p313y.a.f60728c;
        return p313y.a.a(size, rational2) ? rational2 : M(size);
    }

    private boolean b(float f10, float f11, float f12) {
        if (f10 != f11 && f11 != f12) {
            if (f10 > f11) {
                return f11 < f12;
            }
            if (f11 > f12) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float c(Rational rational, Rational rational2) {
        float fFloatValue = rational.floatValue();
        float fFloatValue2 = rational2.floatValue();
        return fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
    }

    private List<Size> d(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (!B(rational, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private static List<Size> e(List<Size> list) {
        Rational rationalM;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            Iterator it = map.keySet().iterator();
            do {
                if (!it.hasNext()) {
                    rationalM = null;
                    break;
                }
                rationalM = (Rational) it.next();
            } while (!p313y.a.a(size, rationalM));
            if (rationalM != null) {
                Size size2 = (Size) map.get(rationalM);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalM = M(size);
            }
            arrayList.add(size);
            map.put(rationalM, size);
        }
        return arrayList;
    }

    static List<Size> f(Collection<Size> collection, List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (A(collection, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    static List<Size> g(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (p313y.a.a(size, rational)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private static Rational h(Size size) {
        return ((double) size.getWidth()) / ((double) size.getHeight()) > f4355h ? p313y.a.f60728c : p313y.a.f60726a;
    }

    private List<Size> i() {
        return this.f4361f.e(34);
    }

    private List<Size> j() {
        return this.f4361f.g(34);
    }

    private static Rect k(Rational rational, Size size) {
        RectF rectF;
        RectF rectF2;
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalM = M(size);
        if (rational.floatValue() == rationalM.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (rational.floatValue() > rationalM.floatValue()) {
                float f10 = width;
                float fFloatValue = f10 / rational.floatValue();
                float f11 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(0.0f, f11, f10, fFloatValue + f11);
            } else {
                float f12 = height;
                float fFloatValue2 = rational.floatValue() * f12;
                float f13 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f13, 0.0f, fFloatValue2 + f13, f12);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    private Set<Size> l() {
        HashSet hashSet = new HashSet();
        Iterator<D<?>> it = this.f4359d.iterator();
        while (it.hasNext()) {
            hashSet.addAll(v(it.next()));
        }
        return hashSet;
    }

    static Rect m(Size size, Size size2) {
        return k(M(size2), size);
    }

    private static Rational n(Rational rational) {
        Rational rational2 = p313y.a.f60726a;
        if (rational.equals(rational2)) {
            return p313y.a.f60728c;
        }
        if (rational.equals(p313y.a.f60728c)) {
            return rational2;
        }
        throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
    }

    static List<Size> p(Collection<Size> collection, List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        List<Size> listE = E(list);
        ArrayList arrayList = new ArrayList();
        for (Size size : listE) {
            if (z(collection, size)) {
                arrayList.add(size);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    private Pair<Rect, Size> t(Rect rect, D<?> d10, boolean z10) {
        Size sizeQ;
        if (z10) {
            sizeQ = r(q.m(rect), d10);
        } else {
            Size sizeM = q.m(rect);
            sizeQ = q(sizeM, d10);
            rect = m(sizeM, sizeQ);
        }
        return new Pair<>(rect, sizeQ);
    }

    private static Rational u(Size size) {
        Rational rationalH = h(size);
        O.a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + rationalH + ".");
        return rationalH;
    }

    private List<Size> v(D<?> d10) {
        if (!this.f4359d.contains(d10)) {
            throw new IllegalArgumentException("Invalid child config: " + d10);
        }
        if (this.f4362g.containsKey(d10)) {
            List<Size> list = this.f4362g.get(d10);
            Objects.requireNonNull(list);
            return list;
        }
        List<Size> listE = e(this.f4360e.m(d10));
        this.f4362g.put(d10, listE);
        return listE;
    }

    private static List<Size> w(List<Pair<Integer, Size[]>> list) {
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(34)) {
                return Arrays.asList((Size[]) pair.second);
            }
        }
        return new ArrayList();
    }

    private Map<Rational, List<Size>> x(List<Size> list) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = p313y.a.f60726a;
        map.put(rational, new ArrayList());
        Rational rational2 = p313y.a.f60728c;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        for (Size size : list) {
            if (size.getHeight() > 0) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList = null;
                        break;
                    }
                    Rational rational3 = (Rational) it.next();
                    if (p313y.a.a(size, rational3)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalM = M(size);
                    arrayList2.add(rationalM);
                    map.put(rationalM, arrayList);
                }
                arrayList.add(size);
            }
        }
        return map;
    }

    static boolean y(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    private static boolean z(Collection<Size> collection, Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (y(it.next(), size)) {
                return false;
            }
        }
        return true;
    }

    List<Size> o(r rVar) {
        List<Size> listJ = j();
        if (J()) {
            ArrayList arrayList = new ArrayList(listJ);
            arrayList.addAll(i());
            listJ = arrayList;
        }
        List list = (List) rVar.g(androidx.camera.core.impl.q.f16879u, null);
        if (list != null) {
            listJ = w(list);
        }
        return H(listJ);
    }

    Size q(Size size, D<?> d10) {
        List<Size> listV = v(d10);
        for (Size size2 : listV) {
            if (!C(size, size2) && !y(size2, size)) {
                return size2;
            }
        }
        for (Size size3 : listV) {
            if (!y(size3, size)) {
                return size3;
            }
        }
        return size;
    }

    Size r(Size size, D<?> d10) {
        Iterator<Size> it = v(d10).iterator();
        while (it.hasNext()) {
            Size sizeM = q.m(m(it.next(), size));
            if (!y(sizeM, size)) {
                return sizeM;
            }
        }
        return size;
    }

    Pair<Rect, Size> s(D<?> d10, Rect rect, int i10, boolean z10) {
        boolean z11;
        if (q.i(i10)) {
            rect = F(rect);
            z11 = true;
        } else {
            z11 = false;
        }
        Pair<Rect, Size> pairT = t(rect, d10, z10);
        Rect rectF = (Rect) pairT.first;
        Size sizeN = (Size) pairT.second;
        if (z11) {
            sizeN = q.n(sizeN);
            rectF = F(rectF);
        }
        return new Pair<>(rectF, sizeN);
    }

    private b(Size size, InterfaceC5676y interfaceC5676y, Set<D<?>> set) {
        this(size, interfaceC5676y, set, new B.i(interfaceC5676y, size));
    }

    b(Size size, InterfaceC5676y interfaceC5676y, Set<D<?>> set, B.i iVar) {
        this.f4362g = new HashMap();
        this.f4356a = size;
        Rational rationalU = u(size);
        this.f4357b = rationalU;
        this.f4358c = n(rationalU);
        this.f4361f = interfaceC5676y;
        this.f4359d = set;
        this.f4360e = iVar;
    }
}
