package p196p;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p261u.C5151x;

/* JADX INFO: compiled from: DynamicRangeConversions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Long, C5151x> f49805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<C5151x, List<Long>> f49806b;

    static {
        HashMap map = new HashMap();
        f49805a = map;
        HashMap map2 = new HashMap();
        f49806b = map2;
        C5151x c5151x = C5151x.f54835d;
        map.put(1L, c5151x);
        map2.put(c5151x, Collections.singletonList(1L));
        map.put(2L, C5151x.f54837f);
        map2.put((C5151x) map.get(2L), Collections.singletonList(2L));
        C5151x c5151x2 = C5151x.f54838g;
        map.put(4L, c5151x2);
        map2.put(c5151x2, Collections.singletonList(4L));
        C5151x c5151x3 = C5151x.f54839h;
        map.put(8L, c5151x3);
        map2.put(c5151x3, Collections.singletonList(8L));
        List<Long> listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator<Long> it = listAsList.iterator();
        while (it.hasNext()) {
            f49805a.put(it.next(), C5151x.f54840i);
        }
        f49806b.put(C5151x.f54840i, listAsList);
        List<Long> listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator<Long> it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f49805a.put(it2.next(), C5151x.f54841j);
        }
        f49806b.put(C5151x.f54841j, listAsList2);
    }

    public static Long a(C5151x c5151x, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = f49806b.get(c5151x);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l10 : list) {
            if (supportedProfiles.contains(l10)) {
                return l10;
            }
        }
        return null;
    }

    public static C5151x b(long j10) {
        return f49805a.get(Long.valueOf(j10));
    }
}
