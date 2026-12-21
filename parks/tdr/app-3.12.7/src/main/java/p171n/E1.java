package p171n;

import K.g;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.impl.AbstractC2272a;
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
import p146l0.h;
import p158m.a;
import p261u.O;
import p300x.u0;

/* JADX INFO: compiled from: StreamUseCaseUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class E1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k.a<Long> f48092a = k.a.a("camera2.streamSpec.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Long, Set<E.b>> f48093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Long, Set<E.b>> f48094c;

    static {
        HashMap map = new HashMap();
        f48093b = map;
        HashMap map2 = new HashMap();
        f48094c = map2;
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

    public static boolean a(Map<Integer, AbstractC2272a> map, Map<Integer, D<?>> map2, List<u0> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long jF = list.get(i10).f();
            if (map.containsKey(Integer.valueOf(i10))) {
                AbstractC2272a abstractC2272a = map.get(Integer.valueOf(i10));
                if (!g(abstractC2272a.b().size() == 1 ? abstractC2272a.b().get(0) : E.b.STREAM_SHARING, jF, abstractC2272a.b())) {
                    return false;
                }
            } else {
                if (!map2.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                D<?> d10 = map2.get(Integer.valueOf(i10));
                if (!g(d10.P(), jF, d10.P() == E.b.STREAM_SHARING ? ((g) d10).Y() : Collections.EMPTY_LIST)) {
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

    public static boolean c(p183o.k kVar, List<u0> list) {
        long[] jArr;
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) kVar.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j10 : jArr) {
            hashSet.add(Long.valueOf(j10));
        }
        Iterator<u0> it = list.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(Long.valueOf(it.next().f()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(List<AbstractC2272a> list, List<D<?>> list2) {
        for (AbstractC2272a abstractC2272a : list) {
            if (j(abstractC2272a.e(), abstractC2272a.b().get(0))) {
                return true;
            }
        }
        for (D<?> d10 : list2) {
            if (j(d10, d10.P())) {
                return true;
            }
        }
        return false;
    }

    public static a e(D<?> d10) {
        s sVarB0 = s.b0();
        k.a<?> aVar = a.f47660K;
        if (d10.b(aVar)) {
            sVarB0.r(aVar, (Long) d10.a(aVar));
        }
        k.a<?> aVar2 = D.f16743D;
        if (d10.b(aVar2)) {
            sVarB0.r(aVar2, (Boolean) d10.a(aVar2));
        }
        k.a<?> aVar3 = o.f16856J;
        if (d10.b(aVar3)) {
            sVarB0.r(aVar3, (Integer) d10.a(aVar3));
        }
        k.a<?> aVar4 = p.f16870l;
        if (d10.b(aVar4)) {
            sVarB0.r(aVar4, (Integer) d10.a(aVar4));
        }
        return new a(sVarB0);
    }

    private static k f(k kVar, long j10) {
        k.a<Long> aVar = f48092a;
        if (kVar.b(aVar) && ((Long) kVar.a(aVar)).longValue() == j10) {
            return null;
        }
        s sVarC0 = s.c0(kVar);
        sVarC0.r(aVar, Long.valueOf(j10));
        return new a(sVarC0);
    }

    private static boolean g(E.b bVar, long j10, List<E.b> list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (bVar != E.b.STREAM_SHARING) {
            Map<Long, Set<E.b>> map = f48093b;
            return map.containsKey(Long.valueOf(j10)) && map.get(Long.valueOf(j10)).contains(bVar);
        }
        Map<Long, Set<E.b>> map2 = f48094c;
        if (!map2.containsKey(Long.valueOf(j10))) {
            return false;
        }
        Set<E.b> set = map2.get(Long.valueOf(j10));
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

    public static boolean h(p183o.k kVar) {
        long[] jArr;
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) kVar.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    private static boolean i(List<AbstractC2272a> list, List<D<?>> list2, Set<Long> set) {
        boolean z10;
        boolean z11;
        HashSet hashSet = new HashSet();
        Iterator<AbstractC2272a> it = list.iterator();
        if (it.hasNext()) {
            AbstractC2272a next = it.next();
            k kVarE = next.e();
            k.a<Long> aVar = a.f47660K;
            if (kVarE.b(aVar) && ((Long) next.e().a(aVar)).longValue() != 0) {
                z10 = true;
                z11 = false;
            } else {
                z11 = true;
                z10 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        for (D<?> d10 : list2) {
            k.a<?> aVar2 = a.f47660K;
            if (d10.b(aVar2)) {
                Long l10 = (Long) d10.a(aVar2);
                if (l10.longValue() != 0) {
                    if (z11) {
                        o();
                    }
                    hashSet.add(l10);
                    z10 = true;
                } else if (z10) {
                    o();
                }
            } else if (z10) {
                o();
            }
            z11 = true;
        }
        return !z11 && b(set, hashSet);
    }

    private static boolean j(k kVar, E.b bVar) {
        if (((Boolean) kVar.g(D.f16743D, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        k.a<Integer> aVar = o.f16856J;
        return kVar.b(aVar) && T1.b(bVar, ((Integer) kVar.a(aVar)).intValue()) == 5;
    }

    public static boolean k(p183o.k kVar, List<AbstractC2272a> list, Map<D<?>, x> map, Map<AbstractC2272a, x> map2) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList<D<?>> arrayList = new ArrayList(map.keySet());
        Iterator<AbstractC2272a> it = list.iterator();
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
            for (long j10 : jArr) {
                hashSet.add(Long.valueOf(j10));
            }
            if (i(list, arrayList, hashSet)) {
                for (AbstractC2272a abstractC2272a : list) {
                    k kVarE = abstractC2272a.e();
                    k kVarF = f(kVarE, ((Long) kVarE.a(a.f47660K)).longValue());
                    if (kVarF != null) {
                        map2.put(abstractC2272a, abstractC2272a.i(kVarF));
                    }
                }
                for (D<?> d10 : arrayList) {
                    x xVar = map.get(d10);
                    k kVarD = xVar.d();
                    k kVarF2 = f(kVarD, ((Long) kVarD.a(a.f47660K)).longValue());
                    if (kVarF2 != null) {
                        map.put(d10, xVar.g().d(kVarF2).a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void l(Map<D<?>, x> map, Map<AbstractC2272a, x> map2, Map<Integer, AbstractC2272a> map3, Map<Integer, D<?>> map4, List<u0> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long jF = list.get(i10).f();
            if (map3.containsKey(Integer.valueOf(i10))) {
                AbstractC2272a abstractC2272a = map3.get(Integer.valueOf(i10));
                k kVarF = f(abstractC2272a.e(), jF);
                if (kVarF != null) {
                    map2.put(abstractC2272a, abstractC2272a.i(kVarF));
                }
            } else {
                if (!map4.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                D<?> d10 = map4.get(Integer.valueOf(i10));
                x xVar = map.get(d10);
                k kVarF2 = f(xVar.d(), jF);
                if (kVarF2 != null) {
                    map.put(d10, xVar.g().d(kVarF2).a());
                }
            }
        }
    }

    public static void m(Collection<w> collection, Collection<D<?>> collection2, Map<DeferrableSurface, Long> map) {
        ArrayList arrayList = new ArrayList(collection2);
        for (w wVar : collection) {
            k kVarF = wVar.f();
            k.a<Long> aVar = f48092a;
            if (kVarF.b(aVar) && wVar.o().size() != 1) {
                O.c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(wVar.o().size())));
                return;
            }
            if (wVar.f().b(aVar)) {
                int i10 = 0;
                for (w wVar2 : collection) {
                    if (((D) arrayList.get(i10)).P() == E.b.METERING_REPEATING) {
                        h.j(!wVar2.o().isEmpty(), "MeteringRepeating should contain a surface");
                        map.put(wVar2.o().get(0), 1L);
                    } else {
                        k kVarF2 = wVar2.f();
                        k.a<Long> aVar2 = f48092a;
                        if (kVarF2.b(aVar2) && !wVar2.o().isEmpty()) {
                            map.put(wVar2.o().get(0), (Long) wVar2.f().a(aVar2));
                        }
                    }
                    i10++;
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
