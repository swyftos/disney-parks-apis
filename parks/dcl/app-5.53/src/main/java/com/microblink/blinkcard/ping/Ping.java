package com.microblink.blinkcard.ping;

import androidx.annotation.Keep;
import com.twilio.voice.EventKeys;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class Ping {
    private final String IlIllIlIIl;
    private final String IllIIIllII;
    private HashMap llIIIlllll = new HashMap();
    private final String llIIlIlIIl;

    @Keep
    public Ping(String str, String str2, String str3) {
        this.llIIlIlIIl = str;
        this.IlIllIlIIl = str2;
        this.IllIIIllII = str3;
    }

    public static Ping llIIlIlIIl(JSONObject jSONObject) throws JSONException {
        Ping ping = new Ping(jSONObject.getString(EventKeys.PAYLOAD), jSONObject.getString("signature"), jSONObject.getString("signatureVersion"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("extra");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject2.getString(next));
        }
        ping.llIIIlllll = map;
        return ping;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Ping ping = (Ping) obj;
        String str = this.llIIlIlIIl;
        if (str == null ? ping.llIIlIlIIl != null : !str.equals(ping.llIIlIlIIl)) {
            return false;
        }
        String str2 = this.IlIllIlIIl;
        if (str2 == null ? ping.IlIllIlIIl != null : !str2.equals(ping.IlIllIlIIl)) {
            return false;
        }
        String str3 = this.IllIIIllII;
        if (str3 == null ? ping.IllIIIllII == null : str3.equals(ping.IllIIIllII)) {
            return this.llIIIlllll.equals(ping.llIIIlllll);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.llIIlIlIIl;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.IlIllIlIIl;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.IllIIIllII;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        HashMap map = this.llIIIlllll;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final void llIIlIlIIl(HashMap map) {
        this.llIIIlllll = map;
    }

    public final JSONObject llIIlIlIIl() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(EventKeys.PAYLOAD, this.llIIlIlIIl);
        jSONObject.put("signature", this.IlIllIlIIl);
        jSONObject.put("signatureVersion", this.IllIIIllII);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : this.llIIIlllll.entrySet()) {
            jSONObject2.put((String) entry.getKey(), entry.getValue());
        }
        jSONObject.put("extra", jSONObject2);
        return jSONObject;
    }
}
