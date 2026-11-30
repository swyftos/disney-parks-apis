package com.adobe.marketing.mobile.edge.consent;

import ed.t;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class h {
    static Map<String, Object> a(Map<String, Object> map) {
        try {
            return td.e.b(map);
        } catch (td.a e) {
            t.a("Consent", "Utils", "Unable to deep copy map. CloneFailedException: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static Map<String, Object> b(Map<String, Object> map, Map<String, Object> map2) {
        Map<String, Object> mapA = a(map);
        return mapA != null ? mapA : map2;
    }
}
