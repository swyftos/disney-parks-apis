package com.adobe.marketing.mobile.edge.consent;

import java.util.Map;
import ld.t;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
final class h {
    static Map<String, Object> a(Map<String, Object> map) {
        try {
            return ae.e.b(map);
        } catch (ae.a e) {
            t.a("Consent", "Utils", "Unable to deep copy map. CloneFailedException: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static Map<String, Object> b(Map<String, Object> map, Map<String, Object> map2) {
        Map<String, Object> mapA = a(map);
        return mapA != null ? mapA : map2;
    }
}
