package com.disney.wdpro.itinerary_cache.model.util;

import com.google.common.collect.x;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class l {
    public static /* synthetic */ uw.f a(uw.a aVar, String str) {
        return new uw.f(aVar, str);
    }

    public static List<uw.f> b(List<String> list, final uw.a aVar) {
        return x.m(list).r(new com.google.common.base.h() { // from class: com.disney.wdpro.itinerary_cache.model.util.k
            public final Object apply(Object obj) {
                return l.a(aVar, (String) obj);
            }
        }).o();
    }
}
