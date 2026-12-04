package p066n;

import K.g;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.impl.AbstractC0799a;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p061m.a;
import p062m0.h;
import p098u.O;
import p112x.u0;

/* JADX INFO: compiled from: StreamUseCaseUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class E1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k.a<Long> f18344a = k.a.a("camera2.streamSpec.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Long, Set<E.b>> f18345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Long, Set<E.b>> f18346c;

    static {
        HashMap map = new HashMap();
        f18345b = map;
        HashMap map2 = new HashMap();
        f18346c = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            E.b bVar = E.b.PREVIEW;
            hashSet.add(bVar);
            E.b bVar2 = E.b.METERING_REPEATING;
            hashSet.add(bVar2);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(bVar);
            hashSet2.add(bVar2);
            hashSet2.add(E.b.IMAGE_ANALYSIS);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            E.b bVar3 = E.b.IMAGE_CAPTURE;
            hashSet3.add(bVar3);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            E.b bVar4 = E.b.VIDEO_CAPTURE;
            hashSet4.add(bVar4);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(bVar);
            hashSet5.add(bVar3);
            hashSet5.add(bVar4);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(bVar);
            hashSet6.add(bVar4);
            map2.put(3L, hashSet6);
        }
    }

    public static boolean a(Map<Integer, AbstractC0799a> map, Map<Integer, D<?>> map2, List<u0> list) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            long jF = list.get(i5).f();
            if (map.containsKey(Integer.valueOf(i5))) {
                AbstractC0799a abstractC0799a = map.get(Integer.valueOf(i5));
                if (!g(abstractC0799a.b().size() == 1 ? abstractC0799a.b().get(0) : E.b.STREAM_SHARING, jF, abstractC0799a.b())) {
                    return false;
                }
            } else {
                if (!map2.containsKey(Integer.valueOf(i5))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                D<?> d5 = map2.get(Integer.valueOf(i5));
                if (!g(d5.P(), jF, d5.P() == E.b.STREAM_SHARING ? ((g) d5).Y() : Collections.EMPTY_LIST)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean b(Set<Long> set, Set<Long> set2) {
        Iterator<Long> it = set2.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(p070o.k kVar, List<u0> list) {
        long[] jArr;
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) kVar.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j5 : jArr) {
            hashSet.add(Long.valueOf(j5));
        }
        Iterator<u0> it = list.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(Long.valueOf(it.next().f()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(List<AbstractC0799a> list, List<D<?>> list2) {
        for (AbstractC0799a abstractC0799a : list) {
            if (j(abstractC0799a.e(), abstractC0799a.b().get(0))) {
                return true;
            }
        }
        for (D<?> d5 : list2) {
            if (j(d5, d5.P())) {
                return true;
            }
        }
        return false;
    }

    public static a e(D<?> d5) {
        s sVarB0 = s.b0();
        k.a<?> aVar = a.f18195K;
        if (d5.b(aVar)) {
            sVarB0.r(aVar, (Long) d5.a(aVar));
        }
        k.a<?> aVar2 = D.f7391D;
        if (d5.b(aVar2)) {
            sVarB0.r(aVar2, (Boolean) d5.a(aVar2));
        }
        k.a<?> aVar3 = o.f7504J;
        if (d5.b(aVar3)) {
            sVarB0.r(aVar3, (Integer) d5.a(aVar3));
        }
        k.a<?> aVar4 = p.f7518l;
        if (d5.b(aVar4)) {
            sVarB0.r(aVar4, (Integer) d5.a(aVar4));
        }
        return new a(sVarB0);
    }

    private static k f(k kVar, long j5) {
        k.a<Long> aVar = f18344a;
        if (kVar.b(aVar) && ((Long) kVar.a(aVar)).longValue() == j5) {
            return null;
        }
        s sVarC0 = s.c0(kVar);
        sVarC0.r(aVar, Long.valueOf(j5));
        return new a(sVarC0);
    }

    private static boolean g(E.b bVar, long j5, List<E.b> list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (bVar != E.b.STREAM_SHARING) {
            Map<Long, Set<E.b>> map = f18345b;
            return map.containsKey(Long.valueOf(j5)) && map.get(Long.valueOf(j5)).contains(bVar);
        }
        Map<Long, Set<E.b>> map2 = f18346c;
        if (!map2.containsKey(Long.valueOf(j5))) {
            return false;
        }
        Set<E.b> set = map2.get(Long.valueOf(j5));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator<E.b> it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(p070o.k kVar) {
        long[] jArr;
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) kVar.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    private static boolean i(List<AbstractC0799a> list, List<D<?>> list2, Set<Long> set) {
        boolean z4;
        boolean z5;
        HashSet hashSet = new HashSet();
        Iterator<AbstractC0799a> it = list.iterator();
        if (it.hasNext()) {
            AbstractC0799a next = it.next();
            k kVarE = next.e();
            k.a<Long> aVar = a.f18195K;
            if (kVarE.b(aVar) && ((Long) next.e().a(aVar)).longValue() != 0) {
                z4 = true;
                z5 = false;
            } else {
                z5 = true;
                z4 = false;
            }
        } else {
            z4 = false;
            z5 = false;
        }
        for (D<?> d5 : list2) {
            k.a<?> aVar2 = a.f18195K;
            if (d5.b(aVar2)) {
                Long l5 = (Long) d5.a(aVar2);
                if (l5.longValue() != 0) {
                    if (z5) {
                        o();
                    }
                    hashSet.add(l5);
                    z4 = true;
                } else if (z4) {
                    o();
                }
            } else if (z4) {
                o();
            }
            z5 = true;
        }
        return !z5 && b(set, hashSet);
    }

    private static boolean j(k kVar, E.b bVar) {
        if (((Boolean) kVar.g(D.f7391D, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        k.a<Integer> aVar = o.f7504J;
        return kVar.b(aVar) && T1.b(bVar, ((Integer) kVar.a(aVar)).intValue()) == 5;
    }

    public static boolean k(p070o.k kVar, List<AbstractC0799a> list, Map<D<?>, x> map, Map<AbstractC0799a, x> map2) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList<D<?>> arrayList = new ArrayList(map.keySet());
        Iterator<AbstractC0799a> it = list.iterator();
        while (it.hasNext()) {
            h.g(it.next().e());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            h.g(((x) h.g(map.get((D) it2.next()))).d());
        }
        long[] jArr = (long[]) kVar.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j5 : jArr) {
                hashSet.add(Long.valueOf(j5));
            }
            if (i(list, arrayList, hashSet)) {
                for (AbstractC0799a abstractC0799a : list) {
                    k kVarE = abstractC0799a.e();
                    k kVarF = f(kVarE, ((Long) kVarE.a(a.f18195K)).longValue());
                    if (kVarF != null) {
                        map2.put(abstractC0799a, abstractC0799a.i(kVarF));
                    }
                }
                for (D<?> d5 : arrayList) {
                    x xVar = map.get(d5);
                    k kVarD = xVar.d();
                    k kVarF2 = f(kVarD, ((Long) kVarD.a(a.f18195K)).longValue());
                    if (kVarF2 != null) {
                        map.put(d5, xVar.g().d(kVarF2).a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void l(Map<D<?>, x> map, Map<AbstractC0799a, x> map2, Map<Integer, AbstractC0799a> map3, Map<Integer, D<?>> map4, List<u0> list) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            long jF = list.get(i5).f();
            if (map3.containsKey(Integer.valueOf(i5))) {
                AbstractC0799a abstractC0799a = map3.get(Integer.valueOf(i5));
                k kVarF = f(abstractC0799a.e(), jF);
                if (kVarF != null) {
                    map2.put(abstractC0799a, abstractC0799a.i(kVarF));
                }
            } else {
                if (!map4.containsKey(Integer.valueOf(i5))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                D<?> d5 = map4.get(Integer.valueOf(i5));
                x xVar = map.get(d5);
                k kVarF2 = f(xVar.d(), jF);
                if (kVarF2 != null) {
                    map.put(d5, xVar.g().d(kVarF2).a());
                }
            }
        }
    }

    public static void m(Collection<w> collection, Collection<D<?>> collection2, Map<DeferrableSurface, Long> map) {
        ArrayList arrayList = new ArrayList(collection2);
        for (w wVar : collection) {
            k kVarF = wVar.f();
            k.a<Long> aVar = f18344a;
            if (kVarF.b(aVar) && wVar.o().size() != 1) {
                O.c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(wVar.o().size())));
                return;
            }
            if (wVar.f().b(aVar)) {
                int i5 = 0;
                for (w wVar2 : collection) {
                    if (((D) arrayList.get(i5)).P() == E.b.METERING_REPEATING) {
                        h.j(!wVar2.o().isEmpty(), "MeteringRepeating should contain a surface");
                        map.put(wVar2.o().get(0), 1L);
                    } else {
                        k kVarF2 = wVar2.f();
                        k.a<Long> aVar2 = f18344a;
                        if (kVarF2.b(aVar2) && !wVar2.o().isEmpty()) {
                            map.put(wVar2.o().get(0), (Long) wVar2.f().a(aVar2));
                        }
                    }
                    i5++;
                }
                return;
            }
        }
    }

    public static boolean n(G1.b bVar) {
        return bVar.a() == 0 && bVar.b() == 8;
    }

    private static void o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}
