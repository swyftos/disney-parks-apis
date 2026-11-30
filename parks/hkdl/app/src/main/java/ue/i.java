package ue;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
class i {
    private Uri a;
    private String b;
    private final int c;
    private JSONObject d;

    i(int i, Uri uri, String str, JSONObject jSONObject) {
        this.a = uri;
        this.b = str;
        this.c = i;
        this.d = jSONObject;
    }

    static i a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        int i = jSONObject.getInt("requestCode");
        String string = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_URL);
        return new i(i, Uri.parse(string), jSONObject.getString("state"), jSONObject.optJSONObject("metadata"));
    }

    public JSONObject b() {
        return this.d;
    }

    int c() {
        return this.c;
    }

    String d() {
        return this.b;
    }

    Uri e() {
        return this.a;
    }

    void f(String str) {
        this.b = str;
    }

    void g(Uri uri) {
        this.a = uri;
    }

    String h() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestCode", this.c);
        jSONObject.put(MapBundleKey.MapObjKey.OBJ_URL, this.a.toString());
        jSONObject.put("state", this.b);
        JSONObject jSONObject2 = this.d;
        if (jSONObject2 != null) {
            jSONObject.put("metadata", jSONObject2);
        }
        return JSONObjectInstrumentation.toString(jSONObject);
    }
}
