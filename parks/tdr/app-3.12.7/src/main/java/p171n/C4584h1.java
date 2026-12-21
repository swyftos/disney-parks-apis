package p171n;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import androidx.camera.core.impl.AbstractC2272a;
import androidx.camera.core.impl.D;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p146l0.h;
import p183o.k;
import p196p.d;
import p196p.g;
import p261u.C5151x;
import p261u.O;

/* JADX INFO: renamed from: n.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DynamicRangeResolver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C4584h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f48505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f48506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f48507c;

    /* JADX INFO: renamed from: n.h1$a */
    /* JADX INFO: compiled from: DynamicRangeResolver.java */
    static final class a {
        static C5151x a(k kVar) {
            Long l10 = (Long) kVar.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l10 != null) {
                return d.b(l10.longValue());
            }
            return null;
        }
    }

    C4584h1(k kVar) {
        this.f48505a = kVar;
        this.f48506b = g.a(kVar);
        int[] iArr = (int[]) kVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z10 = false;
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 18) {
                    z10 = true;
                    break;
                }
            }
        }
        this.f48507c = z10;
    }

    private static boolean a(C5151x c5151x, C5151x c5151x2) {
        h.j(c5151x2.e(), "Fully specified range is not actually fully specified.");
        if (c5151x.b() == 2 && c5151x2.b() == 1) {
            return false;
        }
        if (c5151x.b() == 2 || c5151x.b() == 0 || c5151x.b() == c5151x2.b()) {
            return c5151x.a() == 0 || c5151x.a() == c5151x2.a();
        }
        return false;
    }

    private static boolean b(C5151x c5151x, C5151x c5151x2, Set<C5151x> set) {
        if (set.contains(c5151x2)) {
            return a(c5151x, c5151x2);
        }
        O.a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", c5151x, c5151x2));
        return false;
    }

    private static C5151x c(C5151x c5151x, Collection<C5151x> collection, Set<C5151x> set) {
        if (c5151x.b() == 1) {
            return null;
        }
        for (C5151x c5151x2 : collection) {
            h.h(c5151x2, "Fully specified DynamicRange cannot be null.");
            int iB = c5151x2.b();
            h.j(c5151x2.e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iB != 1 && b(c5151x, c5151x2, set)) {
                return c5151x2;
            }
        }
        return null;
    }

    private static boolean e(C5151x c5151x) {
        return Objects.equals(c5151x, C5151x.f54834c);
    }

    private static boolean f(C5151x c5151x) {
        if (c5151x.b() == 2) {
            return true;
        }
        if (c5151x.b() == 0 || c5151x.a() != 0) {
            return c5151x.b() == 0 && c5151x.a() != 0;
        }
        return true;
    }

    private C5151x h(C5151x c5151x, Set<C5151x> set, Set<C5151x> set2, Set<C5151x> set3, String str) {
        C5151x c5151xA;
        if (c5151x.e()) {
            if (set.contains(c5151x)) {
                return c5151x;
            }
            return null;
        }
        int iB = c5151x.b();
        int iA = c5151x.a();
        if (iB == 1 && iA == 0) {
            C5151x c5151x2 = C5151x.f54835d;
            if (set.contains(c5151x2)) {
                return c5151x2;
            }
            return null;
        }
        C5151x c5151xC = c(c5151x, set2, set);
        if (c5151xC != null) {
            O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, c5151x, c5151xC));
            return c5151xC;
        }
        C5151x c5151xC2 = c(c5151x, set3, set);
        if (c5151xC2 != null) {
            O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, c5151x, c5151xC2));
            return c5151xC2;
        }
        C5151x c5151x3 = C5151x.f54835d;
        if (b(c5151x, c5151x3, set)) {
            O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, c5151x, c5151x3));
            return c5151x3;
        }
        if (iB == 2 && (iA == 10 || iA == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                c5151xA = a.a(this.f48505a);
                if (c5151xA != null) {
                    linkedHashSet.add(c5151xA);
                }
            } else {
                c5151xA = null;
            }
            linkedHashSet.add(C5151x.f54837f);
            C5151x c5151xC3 = c(c5151x, linkedHashSet, set);
            if (c5151xC3 != null) {
                O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, c5151xC3.equals(c5151xA) ? "recommended" : "required", c5151x, c5151xC3));
                return c5151xC3;
            }
        }
        for (C5151x c5151x4 : set) {
            h.j(c5151x4.e(), "Candidate dynamic range must be fully specified.");
            if (!c5151x4.equals(C5151x.f54835d) && a(c5151x, c5151x4)) {
                O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, c5151x, c5151x4));
                return c5151x4;
            }
        }
        return null;
    }

    private C5151x i(Set<C5151x> set, Set<C5151x> set2, Set<C5151x> set3, D<?> d10, Set<C5151x> set4) {
        C5151x c5151xI = d10.I();
        C5151x c5151xH = h(c5151xI, set4, set2, set3, d10.R());
        if (c5151xH == null) {
            throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", d10.R(), c5151xI, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
        }
        j(set4, c5151xH, this.f48506b);
        return c5151xH;
    }

    private static void j(Set<C5151x> set, C5151x c5151x, g gVar) {
        h.j(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set<C5151x> setB = gVar.b(c5151x);
        if (setB.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setB);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", c5151x, TextUtils.join("\n  ", setB), TextUtils.join("\n  ", hashSet)));
        }
    }

    boolean d() {
        return this.f48507c;
    }

    Map<D<?>, C5151x> g(List<AbstractC2272a> list, List<D<?>> list2, List<Integer> list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<AbstractC2272a> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().c());
        }
        Set<C5151x> setC = this.f48506b.c();
        HashSet hashSet = new HashSet(setC);
        Iterator<C5151x> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            j(hashSet, it2.next(), this.f48506b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Integer> it3 = list3.iterator();
        while (it3.hasNext()) {
            D<?> d10 = list2.get(it3.next().intValue());
            C5151x c5151xI = d10.I();
            if (e(c5151xI)) {
                arrayList3.add(d10);
            } else if (f(c5151xI)) {
                arrayList2.add(d10);
            } else {
                arrayList.add(d10);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<D<?>> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (D<?> d11 : arrayList4) {
            C4584h1 c4584h1 = this;
            C5151x c5151xI2 = c4584h1.i(setC, linkedHashSet, linkedHashSet2, d11, hashSet);
            map.put(d11, c5151xI2);
            if (!linkedHashSet.contains(c5151xI2)) {
                linkedHashSet2.add(c5151xI2);
            }
            this = c4584h1;
        }
        return map;
    }
}
