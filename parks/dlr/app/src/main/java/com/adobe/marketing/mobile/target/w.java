package com.adobe.marketing.mobile.target;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.VisitorID;
import com.apptentive.android.sdk.Version;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Instrumented
class w {
    private final ld.j a;
    private final t b;
    private final y c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VisitorID.AuthenticationState.values().length];
            a = iArr;
            try {
                iArr[VisitorID.AuthenticationState.AUTHENTICATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VisitorID.AuthenticationState.LOGGED_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    w(ld.j jVar, t tVar, y yVar) {
        this.a = jVar;
        this.b = tVar;
        this.c = yVar;
    }

    private JSONObject a(String str, o oVar, int i, o oVar2, Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("index", i);
        jSONObject.put("name", str);
        t(jSONObject, o.f(Arrays.asList(oVar, oVar2)), map);
        return jSONObject;
    }

    private JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String strC = this.a.c();
        if (strC != null) {
            jSONObject.put("id", strC);
        }
        String strA = this.a.a();
        if (strA != null) {
            jSONObject.put("name", strA);
        }
        String strE = this.a.e();
        if (strE != null) {
            jSONObject.put(Version.TYPE, strE);
        }
        return jSONObject;
    }

    private String c(VisitorID.AuthenticationState authenticationState) {
        int i = a.a[authenticationState.ordinal()];
        if (i != 1) {
            return i != 2 ? "unknown" : "logged_out";
        }
        return "authenticated";
    }

    private JSONObject e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel", "mobile");
        jSONObject.put("mobilePlatform", m());
        jSONObject.put("application", b());
        jSONObject.put("screen", s());
        String strM = this.a.m();
        if (!ae.m.a(strM)) {
            jSONObject.put("userAgent", strM);
        }
        jSONObject.put("timeOffsetInMinutes", z.b());
        return jSONObject;
    }

    private JSONArray f(List<Map<String, Object>> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map<String, Object> map : list) {
                JSONObject jSONObject = new JSONObject();
                String strQ = ae.b.q(map, "ID", null);
                if (!ae.m.a(strQ)) {
                    jSONObject.put("id", strQ);
                    String strQ2 = ae.b.q(map, "ID_TYPE", null);
                    if (!ae.m.a(strQ2)) {
                        jSONObject.put("integrationCode", strQ2);
                        jSONObject.put("authenticatedState", c(VisitorID.AuthenticationState.fromInteger(ae.b.o(map, "STATE", -1))));
                        jSONArray.put(jSONObject);
                    }
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            ld.t.f("Target", "TargetRequestBuilder", "Failed to create json node for customer visitor ids (%s)", e);
            return jSONArray;
        }
    }

    private JSONArray i(List<v> list, o oVar, Map<String, String> map) {
        w wVar;
        o oVar2;
        Map<String, String> map2;
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        for (v vVar : list) {
            try {
                wVar = this;
                oVar2 = oVar;
                map2 = map;
                try {
                    jSONArray.put(wVar.a(vVar.e(), vVar.g(), i, oVar2, map2));
                    i++;
                } catch (JSONException e) {
                    e = e;
                    ld.t.f("Target", "TargetRequestBuilder", "getExecuteMboxes -Failed to create Json Node for mbox %s (%s)", vVar.e(), e);
                }
            } catch (JSONException e2) {
                e = e2;
                wVar = this;
                oVar2 = oVar;
                map2 = map;
            }
            this = wVar;
            oVar = oVar2;
            map = map2;
        }
        return jSONArray;
    }

    private JSONObject j(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("logging", "client_side");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("analytics", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        if (!ae.m.a(str)) {
            jSONObject3.put("blob", str);
        }
        if (!ae.m.a(str2)) {
            jSONObject3.put("locationHint", str2);
        }
        if (jSONObject3.length() > 0) {
            jSONObject2.put("audienceManager", jSONObject3);
        }
        return jSONObject2;
    }

    private JSONObject k(Map<String, String> map, Map<String, String> map2) {
        HashMap map3 = new HashMap(map);
        if (map3.containsKey("at_property")) {
            map3.remove("at_property");
        }
        JSONObject jSONObject = new JSONObject(map3);
        if (map2 != null) {
            try {
                if (!map2.isEmpty()) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (JSONException e) {
                ld.t.f("Target", "TargetRequestBuilder", "getMboxParameters - Failed to append internal parameters to the target request json (%s)", e);
            }
        }
        return jSONObject;
    }

    private JSONObject l(n nVar) {
        if (nVar == null || ae.m.a(nVar.b())) {
            ld.t.a("Target", "TargetRequestBuilder", "getOrderParameters - Unable to get the order parameters, TargetOrder is null", new Object[0]);
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", nVar.b());
            if (nVar.d() != 0.0d) {
                jSONObject.put("total", nVar.d());
            }
            List<String> listC = nVar.c();
            if (listC != null && !listC.isEmpty()) {
                JSONArray jSONArray = new JSONArray("[]");
                Iterator<String> it = listC.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("purchasedProductIds", jSONArray);
            }
            return jSONObject;
        } catch (JSONException e) {
            ld.t.f("Target", "TargetRequestBuilder", "getOrderParameters - Failed to create target order parameters (%s)", e);
            return null;
        }
    }

    private JSONObject m() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("platformType", this.a.i());
        String strK = this.a.k();
        String strB = this.a.b();
        if (strB != null) {
            StringBuilder sb2 = new StringBuilder();
            if (strK != null) {
                str = strK + " ";
            } else {
                str = "";
            }
            sb2.append(str);
            sb2.append(strB);
            jSONObject.put("deviceName", sb2.toString());
        }
        ld.j.a deviceType = this.a.getDeviceType();
        if (deviceType != null && deviceType != ld.j.a.UNKNOWN) {
            jSONObject.put("deviceType", deviceType.name().toLowerCase());
        }
        return jSONObject;
    }

    private JSONArray n(List<p> list, o oVar, Map<String, String> map) {
        w wVar;
        o oVar2;
        Map<String, String> map2;
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        for (p pVar : list) {
            try {
                wVar = this;
                oVar2 = oVar;
                map2 = map;
                try {
                    jSONArray.put(wVar.a(pVar.b(), pVar.c(), i, oVar2, map2));
                    i++;
                } catch (JSONException e) {
                    e = e;
                    ld.t.f("Target", "TargetRequestBuilder", "getPrefetchMboxes - Failed to create json node for mbox %s (%s)", pVar.b(), e);
                }
            } catch (JSONException e2) {
                e = e2;
                wVar = this;
                oVar2 = oVar;
                map2 = map;
            }
            this = wVar;
            oVar = oVar2;
            map = map2;
        }
        return jSONArray;
    }

    private JSONObject o() {
        if (this.b.g() == null || this.b.f() == null) {
            return null;
        }
        try {
            return new JSONObject(this.b.f());
        } catch (JSONException e) {
            ld.t.f("Target", "TargetRequestBuilder", "getPreviewParameters - Could not compile the target preview params with the Target request (%s)", e.getMessage());
            return null;
        }
    }

    private JSONObject p(u uVar) {
        if (uVar == null || ae.m.a(uVar.c())) {
            ld.t.a("Target", "TargetRequestBuilder", "getProductParameters - Unable to get the product parameters, TargetProduct is null", new Object[0]);
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", uVar.c());
            if (ae.m.a(uVar.b())) {
                return jSONObject;
            }
            jSONObject.put("categoryId", uVar.b());
            return jSONObject;
        } catch (JSONException e) {
            ld.t.f("Target", "TargetRequestBuilder", "getProductParameters - Failed to append product parameters to the target request json (%s)", e);
            return null;
        }
    }

    private JSONObject s() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ld.j.b bVarJ = this.a.j();
        if (bVarJ != null) {
            jSONObject.put("width", bVarJ.b());
            jSONObject.put("height", bVarJ.a());
        }
        jSONObject.put("colorDepth", 32);
        int iO = this.a.o();
        if (iO != 0) {
            jSONObject.put("orientation", iO == 1 ? "portrait" : "landscape");
        }
        return jSONObject;
    }

    private void t(JSONObject jSONObject, o oVar, Map<String, String> map) throws JSONException {
        if (oVar == null) {
            ld.t.a("Target", "TargetRequestBuilder", "setTargetParametersJson - Unable to set the target parameters, TargetParamters are null", new Object[0]);
            return;
        }
        JSONObject jSONObjectK = k(oVar.c(), map);
        if (jSONObjectK.length() > 0) {
            jSONObject.put("parameters", jSONObjectK);
        }
        JSONObject jSONObject2 = new JSONObject(oVar.e());
        if (jSONObject2.length() > 0) {
            jSONObject.put("profileParameters", jSONObject2);
        }
        JSONObject jSONObjectL = l(oVar.b());
        if (jSONObjectL != null && jSONObjectL.length() > 0) {
            jSONObject.put("order", jSONObjectL);
        }
        JSONObject jSONObjectP = p(oVar.d());
        if (jSONObjectP == null || jSONObjectP.length() <= 0) {
            return;
        }
        jSONObject.put("product", jSONObjectP);
    }

    JSONObject d(JSONObject jSONObject, o oVar, long j, Map<String, String> map) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", UUID.randomUUID().toString());
            jSONObject2.put("timestamp", j);
            jSONObject2.put("type", "click");
            t(jSONObject2, oVar, map);
            if (jSONObject == null) {
                return jSONObject2;
            }
            String string = jSONObject.getString("name");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", string);
            jSONObject2.put("mbox", jSONObject3);
            JSONArray jSONArray = jSONObject.getJSONArray("metrics");
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && "click".equals(jSONObjectOptJSONObject.optString("type", "")) && !jSONObjectOptJSONObject.optString("eventToken", "").isEmpty()) {
                    jSONArray2.put(jSONObjectOptJSONObject.optString("eventToken", ""));
                }
            }
            if (jSONArray2.length() == 0) {
                throw new JSONException("Tokens list is null or empty in the view notification object");
            }
            jSONObject2.put("tokens", jSONArray2);
            return jSONObject2;
        } catch (JSONException unused) {
            ld.t.f("Target", "Failed to create click notification Json(%s)", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject), new Object[0]);
            return null;
        }
    }

    JSONObject g(Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, long j, Map<String, Object> map4) {
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (map == null || map.isEmpty()) {
                jSONObject = new JSONObject();
                if (!ae.m.a(this.c.s())) {
                    jSONObject.put("tntId", this.c.s());
                }
                if (!ae.m.a(this.c.r())) {
                    jSONObject.put("thirdPartyId", this.c.r());
                }
                String strQ = ae.b.q(map4, "mid", "");
                if (!ae.m.a(strQ)) {
                    jSONObject.put("marketingCloudVisitorId", strQ);
                }
                List<Map<String, Object>> listU = ae.b.u(Object.class, map4, "visitoridslist", null);
                if (listU != null && !listU.isEmpty()) {
                    jSONObject.put("customerIds", f(listU));
                }
            } else {
                jSONObject = new JSONObject(map);
            }
            if (jSONObject.length() > 0) {
                jSONObject2.put("id", jSONObject);
            }
            jSONObject2.put("context", (map2 == null || map2.isEmpty()) ? e() : new JSONObject(map2));
            jSONObject2.put("experienceCloud", (map3 == null || map3.isEmpty()) ? j(ae.b.q(map4, "blob", ""), ae.b.q(map4, "locationhint", "")) : new JSONObject(map3));
            if (j != 0) {
                jSONObject2.put("environmentId", j);
            }
            return jSONObject2;
        } catch (JSONException e) {
            ld.t.f("Target", "TargetRequestBuilder", "Failed to create base JSON object for Target request (%s)", e);
            return null;
        }
    }

    JSONObject h(String str, JSONObject jSONObject, o oVar, long j, Map<String, String> map) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", UUID.randomUUID().toString());
            jSONObject2.put("timestamp", j);
            jSONObject2.put("type", "display");
            t(jSONObject2, oVar, map);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", str);
            if (jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("state", "");
            if (!strOptString.isEmpty()) {
                jSONObject3.put("state", strOptString);
            }
            jSONObject2.put("mbox", jSONObject3);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && !ae.m.a(jSONObjectOptJSONObject.optString("eventToken", ""))) {
                        jSONArray.put(jSONObjectOptJSONObject.optString("eventToken", ""));
                    }
                }
                if (jSONArray.length() == 0) {
                    ld.t.a("Target", "TargetRequestBuilder", "Unable to create display notification as token is null or empty", new Object[0]);
                    return null;
                }
                jSONObject2.put("tokens", jSONArray);
            }
            return jSONObject2;
        } catch (JSONException e) {
            ld.t.f("Target", "TargetRequestBuilder", "Failed to create display notification Json(%s)", e);
            return null;
        }
    }

    JSONObject q(List<p> list, List<v> list2, o oVar, List<JSONObject> list3, String str, Map<String, Object> map, Map<String, String> map2) {
        try {
            JSONObject jSONObjectG = g(null, null, null, this.c.g(), map);
            JSONArray jSONArrayN = n(list, oVar, map2);
            if (jSONArrayN != null && jSONArrayN.length() > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mboxes", jSONArrayN);
                jSONObjectG.put("prefetch", jSONObject);
            }
            if (list3 != null && !list3.isEmpty()) {
                jSONObjectG.put("notifications", new JSONArray((Collection) list3));
            }
            JSONArray jSONArrayI = i(list2, oVar, map2);
            if (jSONArrayI != null && jSONArrayI.length() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("mboxes", jSONArrayI);
                jSONObjectG.put("execute", jSONObject2);
            }
            if (!ae.m.a(str)) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(NotificationUtils.KEY_TOKEN, str);
                jSONObjectG.put("property", jSONObject3);
            }
            JSONObject jSONObjectO = o();
            if (jSONObjectO != null) {
                Iterator<String> itKeys = jSONObjectO.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectG.put(next, jSONObjectO.get(next));
                }
            }
            return jSONObjectG;
        } catch (JSONException e) {
            ld.t.f("Target", "TargetRequestBuilder", "Failed to generate the Target request payload", e);
            return null;
        }
    }

    JSONObject r(JSONObject jSONObject, Map<String, Object> map, Map<String, Object> map2, List<Map<String, Object>> list, String str) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                ld.t.f("Target", "TargetRequestBuilder", "getRequestPayload - (%s) (%s)", "Failed to generate the Target request payload", e);
                return null;
            }
        }
        if (map != null && !map.isEmpty()) {
            jSONObject.put("prefetch", new JSONObject(map));
        }
        if (map2 != null && !map2.isEmpty()) {
            jSONObject.put("execute", new JSONObject(map2));
        }
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Map<String, Object>> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(new JSONObject(it.next()));
            }
            jSONObject.put("notifications", jSONArray);
        }
        if (!ae.m.a(str)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(NotificationUtils.KEY_TOKEN, str);
            jSONObject.put("property", jSONObject2);
        }
        JSONObject jSONObjectO = o();
        if (jSONObjectO != null) {
            Iterator<String> itKeys = jSONObjectO.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectO.get(next));
            }
        }
        return jSONObject;
    }
}
