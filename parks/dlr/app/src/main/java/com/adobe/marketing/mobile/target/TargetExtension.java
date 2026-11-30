package com.adobe.marketing.mobile.target;

import android.content.Context;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.Target;
import com.apptentive.android.sdk.Version;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ld.a0;
import ld.k0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Instrumented
public class TargetExtension extends Extension {
    private final ld.j b;
    private final a0 c;
    private final pd.u d;
    private final yd.a e;
    private final Context f;
    private final y g;
    private final x h;
    private final w i;
    private final t j;

    protected TargetExtension(ExtensionApi extensionApi) {
        this(extensionApi, null, null, null, null);
    }

    private String A(Map<String, Object> map) {
        if (z.d(map)) {
            return "AdobeTargetMobile-Android";
        }
        Map mapV = ae.b.v(Object.class, map, "wrapper", null);
        if (z.d(mapV)) {
            return "AdobeTargetMobile-Android";
        }
        String strQ = ae.b.q(mapV, "friendlyName", "None");
        return strQ.equals("None") ? "AdobeTargetMobile-Android" : String.format("%s-%s", "AdobeTargetMobile-Android", strQ);
    }

    private String B(Map<String, Object> map) {
        return z.d(map) ? "" : String.format("%s+%s", ae.b.q(map, Version.TYPE, "unknown"), Target.b());
    }

    private String C() {
        if (!this.g.q().isEmpty()) {
            return String.format("https://%s/rest/v1/delivery/?client=%s&sessionId=%s", this.g.q(), this.g.e(), this.g.n());
        }
        String strF = this.g.f();
        if (ae.m.a(strF)) {
            strF = String.format("%s.tt.omtrdc.net", this.g.e());
        }
        return String.format("https://%s/rest/v1/delivery/?client=%s&sessionId=%s", strF, this.g.e(), this.g.n());
    }

    private boolean M() {
        return !ae.m.a(this.j.f());
    }

    private void O(List<p> list, o oVar, Map<String, Object> map, Map<String, Object> map2, final Event event) {
        if (z.c(list)) {
            ld.t.f("Target", "TargetExtension", "prefetchMboxContent - Unable to prefetch mbox content, Error %s", "Empty or null prefetch requests list");
            u("Empty or null prefetch requests list", event);
            return;
        }
        String strP = P();
        if (strP != null) {
            ld.t.f("Target", "TargetExtension", "prefetchMboxContent - Unable to prefetch mbox content, Error %s", strP);
            u(strP, event);
        } else {
            String strB0 = b0(null, list, oVar, map, map2, event, new ld.w() { // from class: com.adobe.marketing.mobile.target.k
                @Override // ld.w
                public final void a(ld.o oVar2) {
                    TargetExtension.j(this.a, event, oVar2);
                }
            });
            if (ae.m.a(strB0)) {
                return;
            }
            u(strB0, event);
        }
    }

