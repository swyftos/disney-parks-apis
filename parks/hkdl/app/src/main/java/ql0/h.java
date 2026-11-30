package ql0;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class h {
    private static h b;
    private JSONObject a;

    public enum a {
        branchKey,
        testKey,
        liveKey,
        useTestInstance,
        enableLogging,
        deferInitForPluginRuntime,
        apiUrl,
        fbAppId,
        cppLevel,
        installReferrerFetchTimeout
    }

    private h(Context context) {
        this.a = null;
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("branch.json")));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        this.a = new JSONObject(sb.toString());
                        return;
                    }
                    sb.append(line);
                }
            } catch (FileNotFoundException unused) {
            }
        } catch (IOException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error loading branch.json: " + e.getMessage());
        } catch (JSONException e2) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e2.getMessage());
        }
    }

    public static h h(Context context) {
        if (b == null) {
            b = new h(context);
        }
        return b;
    }

    private String i() {
        a aVar = a.liveKey;
        if (!m(aVar)) {
            return null;
        }
        try {
            return this.a.getString(aVar.toString());
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return null;
        }
    }

    private String j() {
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = a.testKey;
            if (jSONObject.has(aVar.toString())) {
                return this.a.getString(aVar.toString());
            }
            return null;
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return null;
        }
    }

    public String a() {
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = a.apiUrl;
            if (jSONObject.has(aVar.toString())) {
                return this.a.getString(aVar.toString());
            }
            return null;
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return null;
        }
    }

    public String b() {
        a aVar = a.branchKey;
        if (!m(aVar) && (!m(a.liveKey) || !m(a.testKey) || !m(a.useTestInstance))) {
            return null;
        }
        try {
            if (m(aVar)) {
                return this.a.getString(aVar.toString());
            }
            return k().booleanValue() ? j() : i();
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return null;
        }
    }

    public String c() {
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = a.cppLevel;
            if (jSONObject.has(aVar.toString())) {
                return this.a.getString(aVar.toString());
            }
            return null;
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return null;
        }
    }

    public Boolean d() {
        a aVar = a.deferInitForPluginRuntime;
        if (!m(aVar)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.a.getBoolean(aVar.toString()));
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return Boolean.FALSE;
        }
    }

    public Boolean e() {
        a aVar = a.enableLogging;
        if (!m(aVar)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.a.getBoolean(aVar.toString()));
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return Boolean.FALSE;
        }
    }

    public String f() {
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = a.fbAppId;
            if (jSONObject.has(aVar.toString())) {
                return this.a.getString(aVar.toString());
            }
            return null;
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return null;
        }
    }

    public Integer g() {
        j.l("getInstallReferrerFetchTimeout " + this.a);
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = a.installReferrerFetchTimeout;
            if (jSONObject.has(aVar.toString())) {
                return Integer.valueOf(this.a.getInt(aVar.toString()));
            }
            return null;
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return null;
        }
    }

    public Boolean k() {
        a aVar = a.useTestInstance;
        if (!m(aVar)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.a.getBoolean(aVar.toString()));
        } catch (JSONException e) {
            LogInstrumentation.e("BranchJsonConfig", "Error parsing branch.json: " + e.getMessage());
            return Boolean.FALSE;
        }
    }

    public boolean l() {
        return this.a != null;
    }

    public boolean m(a aVar) {
        JSONObject jSONObject = this.a;
        return jSONObject != null && jSONObject.has(aVar.toString());
    }
}
