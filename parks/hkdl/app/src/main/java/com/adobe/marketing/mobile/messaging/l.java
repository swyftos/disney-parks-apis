package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import uc.LaunchRule;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class l {
    private static long a;

    class a extends HashMap<String, Object> {
        final /* synthetic */ AdobeError a;

        a(AdobeError adobeError) {
            this.a = adobeError;
            put("responseerror", adobeError.a());
        }
    }

    static Event a(Event event, AdobeError adobeError) {
        return new Event.Builder("Message propositions response", "com.adobe.eventType.messaging", "com.adobe.eventSource.responseContent").c(event).d(new a(adobeError)).a();
    }

    static String b() {
        File fileS;
        ed.j jVarE = ed.k0.f().e();
        if (jVarE == null || (fileS = jVarE.s()) == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fileS);
        String str = File.separator;
        sb2.append(str);
        sb2.append("messaging");
        sb2.append(str);
        sb2.append("images");
        return sb2.toString();
    }

    static String c(Event event) {
        if (event == null || event.o() == null) {
            return null;
        }
        return td.b.q(event.o(), "endingEventId", null);
    }

    private static ed.v d() {
        return ed.k0.f().d().a("com.adobe.messaging");
    }

    static List<d0> e(List<Map<String, Object>> list) {
        d0 d0VarA;
        ArrayList arrayList = new ArrayList();
        if (!y.d(list)) {
            for (Map<String, Object> map : list) {
                if (map != null && (d0VarA = d0.a(map)) != null) {
                    arrayList.add(d0VarA);
                }
            }
        }
        return arrayList;
    }

    static String f() {
        return d().getString("pushidentifier", null);
    }

    static String g(Event event) {
        String strR = event.r();
        return td.m.a(strR) ? td.b.q(event.o(), "requestEventId", null) : strR;
    }

    static String h(Map<String, Object> map) {
        Map mapV = td.b.v(Object.class, map, "identityMap", null);
        if (td.h.a(mapV)) {
            return null;
        }
        List listU = td.b.u(Object.class, mapV, "ECID", null);
        if (y.d(listU)) {
            return null;
        }
        Map map2 = (Map) listU.get(0);
        if (td.h.a(map2)) {
            return null;
        }
        return td.b.q(map2, "id", null);
    }

    static List<o0> i(Event event) {
        ArrayList arrayList = null;
        if (event != null && event.o() != null) {
            List listU = td.b.u(Object.class, event.o(), "surfaces", null);
            if (y.d(listU)) {
                ed.t.a("Messaging", "InternalMessagingUtils", "Surface URI's were not found in the provided event.", new Object[0]);
                return null;
            }
            arrayList = new ArrayList();
            Iterator it = listU.iterator();
            while (it.hasNext()) {
                arrayList.add(o0.a((Map) it.next()));
            }
        }
        return arrayList;
    }

    static boolean j(Event event) {
        return event != null && event.o() != null && "com.adobe.eventType.edge".equalsIgnoreCase(event.w()) && "personalization:decisions".equalsIgnoreCase(event.t());
    }

    static boolean k(Event event) {
        return event != null && event.o() != null && "com.adobe.eventType.generic.identity".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.requestContent".equalsIgnoreCase(event.t());
    }

    static boolean l(Event event) {
        return event != null && "com.adobe.eventType.generic.identity".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.requestReset".equalsIgnoreCase(event.t());
    }

    static boolean m(Event event) {
        return event != null && event.o() != null && "com.adobe.eventType.messaging".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.requestContent".equalsIgnoreCase(event.t()) && td.b.l(event.o(), "getpropositions", false);
    }

    static boolean n(Event event) {
        return event != null && event.o() != null && "com.adobe.eventType.messaging".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.requestContent".equalsIgnoreCase(event.t());
    }

    static boolean o(Event event) {
        return event != null && event.o() != null && "com.adobe.eventType.messaging".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.contentComplete".equalsIgnoreCase(event.t());
    }

    private static boolean p(long j) {
        return j - a > 1000;
    }

    static boolean q(Event event) {
        return n(event) && event.o().containsKey("refreshmessages");
    }

    static boolean r(Event event) {
        if (event == null || event.o() == null) {
            return false;
        }
        Map mapV = td.b.v(Object.class, event.o(), "triggeredconsequence", null);
        if (td.h.a(mapV)) {
            return false;
        }
        return td.b.q(mapV, "type", "").equals("schema");
    }

    static boolean s(Event event) {
        return event != null && event.o() != null && "com.adobe.eventType.messaging".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.requestContent".equalsIgnoreCase(event.t()) && td.b.l(event.o(), "trackpropositions", false);
    }

    static boolean t(Event event) {
        return event != null && event.o() != null && "com.adobe.eventType.messaging".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.requestContent".equalsIgnoreCase(event.t()) && td.b.l(event.o(), "updatepropositions", false);
    }

    static void u(String str) {
        ed.v vVarD = d();
        if (str == null) {
            vVarD.remove("pushidentifier");
        } else {
            vVarD.setString("pushidentifier", str);
        }
    }

    static void v(String str, String str2, String str3, Map<String, Object> map, ExtensionApi extensionApi, Event event) {
        w(str, str2, str3, map, null, extensionApi, event);
    }

    static void w(String str, String str2, String str3, Map<String, Object> map, String[] strArr, ExtensionApi extensionApi, Event event) {
        Event.Builder builder = new Event.Builder(str, str2, str3, strArr);
        builder.d(map);
        if (event != null) {
            builder.b(event);
        }
        extensionApi.e(builder.a());
    }

    static void x(l0 l0Var, ExtensionApi extensionApi, Event event) {
        HashMap map = new HashMap();
        map.put("pushTrackingStatus", Integer.valueOf(l0Var.getValue()));
        map.put("pushTrackingStatusMessage", l0Var.getDescription());
        extensionApi.e(new Event.Builder("Push tracking status event", "com.adobe.eventType.messaging", "com.adobe.eventSource.responseContent").d(map).c(event).a());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    static boolean y(Map<String, Object> map, String str, long j) {
        boolean z = false;
        if (td.m.a(str)) {
            ed.t.a("Messaging", "shouldSyncPushToken", "New push token is null or empty, push token will not be synced.", new Object[0]);
            return false;
        }
        boolean zL = td.b.l(map, "messaging.optimizePushSync", true);
        String strF = f();
        if (!td.m.a(strF) && strF.equals(str)) {
            if (zL || !p(j)) {
                ed.t.a("Messaging", "shouldSyncPushToken", "%s. The push token will not be synced.", zL ? "Push token sync optimization is enabled" : "Push registration sync optimization is disabled but the sync is within the 1 second timeout");
            } else {
                ed.t.a("Messaging", "shouldSyncPushToken", "Push registration sync optimization is disabled. The push token will be synced.", new Object[0]);
            }
            if (z) {
                u(str);
                a = j;
            }
            return z;
        }
        ed.t.a("Messaging", "shouldSyncPushToken", "Push token is new or changed. The push token will be synced.", new Object[0]);
        z = true;
        if (z) {
            u(str);
            a = j;
        }
        return z;
    }

    static Map<o0, List<LaunchRule>> z(o0 o0Var, LaunchRule launchRule, Map<o0, List<LaunchRule>> map) {
        if (launchRule == null) {
            return map;
        }
        HashMap map2 = new HashMap(map);
        List listA = (List) map2.get(o0Var);
        if (listA != null) {
            listA.add(launchRule);
        } else {
            listA = y.a(launchRule);
        }
        map2.put(o0Var, listA);
        return map2;
    }
}
