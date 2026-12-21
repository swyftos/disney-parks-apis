package p171n;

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
import androidx.camera.core.impl.AbstractC2272a;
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
import p146l0.h;
import p183o.k;
import p183o.q;
import p222r.f;
import p222r.t;
import p222r.x;
import p261u.C5151x;
import p300x.A;
import p300x.t0;
import p300x.u0;
import p300x.v0;
import p313y.d;

/* JADX INFO: compiled from: SupportedSurfaceCombination.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class G1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f48114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final InterfaceC4570d f48115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final k f48116k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f f48117l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f48118m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f48119n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f48120o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f48121p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f48122q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f48123r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f48124s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    v0 f48125t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C4581g1 f48127v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C4584h1 f48130y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<t0> f48106a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<t0> f48107b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<t0> f48108c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<t0> f48109d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<b, List<t0>> f48110e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<t0> f48111f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<t0> f48112g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<t0> f48113h = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    List<Integer> f48126u = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final x f48128w = new x();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final t f48129x = new t();

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    static abstract class b {
        b() {
        }

        static b e(int i10, int i11, boolean z10, boolean z11) {
            return new C4567c(i10, i11, z10, z11);
        }

        abstract int a();

        abstract int b();

        abstract boolean c();

        abstract boolean d();
    }

    G1(Context context, String str, q qVar, InterfaceC4570d interfaceC4570d) throws CameraUnavailableException {
        this.f48119n = false;
        this.f48120o = false;
        this.f48121p = false;
        this.f48122q = false;
        this.f48123r = false;
        this.f48124s = false;
        String str2 = (String) h.g(str);
        this.f48114i = str2;
        this.f48115j = (InterfaceC4570d) h.g(interfaceC4570d);
        this.f48117l = new f();
        this.f48127v = C4581g1.c(context);
        try {
            k kVarC = qVar.c(str2);
            this.f48116k = kVarC;
            Integer num = (Integer) kVarC.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f48118m = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) kVarC.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 3) {
                        this.f48119n = true;
                    } else if (i10 == 6) {
                        this.f48120o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i10 == 16) {
                        this.f48123r = true;
                    }
                }
            }
            C4584h1 c4584h1 = new C4584h1(this.f48116k);
            this.f48130y = c4584h1;
            k();
            if (this.f48123r) {
                n();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f48121p = zHasSystemFeature;
            if (zHasSystemFeature) {
                h();
            }
            if (c4584h1.d()) {
                g();
            }
            if (J()) {
                m();
            }
            boolean zH = E1.h(this.f48116k);
            this.f48122q = zH;
            if (zH) {
                j();
            }
            boolean zA = W1.a(this.f48116k);
            this.f48124s = zA;
            if (zA) {
                i();
            }
            l();
            b();
        } catch (CameraAccessExceptionCompat e10) {
            throw Q0.a(e10);
        }
    }

    private List<t0> B(b bVar) {
        if (this.f48110e.containsKey(bVar)) {
            return this.f48110e.get(bVar);
        }
        List<t0> arrayList = new ArrayList<>();
        if (bVar.d()) {
            if (bVar.a() == 0) {
                arrayList.addAll(this.f48112g);
            }
        } else if (bVar.b() == 8) {
            int iA = bVar.a();
            if (iA == 1) {
                arrayList = this.f48108c;
            } else if (iA != 2) {
                arrayList.addAll(bVar.c() ? this.f48109d : this.f48106a);
            } else {
                arrayList.addAll(this.f48107b);
                arrayList.addAll(this.f48106a);
            }
        } else if (bVar.b() == 10 && bVar.a() == 0) {
            arrayList.addAll(this.f48111f);
        }
        this.f48110e.put(bVar, arrayList);
        return arrayList;
    }

    private Pair<List<u0>, Integer> C(int i10, List<AbstractC2272a> list, List<Size> list2, List<D<?>> list3, List<Integer> list4, int i11, Map<Integer, AbstractC2272a> map, Map<Integer, D<?>> map2) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC2272a abstractC2272a : list) {
            arrayList.add(abstractC2272a.g());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), abstractC2272a);
            }
        }
        for (int i12 = 0; i12 < list2.size(); i12++) {
            Size size = list2.get(i12);
            D<?> d10 = list3.get(list4.get(i12).intValue());
            int iN = d10.n();
            arrayList.add(u0.h(i10, iN, size, F(iN)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), d10);
            }
            i11 = E(i11, d10.n(), size);
        }
        return new Pair<>(arrayList, Integer.valueOf(i11));
    }

    private Range<Integer> D(List<AbstractC2272a> list, List<D<?>> list2, List<Integer> list3) {
        Iterator<AbstractC2272a> it = list.iterator();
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

    private int E(int i10, int i11, Size size) {
        return Math.min(i10, q(this.f48116k, i11, size));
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
            for (D<?> d10 : list) {
                if (iIntValue == d10.D(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(d10)));
                }
            }
        }
        return arrayList;
    }

    private static boolean I(List<AbstractC2272a> list, Map<D<?>, List<Size>> map) {
        Iterator<AbstractC2272a> it = list.iterator();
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
        int[] iArrB = this.f48116k.b().b();
        if (iArrB == null) {
            return false;
        }
        for (int i10 : iArrB) {
            if (i10 == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean K(b bVar, List<AbstractC2272a> list, Map<D<?>, List<Size>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC2272a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().g());
        }
        d dVar = new d();
        for (D<?> d10 : map.keySet()) {
            List<Size> list2 = map.get(d10);
            h.b((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + d10 + ".");
            Size size = (Size) Collections.min(list2, dVar);
            int iN = d10.n();
            arrayList.add(u0.h(bVar.a(), iN, size, F(iN)));
        }
        return c(bVar, arrayList);
    }

    private void L() {
        this.f48127v.g();
        if (this.f48125t == null) {
            l();
        } else {
            this.f48125t = v0.a(this.f48125t.b(), this.f48125t.j(), this.f48127v.f(), this.f48125t.h(), this.f48125t.f(), this.f48125t.d(), this.f48125t.l());
        }
    }

    private void N(Map<Integer, Size> map, int i10) {
        Size sizeR = r(this.f48116k.b().d(), i10, true);
        if (sizeR != null) {
            map.put(Integer.valueOf(i10), sizeR);
        }
    }

    private void O(Map<Integer, Size> map, Size size, int i10) {
        if (this.f48121p) {
            Size sizeR = r(this.f48116k.b().d(), i10, false);
            Integer numValueOf = Integer.valueOf(i10);
            if (sizeR != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeR), new d());
            }
            map.put(numValueOf, size);
        }
    }

    private void P(Map<Integer, Size> map, int i10) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f48123r || (streamConfigurationMap = (StreamConfigurationMap) this.f48116k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i10), r(streamConfigurationMap, i10, true));
    }

    private static Range<Integer> d(Range<Integer> range, Range<Integer> range2, Range<Integer> range3) {
        double dV = v(range2.intersect(range));
        double dV2 = v(range3.intersect(range));
        double dV3 = dV2 / ((double) v(range3));
        double dV4 = dV / ((double) v(range2));
        return (dV2 <= dV ? dV2 != dV ? dV4 >= 0.5d || dV3 <= dV4 : dV3 <= dV4 && (dV3 != dV4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dV3 < 0.5d && dV3 < dV4) ? range2 : range3;
    }

    private b e(int i10, Map<D<?>, C5151x> map, boolean z10, boolean z11) {
        int iZ = z(map);
        if (i10 != 0 && z11) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.f48114i, A.a(i10)));
        }
        if (i10 == 0 || iZ != 10) {
            return b.e(i10, iZ, z10, z11);
        }
        throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f48114i, A.a(i10)));
    }

    private Map<D<?>, List<Size>> f(Map<D<?>, List<Size>> map, b bVar, Range<Integer> range) {
        HashMap map2 = new HashMap();
        for (D<?> d10 : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            for (Size size : map.get(d10)) {
                int iN = d10.n();
                u0.a aVarC = u0.h(bVar.a(), iN, size, F(iN)).c();
                int iQ = range != null ? q(this.f48116k, iN, size) : Integer.MAX_VALUE;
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
            map2.put(d10, arrayList);
        }
        return map2;
    }

    private void g() {
        this.f48111f.addAll(C4613r1.b());
    }

    private void h() {
        this.f48108c.addAll(C4613r1.d());
    }

    private void i() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f48109d.addAll(C4613r1.i());
        }
    }

    private void j() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f48113h.addAll(C4613r1.k());
        }
    }

    private void k() {
        this.f48106a.addAll(C4613r1.a(this.f48118m, this.f48119n, this.f48120o));
        this.f48106a.addAll(this.f48117l.a(this.f48114i));
    }

    private void l() {
        this.f48125t = v0.a(c.f1969c, new HashMap(), this.f48127v.f(), new HashMap(), w(), new HashMap(), new HashMap());
    }

    private void m() {
        this.f48112g.addAll(C4613r1.l());
    }

    private void n() {
        this.f48107b.addAll(C4613r1.m());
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
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / list.get(0).size();
        int i11 = size;
        for (int i12 = 0; i12 < list.size(); i12++) {
            List<Size> list2 = list.get(i12);
            for (int i13 = 0; i13 < size; i13++) {
                ((List) arrayList.get(i13)).add(list2.get((i13 % i11) / size2));
            }
            if (i12 < list.size() - 1) {
                i11 = size2;
                size2 /= list.get(i12 + 1).size();
            }
        }
        return arrayList;
    }

    private Range<Integer> p(Range<Integer> range, int i10) {
        if (range != null) {
            Range<Integer> rangeD = androidx.camera.core.impl.x.f16918a;
            if (!range.equals(rangeD)) {
                Range<Integer>[] rangeArr = (Range[]) this.f48116k.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                if (rangeArr == null) {
                    return rangeD;
                }
                Range<T> range2 = new Range<>(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i10)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i10)));
                int iV = 0;
                for (Range<Integer> range3 : rangeArr) {
                    if (i10 >= ((Integer) range3.getLower()).intValue()) {
                        if (rangeD.equals(androidx.camera.core.impl.x.f16918a)) {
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
        return androidx.camera.core.impl.x.f16918a;
    }

    static int q(k kVar, int i10, Size size) {
        try {
            return (int) (1.0E9d / ((StreamConfigurationMap) kVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i10, size));
        } catch (Exception unused) {
            return 0;
        }
    }

    private Size r(StreamConfigurationMap streamConfigurationMap, int i10, boolean z10) {
        Size[] sizeArrA;
        Size[] outputSizes = i10 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i10);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        d dVar = new d();
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), dVar);
        Size size2 = c.f1967a;
        if (z10 && (sizeArrA = a.a(streamConfigurationMap, i10)) != null && sizeArrA.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrA), dVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), dVar);
    }

    private int s(List<AbstractC2272a> list) {
        int iE = Integer.MAX_VALUE;
        for (AbstractC2272a abstractC2272a : list) {
            iE = E(iE, abstractC2272a.d(), abstractC2272a.f());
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
            int i10 = Integer.parseInt(this.f48114i);
            CamcorderProfile camcorderProfileA = this.f48115j.b(i10, 1) ? this.f48115j.a(i10, 1) : null;
            return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : x(i10);
        } catch (NumberFormatException unused) {
            return y();
        }
    }

    private Size x(int i10) {
        CamcorderProfile camcorderProfileA;
        Size size = c.f1970d;
        if (this.f48115j.b(i10, 10)) {
            camcorderProfileA = this.f48115j.a(i10, 10);
        } else if (this.f48115j.b(i10, 8)) {
            camcorderProfileA = this.f48115j.a(i10, 8);
        } else if (this.f48115j.b(i10, 12)) {
            camcorderProfileA = this.f48115j.a(i10, 12);
        } else if (this.f48115j.b(i10, 6)) {
            camcorderProfileA = this.f48115j.a(i10, 6);
        } else if (this.f48115j.b(i10, 5)) {
            camcorderProfileA = this.f48115j.a(i10, 5);
        } else {
            camcorderProfileA = this.f48115j.b(i10, 4) ? this.f48115j.a(i10, 4) : null;
        }
        return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : size;
    }

    private Size y() {
        Size[] outputSizes = this.f48116k.b().d().getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return c.f1970d;
        }
        Arrays.sort(outputSizes, new d(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = c.f1972f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return c.f1970d;
    }

    private static int z(Map<D<?>, C5151x> map) {
        Iterator<C5151x> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    Pair<Map<D<?>, androidx.camera.core.impl.x>, Map<AbstractC2272a, androidx.camera.core.impl.x>> A(int i10, List<AbstractC2272a> list, Map<D<?>, List<Size>> map, boolean z10, boolean z11) {
        int i11;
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
        boolean z12;
        L();
        ArrayList arrayList = new ArrayList(map.keySet());
        List<Integer> listH = H(arrayList);
        Map<D<?>, C5151x> mapG = this.f48130y.g(list, arrayList, listH);
        b bVarE = e(i10, mapG, z10, I(list, map));
        boolean zK = K(bVarE, list, map);
        String str3 = " New configs: ";
        String str4 = "No supported surface combination is found for camera device - Id : ";
        if (!zK) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f48114i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList);
        }
        Range<Integer> rangeD = D(list, arrayList, listH);
        Map<D<?>, List<Size>> mapF = f(map, bVarE, rangeD);
        ArrayList arrayList2 = new ArrayList();
        Iterator<Integer> it = listH.iterator();
        while (it.hasNext()) {
            D<?> d10 = arrayList.get(it.next().intValue());
            arrayList2.add(a(mapF.get(d10), d10.n()));
            mapF = mapF;
        }
        List<List<Size>> listO = o(arrayList2);
        HashMap map8 = new HashMap();
        HashMap map9 = new HashMap();
        HashMap map10 = new HashMap();
        HashMap map11 = new HashMap();
        boolean zD = E1.d(list, arrayList);
        int iS = s(list);
        if (!this.f48122q || zD) {
            i11 = iS;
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
                    i11 = iS;
                    map2 = map10;
                    map3 = map12;
                    z12 = zK;
                    map4 = map9;
                    break;
                }
                z12 = zK;
                map4 = map9;
                Pair<List<u0>, Integer> pairC = C(i10, list, it2.next(), arrayList, listH, iS, map10, map11);
                HashMap map13 = map11;
                i11 = iS;
                map2 = map10;
                map3 = map13;
                listT = t(bVarE, (List) pairC.first);
                if (listT != null && !E1.a(map2, map3, listT)) {
                    listT = null;
                }
                if (listT != null) {
                    if (E1.c(this.f48116k, listT)) {
                        break;
                    }
                    listT = null;
                }
                map2.clear();
                map3.clear();
                map10 = map2;
                iS = i11;
                map11 = map3;
                map9 = map4;
                zK = z12;
            }
            if (listT == null && !z12) {
                throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f48114i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList);
            }
            list2 = listT;
        }
        Iterator<List<Size>> it3 = listO.iterator();
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MAX_VALUE;
        boolean z13 = false;
        boolean z14 = false;
        List<Size> list6 = null;
        List<Size> list7 = null;
        while (true) {
            if (it3.hasNext()) {
                List<Size> next = it3.next();
                HashMap map14 = map2;
                int i15 = i11;
                str = str3;
                map5 = map3;
                int i16 = i13;
                list3 = list2;
                int i17 = i12;
                str2 = str4;
                map6 = map14;
                Pair<List<u0>, Integer> pairC2 = C(i10, list, next, arrayList, listH, i15, null, null);
                List<u0> list8 = (List) pairC2.first;
                int iIntValue = ((Integer) pairC2.second).intValue();
                boolean z15 = rangeD == null || i15 <= iIntValue || iIntValue >= ((Integer) rangeD.getLower()).intValue();
                if (!z13 && c(bVarE, list8)) {
                    if (i16 == i17 || i16 < iIntValue) {
                        list6 = next;
                        i16 = iIntValue;
                    }
                    if (z15) {
                        if (z14) {
                            list4 = next;
                            i13 = iIntValue;
                        } else {
                            list6 = next;
                            i16 = iIntValue;
                            z13 = true;
                        }
                    }
                }
                if (list3 == null || z14 || t(bVarE, list8) == null) {
                    i14 = i14;
                } else {
                    int i18 = i14;
                    if (i18 != i17 && i18 >= iIntValue) {
                        i14 = i18;
                    } else {
                        list7 = next;
                        i14 = iIntValue;
                    }
                    if (!z15) {
                        continue;
                    } else {
                        if (z13) {
                            i14 = iIntValue;
                            list4 = list6;
                            list5 = next;
                            i13 = i16;
                            break;
                        }
                        list7 = next;
                        i14 = iIntValue;
                        z14 = true;
                    }
                }
                i11 = i15;
                i12 = i17;
                i13 = i16;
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
            throw new IllegalArgumentException(str2 + this.f48114i + " and Hardware level: " + this.f48118m + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + str + arrayList);
        }
        Range<Integer> rangeP = rangeD != null ? p(rangeD, i13) : null;
        for (D<?> d11 : arrayList) {
            androidx.camera.core.impl.x.a aVarF = androidx.camera.core.impl.x.a(list4.get(listH.indexOf(Integer.valueOf(arrayList.indexOf(d11))))).b((C5151x) h.g(mapG.get(d11))).d(E1.e(d11)).f(z11);
            if (rangeP != null) {
                aVarF.c(rangeP);
            }
            map4.put(d11, aVarF.a());
        }
        if (list3 == null || i13 != i14 || list4.size() != list5.size()) {
            map7 = map8;
            break;
        }
        int i19 = 0;
        while (true) {
            if (i19 >= list4.size()) {
                map7 = map8;
                if (!E1.k(this.f48116k, list, map4, map7)) {
                    E1.l(map4, map7, map6, map5, list3);
                    break;
                }
                break;
            }
            if (!list4.get(i19).equals(list5.get(i19))) {
                map7 = map8;
                break;
            }
            i19++;
        }
        return new Pair<>(map4, map7);
    }

    v0 F(int i10) {
        if (!this.f48126u.contains(Integer.valueOf(i10))) {
            O(this.f48125t.j(), c.f1971e, i10);
            O(this.f48125t.h(), c.f1973g, i10);
            N(this.f48125t.d(), i10);
            P(this.f48125t.l(), i10);
            this.f48126u.add(Integer.valueOf(i10));
        }
        return this.f48125t;
    }

    u0 M(int i10, int i11, Size size) {
        return u0.h(i10, i11, size, F(i11));
    }

    List<Size> a(List<Size> list, int i10) {
        Rational rational;
        int iA = this.f48128w.a(this.f48114i, this.f48116k);
        if (iA == 0) {
            rational = p313y.a.f60726a;
        } else if (iA == 1) {
            rational = p313y.a.f60728c;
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
                if (p313y.a.a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.f48129x.a(u0.e(i10), list);
    }

    boolean c(b bVar, List<u0> list) {
        Iterator<t0> it = B(bVar).iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 = it.next().d(list) != null;
            if (z10) {
                break;
            }
        }
        return z10;
    }

    List<u0> t(b bVar, List<u0> list) {
        if (!E1.n(bVar)) {
            return null;
        }
        Iterator<t0> it = this.f48113h.iterator();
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
