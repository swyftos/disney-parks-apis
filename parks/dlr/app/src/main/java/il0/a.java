package il0;

import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import hl0.c;
import hl0.j;
import hl0.j0;
import hl0.t;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class a {

    /* JADX INFO: renamed from: il0.a$a, reason: collision with other inner class name */
    public static class C0028a extends Exception {
        private int a;
        private String b;

        public C0028a(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }

    public static class b {
        private final String a;
        private final int b;
        String c;

        public b(String str, int i) {
            this.a = str;
            this.b = i;
        }
    }

    private boolean a(JSONObject jSONObject, String str) {
        j.l("addCommonParams post: " + jSONObject + " key: " + str);
        try {
            if (!jSONObject.has(t.UserData.getKey())) {
                jSONObject.put(t.SDK.getKey(), "android" + c.U());
            }
            if (str.equals("bnc_no_value")) {
                return false;
            }
            jSONObject.put(t.BranchKey.getKey(), str);
            return true;
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
            return false;
        }
    }

    private String b(JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        StringBuilder sb = new StringBuilder();
        if (jSONObject != null && (jSONArrayNames = jSONObject.names()) != null) {
            int length = jSONArrayNames.length();
            boolean z = true;
            for (int i = 0; i < length; i++) {
                try {
                    String string = jSONArrayNames.getString(i);
                    if (z) {
                        sb.append("?");
                        z = false;
                    } else {
                        sb.append("&");
                    }
                    String string2 = jSONObject.getString(string);
                    sb.append(string);
                    sb.append("=");
                    sb.append(string2);
                } catch (JSONException e) {
                    j.m("Caught JSONException " + e.getMessage());
                    return null;
                }
            }
        }
        return sb.toString();
    }

    private j0 g(b bVar, String str, String str2) {
        String str3 = bVar.a;
        int i = bVar.b;
        j0 j0Var = new j0(str, i, str2, Utils.Str.EMPTY_STRING);
        if (TextUtils.isEmpty(str2)) {
            j.l(String.format("returned %s", str3));
        } else {
            j.l(String.format(Locale.getDefault(), "Server returned: [%s] Status: [%d]; Data: %s", str2, Integer.valueOf(i), str3));
        }
        if (str3 != null) {
            try {
                try {
                    j0Var.e(new JSONObject(str3));
                    return j0Var;
                } catch (JSONException unused) {
                    j0Var.e(new JSONArray(str3));
                    return j0Var;
                }
            } catch (JSONException e) {
                if (str.contains(t.QRCodeTag.getKey())) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(t.QRCodeResponseString.getKey(), str3);
                        j0Var.e(jSONObject);
                    } catch (JSONException e2) {
                        j.m("Caught JSONException " + e2.getMessage());
                    }
                } else {
                    j.m("Caught JSONException " + e.getMessage());
                }
            }
        }
        return j0Var;
    }

    public abstract b c(String str) throws C0028a;

    public abstract b d(String str, JSONObject jSONObject) throws C0028a;

    public final j0 e(String str, JSONObject jSONObject, String str2, String str3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!a(jSONObject, str3)) {
            return new j0(str2, -114, Utils.Str.EMPTY_STRING, "Invalid key");
        }
        String str4 = str + b(jSONObject);
        long jCurrentTimeMillis = System.currentTimeMillis();
        j.l("getting " + str4);
        try {
            b bVarC = c(str4);
            return g(bVarC, str2, bVarC.c);
        } catch (C0028a e) {
            return new j0(str2, e.a, Utils.Str.EMPTY_STRING, e.b);
        } finally {
            if (c.P() != null) {
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                c.P().i.b(str2 + "-" + t.Branch_Round_Trip_Time.getKey(), String.valueOf(iCurrentTimeMillis));
            }
        }
    }

    public final j0 f(JSONObject jSONObject, String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!a(jSONObject, str3)) {
            return new j0(str2, -114, Utils.Str.EMPTY_STRING, "Failed to set common parameters, body: " + jSONObject + " key: " + str3);
        }
        j.l("posting to " + str);
        j.l("Post value = " + JSONObjectInstrumentation.toString(jSONObject));
        try {
            b bVarD = d(str, jSONObject);
            return g(bVarD, str2, bVarD.c);
        } catch (C0028a e) {
            return new j0(str2, e.a, Utils.Str.EMPTY_STRING, "Failed network request. " + e.b);
        } finally {
            if (c.P() != null) {
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                c.P().i.b(str2 + "-" + t.Branch_Round_Trip_Time.getKey(), String.valueOf(iCurrentTimeMillis));
            }
        }
    }
}
