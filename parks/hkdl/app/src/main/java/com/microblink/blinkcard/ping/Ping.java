package com.microblink.blinkcard.ping;

import androidx.annotation.Keep;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class Ping {
    private final String a;
    private final String b;
    private final String c;
    private HashMap d = new HashMap();

    @Keep
    public Ping(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static Ping a(JSONObject jSONObject) throws JSONException {
        Ping ping = new Ping(jSONObject.getString("payload"), jSONObject.getString("signature"), jSONObject.getString("signatureVersion"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("extra");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject2.getString(next));
        }
        ping.d = map;
        return ping;
    }

    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("payload", this.a);
        jSONObject.put("signature", this.b);
        jSONObject.put("signatureVersion", this.c);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : this.d.entrySet()) {
            jSONObject2.put((String) entry.getKey(), entry.getValue());
        }
        jSONObject.put("extra", jSONObject2);
        return jSONObject;
    }

    public final void c(HashMap map) {
        this.d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Ping ping = (Ping) obj;
        String str = this.a;
        if (str == null ? ping.a != null : !str.equals(ping.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? ping.b != null : !str2.equals(ping.b)) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null ? ping.c == null : str3.equals(ping.c)) {
            return this.d.equals(ping.d);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        HashMap map = this.d;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }
}
