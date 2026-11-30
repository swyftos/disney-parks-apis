package com.disney.wdpro.reservations_linking_ui.model.mapper;

import com.disney.wdpro.reservations_linking_ui.model.k;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes26.dex */
@Singleton
public class e {
    private static final String ADULT = "adult";
    private static final String CHILD = "child";
    private static final String INFANT = "infant";
    private static final String JUNIOR = "junior";
    private static final String SENIOR = "senior";

    @Inject
    public e() {
    }

    public k a(Map<String, Integer> map) {
        k kVar = new k();
        if (map != null) {
            kVar.b(map.containsKey(ADULT) ? map.get(ADULT).intValue() : 0);
            kVar.c(map.containsKey(CHILD) ? map.get(CHILD).intValue() : 0);
            kVar.d(map.containsKey(INFANT) ? map.get(INFANT).intValue() : 0);
            kVar.e(map.containsKey(JUNIOR) ? map.get(JUNIOR).intValue() : 0);
            kVar.f(map.containsKey(SENIOR) ? map.get(SENIOR).intValue() : 0);
        }
        return kVar;
    }
}
