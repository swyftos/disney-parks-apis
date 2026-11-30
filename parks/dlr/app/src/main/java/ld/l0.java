package ld;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@SuppressLint({"CommitPrefEdits"})
@Instrumented
class l0 implements v {
    private static final String c = "l0";
    private final SharedPreferences a;
    private final SharedPreferences.Editor b;

    l0(SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        this.a = sharedPreferences;
        this.b = editor;
    }

    private void c() {
        if (this.b.commit()) {
            return;
        }
        t.b("Services", c, "Android SharedPreference unable to commit the persisted data", new Object[0]);
    }

    @Override // ld.v
    public void a(String str, Map<String, String> map) {
        try {
            this.b.putString(str, JSONObjectInstrumentation.toString(new JSONObject(map)));
            c();
        } catch (NullPointerException unused) {
            t.b("Services", c, "Map contains null key.", new Object[0]);
        }
    }

    @Override // ld.v
    public Map<String, String> b(String str) {
        String string = this.a.getString(str, null);
        HashMap map = new HashMap();
        if (string == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    map.put(next, jSONObject.getString(next));
                } catch (JSONException e) {
                    t.b("Services", c, String.format("Unable to convert jsonObject key %s into map, %s", next, e.getLocalizedMessage()), new Object[0]);
                }
            }
            return map;
        } catch (Exception e2) {
            t.b("Services", c, String.format("Failed to convert [%s] to String Map, %s", string, e2.getLocalizedMessage()), new Object[0]);
            return null;
        }
    }

    @Override // ld.v
    public boolean contains(String str) {
        return this.a.contains(str);
    }

    @Override // ld.v
    public boolean getBoolean(String str, boolean z) {
        return this.a.getBoolean(str, z);
    }

    @Override // ld.v
    public double getDouble(String str, double d) {
        return Double.longBitsToDouble(this.a.getLong(str, Double.doubleToRawLongBits(d)));
    }

    @Override // ld.v
    public int getInt(String str, int i) {
        return this.a.getInt(str, i);
    }

    @Override // ld.v
    public long getLong(String str, long j) {
        return this.a.getLong(str, j);
    }

    @Override // ld.v
    public String getString(String str, String str2) {
        return this.a.getString(str, str2);
    }

    @Override // ld.v
    public void remove(String str) {
        this.b.remove(str);
        c();
    }

    @Override // ld.v
    public void removeAll() {
        this.b.clear();
        c();
    }

    @Override // ld.v
    public void setBoolean(String str, boolean z) {
        this.b.putBoolean(str, z);
        c();
    }

    @Override // ld.v
    public void setDouble(String str, double d) {
        this.b.putLong(str, Double.doubleToRawLongBits(d));
        c();
    }

    @Override // ld.v
    public void setInt(String str, int i) {
        SharedPreferences.Editor editor = this.b;
        if (editor == null) {
            return;
        }
        editor.putInt(str, i);
        c();
    }

    @Override // ld.v
    public void setLong(String str, long j) {
        this.b.putLong(str, j);
        c();
    }

    @Override // ld.v
    public void setString(String str, String str2) {
        this.b.putString(str, str2);
        c();
    }
}
