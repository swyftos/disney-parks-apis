package p066n;

import F.c;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.AbstractC0799a;
import androidx.camera.core.impl.D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p062m0.h;
import p070o.k;
import p070o.q;
import p084r.f;
import p084r.t;
import p084r.x;
import p098u.C1402x;
import p112x.A;
import p112x.t0;
import p112x.u0;
import p112x.v0;
import p117y.d;

/* JADX INFO: compiled from: SupportedSurfaceCombination.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class G1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f18366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final InterfaceC1224d f18367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final k f18368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f f18369l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f18370m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18371n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f18372o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18373p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18374q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18375r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18376s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    v0 f18377t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C1235g1 f18379v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C1238h1 f18382y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<t0> f18358a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<t0> f18359b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<t0> f18360c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<t0> f18361d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<b, List<t0>> f18362e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<t0> f18363f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<t0> f18364g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<t0> f18365h = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    List<Integer> f18378u = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final x f18380w = new x();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final t f18381x = new t();

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i5) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i5);
        }
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    static abstract class b {
        b() {
        }

        static b e(int i5, int i6, boolean z4, boolean z5) {
            return new C1221c(i5, i6, z4, z5);
        }

        abstract int a();

        abstract int b();

        abstract boolean c();

        abstract boolean d();
    }

    G1(Context context, String str, q qVar, InterfaceC1224d interfaceC1224d) throws CameraUnavailableException {
        this.f18371n = false;
        this.f18372o = false;
        this.f18373p = false;
        this.f18374q = false;
        this.f18375r = false;
        this.f18376s = false;
        String str2 = (String) h.g(str);
        this.f18366i = str2;
        this.f18367j = (InterfaceC1224d) h.g(interfaceC1224d);
        this.f18369l = new f();
        this.f18379v = C1235g1.c(context);
        try {
            k kVarC = qVar.c(str2);
            this.f18368k = kVarC;
            Integer num = (Integer) kVarC.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f18370m = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) kVarC.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i5 : iArr) {
                    if (i5 == 3) {
                        this.f18371n = true;
                    } else if (i5 == 6) {
                        this.f18372o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i5 == 16) {
                        this.f18375r = true;
                    }
                }
            }
            C1238h1 c1238h1 = new C1238h1(this.f18368k);
            this.f18382y = c1238h1;
            k();
            if (this.f18375r) {
                n();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f18373p = zHasSystemFeature;
            if (zHasSystemFeature) {
                h();
            }
            if (c1238h1.d()) {
                g();
            }
            if (J()) {
                m();
            }
            boolean zH = E1.h(this.f18368k);
            this.f18374q = zH;
            if (zH) {
                j();
            }
            boolean zA = W1.a(this.f18368k);
            this.f18376s = zA;
            if (zA) {
                i();
            }
            l();
            b();
        } catch (CameraAccessExceptionCompat e5) {
            throw Q0.a(e5);
        }
    }

    private List<t0> B(b bVar) {
        if (this.f18362e.containsKey(bVar)) {
            return this.f18362e.get(bVar);
        }
        List<t0> arrayList = new ArrayList<>();
        if (bVar.d()) {
            if (bVar.a() == 0) {
                arrayList.addAll(this.f18364g);
            }
        } else if (bVar.b() == 8) {
            int iA = bVar.a();
            if (iA == 1) {
                arrayList = this.f18360c;
            } else if (iA != 2) {
                arrayList.addAll(bVar.c() ? this.f18361d : this.f18358a);
            } else {
                arrayList.addAll(this.f18359b);
                arrayList.addAll(this.f18358a);
            }
        } else if (bVar.b() == 10 && bVar.a() == 0) {
            arrayList.addAll(this.f18363f);
        }
        this.f18362e.put(bVar, arrayList);
        return arrayList;
    }

    private Pair<List<u0>, Integer> C(int i5, List<AbstractC0799a> list, List<Size> list2, List<D<?>> list3, List<Integer> list4, int i6, Map<Integer, AbstractC0799a> map, Map<Integer, D<?>> map2) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC0799a abstractC0799a : list) {
            arrayList.add(abstractC0799a.g());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), abstractC0799a);
            }
        }
        for (int i7 = 0; i7 < list2.size(); i7++) {
            Size size = list2.get(i7);
            D<?> d5 = list3.get(list4.get(i7).intValue());
            int iN = d5.n();
            arrayList.add(u0.h(i5, iN, size, F(iN)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), d5);
            }
            i6 = E(i6, d5.n(), size);
        }
        return new Pair<>(arrayList, Integer.valueOf(i6));
    }

    private Range<Integer> D(List<AbstractC0799a> list, List<D<?>> list2, List<Integer> list3) {
        Iterator<AbstractC0799a> it = list.iterator();
        Range<Integer> rangeG = null;
        while (it.hasNext()) {
            rangeG = G(it.next().h(), rangeG);
        }
        Iterator<Integer> it2 = list3.iterator();
        while (it2.hasNext()) {
            rangeG = G(list2.get(it2.next().intValue()).z(null), rangeG);
        }
        return rangeG;
    }

    private int E(int i5, int i6, Size size) {
        return Math.min(i5, q(this.f18368k, i6, size));
    }

    private Range<Integer> G(Range<Integer> range, Range<Integer> range2) {
        if (range2 == null) {
            return range;
        }
        if (range != null) {
            try {
                return range2.intersect(range);
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    private static List<Integer> H(List<D<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<D<?>> it = list.iterator();
        while (it.hasNext()) {
            int iD = it.next().D(0);
            if (!arrayList2.contains(Integer.valueOf(iD))) {
                arrayList2.add(Integer.valueOf(iD));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            for (D<?> d5 : list) {
                if (iIntValue == d5.D(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(d5)));
                }
            }
        }
        return arrayList;
    }

    private static boolean I(List<AbstractC0799a> list, Map<D<?>, List<Size>> map) {
        Iterator<AbstractC0799a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().d() == 4101) {
                return true;
            }
        }
        Iterator<D<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().n() == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean J() {
        int[] iArrB = this.f18368k.b().b();
        if (iArrB == null) {
            return false;
        }
        for (int i5 : iArrB) {
            if (i5 == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean K(b bVar, List<AbstractC0799a> list, Map<D<?>, List<Size>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC0799a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().g());
        }
        d dVar = new d();
        for (D<?> d5 : map.keySet()) {
            List<Size> list2 = map.get(d5);
            h.b((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + d5 + ".");
            Size size = (Size) Collections.min(list2, dVar);
            int iN = d5.n();
            arrayList.add(u0.h(bVar.a(), iN, size, F(iN)));
        }
        return c(bVar, arrayList);
    }

    private void L() {
        this.f18379v.g();
        if (this.f18377t == null) {
            l();
        } else {
            this.f18377t = v0.a(this.f18377t.b(), this.f18377t.j(), this.f18379v.f(), this.f18377t.h(), this.f18377t.f(), this.f18377t.d(), this.f18377t.l());
        }
    }

    private void N(Map<Integer, Size> map, int i5) {
        Size sizeR = r(this.f18368k.b().d(), i5, true);
        if (sizeR != null) {
            map.put(Integer.valueOf(i5), sizeR);
        }
    }

    private void O(Map<Integer, Size> map, Size size, int i5) {
        if (this.f18373p) {
            Size sizeR = r(this.f18368k.b().d(), i5, false);
            Integer numValueOf = Integer.valueOf(i5);
            if (sizeR != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeR), new d());
            }
            map.put(numValueOf, size);
        }
    }

    private void P(Map<Integer, Size> map, int i5) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f18375r || (streamConfigurationMap = (StreamConfigurationMap) this.f18368k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i5), r(streamConfigurationMap, i5, true));
    }

    private static Range<Integer> d(Range<Integer> range, Range<Integer> range2, Range<Integer> range3) {
        double dV = v(range2.intersect(range));
        double dV2 = v(range3.intersect(range));
        double dV3 = dV2 / ((double) v(range3));
        double dV4 = dV / ((double) v(range2));
        return (dV2 <= dV ? dV2 != dV ? dV4 >= 0.5d || dV3 <= dV4 : dV3 <= dV4 && (dV3 != dV4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dV3 < 0.5d && dV3 < dV4) ? range2 : range3;
    }

    private b e(int i5, Map<D<?>, C1402x> map, boolean z4, boolean z5) {
        int iZ = z(map);
        if (i5 != 0 && z5) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.f18366i, A.a(i5)));
        }
        if (i5 == 0 || iZ != 10) {
            return b.e(i5, iZ, z4, z5);
        }
        throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f18366i, A.a(i5)));
    }

    private Map<D<?>, List<Size>> f(Map<D<?>, List<Size>> map, b bVar, Range<Integer> range) {
        HashMap map2 = new HashMap();
        for (D<?> d5 : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            for (Size size : map.get(d5)) {
                int iN = d5.n();
                u0.a aVarC = u0.h(bVar.a(), iN, size, F(iN)).c();
                int iQ = range != null ? q(this.f18368k, iN, size) : Integer.MAX_VALUE;
                Set hashSet = (Set) map3.get(aVarC);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map3.put(aVarC, hashSet);
                }
                if (!hashSet.contains(Integer.valueOf(iQ))) {
                    arrayList.add(size);
                    hashSet.add(Integer.valueOf(iQ));
                }
            }
            map2.put(d5, arrayList);
        }
        return map2;
    }

    private void g() {
        this.f18363f.addAll(C1267r1.b());
    }

    private void h() {
        this.f18360c.addAll(C1267r1.d());
    }

    private void i() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f18361d.addAll(C1267r1.i());
        }
    }

    private void j() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f18365h.addAll(C1267r1.k());
        }
    }

    private void k() {
        this.f18358a.addAll(C1267r1.a(this.f18370m, this.f18371n, this.f18372o));
        this.f18358a.addAll(this.f18369l.a(this.f18366i));
    }

    private void l() {
        this.f18377t = v0.a(c.f868c, new HashMap(), this.f18379v.f(), new HashMap(), w(), new HashMap(), new HashMap());
    }

    private void m() {
        this.f18364g.addAll(C1267r1.l());
    }

    private void n() {
        this.f18359b.addAll(C1267r1.m());
    }

    private List<List<Size>> o(List<List<Size>> list) {
        Iterator<List<Size>> it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= it.next().size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / list.get(0).size();
        int i6 = size;
        for (int i7 = 0; i7 < list.size(); i7++) {
            List<Size> list2 = list.get(i7);
            for (int i8 = 0; i8 < size; i8++) {
                ((List) arrayList.get(i8)).add(list2.get((i8 % i6) / size2));
            }
            if (i7 < list.size() - 1) {
                i6 = size2;
                size2 /= list.get(i7 + 1).size();
            }
        }
        return arrayList;
    }

    private Range<Integer> p(Range<Integer> range, int i5) {
        if (range != null) {
            Range<Integer> rangeD = androidx.camera.core.impl.x.f7566a;
            if (!range.equals(rangeD)) {
                Range<Integer>[] rangeArr = (Range[]) this.f18368k.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                if (rangeArr == null) {
                    return rangeD;
                }
                Range<T> range2 = new Range<>(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i5)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i5)));
                int iV = 0;
                for (Range<Integer> range3 : rangeArr) {
                    if (i5 >= ((Integer) range3.getLower()).intValue()) {
                        if (rangeD.equals(androidx.camera.core.impl.x.f7566a)) {
                            rangeD = range3;
                        }
                        if (range3.equals(range2)) {
                            return range3;
                        }
                        try {
                            int iV2 = v(range3.intersect(range2));
                            if (iV == 0) {
                                iV = iV2;
                            } else {
                                if (iV2 >= iV) {
                                    rangeD = d(range2, rangeD, range3);
                                    iV = v(range2.intersect(rangeD));
                                }
                                range3 = rangeD;
                            }
                        } catch (IllegalArgumentException unused) {
                            if (iV != 0 || (u(range3, range2) >= u(rangeD, range2) && (u(range3, range2) != u(rangeD, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeD.getUpper()).intValue() && v(range3) >= v(rangeD))))) {
                            }
                        }
                        rangeD = range3;
                    }
                }
                return rangeD;
            }
        }
        return androidx.camera.core.impl.x.f7566a;
    }

    static int q(k kVar, int i5, Size size) {
        try {
            return (int) (1.0E9d / ((StreamConfigurationMap) kVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i5, size));
        } catch (Exception unused) {
            return 0;
        }
    }

    private Size r(StreamConfigurationMap streamConfigurationMap, int i5, boolean z4) {
        Size[] sizeArrA;
        Size[] outputSizes = i5 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i5);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        d dVar = new d();
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), dVar);
        Size size2 = c.f866a;
        if (z4 && (sizeArrA = a.a(streamConfigurationMap, i5)) != null && sizeArrA.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrA), dVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), dVar);
    }

    private int s(List<AbstractC0799a> list) {
        int iE = Integer.MAX_VALUE;
        for (AbstractC0799a abstractC0799a : list) {
            iE = E(iE, abstractC0799a.d(), abstractC0799a.f());
        }
        return iE;
    }

    private static int u(Range<Integer> range, Range<Integer> range2) {
        h.j((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    private static int v(Range<Integer> range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    private Size w() {
        try {
            int i5 = Integer.parseInt(this.f18366i);
            CamcorderProfile camcorderProfileA = this.f18367j.b(i5, 1) ? this.f18367j.a(i5, 1) : null;
            return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : x(i5);
        } catch (NumberFormatException unused) {
            return y();
        }
    }

    private Size x(int i5) {
        CamcorderProfile camcorderProfileA;
        Size size = c.f869d;
        if (this.f18367j.b(i5, 10)) {
            camcorderProfileA = this.f18367j.a(i5, 10);
        } else if (this.f18367j.b(i5, 8)) {
            camcorderProfileA = this.f18367j.a(i5, 8);
        } else if (this.f18367j.b(i5, 12)) {
            camcorderProfileA = this.f18367j.a(i5, 12);
        } else if (this.f18367j.b(i5, 6)) {
            camcorderProfileA = this.f18367j.a(i5, 6);
        } else if (this.f18367j.b(i5, 5)) {
            camcorderProfileA = this.f18367j.a(i5, 5);
        } else {
            camcorderProfileA = this.f18367j.b(i5, 4) ? this.f18367j.a(i5, 4) : null;
        }
        return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : size;
    }

    private Size y() {
        Size[] outputSizes = this.f18368k.b().d().getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return c.f869d;
        }
        Arrays.sort(outputSizes, new d(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = c.f871f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return c.f869d;
    }

    private static int z(Map<D<?>, C1402x> map) {
        Iterator<C1402x> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    Pair<Map<D<?>, androidx.camera.core.impl.x>, Map<AbstractC0799a, androidx.camera.core.impl.x>> A(int i5, List<AbstractC0799a> list, Map<D<?>, List<Size>> map, boolean z4, boolean z5) {
        int i6;
        HashMap map2;
        HashMap map3;
        HashMap map4;
        List<u0> list2;
        HashMap map5;
        List<u0> list3;
        String str;
        String str2;
        HashMap map6;
        List<Size> list4;
        List<Size> list5;
        HashMap map7;
        boolean z6;
        L();
        ArrayList arrayList = new ArrayList(map.keySet());
        List<Integer> listH = H(arrayList);
        Map<D<?>, C1402x> mapG = this.f18382y.g(list, arrayList, listH);
        b bVarE = e(i5, mapG, z4, I(list, map));
        boolean zK = K(bVarE, list, map);
        String str3 = " New configs: ";
        String str4 = "No supported surface combination is found for camera device - Id : ";
        if (!zK) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f18366i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList);
        }
        Range<Integer> rangeD = D(list, arrayList, listH);
        Map<D<?>, List<Size>> mapF = f(map, bVarE, rangeD);
        ArrayList arrayList2 = new ArrayList();
        Iterator<Integer> it = listH.iterator();
        while (it.hasNext()) {
            D<?> d5 = arrayList.get(it.next().intValue());
            arrayList2.add(a(mapF.get(d5), d5.n()));
            mapF = mapF;
        }
        List<List<Size>> listO = o(arrayList2);
        HashMap map8 = new HashMap();
        HashMap map9 = new HashMap();
        HashMap map10 = new HashMap();
        HashMap map11 = new HashMap();
        boolean zD = E1.d(list, arrayList);
        int iS = s(list);
        if (!this.f18374q || zD) {
            i6 = iS;
            map2 = map10;
            map3 = map11;
            map4 = map9;
            list2 = null;
        } else {
            Iterator<List<Size>> it2 = listO.iterator();
            List<u0> listT = null;
            while (true) {
                if (!it2.hasNext()) {
                    HashMap map12 = map11;
                    i6 = iS;
                    map2 = map10;
                    map3 = map12;
                    z6 = zK;
                    map4 = map9;
                    break;
                }
                z6 = zK;
                map4 = map9;
                Pair<List<u0>, Integer> pairC = C(i5, list, it2.next(), arrayList, listH, iS, map10, map11);
                HashMap map13 = map11;
                i6 = iS;
                map2 = map10;
                map3 = map13;
                listT = t(bVarE, (List) pairC.first);
                if (listT != null && !E1.a(map2, map3, listT)) {
                    listT = null;
                }
                if (listT != null) {
                    if (E1.c(this.f18368k, listT)) {
                        break;
                    }
                    listT = null;
                }
                map2.clear();
                map3.clear();
                map10 = map2;
                iS = i6;
                map11 = map3;
                map9 = map4;
                zK = z6;
            }
            if (listT == null && !z6) {
                throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f18366i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList);
            }
            list2 = listT;
        }
        Iterator<List<Size>> it3 = listO.iterator();
        int i7 = Integer.MAX_VALUE;
        int i8 = Integer.MAX_VALUE;
        int i9 = Integer.MAX_VALUE;
        boolean z7 = false;
        boolean z8 = false;
        List<Size> list6 = null;
        List<Size> list7 = null;
        while (true) {
            if (it3.hasNext()) {
                List<Size> next = it3.next();
                HashMap map14 = map2;
                int i10 = i6;
                str = str3;
                map5 = map3;
                int i11 = i8;
                list3 = list2;
                int i12 = i7;
                str2 = str4;
                map6 = map14;
                Pair<List<u0>, Integer> pairC2 = C(i5, list, next, arrayList, listH, i10, null, null);
                List<u0> list8 = (List) pairC2.first;
                int iIntValue = ((Integer) pairC2.second).intValue();
                boolean z9 = rangeD == null || i10 <= iIntValue || iIntValue >= ((Integer) rangeD.getLower()).intValue();
                if (!z7 && c(bVarE, list8)) {
                    if (i11 == i12 || i11 < iIntValue) {
                        list6 = next;
                        i11 = iIntValue;
                    }
                    if (z9) {
                        if (z8) {
                            list4 = next;
                            i8 = iIntValue;
                        } else {
                            list6 = next;
                            i11 = iIntValue;
                            z7 = true;
                        }
                    }
                }
                if (list3 == null || z8 || t(bVarE, list8) == null) {
                    i9 = i9;
                } else {
                    int i13 = i9;
                    if (i13 != i12 && i13 >= iIntValue) {
                        i9 = i13;
                    } else {
                        list7 = next;
                        i9 = iIntValue;
                    }
                    if (!z9) {
                        continue;
                    } else {
                        if (z7) {
                            i9 = iIntValue;
                            list4 = list6;
                            list5 = next;
                            i8 = i11;
                            break;
                        }
                        list7 = next;
                        i9 = iIntValue;
                        z8 = true;
                    }
                }
                i6 = i10;
                i7 = i12;
                i8 = i11;
                map2 = map6;
                str4 = str2;
                list2 = list3;
                map3 = map5;
                str3 = str;
            } else {
                map5 = map3;
                list3 = list2;
                str = str3;
                str2 = str4;
                map6 = map2;
                list4 = list6;
            }
            list5 = list7;
            break;
        }
        if (list4 == null) {
            throw new IllegalArgumentException(str2 + this.f18366i + " and Hardware level: " + this.f18370m + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + str + arrayList);
        }
        Range<Integer> rangeP = rangeD != null ? p(rangeD, i8) : null;
        for (D<?> d6 : arrayList) {
            androidx.camera.core.impl.x.a aVarF = androidx.camera.core.impl.x.a(list4.get(listH.indexOf(Integer.valueOf(arrayList.indexOf(d6))))).b((C1402x) h.g(mapG.get(d6))).d(E1.e(d6)).f(z5);
            if (rangeP != null) {
                aVarF.c(rangeP);
            }
            map4.put(d6, aVarF.a());
        }
        if (list3 == null || i8 != i9 || list4.size() != list5.size()) {
            map7 = map8;
            break;
        }
        int i14 = 0;
        while (true) {
            if (i14 >= list4.size()) {
                map7 = map8;
                if (!E1.k(this.f18368k, list, map4, map7)) {
                    E1.l(map4, map7, map6, map5, list3);
                    break;
                }
                break;
            }
            if (!list4.get(i14).equals(list5.get(i14))) {
                map7 = map8;
                break;
            }
            i14++;
        }
        return new Pair<>(map4, map7);
    }

    v0 F(int i5) {
        if (!this.f18378u.contains(Integer.valueOf(i5))) {
            O(this.f18377t.j(), c.f870e, i5);
            O(this.f18377t.h(), c.f872g, i5);
            N(this.f18377t.d(), i5);
            P(this.f18377t.l(), i5);
            this.f18378u.add(Integer.valueOf(i5));
        }
        return this.f18377t;
    }

    u0 M(int i5, int i6, Size size) {
        return u0.h(i5, i6, size, F(i6));
    }

    List<Size> a(List<Size> list, int i5) {
        Rational rational;
        int iA = this.f18380w.a(this.f18366i, this.f18368k);
        if (iA == 0) {
            rational = p117y.a.f21396a;
        } else if (iA == 1) {
            rational = p117y.a.f21398c;
        } else if (iA != 2) {
            rational = null;
        } else {
            Size sizeC = F(256).c(256);
            rational = new Rational(sizeC.getWidth(), sizeC.getHeight());
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Size size : list) {
                if (p117y.a.a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.f18381x.a(u0.e(i5), list);
    }

    boolean c(b bVar, List<u0> list) {
        Iterator<t0> it = B(bVar).iterator();
        boolean z4 = false;
        while (it.hasNext()) {
            z4 = it.next().d(list) != null;
            if (z4) {
                break;
            }
        }
        return z4;
    }

    List<u0> t(b bVar, List<u0> list) {
        if (!E1.n(bVar)) {
            return null;
        }
        Iterator<t0> it = this.f18365h.iterator();
        while (it.hasNext()) {
            List<u0> listD = it.next().d(list);
            if (listD != null) {
                return listD;
            }
        }
        return null;
    }

    private void b() {
    }
}
