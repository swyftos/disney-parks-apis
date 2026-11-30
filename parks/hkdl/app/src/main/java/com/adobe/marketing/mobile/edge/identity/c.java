package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class c {
    static String a(Event event) {
        String strQ = td.b.q(event.o(), "advertisingidentifier", null);
        return (strQ == null || "00000000-0000-0000-0000-000000000000".equals(strQ)) ? "" : strQ;
    }

    static b b(Map<String, Object> map) {
        String strQ = td.b.q(map, "mid", null);
        if (strQ == null) {
            return null;
        }
        return new b(strQ);
    }

    static String c(Map<String, Object> map) {
        return td.b.q(map, "experienceCloud.org", null);
    }

    static boolean d(Event event) {
        return event.o().containsKey("advertisingidentifier");
    }

    static boolean e(Event event) {
        return event != null && td.b.l(event.o(), "urlvariables", false);
    }

    static boolean f(String str, Event event) {
        if (td.m.a(str) || event == null) {
            return false;
        }
        return str.equals(td.b.q(event.o(), "stateowner", ""));
    }
}
