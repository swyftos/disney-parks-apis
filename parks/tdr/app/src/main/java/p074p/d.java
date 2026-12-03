package p074p;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p098u.C1402x;

/* JADX INFO: compiled from: DynamicRangeConversions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Long, C1402x> f19254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<C1402x, List<Long>> f19255b;

    static {
        HashMap map = new HashMap();
        f19254a = map;
        HashMap map2 = new HashMap();
        f19255b = map2;
        C1402x c1402x = C1402x.f20154d;
        map.put(1L, c1402x);
        map2.put(c1402x, Collections.singletonList(1L));
        map.put(2L, C1402x.f20156f);
        map2.put((C1402x) map.get(2L), Collections.singletonList(2L));
        C1402x c1402x2 = C1402x.f20157g;
        map.put(4L, c1402x2);
        map2.put(c1402x2, Collections.singletonList(4L));
        C1402x c1402x3 = C1402x.f20158h;
        map.put(8L, c1402x3);
        map2.put(c1402x3, Collections.singletonList(8L));
        List<Long> listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator<Long> it = listAsList.iterator();
        while (it.hasNext()) {
            f19254a.put(it.next(), C1402x.f20159i);
        }
        f19255b.put(C1402x.f20159i, listAsList);
        List<Long> listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator<Long> it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f19254a.put(it2.next(), C1402x.f20160j);
        }
        f19255b.put(C1402x.f20160j, listAsList2);
    }

    public static Long a(C1402x c1402x, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = f19255b.get(c1402x);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l5 : list) {
            if (supportedProfiles.contains(l5)) {
                return l5;
            }
        }
        return null;
    }

    public static C1402x b(long j5) {
        return f19254a.get(Long.valueOf(j5));
    }
}
