package com.adobe.marketing.mobile.messaging;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class MessagingExtension extends Extension {
    static final Object g = new Object();
    static List<b> h = new ArrayList();
    final g b;
    private boolean c;
    final uc.k d;
    final d e;
    private td.j<Event> f;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[n0.values().length];
            a = iArr;
            try {
                iArr[n0.INAPP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[n0.EVENT_HISTORY_OPERATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    MessagingExtension(ExtensionApi extensionApi) {
        this(extensionApi, null, null, null);
    }

    private void A(Event event, String str) {
        Map<String, Object> mapO = event.o();
        if (mapO == null) {
            l.x(l0.UNKNOWN_ERROR, a(), event);
            ed.t.a("Messaging", "MessagingExtension", "Unable to track push notification interaction, eventData is null.", new Object[0]);
            return;
        }
        String strQ = td.b.q(mapO, "eventType", "");
        String strQ2 = td.b.q(mapO, "messageId", "");
        boolean zL = td.b.l(mapO, "applicationOpened", false);
        String strQ3 = td.b.q(mapO, "actionId", null);
        if (td.m.a(strQ)) {
            l.x(l0.UNKNOWN_ERROR, a(), event);
            ed.t.a("Messaging", "MessagingExtension", "Unable to track push notification interaction, eventType is either null or empty.", new Object[0]);
            return;
        }
        if (td.m.a(strQ2)) {
            l.x(l0.INVALID_MESSAGE_ID, a(), event);
            ed.t.a("Messaging", "MessagingExtension", "Unable to track push notification interaction, messageId is either null or empty.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("datasetId", str);
        map.put("collect", map2);
        Map<String, Object> mapV = v(strQ, strQ2, strQ3);
        k(zL, mapV);
        m(mapO, mapV);
        HashMap map3 = new HashMap();
        map3.put("xdm", mapV);
        map3.put("meta", map);
        l.x(l0.TRACKING_INITIATED, a(), event);
        l.v("Push tracking edge event", "com.adobe.eventType.edge", "com.adobe.eventSource.requestContent", map3, a(), event);
    }

    private boolean C(String str, Event event) {
        Map<String, Object> mapB;
        SharedStateResult sharedStateResultG = a().g(str, event, false, SharedStateResolution.LAST_SET);
        return (sharedStateResultG == null || (mapB = sharedStateResultG.b()) == null || mapB.isEmpty()) ? false : true;
    }

    private boolean D(String str, Event event) {
        Map<String, Object> mapB;
        SharedStateResult sharedStateResultH = a().h(str, event, false, SharedStateResolution.LAST_SET);
        return (sharedStateResultH == null || (mapB = sharedStateResultH.b()) == null || mapB.isEmpty()) ? false : true;
    }

    private boolean E(Event event) {
        return event != null && event.t().equals("com.adobe.eventSource.requestReset");
    }

    public static /* synthetic */ boolean j(MessagingExtension messagingExtension, Event event) {
        messagingExtension.getClass();
        if (l.m(event)) {
            messagingExtension.b.t(l.i(event), event);
            return true;
        }
        if (event.w().equals("com.adobe.eventType.edge")) {
            return !messagingExtension.b.n().containsKey(event.x());
        }
        return true;
    }

    private void k(boolean z, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put("value", Integer.valueOf(z ? 1 : 0));
        map2.put("launches", map3);
        map.put("application", map2);
    }

    public static void l(b bVar) {
        synchronized (g) {
            h.add(bVar);
        }
    }

    private void m(Map<String, Object> map, Map<String, Object> map2) {
        String strQ = td.b.q(map, "adobe_xdm", "");
        if (td.m.a(strQ)) {
            ed.t.f("Messaging", "MessagingExtension", "Failed to send Adobe data with the tracking data, Adobe XDM data is null.", new Object[0]);
            return;
        }
        try {
            Map<String, Object> mapE = td.g.e(new JSONObject(strQ));
            if (mapE == null) {
                ed.t.f("Messaging", "MessagingExtension", "Failed to send Adobe data with the tracking data, Adobe XDM data conversion to map failed.", new Object[0]);
                return;
            }
            Map<? extends String, ? extends Object> map3 = (mapE.containsKey("cjm") && (mapE.get("cjm") instanceof Map)) ? (Map) mapE.get("cjm") : null;
            if (mapE.containsKey("mixins") && (mapE.get("mixins") instanceof Map)) {
                map3 = (Map) mapE.get("mixins");
            }
            if (map3 == null) {
                ed.t.a("Messaging", "MessagingExtension", "Failed to send cjm xdm data with the tracking, Missing XDM data.", new Object[0]);
                return;
            }
            map2.putAll(map3);
            if (!map3.containsKey("_experience") || !(map3.get("_experience") instanceof Map)) {
                ed.t.f("Messaging", "MessagingExtension", "Failed to send CJM XDM data with the tracking, required keys are missing.", new Object[0]);
                return;
            }
            Map map4 = (Map) map3.get("_experience");
            if (map4.containsKey("customerJourneyManagement") && (map4.get("customerJourneyManagement") instanceof Map)) {
                Map map5 = (Map) map4.get("customerJourneyManagement");
                map5.putAll(td.g.e(new JSONObject("{\n   \"messageProfile\":{\n      \"channel\":{\n         \"_id\":\"https://ns.adobe.com/xdm/channels/push\"\n      }\n   },\n   \"pushChannelContext\":{\n      \"platform\":\"fcm\"\n   }\n}")));
                map4.put("customerJourneyManagement", map5);
                map2.put("_experience", map4);
            }
        } catch (ClassCastException | JSONException e) {
            ed.t.f("Messaging", "MessagingExtension", "Failed to send Adobe data with the tracking data, Adobe data is malformed : %s", e.getMessage());
        }
    }

    private void p(String str, Event event) {
        HashMap map = new HashMap();
        if (!td.m.a(str)) {
            map.put("pushidentifier", str);
        }
        a().c(map, event);
    }

    private void q(String str, Event event) {
        String strH = l.h(u("com.adobe.edge.identity", event));
        if (td.m.a(strH)) {
            ed.t.a("Messaging", "MessagingExtension", "Unable to sync the push token. ECID is unavailable for the user.", new Object[0]);
            return;
        }
        Map<String, Object> mapS = s(str, strH);
        if (mapS == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("pushidentifier", str);
        a().c(map, event);
        l.v("Push notification profile edge event", "com.adobe.eventType.edge", "com.adobe.eventSource.requestContent", mapS, a(), event);
    }

    private boolean r(Event event) {
        return !(event == null || event.o() == null) || E(event);
    }

    private Map<String, Object> s(String str, String str2) {
        if (str2 == null) {
            ed.t.b("Messaging", "MessagingExtension", "Failed to sync push token, ECID is null.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        map.put("code", "ECID");
        HashMap map2 = new HashMap();
        map2.put("namespace", map);
        map2.put("id", str2);
        ArrayList arrayList = new ArrayList();
        HashMap map3 = new HashMap();
        map3.put("identity", map2);
        map3.put("appID", ed.k0.f().e().c());
        map3.put(NotificationUtils.KEY_TOKEN, str);
        map3.put("platform", "fcm");
        map3.put("denylisted", Boolean.FALSE);
        arrayList.add(map3);
        HashMap map4 = new HashMap();
        map4.put("pushNotificationDetails", arrayList);
        HashMap map5 = new HashMap();
        map5.put("data", map4);
        return map5;
    }

    private Map<String, Object> t(String str, Event event) {
        SharedStateResult sharedStateResultG = a().g(str, event, false, SharedStateResolution.LAST_SET);
        if (sharedStateResultG == null) {
            return null;
        }
        return sharedStateResultG.b();
    }

    private Map<String, Object> u(String str, Event event) {
        SharedStateResult sharedStateResultH = a().h(str, event, false, SharedStateResolution.LAST_SET);
        if (sharedStateResultH == null) {
            return null;
        }
        return sharedStateResultH.b();
    }

    private Map<String, Object> v(String str, String str2, String str3) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        if (str3 != null) {
            map3.put("actionID", str3);
            map2.put("customAction", map3);
        }
        map2.put("pushProvider", "fcm");
        map2.put("pushProviderMessageID", str2);
        map.put("eventType", str);
        map.put("pushNotificationTracking", map2);
        return map;
    }

    private void y(Event event) {
        ed.t.a("Messaging", "MessagingExtension", "Clearing the push token from persistence and the Messaging shared state.", new Object[0]);
        p(null, event);
        l.u(null);
    }

    void B(Event event) {
        String strQ = event.q();
        if (td.m.a(strQ) || !strQ.equals("Rule Consequence Event (Spoof)")) {
            this.d.c(event);
            this.b.y(event);
        } else if (l.r(event)) {
            this.b.i(j0.d(event));
        } else {
            ed.t.e("Messaging", "MessagingExtension", "handleWildcardEvents - Ignoring rule consequence event(spoof), consequence is not of type 'schema'", new Object[0]);
        }
    }

    void F(Event event) {
        if (!r(event)) {
            ed.t.a("Messaging", "MessagingExtension", "Invalid event, ignoring.", new Object[0]);
            return;
        }
        if (l.q(event)) {
            ed.t.a("Messaging", "MessagingExtension", "Processing manual request to refresh In-App Message definitions from the remote.", new Object[0]);
            this.b.l(event, null);
            return;
        }
        if (l.t(event)) {
            ed.t.a("Messaging", "MessagingExtension", "Processing request to retrieve propositions from the remote.", new Object[0]);
            this.b.l(event, l.i(event));
            return;
        }
        if (l.m(event)) {
            ed.t.a("Messaging", "MessagingExtension", "Processing request to get cached proposition content.", new Object[0]);
            this.f.o(event);
            return;
        }
        if (l.s(event)) {
            ed.t.a("Messaging", "MessagingExtension", "Processing request to track propositions.", new Object[0]);
            H(event);
            return;
        }
        if (l.k(event)) {
            x(event);
            return;
        }
        if (l.l(event)) {
            y(event);
            return;
        }
        if (l.n(event)) {
            String strQ = td.b.q(t("com.adobe.module.configuration", event), "messaging.eventDataset", "");
            if (!td.m.a(strQ)) {
                A(event, strQ);
                return;
            } else {
                l.x(l0.NO_DATASET_CONFIGURED, a(), event);
                ed.t.f("Messaging", "MessagingExtension", "Unable to track push notification interaction, experience event dataset id is empty. Check the messaging launch extension to add the experience event dataset.", new Object[0]);
                return;
            }
        }
        if (l.j(event)) {
            this.b.o(event);
        } else if (l.o(event)) {
            this.b.q(event);
        }
    }

    public void G(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("xdm", map);
        l.v("Messaging interaction event", "com.adobe.eventType.edge", "com.adobe.eventSource.requestContent", map2, a(), null);
    }

    void H(Event event) {
        Map<String, Object> mapV = td.b.v(Object.class, event.o(), "propositioninteraction", new HashMap());
        if (td.h.a(mapV)) {
            ed.t.a("Messaging", "MessagingExtension", "Cannot track proposition item, proposition interaction XDM is not available.", new Object[0]);
        } else {
            G(mapV);
        }
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Messaging";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.messaging";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return Messaging.g();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        super.g();
        a().j("com.adobe.eventType.generic.identity", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.r
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.F(event);
            }
        });
        a().j("com.adobe.eventType.generic.identity", "com.adobe.eventSource.requestReset", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.r
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.F(event);
            }
        });
        a().j("com.adobe.eventType.messaging", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.r
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.F(event);
            }
        });
        a().j("com.adobe.eventType.edge", "personalization:decisions", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.r
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.F(event);
            }
        });
        a().j("com.adobe.eventType._wildcard_", "com.adobe.eventSource._wildcard_", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.s
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.B(event);
            }
        });
        a().j("com.adobe.eventType.rulesEngine", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.t
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.z(event);
            }
        });
        a().j("com.adobe.eventType.messaging", "com.adobe.eventSource.contentComplete", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.r
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.F(event);
            }
        });
        a().j("com.adobe.eventType.messaging", "com.adobe.eventSource.eventHistoryWrite", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.r
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.F(event);
            }
        });
        a().j("com.adobe.eventType.system", "com.adobe.eventSource.debug", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.u
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.w(event);
            }
        });
        if (this.f == null) {
            this.f = new td.j<>("MessagingEvents", new td.j.c() { // from class: com.adobe.marketing.mobile.messaging.v
                @Override // td.j.c
                public final boolean a(Object obj) {
                    return MessagingExtension.j(this.a, (Event) obj);
                }
            });
        }
        this.b.v(this.f);
        this.f.x();
        p(l.f(), null);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void h() {
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(Event event) {
        if (!C("com.adobe.module.configuration", event)) {
            ed.t.e("Messaging", "MessagingExtension", "Event processing is paused - waiting for valid Configuration", new Object[0]);
            return false;
        }
        if (!D("com.adobe.edge.identity", event)) {
            ed.t.e("Messaging", "MessagingExtension", "Event processing is paused - waiting for valid XDM shared state from Edge Identity extension.", new Object[0]);
            return false;
        }
        if (!this.c) {
            this.b.l(event, null);
            this.c = true;
        }
        return true;
    }

    b n(String str) {
        synchronized (g) {
            try {
                for (b bVar : new ArrayList(h)) {
                    if (bVar.b.equals(str)) {
                        h.remove(bVar);
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    b o(String str) {
        synchronized (g) {
            try {
                for (b bVar : new ArrayList(h)) {
                    if (bVar.a.equals(str)) {
                        h.remove(bVar);
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void w(Event event) {
        if ("com.adobe.eventType.rulesEngine".equals(td.f.c(event)) && "com.adobe.eventSource.responseContent".equals(td.f.b(event))) {
            if (!l.r(event) || td.h.a(event.o())) {
                ed.t.e("Messaging", "MessagingExtension", "handleDebugEvent - Ignoring rule consequence event. Either consequence is not of type 'schema' or 'eventData' is nil.", new Object[0]);
                return;
            }
            j0 j0VarD = j0.d(event);
            if (j0VarD == null) {
                ed.t.a("Messaging", "MessagingExtension", "handleDebugEvent -  Ignoring rule consequence event, could not create propositionItem", new Object[0]);
            } else {
                if (a.a[j0VarD.k().ordinal()] != 1) {
                    return;
                }
                this.b.i(j0VarD);
            }
        }
    }

    void x(Event event) {
        String strQ = td.b.q(event.o(), "pushidentifier", null);
        if (td.m.a(strQ)) {
            ed.t.a("Messaging", "MessagingExtension", "Failed to sync push token, token is null or empty.", new Object[0]);
        } else if (l.y(t("com.adobe.module.configuration", event), strQ, event.u())) {
            q(strQ, event);
        } else {
            ed.t.a("Messaging", "MessagingExtension", "Skipping the push token sync and shared state update.", new Object[0]);
        }
    }

    void z(Event event) {
        if (!l.r(event)) {
            ed.t.e("Messaging", "MessagingExtension", "handleRuleEngineResponseEvents - Ignoring rule response event, consequence is not of type 'schema'", new Object[0]);
            return;
        }
        j0 j0VarD = j0.d(event);
        if (j0VarD == null) {
            ed.t.a("Messaging", "MessagingExtension", "handleSchemaConsequence -  Ignoring rule consequence event, propositionItem is null", new Object[0]);
            return;
        }
        int i = a.a[j0VarD.k().ordinal()];
        if (i == 1) {
            this.b.i(j0VarD);
        } else {
            if (i != 2) {
                return;
            }
            this.b.p(j0VarD);
        }
    }

    MessagingExtension(ExtensionApi extensionApi, uc.k kVar, d dVar, g gVar) {
        super(extensionApi);
        this.c = false;
        kVar = kVar == null ? new uc.k("com.adobe.messaging.rulesengine", extensionApi) : kVar;
        this.d = kVar;
        dVar = dVar == null ? new d("com.adobe.messagingContentCard.rulesengine", extensionApi) : dVar;
        this.e = dVar;
        this.b = gVar == null ? new g(this, extensionApi, kVar, dVar) : gVar;
    }
}