    private String P() {
        if (this.g.e().isEmpty()) {
            ld.t.a("Target", "TargetExtension", "prepareForTargetRequest - TargetRequest preparation failed because (%s)", "Missing client code");
            return "Missing client code";
        }
        if (this.g.i() == MobilePrivacyStatus.OPT_IN) {
            return null;
        }
        ld.t.a("Target", "TargetExtension", "prepareForTargetRequest - TargetRequest preparation failed because (%s)", "Privacy status is not opted in");
        return "Privacy status is not opted in";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(ld.o oVar, Event event) {
        if (oVar == null) {
            ld.t.a("Target", "TargetExtension", "processNotificationResponse - %s", "Unable to open connection");
            return;
        }
        JSONObject jSONObjectM = this.h.m(oVar);
        String strI = this.h.i(jSONObjectM);
        int responseCode = oVar.getResponseCode();
        oVar.close();
        if (jSONObjectM == null) {
            ld.t.a("Target", "TargetExtension", "processNotificationResponse (%s)Null response Json", new Object[0]);
            return;
        }
        if (!ae.m.a(strI)) {
            if (strI.contains("Notification")) {
                this.g.b();
            }
            ld.t.b("Target", "TargetExtension", "Errors returned in Target response: " + strI, new Object[0]);
            return;
        }
        if (responseCode != 200) {
            ld.t.a("Target", "TargetExtension", "processNotificationResponseErrors returned in Target response: ", Integer.valueOf(responseCode));
            return;
        }
        this.g.b();
        this.g.C(false);
        f0(this.h.l(jSONObjectM));
        this.g.A(this.h.h(jSONObjectM));
        a().c(this.g.d(), event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(ld.o oVar, boolean z, Event event) {
        if (oVar == null) {
            ld.t.a("Target", "TargetExtension", "processTargetRawResponse - (%s)", "Unable to open connection");
            w(z, null, event);
            return;
        }
        try {
            JSONObject jSONObjectM = this.h.m(oVar);
            int responseCode = oVar.getResponseCode();
            oVar.close();
            if (jSONObjectM == null) {
                ld.t.a("Target", "TargetExtension", "processTargetRawResponse - (%s)Null response Json", new Object[0]);
                w(z, null, event);
                return;
            }
            if (responseCode == 200) {
                this.g.C(false);
                f0(this.h.l(jSONObjectM));
                this.g.A(this.h.h(jSONObjectM));
                a().c(this.g.d(), event);
                w(z, ae.g.e(jSONObjectM), event);
                return;
            }
            ld.t.f("Target", "TargetExtension", "processTargetRawResponse - Received Target response with connection code: " + responseCode, new Object[0]);
            String strI = this.h.i(jSONObjectM);
            if (!ae.m.a(strI)) {
                ld.t.f("Target", "TargetExtension", "Errors returned in Target response: " + strI, new Object[0]);
            }
            w(z, null, event);
        } catch (JSONException unused) {
            ld.t.a("Target", "TargetExtension", "processTargetRawResponse - (%s)Null response Json", new Object[0]);
            w(z, null, event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(List<v> list, ld.o oVar, Event event) {
        if (oVar == null) {
            ld.t.a("Target", "TargetExtension", "processTargetRequestResponse - (%s)", "Unable to open connection");
            a0(list, event);
            return;
        }
        JSONObject jSONObjectM = this.h.m(oVar);
        String strI = this.h.i(jSONObjectM);
        int responseCode = oVar.getResponseCode();
        oVar.close();
        if (jSONObjectM == null) {
            ld.t.a("Target", "TargetExtension", "processTargetRequestResponse - (%s)", "Null response Json");
            a0(list, event);
            return;
        }
        if (!ae.m.a(strI)) {
            if (strI.contains("Notification")) {
                this.g.b();
            }
            ld.t.b("Target", "TargetExtension", "Errors returned in Target response: " + strI, new Object[0]);
            a0(list, event);
            return;
        }
        if (responseCode != 200) {
            ld.t.b("Target", "TargetExtension", "processTargetRequestResponse - (%) Error (%s), Error code (%s)", "Errors returned in Target response: ", strI, Integer.valueOf(responseCode));
            a0(list, event);
            return;
        }
        this.g.b();
        this.g.C(false);
        f0(this.h.l(jSONObjectM));
        this.g.A(this.h.h(jSONObjectM));
        a().c(this.g.d(), event);
        Map<String, JSONObject> mapA = this.h.a(jSONObjectM);
        if (z.d(mapA)) {
            a0(list, event);
            return;
        }
        this.g.y(mapA);
        for (v vVar : list) {
            if (mapA.containsKey(vVar.e())) {
                JSONObject jSONObject = mapA.get(vVar.e());
                String strC = this.h.c(jSONObject);
                Map<String, Object> mapK = this.h.k(jSONObject);
                Map<String, String> mapB = this.h.b(jSONObject);
                Map<String, String> mapE = this.h.e(jSONObject);
                if (!z.d(mapE)) {
                    r(this.h.f(jSONObject, this.g.n()));
                }
                if (ae.m.a(strC)) {
                    strC = vVar.d();
                }
                t(strC, mapE, mapB, mapK, vVar.f(), event);
            } else {
                t(vVar.d(), null, null, null, vVar.f(), event);
            }
        }
    }

    private void U() {
        f0(null);
        e0(null);
        this.g.A(null);
        this.g.x();
    }

    private Map<String, Object> W(Event event) {
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedStateResultG != null) {
            return sharedStateResultG.b();
        }
        return null;
    }

    private Map<String, Object> X(Event event) {
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.eventhub", event, false, SharedStateResolution.ANY);
        if (sharedStateResultG != null) {
            return sharedStateResultG.b();
        }
        return null;
    }

    private Map<String, Object> Y(Event event) {
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.identity", event, false, SharedStateResolution.ANY);
        if (sharedStateResultG != null) {
            return sharedStateResultG.b();
        }
        return null;
    }

    private Map<String, Object> Z(Event event) {
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.lifecycle", event, false, SharedStateResolution.ANY);
        if (sharedStateResultG != null) {
            return sharedStateResultG.b();
        }
        return null;
    }

    private void a0(List<v> list, Event event) {
        if (z.c(list)) {
            ld.t.a("Target", "TargetExtension", "runDefaultCallbacks - Batch requests are (%s)", list == null ? "null" : "empty");
            return;
        }
        for (v vVar : list) {
            t(vVar.d(), null, null, null, vVar.f(), event);
        }
    }

    private String b0(List<v> list, List<p> list2, o oVar, Map<String, Object> map, Map<String, Object> map2, Event event, ld.w wVar) {
        if (this.c == null) {
            ld.t.b("Target", "TargetExtension", "Unable to send target request, Network service is not available", new Object[0]);
            return "Unable to send target request, Network service is not available";
        }
        if (this.i == null) {
            ld.t.b("Target", "TargetExtension", "Couldn't initialize the target request builder for this request", new Object[0]);
            return "Couldn't initialize the target request builder for this request";
        }
        JSONObject jSONObjectQ = this.i.q(list2, list, oVar, this.g.k(), !ae.m.a(this.g.m()) ? this.g.m() : ae.b.q(event.o(), "at_property", ""), map2, y(map));
        if (ae.g.c(jSONObjectQ)) {
            ld.t.b("Target", "TargetExtension", "sendTargetRequest - Unable to send target request, Payload json is (%s)", jSONObjectQ == null ? "null" : "empty");
            return "Failed to generate the Target request payload";
        }
        Map<String, Object> mapX = X(event);
        HashMap map3 = new HashMap();
        map3.put("Content-Type", "application/json");
        map3.put("X-EXC-SDK", A(mapX));
        map3.put("X-EXC-SDK-Version", B(mapX));
        int iJ = this.g.j();
        String strC = C();
        String string = jSONObjectQ == null ? jSONObjectQ.toString() : JSONObjectInstrumentation.toString(jSONObjectQ);
        ld.x xVar = new ld.x(strC, ld.r.POST, string.getBytes(StandardCharsets.UTF_8), map3, iJ, iJ);
        ld.t.a("Target", "TargetExtension", "sendTargetRequest - Target request was sent with url %s, body %s", strC, string);
        this.c.a(xVar, wVar);
        return null;
    }

    private void g0(String str) {
        String strP = P();
        if (strP != null) {
            ld.t.a("Target", "setupPreviewMode - Target is not enabled, cannot enter in preview mode: %s", strP, new Object[0]);
        } else if (this.g.t()) {
            this.j.d(this.g.e(), str);
        } else {
            ld.t.a("Target", "TargetExtension", "setupPreviewMode - Target Preview is disabled, please change the configuration and try again", new Object[0]);
        }
    }

    private boolean h0(String str, String str2) {
        if (str == null && str2 == null) {
            ld.t.a("Target", "TargetExtension", "tntIdValuesAreEqual - old and new tntId is null.", new Object[0]);
            return true;
        }
        if (str == null || str2 == null) {
            ld.t.a("Target", "TargetExtension", "tntIdValuesAreEqual - %s is null.", str == null ? "oldId" : "newId");
            return false;
        }
        if (str.equals(str2)) {
            ld.t.a("Target", "TargetExtension", "tntIdValuesAreEqual - old tntId is equal to new tntId.", new Object[0]);
            return true;
        }
        ld.t.a("Target", "TargetExtension", "tntIdValuesAreEqual - old tntId is not equal to new tntId.", new Object[0]);
        return false;
    }

    public static /* synthetic */ void j(TargetExtension targetExtension, Event event, ld.o oVar) {
        if (oVar == null) {
            targetExtension.getClass();
            ld.t.f("Target", "TargetExtension", "prefetchMboxContent - Unable to prefetch mbox content, Error %s", "Unable to open connection");
            targetExtension.u("Unable to open connection", event);
            return;
        }
        JSONObject jSONObjectM = targetExtension.h.m(oVar);
        String strI = targetExtension.h.i(jSONObjectM);
        int responseCode = oVar.getResponseCode();
        oVar.close();
        if (jSONObjectM == null) {
            ld.t.a("Target", "TargetExtension", "prefetchMboxContent - (%s)Null response Json", new Object[0]);
            targetExtension.u(String.format("%s %s", "Null response Json", strI), event);
            return;
        }
        if (!ae.m.a(strI)) {
            if (strI.contains("Notification")) {
                targetExtension.g.b();
            }
            ld.t.b("Target", "TargetExtension", "Errors returned in Target response: " + strI, new Object[0]);
            targetExtension.u("Errors returned in Target response: " + strI, event);
            return;
        }
        if (responseCode != 200) {
            ld.t.f("Target", "TargetExtension", "prefetchMboxContent - Unable to prefetch mbox content, Error %s", "Errors returned in Target response: " + responseCode);
            targetExtension.u("Errors returned in Target response: ", event);
            return;
        }
        targetExtension.g.b();
        targetExtension.g.C(false);
        targetExtension.f0(targetExtension.h.l(jSONObjectM));
        targetExtension.g.A(targetExtension.h.h(jSONObjectM));
        targetExtension.a().c(targetExtension.g.d(), event);
        Map<String, JSONObject> mapD = targetExtension.h.d(jSONObjectM);
        if (z.d(mapD)) {
            ld.t.a("Target", "TargetExtension", "No prefetch mbox content in Target response", new Object[0]);
            targetExtension.u("No prefetch mbox content in Target response", event);
        } else {
            targetExtension.g.v(mapD);
            targetExtension.g.w();
            ld.t.a("Target", "TargetExtension", "prefetchMboxContent - Current cached mboxes : %s, size: %d", Arrays.toString(targetExtension.g.l().keySet().toArray()), Integer.valueOf(targetExtension.g.l().size()));
            targetExtension.u(null, event);
        }
    }

    private boolean o(JSONObject jSONObject, o oVar, Map<String, Object> map, long j) {
        if (this.i == null) {
            ld.t.b("Target", "TargetExtension", "Couldn't initialize the target request builder for this request", new Object[0]);
            return false;
        }
        JSONObject jSONObjectD = this.i.d(jSONObject, oVar, j, y(map));
        if (jSONObjectD == null) {
            ld.t.a("Target", "addClickedNotificationToList - %s", "No click notifications are available to send", new Object[0]);
            return false;
        }
        this.g.a(jSONObjectD);
        return true;
    }

    private boolean p(String str, JSONObject jSONObject, o oVar, Map<String, Object> map, long j) {
        if (this.i == null) {
            ld.t.b("Target", "TargetExtension", "Couldn't initialize the target request builder for this request", new Object[0]);
            return false;
        }
        JSONObject jSONObjectH = this.i.h(str, jSONObject, oVar, j, y(map));
        if (jSONObjectH == null) {
            ld.t.a("Target", "addDisplayNotification - No display notifications are available to send for mbox %s", str, new Object[0]);
            return false;
        }
        this.g.a(jSONObjectH);
        return true;
    }

    private void q(List<v> list, o oVar, Map<String, Object> map, Map<String, Object> map2, final Event event) {
        if (z.c(list)) {
            ld.t.f("Target", "TargetExtension", "batchRequests - Unable to process the batch requests, Target Batch Requests are %s.", list == null ? "null" : "empty");
            a0(list, event);
            return;
        }
        String strP = P();
        if (strP != null) {
            ld.t.f("Target", "TargetExtension", "batchRequests - Unable to process the batch requests, Error - %s", strP);
            a0(list, event);
            return;
        }
        if (!M()) {
            ld.t.f("Target", "TargetExtension", "Current cached mboxes : %s, size: %d", Arrays.toString(this.g.l().keySet().toArray()), Integer.valueOf(this.g.l().size()));
            list = Q(list, event);
        }
        final List<v> list2 = list;
        if (z.c(list2) && this.g.k().isEmpty()) {
            ld.t.f("Target", "TargetExtension", "Unable to process the batch requests, requests and notifications are empty", new Object[0]);
        } else {
            if (ae.m.a(b0(list2, null, oVar, map, map2, event, new ld.w() { // from class: com.adobe.marketing.mobile.target.h
                @Override // ld.w
                public final void a(ld.o oVar2) {
                    this.a.T(list2, oVar2, event);
                }
            }))) {
                return;
            }
            ld.t.a("Target", "TargetExtension", "batchRequests - Unable to open connection", new Object[0]);
            a0(list2, event);
        }
    }

    private void u(String str, Event event) {
        HashMap map = new HashMap();
        map.put("prefetcherror", str);
        map.put("prefetchresult", Boolean.valueOf(str == null));
        ld.t.e("Target", "TargetExtension", "dispatchMboxContent - Dispatching - Target response content event", new Object[0]);
        a().e(new Event.Builder("TargetPrefetchResponse", "com.adobe.eventType.target", "com.adobe.eventSource.responseContent").d(map).c(event).a());
    }

    private void w(boolean z, Map<String, Object> map, Event event) {
        if (z) {
            v(map, event);
        }
    }

    private String x(String str) {
        String strGroup;
        if (ae.m.a(str)) {
            ld.t.a("Target", "TargetExtension", "extractEdgeHost - Cannot extract Edge host from the provided tntId as it is null or empty.", new Object[0]);
            return null;
        }
        Matcher matcher = Pattern.compile("(?<=[0-9A-Fa-f-]\\.)([\\d][^\\D]*)(?=_)").matcher(str);
        if (matcher.find()) {
            strGroup = matcher.group();
            ld.t.a("Target", "TargetExtension", "extractEdgeHost - Provided tntId (%s) contains location hint (%s).", str, strGroup);
        } else {
            strGroup = null;
        }
        if (ae.m.a(strGroup)) {
            return null;
        }
        String str2 = String.format("%s.tt.omtrdc.net", String.format("mboxedge%s", strGroup));
        ld.t.a("Target", "TargetExtension", "extractEdgeHost - Edge host (%s) is derived from the provided tntId (%s).", str2, strGroup);
        return str2;
    }

    private Map<String, String> y(Map<String, Object> map) {
        if (z.d(map)) {
            ld.t.a("Target", "TargetExtension", "getLifecycleDataForTarget - lifecycleData is (%s)", map == null ? "null" : "empty");
            return null;
        }
        HashMap map2 = new HashMap(ae.b.s(map, "lifecyclecontextdata", null));
        HashMap map3 = new HashMap();
        for (Map.Entry<String, String> entry : b.a.entrySet()) {
            String str = (String) map2.get(entry.getKey());
            if (!ae.m.a(str)) {
                map3.put(entry.getValue(), str);
                map2.remove(entry.getKey());
            }
        }
        map3.putAll(map2);
        return map3;
    }

    private w z() {
        ld.j jVar = this.b;
        if (jVar != null) {
            return new w(jVar, this.j, this.g);
        }
        ld.t.b("Target", "TargetExtension", "Couldn't initialize the target request builder for this request Device Info services are not available", new Object[0]);
        return null;
    }

    void D(Event event) {
        ld.t.e("Target", "TargetExtension", "handleConfigurationResponse - event %s type: %s source: %s ", event.q(), event.w(), event.t());
        if (this.g.i() == MobilePrivacyStatus.OPT_OUT) {
            ld.t.a("Target", "TargetExtension", "handleConfigurationResponse - Clearing saved identities", new Object[0]);
            U();
            a().c(this.g.d(), event);
        }
    }

    void E(Event event) {
        if (z.d(event.o())) {
            ld.t.f("Target", "TargetExtension", "handleGenericDataOSEvent - Failed to process Generic os event, event data is null/ empty.", new Object[0]);
            return;
        }
        String strQ = ae.b.q(event.o(), "deeplink", null);
        if (ae.m.a(strQ)) {
            return;
        }
        g0(strQ);
    }

    void F(final Event event) {
        JSONObject jSONObject;
        ld.t.e("Target", "TargetExtension", "handleLocationClicked - event %s type: %s source: %s ", event.q(), event.w(), event.t());
        String strP = P();
        if (strP != null) {
            ld.t.f("Target", "TargetExtension", "Unable to send click notification: " + strP, new Object[0]);
            return;
        }
        Map<String, Object> mapO = event.o();
        if (z.d(mapO)) {
            ld.t.b("Target", "TargetExtension", "Location clicked unsuccessful, event data is null or empty ", new Object[0]);
            return;
        }
        String strQ = ae.b.q(mapO, "name", null);
        if (ae.m.a(strQ)) {
            ld.t.b("Target", "TargetExtension", "Location clicked unsuccessful MboxName is either null or empty", new Object[0]);
            return;
        }
        if (this.g.l().containsKey(strQ)) {
            jSONObject = this.g.l().get(strQ);
        } else {
            if (!this.g.h().containsKey(strQ)) {
                ld.t.f("Target", "TargetExtension", "Unable to send click notification: No cached mbox found for %s", strQ);
                return;
            }
            jSONObject = this.g.h().get(strQ);
        }
        JSONObject jSONObjectG = this.h.g(jSONObject);
        if (jSONObjectG == null) {
            ld.t.f("Target", "Unable to send click notification: No click metric found on mbox: %s", strQ, new Object[0]);
            return;
        }
        o oVarA = o.a(ae.b.v(Object.class, mapO, "targetparams", null));
        Map<String, Object> mapZ = Z(event);
        Map<String, Object> mapY = Y(event);
        if (!o(jSONObject, oVarA, mapZ, event.u())) {
            ld.t.a("Target", "TargetExtension", "handleLocationClicked - %s mBox not added for click notification", strQ);
            return;
        }
        Map<String, String> mapE = this.h.e(jSONObjectG);
        if (!z.d(mapE)) {
            r(this.h.n(mapE, this.g.n()));
        }
        b0(null, null, oVarA, mapZ, mapY, event, new ld.w() { // from class: com.adobe.marketing.mobile.target.j
            @Override // ld.w
            public final void a(ld.o oVar) {
                this.a.R(oVar, event);
            }
        });
    }

    void G(final Event event) {
        TargetExtension targetExtension;
        ld.t.e("Target", "TargetExtension", "handleLocationsDisplayed - event %s type: %s source: %s ", event.q(), event.w(), event.t());
        String strP = P();
        if (strP != null) {
            ld.t.a("Target", "TargetExtension", "Unable to send display notification: %s", strP);
            return;
        }
        Map<String, Object> mapO = event.o();
        List<String> listR = ae.b.r(mapO, "names", null);
        if (z.c(listR)) {
            ld.t.f("Target", "TargetExtension", "Location displayed unsuccessful (%s) ", "MboxNames List is either null or empty");
            return;
        }
        o oVarA = o.a(ae.b.v(Object.class, mapO, "targetparams", null));
        Map<String, Object> mapZ = Z(event);
        Map<String, Object> mapY = Y(event);
        for (String str : listR) {
            if (!ae.m.a(str) && !this.g.h().containsKey(str)) {
                if (this.g.l().containsKey(str)) {
                    JSONObject jSONObject = this.g.l().get(str);
                    targetExtension = this;
                    if (targetExtension.p(str, jSONObject, oVarA, mapZ, event.u())) {
                        targetExtension.r(targetExtension.h.f(jSONObject, targetExtension.g.n()));
                    } else {
                        ld.t.a("Target", "TargetExtension", "handleLocationsDisplayed - %s mBox not added for display notification.", str);
                    }
                } else {
                    targetExtension = this;
                    ld.t.a("Target", "TargetExtension", "Unable to send display notification: %sNo cached mbox found for %s", str);
                }
                this = targetExtension;
            }
        }
        final TargetExtension targetExtension2 = this;
        if (targetExtension2.g.k().isEmpty()) {
            ld.t.a("Target", "TargetExtension", "handleLocationsDisplayed - No display notifications are available to send", new Object[0]);
        } else {
            targetExtension2.b0(null, null, oVarA, mapZ, mapY, event, new ld.w() { // from class: com.adobe.marketing.mobile.target.i
                @Override // ld.w
                public final void a(ld.o oVar) {
                    this.a.R(oVar, event);
                }
            });
        }
    }

    void H(List<p> list, Event event) {
        ld.t.e("Target", "TargetExtension", "handleMboxPrefetch - Prefetched mbox event details - event %s type: %s source: %s ", event.q(), event.w(), event.t());
        if (!M()) {
            O(list, o.a(ae.b.v(Object.class, event.o(), "targetparams", null)), Z(event), Y(event), event);
        } else {
            ld.t.f("Target", "TargetExtension", "Target prefetch can't be used while in preview mode", new Object[0]);
            u("Target prefetch can't be used while in preview mode", event);
        }
    }

    void I(final Event event) {
        ld.t.e("Target", "TargetExtension", "Processing the raw Target request - event %s type: %s source: %s ", event.q(), event.w(), event.t());
        Map<String, Object> mapO = event.o();
        try {
            Map<String, Object> mapJ = ae.b.j(Object.class, mapO, "id");
            Map<String, Object> mapJ2 = ae.b.j(Object.class, mapO, "context");
            Map<String, Object> mapJ3 = ae.b.j(Object.class, mapO, "experienceCloud");
            Map<String, Object> mapJ4 = ae.b.j(Object.class, mapO, "execute");
            Map<String, Object> mapJ5 = ae.b.j(Object.class, mapO, "prefetch");
            List<Map<String, Object>> listI = ae.b.i(Object.class, mapO, "notifications");
            boolean z = (mapJ5 == null && mapJ4 == null) ? false : true;
            if (this.c == null) {
                ld.t.b("Target", "TargetExtension", "handleRawRequest - (%s)", "Unable to send target request, Network service is not available");
                w(z, null, event);
                return;
            }
            if (this.i == null) {
                ld.t.b("Target", "TargetExtension", "handleRawRequest - (%s)", "Couldn't initialize the target request builder for this request");
                w(z, null, event);
                return;
            }
            String strM = this.g.m();
            if (ae.m.a(strM)) {
                Map mapJ6 = ae.b.j(Object.class, mapO, "property");
                if (!z.d(mapJ6)) {
                    strM = ae.b.q(mapJ6, NotificationUtils.KEY_TOKEN, "");
                }
            }
            String str = strM;
            long jG = this.g.g();
            if (jG == 0) {
                jG = ae.b.p(mapO, "environmentId", 0L);
            }
            String strP = P();
            if (strP != null) {
                ld.t.f("Target", "TargetExtension", "handleRawRequest - ", strP);
                w(z, null, event);
                return;
            }
            final boolean z2 = z;
            JSONObject jSONObjectR = this.i.r(this.i.g(mapJ, mapJ2, mapJ3, jG, Y(event)), mapJ5, mapJ4, listI, str);
            if (ae.g.c(jSONObjectR)) {
                ld.t.f("Target", "TargetExtension", "handleRawRequest - Cannot send raw Target request, payload json is null or empty.", new Object[0]);
                w(z2, null, event);
                return;
            }
            Map<String, Object> mapX = X(event);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("X-EXC-SDK", A(mapX));
            map.put("X-EXC-SDK-Version", B(mapX));
            String strC = C();
            String string = jSONObjectR == null ? jSONObjectR.toString() : JSONObjectInstrumentation.toString(jSONObjectR);
            byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
            int iJ = this.g.j();
            ld.x xVar = new ld.x(strC, ld.r.POST, bytes, map, iJ, iJ);
            ld.t.a("Target", "handleRawRequest - Target request was sent with url %s, body %s", strC, string);
            this.c.a(xVar, new ld.w() { // from class: com.adobe.marketing.mobile.target.l
                @Override // ld.w
                public final void a(ld.o oVar) {
                    this.a.S(oVar, z2, event);
                }
            });
        } catch (ae.c e) {
            ld.t.a("Target", "TargetExtension", "handleRawRequest - Cannot process the raw Target request, the provided request data is invalid (%s).", e.getMessage());
        }
    }

    void J(Event event) {
        if (z.d(event.o())) {
            ld.t.f("Target", "TargetExtension", "handleTargetRequestContentEvent - Failed to process Target request content event, event data is null/ empty.", new Object[0]);
            return;
        }
        Map<String, Object> mapO = event.o();
        if (ae.b.l(mapO, "israwevent", false)) {
            I(event);
            return;
        }
        if (mapO.containsKey("prefetch")) {
            try {
                List list = (List) mapO.get("prefetch");
                if (z.c(list)) {
                    ld.t.f("Target", "TargetExtension", "handleTargetRequestContentEvent -Failed to retrieve Target Prefetch list (%s)", "Empty or null prefetch requests list");
                    u("Empty or null prefetch requests list", event);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    p pVarA = p.a((Map) it.next());
                    if (pVarA != null) {
                        arrayList.add(pVarA);
                    }
                }
                H(arrayList, event);
                return;
            } catch (ClassCastException e) {
                ld.t.f("Target", "TargetExtension", "handleTargetRequestContentEvent -  Failed to get TargetExtension Prefetch list from event data, %s", e);
                return;
            }
        }
        if (!mapO.containsKey("request")) {
            if (ae.b.l(mapO, "islocationdisplayed", false)) {
                G(event);
                return;
            }
            if (ae.b.l(mapO, "islocationclicked", false)) {
                F(event);
                return;
            }
            String strQ = ae.b.q(mapO, "restartdeeplink", null);
            if (ae.m.a(strQ)) {
                return;
            }
            c0(strQ);
            return;
        }
        try {
            List list2 = (List) mapO.get("request");
            if (z.c(list2)) {
                ld.t.f("Target", "TargetExtension", "handleTargetRequestContentEvent -Failed to retrieve Target location content (%s)", "No valid Target Request found.");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                v vVarA = v.a((Map) it2.next());
                if (vVarA != null) {
                    arrayList2.add(vVarA);
                }
            }
            N(arrayList2, event);
        } catch (ClassCastException e2) {
            ld.t.f("Target", "TargetExtension", "handleTargetRequestContentEvent -  Failed to get Target Request list from event data, %s", e2);
        }
    }

    void K(Event event) {
        Map<String, Object> mapO = event.o();
        if (z.d(mapO)) {
            s(event);
            return;
        }
        if (mapO.containsKey("thirdpartyid")) {
            e0(ae.b.q(mapO, "thirdpartyid", null));
            a().c(this.g.d(), event);
        } else if (mapO.containsKey("tntid")) {
            f0(ae.b.q(mapO, "tntid", null));
            a().c(this.g.d(), event);
        } else if (mapO.containsKey("sessionid")) {
            d0(ae.b.q(mapO, "sessionid", null));
        }
    }

    void L(Event event) {
        if (z.d(event.o())) {
            ld.t.f("Target", "TargetExtension", "handleTargetRequestResetEvent - Failed to process Target request content event, event data is null/ empty.", new Object[0]);
            return;
        }
        Map<String, Object> mapO = event.o();
        if (ae.b.l(mapO, "resetexperience", false)) {
            V(event);
        } else if (ae.b.l(mapO, "clearcache", false)) {
            this.g.c();
        }
    }

    void N(List<v> list, Event event) {
        ld.t.e("Target", "TargetExtension", "loadRequests - event %s type: %s source: %s ", event.q(), event.w(), event.t());
        q(list, o.a(ae.b.v(Object.class, event.o(), "targetparams", null)), Z(event), Y(event), event);
    }

    List<v> Q(List<v> list, Event event) {
        ArrayList arrayList = new ArrayList();
        for (v vVar : list) {
            if (this.g.l().containsKey(vVar.e())) {
                JSONObject jSONObject = this.g.l().get(vVar.e());
                ld.t.a("Target", "TargetExtension", "processCachedTargetRequest - Cached mbox found for %s with data %s", vVar.e(), jSONObject);
                String strC = this.h.c(jSONObject);
                Map<String, String> mapE = this.h.e(jSONObject);
                Map<String, Object> mapK = this.h.k(jSONObject);
                Map<String, String> mapB = this.h.b(jSONObject);
                if (ae.m.a(strC)) {
                    strC = vVar.d();
                }
                t(strC, mapE, mapB, mapK, vVar.f(), event);
            } else {
                ld.t.a("Target", "TargetExtension", "processCachedTargetRequest - (%s) (%s) ", "No cached mbox found for %s", vVar.e());
                arrayList.add(vVar);
            }
        }
        return arrayList;
    }

    void V(Event event) {
        U();
        a().c(this.g.d(), event);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Target";
    }

    void c0(String str) {
        this.j.k(str);
    }

    void d0(String str) {
        if (this.g.i() == MobilePrivacyStatus.OPT_OUT) {
            ld.t.a("Target", "TargetExtension", "setSessionId - Cannot update Target session id due to opted out privacy status.", new Object[0]);
            return;
        }
        if (ae.m.a(str)) {
            ld.t.a("Target", "TargetExtension", "setSessionId - Removing session information from the Data store, new session id value is null or empty.", new Object[0]);
            this.g.x();
        } else {
            if (!str.equals(this.g.n())) {
                this.g.B(str);
            }
            this.g.C(false);
        }
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.module.target";
    }

    void e0(String str) {
        if (this.g.i() == MobilePrivacyStatus.OPT_OUT && !ae.m.a(str)) {
            ld.t.a("Target", "TargetExtension", "setThirdPartyIdInternal - Cannot update Target thirdPartyId due to opt out privacy status.", new Object[0]);
        } else if (this.g.r() != null && this.g.r().equals(str)) {
            ld.t.a("Target", "TargetExtension", "setThirdPartyIdInternal - New thirdPartyId value is same as the existing thirdPartyId (%s).", this.g.r());
        } else {
            ld.t.e("Target", "TargetExtension", "setThirdPartyIdInternal - Updating thirdPartyId with value (%s).", str);
            this.g.D(str);
        }
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return Target.b();
    }

    void f0(String str) {
        if (this.g.i() == MobilePrivacyStatus.OPT_OUT && !ae.m.a(str)) {
            ld.t.a("Target", "TargetExtension", "updateTntId - Cannot update Target tntId due to opt out privacy status.", new Object[0]);
            return;
        }
        if (h0(this.g.s(), str)) {
            ld.t.a("Target", "TargetExtension", "updateTntId - Won't update Target tntId as provided value is same as the existing tntId value (%s).", str);
            return;
        }
        String strX = x(str);
        if (ae.m.a(strX)) {
            ld.t.a("Target", "TargetExtension", "updateTntId - The edge host value cannot be derived from the given tntId (%s) and it is removed from the data store.", str);
            this.g.A(null);
        } else {
            ld.t.a("Target", "TargetExtension", "updateTntId - The edge host value derived from the given tntId (%s) is (%s).", str, strX);
            this.g.A(strX);
        }
        ld.t.e("Target", "TargetExtension", "setTntIdInternal - Updating tntId with value (%s).", str);
        this.g.E(str);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        a().j("com.adobe.eventType.target", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.c
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.J(event);
            }
        });
        a().j("com.adobe.eventType.target", "com.adobe.eventSource.requestReset", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.d
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.L(event);
            }
        });
        a().j("com.adobe.eventType.target", "com.adobe.eventSource.requestIdentity", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.e
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.K(event);
            }
        });
        a().j("com.adobe.eventType.generic.data", "com.adobe.eventSource.os", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.f
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.E(event);
            }
        });
        a().j("com.adobe.eventType.configuration", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.target.g
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.D(event);
            }
        });
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(Event event) {
        this.g.z(W(event));
        return this.g.p() != null;
    }

    void r(Map<String, String> map) {
        if (z.d(map)) {
            ld.t.a("Target", "TargetExtension", "dispatchAnalyticsForTargetRequest - Failed to dispatch analytics. Payload is either null or empty", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("contextdata", map);
        map2.put("action", "AnalyticsForTarget");
        map2.put("trackinternal", Boolean.TRUE);
        a().e(new Event.Builder("AnalyticsForTargetRequest", "com.adobe.eventType.analytics", "com.adobe.eventSource.requestContent").d(map2).a());
    }

    void s(Event event) {
        HashMap map = new HashMap();
        if (!ae.m.a(this.g.r())) {
            map.put("thirdpartyid", this.g.r());
        }
        if (!ae.m.a(this.g.s())) {
            map.put("tntid", this.g.s());
        }
        map.put("sessionid", this.g.n());
        a().e(new Event.Builder("TargetResponseIdentity", "com.adobe.eventType.target", "com.adobe.eventSource.responseIdentity").d(map).c(event).a());
    }

    void t(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3, String str2, Event event) {
        HashMap map4 = new HashMap();
        map4.put("content", str);
        HashMap map5 = new HashMap();
        if (map != null) {
            map5.put("analytics.payload", map);
        }
        if (map3 != null) {
            map5.put("responseTokens", map3);
        }
        if (map2 != null) {
            map5.put("clickmetric.analytics.payload", map2);
        }
        map4.put("data", map5);
        if (!ae.m.a(str2)) {
            map4.put("responsePairId", str2);
        }
        map4.put("responseEventId", event.x());
        ld.t.e("Target", "TargetExtension", "dispatchMboxContent - Dispatching - Target response content event", new Object[0]);
        a().e(new Event.Builder("TargetRequestResponse", "com.adobe.eventType.target", "com.adobe.eventSource.responseContent").d(map4).a());
    }

    void v(Map<String, Object> map, Event event) {
        HashMap map2 = new HashMap();
        map2.put("responsedata", map);
        ld.t.e("Target", "TargetExtension", "dispatchTargetRawResponse - (%s) ", "Dispatching - Target response content event");
        a().e(new Event.Builder("TargetRawResponse", "com.adobe.eventType.target", "com.adobe.eventSource.responseContent").d(map2).c(event).a());
    }

    protected TargetExtension(ExtensionApi extensionApi, y yVar, t tVar, w wVar, x xVar) {
        super(extensionApi);
        this.b = k0.f().e();
        ld.v vVarA = k0.f().d().a("ADOBEMOBILE_TARGET");
        a0 a0VarH = k0.f().h();
        this.c = a0VarH;
        pd.u uVarI = k0.f().i();
        this.d = uVarI;
        yd.a aVarJ = k0.f().j();
        this.e = aVarJ;
        Context applicationContext = k0.f().a().getApplicationContext();
        this.f = applicationContext;
        this.g = yVar == null ? new y(vVarA) : yVar;
        this.j = tVar == null ? new t(a0VarH, uVarI, aVarJ, applicationContext) : tVar;
        this.i = wVar == null ? z() : wVar;
        this.h = xVar == null ? new x() : xVar;
    }
}
