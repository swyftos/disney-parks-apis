package com.adobe.marketing.mobile.userprofile;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.UserProfile;
import ed.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class UserProfileExtension extends Extension {
    private c b;

    protected UserProfileExtension(ExtensionApi extensionApi) {
        super(extensionApi);
    }

    private void j(List<String> list, Event event) {
        this.b.a(list);
        if (this.b.f()) {
            v(event);
        }
    }

    private void k(Map<String, Object> map, Event event) {
        try {
            String strE = td.b.e(map, "key");
            if (m.a(strE)) {
                t.a("UserProfile", "UserProfileExtension", "Invalid delete key from the user profile consequence", new Object[0]);
                return;
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(strE);
            j(arrayList, event);
        } catch (Exception unused) {
            t.b("UserProfile", "UserProfileExtension", "Could not extract the profile update request data from the rule consequence details.", new Object[0]);
        }
    }

    private void r(Map<String, Object> map, Event event) {
        try {
            String strE = td.b.e(map, "key");
            Object obj = map.get("value");
            if (m.a(strE)) {
                t.a("UserProfile", "UserProfileExtension", "Invalid write key from the user profile consequence", new Object[0]);
                return;
            }
            Object objT = obj == null ? null : t(strE, obj);
            HashMap map2 = new HashMap();
            map2.put(strE, objT);
            u(map2, event);
        } catch (Exception unused) {
            t.b("UserProfile", "UserProfileExtension", "Could not extract the profile update request data from the rule consequence details.", new Object[0]);
        }
    }

    private boolean s() {
        if (this.b != null) {
            return true;
        }
        try {
            c cVar = new c();
            this.b = cVar;
            return cVar.e();
        } catch (b e) {
            t.a("UserProfile", "UserProfileExtension", "Unable to work with Persisted profile data - (%s)", e);
            return false;
        }
    }

    private Object t(String str, Object obj) {
        if (!str.equals("a.triggered") && !str.equals("a.clicked") && !str.equals("a.viewed")) {
            return obj;
        }
        Map<String, Object> mapD = this.b.d(str);
        if (mapD == null) {
            mapD = new HashMap<>();
        }
        String strValueOf = String.valueOf(obj);
        mapD.put(strValueOf, Integer.valueOf(td.b.o(mapD, strValueOf, 0) + 1));
        return mapD;
    }

    private void u(Map<String, Object> map, Event event) {
        this.b.h(map);
        if (this.b.f()) {
            v(event);
        }
    }

    private void v(Event event) {
        HashMap map = new HashMap();
        c cVar = this.b;
        if (cVar != null) {
            map.put("userprofiledata", cVar.c());
        }
        a().c(map, event);
        a().e(new Event.Builder("UserProfile Response Event", "com.adobe.eventType.userProfile", "com.adobe.eventSource.responseProfile").d(map).a());
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "UserProfile";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.module.userProfile";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return UserProfile.a();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        a().j("com.adobe.eventType.userProfile", "com.adobe.eventSource.requestProfile", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.userprofile.d
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.n(event);
            }
        });
        a().j("com.adobe.eventType.userProfile", "com.adobe.eventSource.requestReset", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.userprofile.e
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.o(event);
            }
        });
        a().j("com.adobe.eventType.rulesEngine", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.userprofile.f
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.q(event);
            }
        });
        if (!s() || this.b.c().isEmpty()) {
            return;
        }
        v(null);
    }

    void l(Event event) {
        try {
            List<String> listH = td.b.h(String.class, event.o(), "userprofileremovekeys");
            if (listH.size() > 0) {
                j(listH, event);
            }
        } catch (Exception e) {
            t.b("UserProfile", "UserProfileExtension", "Could not extract the profile request data from the Event - (%s)", e);
        }
    }

    void m(Event event) {
        HashMap map = new HashMap();
        try {
            List<String> listH = td.b.h(String.class, event.o(), "userprofilegetattributes");
            if (listH == null || listH.size() <= 0) {
                return;
            }
            for (String str : listH) {
                Object objB = this.b.b(str);
                if (objB != null) {
                    map.put(str, objB);
                }
            }
            HashMap map2 = new HashMap();
            map2.put("userprofilegetattributes", map);
            a().e(new Event.Builder("UserProfile Response Event", "com.adobe.eventType.userProfile", "com.adobe.eventSource.responseProfile").d(map2).c(event).a());
        } catch (Exception e) {
            t.b("UserProfile", "UserProfileExtension", "Could not find specific data from persisted profile data - (%s)", e);
        }
    }

    void n(Event event) {
        if (this.b == null) {
            t.a("UserProfile", "UserProfileExtension", "Unable to work with Persisted profile data.", new Object[0]);
            return;
        }
        Map<String, Object> mapO = event.o();
        if (mapO == null || mapO.isEmpty()) {
            t.a("UserProfile", "UserProfileExtension", "Unexpected Null/empty Value (Event data). Ignoring event", new Object[0]);
            return;
        }
        if (mapO.containsKey("userprofileupdatekey")) {
            p(event);
        } else if (mapO.containsKey("userprofilegetattributes")) {
            m(event);
        } else {
            t.a("UserProfile", "UserProfileExtension", "No update/get request key in eventData. Ignoring event", new Object[0]);
        }
    }

    void o(Event event) {
        if (this.b == null) {
            t.a("UserProfile", "UserProfileExtension", "Unable to work with Persisted profile data.", new Object[0]);
            return;
        }
        Map<String, Object> mapO = event.o();
        if (mapO == null || mapO.isEmpty()) {
            t.a("UserProfile", "UserProfileExtension", "Unexpected Null Value (event data), discarding the user profile request reset event.", new Object[0]);
        } else if (mapO.containsKey("userprofileremovekeys")) {
            l(event);
        } else {
            t.a("UserProfile", "UserProfileExtension", "No remove request key in eventData. Ignoring event", new Object[0]);
        }
    }

    void p(Event event) {
        try {
            Map<String, Object> mapJ = td.b.j(Object.class, event.o(), "userprofileupdatekey");
            if (mapJ.size() > 0) {
                u(mapJ, event);
            }
        } catch (Exception unused) {
            t.b("UserProfile", "UserProfileExtension", "Could not extract the profile update request data from the Event.", new Object[0]);
        }
    }

    void q(Event event) {
        if (this.b == null) {
            t.a("UserProfile", "UserProfileExtension", "Unable to work with Persisted profile data.", new Object[0]);
            return;
        }
        try {
            Map mapJ = td.b.j(Object.class, event.o(), "triggeredconsequence");
            if (mapJ != null && !mapJ.isEmpty() && "csp".equals(td.b.e(mapJ, "type"))) {
                String strE = td.b.e(mapJ, "id");
                Map<String, Object> mapJ2 = td.b.j(Object.class, mapJ, "detail");
                if (mapJ2 != null && !mapJ2.isEmpty()) {
                    t.a("UserProfile", "UserProfileExtension", "Processing UserProfileExtension Consequence with id (%s)", strE);
                    String strE2 = td.b.e(mapJ2, "operation");
                    if ("write".equals(strE2)) {
                        r(mapJ2, event);
                        return;
                    } else if ("delete".equals(strE2)) {
                        k(mapJ2, event);
                        return;
                    } else {
                        t.a("UserProfile", "UserProfileExtension", "Invalid UserProfileExtension consequence operation", new Object[0]);
                        return;
                    }
                }
                t.a("UserProfile", "UserProfileExtension", "Unable to process UserProfileExtension Consequence. Invalid detail provided for consequence id (%s)", strE);
            }
        } catch (Exception e) {
            t.b("UserProfile", "UserProfileExtension", "Could not extract the consequence information from the rules response event - (%s)", e);
        }
    }
}
