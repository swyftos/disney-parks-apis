package com.adobe.marketing.mobile.identity;

import ae.p;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.Identity;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.VisitorID;
import com.adobe.marketing.mobile.internal.util.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import ld.a0;
import ld.f0;
import ld.k0;
import ld.t;
import ld.v;
import ld.w;
import ld.x;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public final class IdentityExtension extends Extension {
    private static final Object p = new Object();
    private ld.n b;
    a c;
    private final v d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private long j;
    private long k;
    private List<VisitorID> l;
    private MobilePrivacyStatus m;
    private boolean n;
    private boolean o;

    IdentityExtension(ExtensionApi extensionApi) {
        this(extensionApi, k0.f().d().a("visitorIDServiceDataStore"), null);
    }

    private void K(String str, Map<String, Object> map, Event event) {
        Event eventA = event == null ? new Event.Builder(str, "com.adobe.eventType.identity", "com.adobe.eventSource.responseIdentity").d(map).a() : new Event.Builder(str, "com.adobe.eventType.identity", "com.adobe.eventSource.responseIdentity").d(map).c(event).a();
        a().e(eventA);
        t.e("Identity", "IdentityExtension", "dispatchResponse : Identity Response event has been added to event hub : %s", eventA.toString());
    }

    private boolean P(String str, Event event) {
        SharedStateResult sharedStateResultG = a().g(str, event, false, SharedStateResolution.LAST_SET);
        if (sharedStateResultG == null || sharedStateResultG.a() != SharedStateStatus.SET) {
            return false;
        }
        return !ae.h.a(sharedStateResultG.b());
    }

    private void Q() {
        if (this.b == null) {
            this.b = new f0(k0.f().c().a("com.adobe.module.identity"), new m(this));
        }
    }

    private boolean T() {
        synchronized (p) {
            try {
                v vVar = this.d;
                if (vVar == null) {
                    t.e("Identity", "IdentityExtension", "isPushEnabled : Unable to update push flag because the LocalStorageService was not available.", new Object[0]);
                    return false;
                }
                return vVar.getBoolean("ADOBEMOBILE_PUSH_ENABLED", false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void V(Map<String, Object> map) {
        this.m = MobilePrivacyStatus.fromString(ae.b.q(map, "global.privacy", b.a.getValue()));
    }

    private static VisitorID a0(String str) {
        int iIndexOf = str.indexOf(61);
        if (iIndexOf == -1) {
            t.a("Identity", "IdentityExtension", "parseCustomerIDStringToVisitorIDObject : Unable to load Visitor ID from Shared Preferences: (%s).", str);
            return null;
        }
        try {
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + 1);
            List listAsList = Arrays.asList(strSubstring2.split("%01"));
            if (listAsList.size() != 3) {
                t.a("Identity", "IdentityExtension", "parseCustomerIDStringToVisitorIDObject : Unable to load Visitor ID from Shared Preferences because the value was malformed: (%s).", strSubstring2);
                return null;
            }
            if (ae.m.a((String) listAsList.get(1))) {
                t.a("Identity", "IdentityExtension", "parseCustomerIDStringToVisitorIDObject : Unable to load Visitor ID from Shared Preferences because the ECID had null or empty id: (%s).", strSubstring2);
                return null;
            }
            try {
                return new VisitorID(strSubstring, (String) listAsList.get(0), (String) listAsList.get(1), VisitorID.AuthenticationState.fromInteger(Integer.parseInt((String) listAsList.get(2))));
            } catch (IllegalStateException | NumberFormatException e) {
                t.a("Identity", "IdentityExtension", "parseCustomerIDStringToVisitorIDObject : Unable to parse the ECID: (%s) due to an exception: (%s).", str, e.getLocalizedMessage());
                return null;
            }
        } catch (IndexOutOfBoundsException e2) {
            t.a("Identity", "IdentityExtension", "parseCustomerIDStringToVisitorIDObject : Unable to load Visitor ID: (%s) from Shared Preference because the name or value was malformed as in the exception: (%s).", str, e2);
            return null;
        }
    }

    private static boolean g0(VisitorID visitorID, VisitorID visitorID2) {
        if (visitorID != null && visitorID2 != null) {
            if (visitorID.d() != null) {
                return visitorID.d().equals(visitorID2.d());
            }
            if (visitorID2.d() == null) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void j(ld.o oVar) {
        if (oVar == null) {
            t.e("Identity", "IdentityExtension", "sendOptOutHit - Failed to send the opt-out hit because the connection  is null(device is offline).", new Object[0]);
            return;
        }
        if (oVar.getResponseCode() == 200) {
            t.e("Identity", "IdentityExtension", "sendOptOutHit - Successfully sent the opt-out hit.", new Object[0]);
        } else {
            t.e("Identity", "IdentityExtension", "sendOptOutHit - Failed to send the opt-out hit with connection status (%s).", Integer.valueOf(oVar.getResponseCode()));
        }
        oVar.close();
    }

    private void j0(boolean z) {
        synchronized (p) {
            try {
                v vVar = this.d;
                if (vVar != null) {
                    vVar.setBoolean("ADOBEMOBILE_PUSH_ENABLED", z);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("setPushStatus : Push notifications status is now: ");
                    sb2.append(z ? "Enabled" : "Disabled");
                    t.e("Identity", "IdentityExtension", sb2.toString(), new Object[0]);
                } else {
                    t.e("Identity", "IdentityExtension", "setPushStatus : Unable to update push flag because the LocalStorageService was not available.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean k0(List<VisitorID> list, Map<String, String> map, boolean z, a aVar) {
        boolean z2;
        if (aVar.a()) {
            z2 = true;
        } else {
            t.a("Identity", "IdentityExtension", "shouldSync : Ignoring ID Sync due to privacy status opt-out or missing experienceCloud.org.", new Object[0]);
            z2 = false;
        }
        boolean z3 = ae.n.h() - this.j > this.k || z;
        boolean z4 = (list == null || list.isEmpty()) ? false : true;
        boolean z5 = map != null;
        if (ae.m.a(this.e) || z4 || z5 || z3) {
            if (ae.m.a(this.e)) {
                t.e("Identity", "IdentityExtension", "shouldSync : ECID is null when sync identifiers event received. Generate new ECID value.", new Object[0]);
                this.e = B();
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    private static void l0(v vVar, String str, String str2) {
        if (ae.m.a(str2)) {
            vVar.remove(str);
        } else {
            vVar.setString(str, str2);
        }
    }

    private void m() {
        W();
        u();
        Q();
        if (ae.m.a(this.e)) {
            return;
        }
        a().c(Z(), null);
        this.o = true;
    }

    private String m0(List<VisitorID> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (VisitorID visitorID : list) {
            sb2.append("&");
            sb2.append("d_cid_ic");
            sb2.append("=");
            sb2.append(visitorID.d());
            sb2.append("%01");
            if (visitorID.b() != null) {
                sb2.append(visitorID.b());
            }
            sb2.append("%01");
            sb2.append(visitorID.a().getValue());
        }
        return sb2.toString();
    }

    private String n(a aVar) {
        if (aVar == null || aVar.c() == null || this.e == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("d_orgid", aVar.c());
        map.put("d_mid", this.e);
        ae.o oVar = new ae.o();
        oVar.a("demoptout.jpg").g(aVar.b()).d(map);
        return oVar.e();
    }

    private void n0(String str) {
        this.f = str;
        h0();
    }

    private String o(List<VisitorID> list, Map<String, String> map, a aVar, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("d_ver", "2");
        linkedHashMap.put("d_rtbd", "json");
        if (z) {
            if (ae.m.a(this.f)) {
                linkedHashMap.put("device_consent", "0");
                linkedHashMap.put("d_consent_ic", "DSID_20914");
            } else {
                linkedHashMap.put("device_consent", "1");
            }
        }
        linkedHashMap.put("d_orgid", aVar.c());
        String str = this.e;
        if (str != null) {
            linkedHashMap.put("d_mid", str);
        }
        String str2 = this.h;
        if (str2 != null) {
            linkedHashMap.put("d_blob", str2);
        }
        String str3 = this.i;
        if (str3 != null) {
            linkedHashMap.put("dcs_region", str3);
        }
        ae.o oVar = new ae.o();
        oVar.a("id").g(aVar.b()).d(linkedHashMap);
        String strC = C(list);
        if (!ae.m.a(strC)) {
            oVar.b(strC, ae.o.a.NONE);
        }
        String strA = A(map);
        if (!ae.m.a(strA)) {
            oVar.b(strA, ae.o.a.NONE);
        }
        return oVar.e();
    }

    private void p(boolean z) {
        j0(z);
        HashMap map = new HashMap();
        map.put("a.push.optin", String.valueOf(z));
        HashMap map2 = new HashMap();
        map2.put("action", "Push");
        map2.put("contextdata", map);
        map2.put("trackinternal", Boolean.TRUE);
        Event eventA = new Event.Builder("AnalyticsForIdentityRequest", "com.adobe.eventType.analytics", "com.adobe.eventSource.requestContent").d(map2).a();
        a().e(eventA);
        t.e("Identity", "IdentityExtension", "dispatchAnalyticsHit : Analytics event has been added to event hub : (%s)", eventA);
    }

    private void r() {
        this.e = null;
        this.f = null;
        this.h = null;
        this.i = null;
        this.l = null;
        this.g = null;
        v vVar = this.d;
        if (vVar != null) {
            vVar.remove("ADOBEMOBILE_AID_SYNCED");
            this.d.remove("ADOBEMOBILE_ANALYTICS_PUSH_SYNC");
            synchronized (p) {
                this.d.remove("ADOBEMOBILE_PUSH_ENABLED");
            }
        }
    }

    private List<Map<String, Object>> s(List<VisitorID> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<VisitorID> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(r.b(it.next()));
        }
        return arrayList;
    }

    static List<VisitorID> t(String str) {
        VisitorID visitorID;
        if (ae.m.a(str)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split("&")) {
            if (!ae.m.a(str2)) {
                VisitorID visitorIDA0 = a0(str2);
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        visitorID = null;
                        break;
                    }
                    visitorID = (VisitorID) it.next();
                } while (!g0(visitorID, visitorIDA0));
                if (visitorID != null) {
                    arrayList.remove(visitorID);
                }
                if (visitorIDA0 != null) {
                    arrayList.add(visitorIDA0);
                }
            }
        }
        return arrayList;
    }

    private void u() {
        ae.i.a("ADBMobileIdentity.sqlite");
    }

    private Map<String, String> w(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        if (map.containsKey("pushidentifier")) {
            try {
                String strQ = ae.b.q(map, "pushidentifier", null);
                p0(strQ);
                map2.put("20919", strQ);
            } catch (Exception e) {
                t.b("Identity", "IdentityExtension", "extractDPID : Unable to update the push identifier due to: (%s).", e);
            }
        }
        if (map2.size() == 0) {
            return null;
        }
        return map2;
    }

    String A(Map<String, String> map) {
        if (ae.h.a(map)) {
            return "";
        }
        HashMap map2 = new HashMap(map);
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : map2.entrySet()) {
            sb2.append("&d_cid=");
            sb2.append(p.b((String) entry.getKey()));
            sb2.append("%01");
            sb2.append(p.b((String) entry.getValue()));
        }
        if (sb2.charAt(0) == '&') {
            sb2.deleteCharAt(0);
        }
        return sb2.toString();
    }

    String B() {
        UUID uuidRandomUUID = UUID.randomUUID();
        long mostSignificantBits = uuidRandomUUID.getMostSignificantBits();
        long leastSignificantBits = uuidRandomUUID.getLeastSignificantBits();
        Locale locale = Locale.US;
        if (mostSignificantBits < 0) {
            mostSignificantBits = -mostSignificantBits;
        }
        Long lValueOf = Long.valueOf(mostSignificantBits);
        if (leastSignificantBits < 0) {
            leastSignificantBits = -leastSignificantBits;
        }
        String str = String.format(locale, "%019d%019d", lValueOf, Long.valueOf(leastSignificantBits));
        t.e("Identity", "IdentityExtension", "generateMID : Generating new ECID %s", str);
        return str;
    }

    String C(List<VisitorID> list) {
        if (list == null || list.isEmpty()) {
            t.a("Identity", "IdentityExtension", "generateURLEncodedValuesCustomerIdString : No Visitor ID exists in the provided list to generate for URL.", new Object[0]);
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (VisitorID visitorID : list) {
            sb2.append("&");
            sb2.append("d_cid_ic");
            sb2.append("=");
            sb2.append(p.b(visitorID.d()));
            sb2.append("%01");
            String strB = p.b(visitorID.b());
            if (strB != null) {
                sb2.append(strB);
            }
            sb2.append("%01");
            sb2.append(visitorID.a().getValue());
        }
        if (sb2.charAt(0) == '&') {
            sb2.deleteCharAt(0);
        }
        return sb2.toString();
    }

    StringBuilder D(a aVar, Map<String, Object> map) {
        String strQ;
        StringBuilder sb2 = new StringBuilder();
        String strK = k(k(null, "TS", String.valueOf(ae.n.h())), "MCMID", this.e);
        if (map != null) {
            String strQ2 = ae.b.q(map, "aid", null);
            if (!ae.m.a(strQ2)) {
                strK = k(strK, "MCAID", strQ2);
            }
            strQ = ae.b.q(map, "vid", null);
        } else {
            strQ = null;
        }
        String strC = aVar != null ? aVar.c() : null;
        if (!ae.m.a(strC)) {
            strK = k(strK, "MCORGID", strC);
        }
        sb2.append("adobe_mc");
        sb2.append("=");
        sb2.append(p.b(strK));
        if (!ae.m.a(strQ)) {
            sb2.append("&");
            sb2.append("adobe_aa_vid");
            sb2.append("=");
            sb2.append(p.b(strQ));
        }
        return sb2;
    }

    void E(Event event) {
        Map<String, Object> mapO;
        v vVar;
        if (event == null || (mapO = event.o()) == null) {
            return;
        }
        String strQ = ae.b.q(mapO, "aid", null);
        if (ae.m.a(strQ) || (vVar = this.d) == null || vVar.contains("ADOBEMOBILE_AID_SYNCED")) {
            return;
        }
        this.d.setBoolean("ADOBEMOBILE_AID_SYNCED", true);
        HashMap map = new HashMap();
        map.put("AVID", strQ);
        HashMap map2 = new HashMap();
        map2.put("visitoridentifiers", map);
        map2.put("authenticationstate", Integer.valueOf(VisitorID.AuthenticationState.UNKNOWN.getValue()));
        map2.put("forcesync", Boolean.FALSE);
        map2.put("issyncevent", Boolean.TRUE);
        a().e(new Event.Builder("AVID Sync", "com.adobe.eventType.identity", "com.adobe.eventSource.requestIdentity").d(map2).a());
    }

    void F(Event event, a aVar, Map<String, Object> map) {
        l(ae.b.q(event.o(), "baseurl", null), event, aVar, map, null);
    }

    void G(Event event) {
        Map<String, Object> mapO;
        if (event == null || (mapO = event.o()) == null) {
            return;
        }
        o0(mapO);
        MobilePrivacyStatus mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(ae.b.q(mapO, "global.privacy", b.a.getValue()));
        this.b.d(mobilePrivacyStatusFromString);
        if (mobilePrivacyStatusFromString.equals(MobilePrivacyStatus.OPT_OUT)) {
            N(mapO);
        }
        e0(event, mapO);
    }

    void H(Event event, a aVar, Map<String, Object> map) {
        StringBuilder sbD = D(aVar, map);
        HashMap map2 = new HashMap();
        map2.put("urlvariables", sbD.toString());
        K("IDENTITY_URL_VARIABLES", map2, event);
    }

    void I(Map<String, Object> map) {
        Event eventA = new Event.Builder("Configuration Update From IdentityExtension", "com.adobe.eventType.configuration", "com.adobe.eventSource.requestContent").d(map).a();
        a().e(eventA);
        t.e("Identity", "IdentityExtension", "dispatchConfigUpdateRequest : Configuration Update event has been added to event hub : %s", eventA.toString());
    }

    void J(Event event) {
        if (this.m == MobilePrivacyStatus.OPT_OUT) {
            t.a("Identity", "IdentityExtension", "handleIdentityRequestReset: Privacy is opt-out, ignoring event.", new Object[0]);
            return;
        }
        r();
        h0();
        if (O(event, false)) {
            a().c(Z(), event);
        }
    }

    void L(Event event) {
        Map<String, Object> mapO;
        if (event == null || (mapO = event.o()) == null || !ae.b.l(mapO, "updatesharedstate", false)) {
            return;
        }
        a().c(Z(), event);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    boolean M(n nVar) {
        boolean z = false;
        if (nVar == null) {
            t.a("Identity", "IdentityExtension", "handleNetworkResponseMap : Received an empty JSON in response from ECID Service, so there is nothing to handle.", new Object[0]);
            return false;
        }
        List<String> list = nVar.f;
        if (list != null && !list.isEmpty()) {
            t.a("Identity", "IdentityExtension", "handleNetworkResponseMap : Received opt-out response from ECID Service, so updating the privacy status in the configuration to opt-out.", new Object[0]);
            HashMap map = new HashMap();
            map.put("global.privacy", MobilePrivacyStatus.OPT_OUT.getValue());
            Map<String, Object> map2 = new HashMap<>();
            map2.put("config.update", map);
            I(map2);
        }
        if (!ae.m.a(nVar.d)) {
            t.f("Identity", "IdentityExtension", "handleNetworkResponseMap : ECID Service returned an error: (%s).", nVar.d);
            if (this.e == null) {
                t.e("Identity", "IdentityExtension", "handleNetworkResponseMap : ECID is null when network response error received. Generate new ECID value.", new Object[0]);
                this.e = B();
                return true;
            }
        } else if (!ae.m.a(nVar.b) && nVar.b.equals(this.e)) {
            try {
                String str = nVar.a;
                if (str != null && !str.equals(this.h)) {
                    z = true;
                } else if (ae.m.a(nVar.a) && !ae.m.a(this.h)) {
                    z = true;
                }
                String str2 = nVar.c;
                if ((str2 != null && !str2.equals(this.i)) || (ae.m.a(nVar.c) && !ae.m.a(this.i))) {
                    z = true;
                }
                String str3 = nVar.a;
                this.h = str3;
                String str4 = nVar.c;
                this.i = str4;
                long j = nVar.e;
                this.k = j;
                t.a("Identity", "IdentityExtension", "handleNetworkResponseMap : ECID Service returned (mid: %s, blob: %s, hint: %s, ttl: %d).", this.e, str3, str4, Long.valueOf(j));
                return z;
            } catch (Exception e) {
                t.f("Identity", "IdentityExtension", "handleNetworkResponseMap : Error parsing the response from ECID Service : (%s).", e);
            }
        }
        return z;
    }

    void N(Map<String, Object> map) {
        if (map.containsKey("audience.server")) {
            return;
        }
        a aVar = new a(map);
        if (aVar.d().equals(MobilePrivacyStatus.OPT_OUT)) {
            i0(aVar);
        }
    }

    boolean O(Event event, boolean z) {
        a aVar = this.c;
        if (aVar == null) {
            t.a("Identity", "IdentityExtension", "handleSyncIdentifiers : Unable to process sync identifiers request as the configuration did not contain a valid Experience Cloud organization ID.", new Object[0]);
            return false;
        }
        if (aVar.d() == MobilePrivacyStatus.OPT_OUT) {
            t.a("Identity", "IdentityExtension", "handleSyncIdentifiers : Ignored the Sync Identifiers call because the privacy status was opt-out.", new Object[0]);
            return false;
        }
        if (event == null) {
            t.a("Identity", "IdentityExtension", "handleSyncIdentifiers : Ignoring the Sync Identifiers call because the event sent was null.", new Object[0]);
            return false;
        }
        Map<String, Object> mapO = event.o();
        Map<String, String> mapW = w(mapO);
        Map<String, String> mapX = x(mapO);
        VisitorID.AuthenticationState authenticationStateFromInteger = VisitorID.AuthenticationState.fromInteger(ae.b.o(mapO, "authenticationstate", 0));
        boolean z2 = z || ae.b.l(mapO, "forcesync", false);
        List<VisitorID> listZ = z(mapX, authenticationStateFromInteger);
        j<VisitorID, Boolean> jVarV = v(mapO);
        boolean zBooleanValue = jVarV.b().booleanValue();
        VisitorID visitorIDA = jVarV.a();
        if (visitorIDA != null) {
            listZ.add(visitorIDA);
        }
        List<VisitorID> listX = X(listZ);
        this.l = listX;
        this.l = q(listX);
        List<VisitorID> listQ = q(listZ);
        if (k0(listQ, mapW, z2 || zBooleanValue, this.c)) {
            String strO = o(listQ, mapW, this.c, zBooleanValue);
            if (strO != null) {
                this.b.e(new k(strO, event).d());
            } else {
                t.f("Identity", "IdentityExtension", "handleSyncIdentifiers : Ignoring ID sync because the URL is invalid.", new Object[0]);
            }
        } else {
            t.a("Identity", "IdentityExtension", "handleSyncIdentifiers : Ignoring ID sync because nothing new to sync after the last sync.", new Object[0]);
        }
        h0();
        return true;
    }

    boolean R(Event event) {
        return event.o() != null && event.o().containsKey("baseurl");
    }

    boolean S(Event event) {
        return ae.b.l(event.o(), "urlvariables", false);
    }

    boolean U(Event event) {
        return ae.b.l(event.o(), "issyncevent", false) || event.w().equals("com.adobe.eventType.generic.identity");
    }

    void W() {
        v vVar = this.d;
        int size = 0;
        if (vVar == null) {
            t.a("Identity", "IdentityExtension", "loadVariablesFromPersistentData : Unable to load the Identity data from persistence because the LocalStorageService was null.", new Object[0]);
            return;
        }
        this.e = vVar.getString("ADOBEMOBILE_PERSISTED_MID", null);
        List<VisitorID> listT = t(this.d.getString("ADOBEMOBILE_VISITORID_IDS", null));
        this.l = (listT == null || listT.isEmpty()) ? null : listT;
        if (listT != null && !listT.isEmpty()) {
            size = this.l.size();
        }
        this.i = this.d.getString("ADOBEMOBILE_PERSISTED_MID_HINT", null);
        this.h = this.d.getString("ADOBEMOBILE_PERSISTED_MID_BLOB", null);
        this.k = this.d.getLong("ADOBEMOBILE_VISITORID_TTL", 600L);
        this.j = this.d.getLong("ADOBEMOBILE_VISITORID_SYNC", 0L);
        this.f = this.d.getString("ADOBEMOBILE_ADVERTISING_IDENTIFIER", null);
        this.g = this.d.getString("ADOBEMOBILE_PUSH_IDENTIFIER", null);
        t.e("Identity", "IdentityExtension", "loadVariablesFromPersistentData : Successfully loaded the Identity data from persistence. Loaded %d VisitorIds. ECID is set to %s. ", Integer.valueOf(size), this.e);
    }

    List<VisitorID> X(List<VisitorID> list) {
        VisitorID next;
        VisitorID visitorID;
        if (list == null || list.isEmpty()) {
            return this.l;
        }
        ArrayList arrayList = this.l != null ? new ArrayList(this.l) : new ArrayList();
        for (VisitorID visitorID2 : list) {
            Iterator<VisitorID> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    visitorID = null;
                    break;
                }
                next = it.next();
                if (g0(next, visitorID2)) {
                    visitorID = new VisitorID(next.c(), next.d(), visitorID2.b(), visitorID2.a());
                    break;
                }
            }
            if (visitorID != null) {
                arrayList.remove(next);
                arrayList.add(visitorID);
            } else {
                arrayList.add(visitorID2);
            }
        }
        return arrayList;
    }

    void Y(n nVar, Event event) {
        boolean zM;
        this.j = ae.n.h();
        if (this.m != MobilePrivacyStatus.OPT_OUT) {
            zM = M(nVar);
            h0();
        } else {
            zM = false;
        }
        Map<String, Object> mapZ = Z();
        if (zM) {
            mapZ.put("updatesharedstate", Boolean.TRUE);
        }
        K("UPDATED_IDENTITY_RESPONSE", mapZ, null);
        if (event != null) {
            K("UPDATED_IDENTITY_RESPONSE", mapZ, event);
        }
    }

    Map<String, Object> Z() {
        HashMap map = new HashMap();
        if (!ae.m.a(this.e)) {
            map.put("mid", this.e);
        }
        if (!ae.m.a(this.f)) {
            map.put("advertisingidentifier", this.f);
        }
        if (!ae.m.a(this.g)) {
            map.put("pushidentifier", this.g);
        }
        if (!ae.m.a(this.h)) {
            map.put("blob", this.h);
        }
        if (!ae.m.a(this.i)) {
            map.put("locationhint", this.i);
        }
        List<VisitorID> list = this.l;
        if (list != null && !list.isEmpty()) {
            map.put("visitoridslist", s(this.l));
        }
        map.put("lastsync", Long.valueOf(this.j));
        return map;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Identity";
    }

    void b0(Event event) {
        Map<String, Object> mapO;
        if (event == null || (mapO = event.o()) == null || !mapO.containsKey("optedouthitsent") || ae.b.l(mapO, "optedouthitsent", false)) {
            return;
        }
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedStateResultG == null || sharedStateResultG.a() != SharedStateStatus.SET) {
            t.e("Identity", "IdentityExtension", "processAudienceResponse : Unable to process the Identity events in the event queue because the configuration shared state is pending.", new Object[0]);
            return;
        }
        a aVar = new a(sharedStateResultG.b());
        if (aVar.d().equals(MobilePrivacyStatus.OPT_OUT)) {
            i0(aVar);
        }
    }

    void c0(Event event) {
        if (event.w().equals("com.adobe.eventType.identity") && event.t().equals("com.adobe.eventSource.requestIdentity") && (event.o() == null || event.o().isEmpty())) {
            K("IDENTITY_RESPONSE_CONTENT_ONE_TIME", Z(), event);
            return;
        }
        ExtensionApi extensionApiA = a();
        SharedStateResolution sharedStateResolution = SharedStateResolution.LAST_SET;
        SharedStateResult sharedStateResultG = extensionApiA.g("com.adobe.module.configuration", event, false, sharedStateResolution);
        if (sharedStateResultG == null) {
            return;
        }
        a aVar = new a(sharedStateResultG.b());
        t.e("Identity", "IdentityExtension", "processEvent : Processing the Identity event: %s", event);
        if (U(event) || "com.adobe.eventType.generic.identity".equals(event.w())) {
            if (O(event, false)) {
                a().c(Z(), event);
                return;
            }
            return;
        }
        if (R(event)) {
            SharedStateResult sharedStateResultG2 = a().g("com.adobe.module.analytics", event, false, sharedStateResolution);
            F(event, aVar, sharedStateResultG2 != null ? sharedStateResultG2.b() : null);
        } else if (S(event)) {
            SharedStateResult sharedStateResultG3 = a().g("com.adobe.module.analytics", event, false, sharedStateResolution);
            H(event, aVar, sharedStateResultG3 != null ? sharedStateResultG3.b() : null);
        }
    }

    boolean d0(String str) {
        v vVar = this.d;
        if (vVar == null) {
            t.e("Identity", "IdentityExtension", "processNewPushToken : Unable to update push settings because the LocalStorageService was not available.", new Object[0]);
            return false;
        }
        String string = vVar.getString("ADOBEMOBILE_PUSH_IDENTIFIER", null);
        boolean z = this.d.getBoolean("ADOBEMOBILE_ANALYTICS_PUSH_SYNC", false);
        boolean z2 = (ae.m.a(str) && string == null) || (string != null && string.equals(str));
        if ((z2 && !ae.m.a(str)) || (z2 && z)) {
            return false;
        }
        if (!z) {
            this.d.setBoolean("ADOBEMOBILE_ANALYTICS_PUSH_SYNC", true);
        }
        if (ae.m.a(str)) {
            this.d.remove("ADOBEMOBILE_PUSH_IDENTIFIER");
        } else {
            this.d.setString("ADOBEMOBILE_PUSH_IDENTIFIER", str);
        }
        return true;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.module.identity";
    }

    void e0(Event event, Map<String, Object> map) {
        MobilePrivacyStatus mobilePrivacyStatusFromString;
        if (map == null || this.m == (mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(ae.b.q(map, "global.privacy", b.a.getValue())))) {
            return;
        }
        this.m = mobilePrivacyStatusFromString;
        t.e("Identity", "IdentityExtension", "processPrivacyChange : Processed privacy change request. New privacy status is: (%s).", mobilePrivacyStatusFromString.getValue());
        if (this.m == MobilePrivacyStatus.OPT_OUT) {
            r();
            h0();
            a().c(Z(), event);
        } else if (ae.m.a(this.e) && O(event, false)) {
            a().c(Z(), event);
        }
        Q();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return Identity.c();
    }

    boolean f0(Map<String, Object> map) {
        o0(map);
        a aVar = this.c;
        if (aVar != null && !ae.m.a(aVar.c())) {
            return true;
        }
        t.a("Identity", "IdentityExtension", "Cannot sync identifiers, waiting for configuration with valid 'experienceCloud.org' value.", new Object[0]);
        return false;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        a().j("com.adobe.eventType.identity", "com.adobe.eventSource.requestIdentity", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.c
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.c0(event);
            }
        });
        a().j("com.adobe.eventType.generic.identity", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.c
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.c0(event);
            }
        });
        a().j("com.adobe.eventType.generic.identity", "com.adobe.eventSource.requestReset", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.d
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.J(event);
            }
        });
        a().j("com.adobe.eventType.identity", "com.adobe.eventSource.responseIdentity", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.e
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.L(event);
            }
        });
        a().j("com.adobe.eventType.analytics", "com.adobe.eventSource.responseIdentity", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.f
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.E(event);
            }
        });
        a().j("com.adobe.eventType.audienceManager", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.g
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.b0(event);
            }
        });
        a().j("com.adobe.eventType.configuration", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.identity.h
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.G(event);
            }
        });
        m();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void h() {
        this.b.c();
    }

    void h0() {
        v vVar = this.d;
        if (vVar == null) {
            t.e("Identity", "IdentityExtension", "savePersistently : Unable to save the IdentityExtension fields into persistence because the data store was null.", new Object[0]);
            return;
        }
        l0(vVar, "ADOBEMOBILE_VISITORID_IDS", m0(this.l));
        l0(this.d, "ADOBEMOBILE_PERSISTED_MID", this.e);
        l0(this.d, "ADOBEMOBILE_PUSH_IDENTIFIER", this.g);
        l0(this.d, "ADOBEMOBILE_ADVERTISING_IDENTIFIER", this.f);
        l0(this.d, "ADOBEMOBILE_PERSISTED_MID_HINT", this.i);
        l0(this.d, "ADOBEMOBILE_PERSISTED_MID_BLOB", this.h);
        this.d.setLong("ADOBEMOBILE_VISITORID_TTL", this.k);
        this.d.setLong("ADOBEMOBILE_VISITORID_SYNC", this.j);
        t.e("Identity", "IdentityExtension", "savePersistently : Successfully saved the Identity data into persistence.", new Object[0]);
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(Event event) {
        SharedStateResult sharedStateResultG;
        if (!y(event)) {
            return false;
        }
        if (event.w().equals("com.adobe.eventType.identity") && event.t().equals("com.adobe.eventSource.requestIdentity") && (event.o() == null || event.o().isEmpty())) {
            return true;
        }
        if (U(event) || "com.adobe.eventType.generic.identity".equals(event.w())) {
            SharedStateResult sharedStateResultG2 = a().g("com.adobe.module.configuration", event, false, SharedStateResolution.LAST_SET);
            if (sharedStateResultG2 != null && sharedStateResultG2.a() == SharedStateStatus.SET) {
                return f0(sharedStateResultG2.b());
            }
            t.e("Identity", "IdentityExtension", "Waiting for the Configuration shared state to be set before processing [event: %s].", event.q());
            return false;
        }
        if ((R(event) || S(event)) && (sharedStateResultG = a().g("com.adobe.module.analytics", event, false, SharedStateResolution.LAST_SET)) != null && sharedStateResultG.a() != SharedStateStatus.SET) {
            t.e("Identity", "IdentityExtension", "Waiting for the Analytics shared state to be set before processing [event: %s].", event.q());
            return false;
        }
        if (P("com.adobe.module.configuration", event)) {
            return true;
        }
        t.e("Identity", "IdentityExtension", "Waiting for the Configuration shared state to get required configuration fields before processing [event: %s].", event.q());
        return false;
    }

    void i0(a aVar) {
        String strN = n(aVar);
        if (ae.m.a(strN)) {
            t.a("Identity", "IdentityExtension", "sendOptOutHit : Unable to send network hit because the opt-out URL was null.", new Object[0]);
            return;
        }
        a0 a0VarH = k0.f().h();
        if (a0VarH == null) {
            t.a("Identity", "IdentityExtension", "sendOptOutHit : Unable to send network request to the opt-out URL (%s) because NetworkService is unavailable.", strN);
        } else {
            t.a("Identity", "IdentityExtension", "sendOptOutHit : Sending network request to the opt-out URL: (%s).", strN);
            a0VarH.a(new x(strN, ld.r.GET, null, null, 2, 2), new w() { // from class: com.adobe.marketing.mobile.identity.i
                @Override // ld.w
                public final void a(ld.o oVar) {
                    IdentityExtension.j(oVar);
                }
            });
        }
    }

    String k(String str, String str2, String str3) {
        if (ae.m.a(str2) || ae.m.a(str3)) {
            return str;
        }
        String str4 = String.format("%s=%s", str2, str3);
        return ae.m.a(str) ? str4 : String.format("%s|%s", str, str4);
    }

    void l(String str, Event event, a aVar, Map<String, Object> map, StringBuilder sb2) {
        if (ae.m.a(str)) {
            HashMap map2 = new HashMap();
            map2.put("updatedurl", str);
            K("IDENTITY_APPENDED_URL", map2, event);
            return;
        }
        StringBuilder sb3 = new StringBuilder(str);
        if (sb2 == null) {
            sb2 = D(aVar, map);
        }
        if (!ae.m.a(sb2.toString())) {
            int iIndexOf = sb3.indexOf("?");
            int iIndexOf2 = sb3.indexOf("#");
            int length = iIndexOf2 > 0 ? iIndexOf2 : sb3.length();
            boolean z = iIndexOf2 > 0 && iIndexOf2 < iIndexOf;
            if (iIndexOf > 0 && iIndexOf != sb3.length() - 1 && !z) {
                sb2.insert(0, "&");
            } else if (iIndexOf < 0 || z) {
                sb2.insert(0, "?");
            }
            sb3.insert(length, sb2.toString());
        }
        HashMap map3 = new HashMap();
        map3.put("updatedurl", sb3.toString());
        K("IDENTITY_APPENDED_URL", map3, event);
    }

    void o0(Map<String, Object> map) {
        if (ae.m.a(ae.b.q(map, "experienceCloud.org", null))) {
            return;
        }
        this.c = new a(map);
    }

    void p0(String str) {
        this.g = str;
        if (!d0(str)) {
            t.a("Identity", "IdentityExtension", "updatePushIdentifier : Ignored a push token (%s) as it matches with an existing token, and the push notification status will not be re-sent to Analytics.", str);
            return;
        }
        boolean zT = T();
        if (str == null && !zT) {
            p(false);
            t.a("Identity", "IdentityExtension", "updatePushIdentifier : First time sending a.push.optin false", new Object[0]);
        } else if (str == null) {
            p(false);
        } else {
            if (zT) {
                return;
            }
            p(true);
        }
    }

    List<VisitorID> q(List<VisitorID> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list);
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (ae.m.a(((VisitorID) it.next()).b())) {
                    it.remove();
                    t.e("Identity", "IdentityExtension", "cleanupVisitorIdentifiers : VisitorID was discarded due to an empty/null identifier value.", new Object[0]);
                }
            }
        } catch (ClassCastException e) {
            t.b("Identity", "IdentityExtension", "cleanupVisitorIdentifiers : Caught ClassCastException while iterating through visitor identifiers: %s", e.getLocalizedMessage());
        } catch (NullPointerException e2) {
            t.b("Identity", "IdentityExtension", "cleanupVisitorIdentifiers : Caught NullPointerException while iterating through visitor identifiers: %s", e2.getLocalizedMessage());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:8:0x0016, B:12:0x0022, B:14:0x0028, B:23:0x0041, B:25:0x0047, B:27:0x004f, B:30:0x0058, B:19:0x0033, B:21:0x0039), top: B:42:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    j<VisitorID, Boolean> v(Map<String, Object> map) {
        VisitorID visitorID;
        String str = "";
        VisitorID visitorID2 = null;
        if (map == null || !map.containsKey("advertisingidentifier")) {
            return new j<>(null, Boolean.FALSE);
        }
        boolean z = false;
        try {
            String strQ = ae.b.q(map, "advertisingidentifier", "");
            if (!"00000000-0000-0000-0000-000000000000".equals(strQ)) {
                str = strQ;
            }
            if (!str.isEmpty() && !str.equals(this.f)) {
                if (str.isEmpty()) {
                }
                visitorID = new VisitorID("d_cid_ic", "DSID_20914", str, VisitorID.AuthenticationState.AUTHENTICATED);
                n0(str);
                t.e("Identity", "IdentityExtension", "extractAndUpdateAdid : The advertising identifier was set to: (%s).", str);
                visitorID2 = visitorID;
            } else if (str.isEmpty() && !ae.m.a(this.f)) {
                z = !str.isEmpty() || ae.m.a(this.f) || "00000000-0000-0000-0000-000000000000".equals(this.f);
                visitorID = new VisitorID("d_cid_ic", "DSID_20914", str, VisitorID.AuthenticationState.AUTHENTICATED);
                try {
                    n0(str);
                    t.e("Identity", "IdentityExtension", "extractAndUpdateAdid : The advertising identifier was set to: (%s).", str);
                    visitorID2 = visitorID;
                } catch (Exception e) {
                    e = e;
                    visitorID2 = visitorID;
                    t.b("Identity", "IdentityExtension", "extractAndUpdateAdid : Unable to update the advertising identifier due to: (%s)", e);
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return new j<>(visitorID2, Boolean.valueOf(z));
    }

    Map<String, String> x(Map<String, Object> map) {
        Map<String, String> mapV;
        return (map == null || !map.containsKey("visitoridentifiers") || (mapV = ae.b.v(String.class, map, "visitoridentifiers", null)) == null) ? new HashMap() : mapV;
    }

    boolean y(Event event) {
        if (this.n) {
            return true;
        }
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.configuration", null, false, SharedStateResolution.LAST_SET);
        if (sharedStateResultG == null || sharedStateResultG.a() != SharedStateStatus.SET) {
            t.e("Identity", "IdentityExtension", "Waiting for Configuration shared state before processing event [name: %s, id: %s]", event.q(), event.x());
            return false;
        }
        if (!f0(sharedStateResultG.b())) {
            return false;
        }
        V(sharedStateResultG.b());
        this.b.d(this.m);
        boolean z = O(event, true) || MobilePrivacyStatus.OPT_OUT.equals(this.m);
        this.n = z;
        if (z && !this.o) {
            a().c(Z(), event);
            this.o = true;
        }
        return this.n;
    }

    List<VisitorID> z(Map<String, String> map, VisitorID.AuthenticationState authenticationState) {
        if (map == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                arrayList.add(new VisitorID("d_cid_ic", entry.getKey(), entry.getValue(), authenticationState));
            } catch (IllegalStateException e) {
                t.a("Identity", "IdentityExtension", "generateCustomerIds : Unable to create Visitor IDs after encoding the provided list due to: (%s).", e);
            }
        }
        return arrayList;
    }

    IdentityExtension(ExtensionApi extensionApi, v vVar, ld.n nVar) {
        super(extensionApi);
        this.m = b.a;
        this.n = false;
        this.o = false;
        this.d = vVar;
        this.b = nVar;
    }
}
