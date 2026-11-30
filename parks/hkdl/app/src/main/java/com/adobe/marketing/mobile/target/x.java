package com.adobe.marketing.mobile.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class x {
    x() {
    }

    private JSONArray j(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            ed.t.a("Target", "TargetResponseParser", "getMboxesFromKey - Unable to retrieve mboxes from key, json is null", new Object[0]);
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("mboxes");
        if (jSONArrayOptJSONArray != null) {
            return jSONArrayOptJSONArray;
        }
        ed.t.a("Target", "TargetResponseParser", "getMboxesFromKey - Unable to retrieve mboxes from key, mboxes array is null", new Object[0]);
        return null;
    }

    Map<String, JSONObject> a(JSONObject jSONObject) {
        JSONArray jSONArrayJ = j(jSONObject, "execute");
        if (jSONArrayJ == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArrayJ.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayJ.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("name", "");
                if (!td.m.a(strOptString)) {
                    map.put(strOptString, jSONObjectOptJSONObject);
                }
            }
        }
        return map;
    }

    Map<String, String> b(JSONObject jSONObject) {
        return e(g(jSONObject));
    }

    String c(JSONObject jSONObject) {
        Object objOpt;
        if (jSONObject == null) {
            ed.t.a("Target", "TargetResponseParser", "extractMboxContent - unable to extract mbox contents, mbox json is null", new Object[0]);
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
        if (jSONArrayOptJSONArray == null) {
            ed.t.a("Target", "TargetResponseParser", "extractMboxContent - unable to extract mbox contents, options array is null", new Object[0]);
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String string = "";
                if (!td.m.a(jSONObjectOptJSONObject.optString("content", ""))) {
                    String strOptString = jSONObjectOptJSONObject.optString("type", "");
                    if (strOptString.equals("html")) {
                        string = jSONObjectOptJSONObject.optString("content", "");
                    } else if (strOptString.equals("json") && (objOpt = jSONObjectOptJSONObject.opt("content")) != null) {
                        string = objOpt.toString();
                    }
                    sb2.append(string);
                }
            }
        }
        return sb2.toString();
    }

    Map<String, JSONObject> d(JSONObject jSONObject) {
        JSONArray jSONArrayJ = j(jSONObject, "prefetch");
        if (jSONArrayJ == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArrayJ.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayJ.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("name", "");
                if (!td.m.a(strOptString)) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    ArrayList<String> arrayList = new ArrayList();
                    while (itKeys.hasNext()) {
                        arrayList.add(itKeys.next());
                    }
                    for (String str : arrayList) {
                        if (!m.a.contains(str)) {
                            jSONObjectOptJSONObject.remove(str);
                        }
                    }
                    map.put(strOptString, jSONObjectOptJSONObject);
                }
            }
        }
        return map;
    }

    Map<String, String> e(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("analytics")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("payload")) == null) {
            return null;
        }
        return z.e(jSONObjectOptJSONObject2);
    }

    Map<String, String> f(JSONObject jSONObject, String str) {
        return n(e(jSONObject), str);
    }

    JSONObject g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("metrics");
        if (td.g.b(jSONArrayOptJSONArray)) {
            return null;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && "click".equals(jSONObjectOptJSONObject.optString("type", null)) && !td.m.a(jSONObjectOptJSONObject.optString("eventToken", null))) {
                return jSONObjectOptJSONObject;
            }
        }
        return null;
    }

    String h(JSONObject jSONObject) {
        return jSONObject.optString("edgeHost", "");
    }

    String i(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("message", null);
    }

    Map<String, Object> k(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
        if (td.g.b(jSONArrayOptJSONArray) || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("responseTokens")) == null) {
            return null;
        }
        try {
            return td.g.e(jSONObjectOptJSONObject2);
        } catch (JSONException e) {
            ed.t.a("Target", "TargetResponseParser", "Exception (%s) is thrown when parsing response tokens to create an object Map.", e);
            return null;
        }
    }

    String l(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("id");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("tntId", "");
    }

    JSONObject m(ed.o oVar) {
        if (oVar != null) {
            try {
                String strA = td.k.a(oVar.getInputStream());
                if (td.m.a(strA)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(strA);
                ed.t.a("Target", "TargetResponseParser", "Target Response was received : %s", strA);
                return jSONObject;
            } catch (JSONException e) {
                ed.t.b("Target", "TargetResponseParser", "Unable to parse Target Response, Error (%s)", e);
            }
        }
        return null;
    }

    Map<String, String> n(Map<String, String> map, String str) {
        if (z.d(map)) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            map2.put("&&" + entry.getKey(), entry.getValue());
        }
        if (!td.m.a(str)) {
            map2.put("a.target.sessionId", str);
        }
        return map2;
    }
}
