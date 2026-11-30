package com.adobe.marketing.mobile.places;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class m extends h {
    private final String j;
    private final long k;
    private final h l;

    m(h hVar, String str, long j) {
        super(hVar);
        this.l = hVar;
        this.j = str;
        this.k = j;
    }

    String l() {
        String str = this.j;
        str.getClass();
        if (str.equals("exit")) {
            return "location.exit";
        }
        return !str.equals("entry") ? "" : "location.entry";
    }

    String m() {
        return this.j;
    }

    h n() {
        return this.l;
    }

    Map<String, Object> o() {
        HashMap map = new HashMap();
        map.put("triggeringregion", this.l.k());
        map.put("regioneventtype", m());
        map.put("timestamp", Long.valueOf(p()));
        return map;
    }

    long p() {
        return this.k;
    }
}
