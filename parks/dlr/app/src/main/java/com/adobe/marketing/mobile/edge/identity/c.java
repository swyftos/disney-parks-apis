package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
final class c {
    static String a(Event event) {
        String strQ = ae.b.q(event.o(), "advertisingidentifier", null);
        return (strQ == null || "00000000-0000-0000-0000-000000000000".equals(strQ)) ? "" : strQ;
    }

    static b b(Map<String, Object> map) {
        String strQ = ae.b.q(map, "mid", null);
        if (strQ == null) {
            return null;
        }
        return new b(strQ);
    }

    static String c(Map<String, Object> map) {
        return ae.b.q(map, "experienceCloud.org", null);
    }

    static boolean d(Event event) {
        return event.o().containsKey("advertisingidentifier");
    }

    static boolean e(Event event) {
        return event != null && ae.b.l(event.o(), "urlvariables", false);
    }

    static boolean f(String str, Event event) {
        if (ae.m.a(str) || event == null) {
            return false;
        }
        return str.equals(ae.b.q(event.o(), "stateowner", ""));
    }
}
