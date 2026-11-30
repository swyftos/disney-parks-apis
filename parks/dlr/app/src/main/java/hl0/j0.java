package hl0;

import com.venuenext.vncoredata.utils.Utils;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class j0 {
    private int a;
    private String b;
    private Object c;
    private String d;
    private String e;

    public j0(String str, int i, String str2, String str3) {
        this.b = str;
        this.a = i;
        this.d = str2;
        this.e = str3;
    }

    public String a() {
        String string = Utils.Str.EMPTY_STRING;
        try {
            JSONObject jSONObjectC = c();
            if (jSONObjectC == null || !jSONObjectC.has("error") || !jSONObjectC.getJSONObject("error").has("message") || (string = jSONObjectC.getJSONObject("error").getString("message")) == null || string.trim().length() <= 0) {
                return string;
            }
            return string + ".";
        } catch (Exception e) {
            j.m("Caught Exception ServerResponse getFailReason: " + e.getMessage());
            return string;
        }
    }

    public String b() {
        return this.e;
    }

    public JSONObject c() {
        Object obj = this.c;
        return obj instanceof JSONObject ? (JSONObject) obj : new JSONObject();
    }

    public int d() {
        return this.a;
    }

    public void e(Object obj) {
        this.c = obj;
    }
}
