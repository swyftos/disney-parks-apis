package p066n;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import androidx.camera.core.impl.AbstractC0799a;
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
import p062m0.h;
import p070o.k;
import p074p.d;
import p074p.g;
import p098u.C1402x;
import p098u.O;

/* JADX INFO: renamed from: n.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DynamicRangeResolver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1238h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f18757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f18758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f18759c;

    /* JADX INFO: renamed from: n.h1$a */
    /* JADX INFO: compiled from: DynamicRangeResolver.java */
    static final class a {
        static C1402x a(k kVar) {
            Long l5 = (Long) kVar.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l5 != null) {
                return d.b(l5.longValue());
            }
            return null;
        }
    }

    C1238h1(k kVar) {
        this.f18757a = kVar;
        this.f18758b = g.a(kVar);
        int[] iArr = (int[]) kVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z4 = false;
        if (iArr != null) {
            for (int i5 : iArr) {
                if (i5 == 18) {
                    z4 = true;
                    break;
                }
            }
        }
        this.f18759c = z4;
    }

    private static boolean a(C1402x c1402x, C1402x c1402x2) {
        h.j(c1402x2.e(), "Fully specified range is not actually fully specified.");
        if (c1402x.b() == 2 && c1402x2.b() == 1) {
            return false;
        }
        if (c1402x.b() == 2 || c1402x.b() == 0 || c1402x.b() == c1402x2.b()) {
            return c1402x.a() == 0 || c1402x.a() == c1402x2.a();
        }
        return false;
    }

    private static boolean b(C1402x c1402x, C1402x c1402x2, Set<C1402x> set) {
        if (set.contains(c1402x2)) {
            return a(c1402x, c1402x2);
        }
        O.a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", c1402x, c1402x2));
        return false;
    }

    private static C1402x c(C1402x c1402x, Collection<C1402x> collection, Set<C1402x> set) {
        if (c1402x.b() == 1) {
            return null;
        }
        for (C1402x c1402x2 : collection) {
            h.h(c1402x2, "Fully specified DynamicRange cannot be null.");
            int iB = c1402x2.b();
            h.j(c1402x2.e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iB != 1 && b(c1402x, c1402x2, set)) {
                return c1402x2;
            }
        }
        return null;
    }

    private static boolean e(C1402x c1402x) {
        return Objects.equals(c1402x, C1402x.f20153c);
    }

    private static boolean f(C1402x c1402x) {
        if (c1402x.b() == 2) {
            return true;
        }
        if (c1402x.b() == 0 || c1402x.a() != 0) {
            return c1402x.b() == 0 && c1402x.a() != 0;
        }
        return true;
    }

    private C1402x h(C1402x c1402x, Set<C1402x> set, Set<C1402x> set2, Set<C1402x> set3, String str) {
        C1402x c1402xA;
        if (c1402x.e()) {
            if (set.contains(c1402x)) {
                return c1402x;
            }
            return null;
        }
        int iB = c1402x.b();
        int iA = c1402x.a();
        if (iB == 1 && iA == 0) {
            C1402x c1402x2 = C1402x.f20154d;
            if (set.contains(c1402x2)) {
                return c1402x2;
            }
            return null;
        }
        C1402x c1402xC = c(c1402x, set2, set);
        if (c1402xC != null) {
            O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, c1402x, c1402xC));
            return c1402xC;
        }
        C1402x c1402xC2 = c(c1402x, set3, set);
        if (c1402xC2 != null) {
            O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, c1402x, c1402xC2));
            return c1402xC2;
        }
        C1402x c1402x3 = C1402x.f20154d;
        if (b(c1402x, c1402x3, set)) {
            O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, c1402x, c1402x3));
            return c1402x3;
        }
        if (iB == 2 && (iA == 10 || iA == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                c1402xA = a.a(this.f18757a);
                if (c1402xA != null) {
                    linkedHashSet.add(c1402xA);
                }
            } else {
                c1402xA = null;
            }
            linkedHashSet.add(C1402x.f20156f);
            C1402x c1402xC3 = c(c1402x, linkedHashSet, set);
            if (c1402xC3 != null) {
                O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, c1402xC3.equals(c1402xA) ? "recommended" : "required", c1402x, c1402xC3));
                return c1402xC3;
            }
        }
        for (C1402x c1402x4 : set) {
            h.j(c1402x4.e(), "Candidate dynamic range must be fully specified.");
            if (!c1402x4.equals(C1402x.f20154d) && a(c1402x, c1402x4)) {
                O.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, c1402x, c1402x4));
                return c1402x4;
            }
        }
        return null;
    }

    private C1402x i(Set<C1402x> set, Set<C1402x> set2, Set<C1402x> set3, D<?> d5, Set<C1402x> set4) {
        C1402x c1402xI = d5.I();
        C1402x c1402xH = h(c1402xI, set4, set2, set3, d5.R());
        if (c1402xH == null) {
            throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", d5.R(), c1402xI, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
        }
        j(set4, c1402xH, this.f18758b);
        return c1402xH;
    }

    private static void j(Set<C1402x> set, C1402x c1402x, g gVar) {
        h.j(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set<C1402x> setB = gVar.b(c1402x);
        if (setB.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setB);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", c1402x, TextUtils.join("\n  ", setB), TextUtils.join("\n  ", hashSet)));
        }
    }

    boolean d() {
        return this.f18759c;
    }

    Map<D<?>, C1402x> g(List<AbstractC0799a> list, List<D<?>> list2, List<Integer> list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<AbstractC0799a> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().c());
        }
        Set<C1402x> setC = this.f18758b.c();
        HashSet hashSet = new HashSet(setC);
        Iterator<C1402x> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            j(hashSet, it2.next(), this.f18758b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Integer> it3 = list3.iterator();
        while (it3.hasNext()) {
            D<?> d5 = list2.get(it3.next().intValue());
            C1402x c1402xI = d5.I();
            if (e(c1402xI)) {
                arrayList3.add(d5);
            } else if (f(c1402xI)) {
                arrayList2.add(d5);
            } else {
                arrayList.add(d5);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<D<?>> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (D<?> d6 : arrayList4) {
            C1238h1 c1238h1 = this;
            C1402x c1402xI2 = c1238h1.i(setC, linkedHashSet, linkedHashSet2, d6, hashSet);
            map.put(d6, c1402xI2);
            if (!linkedHashSet.contains(c1402xI2)) {
                linkedHashSet2.add(c1402xI2);
            }
            this = c1238h1;
        }
        return map;
    }
}
