package com.adobe.marketing.mobile.services;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class SharedPreferencesNamedCollection implements NamedCollection {
    private static final String TAG = "SharedPreferencesNamedCollection";
    private final SharedPreferences sharedPreferences;
    private final SharedPreferences.Editor sharedPreferencesEditor;

    SharedPreferencesNamedCollection(SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        this.sharedPreferences = sharedPreferences;
        this.sharedPreferencesEditor = editor;
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public void setInt(String str, int i) {
        SharedPreferences.Editor editor = this.sharedPreferencesEditor;
        if (editor == null) {
            return;
        }
        editor.putInt(str, i);
        sharedPreferenceCommit();
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public int getInt(String str, int i) {
        return this.sharedPreferences.getInt(str, i);
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public void setString(String str, String str2) {
        this.sharedPreferencesEditor.putString(str, str2);
        sharedPreferenceCommit();
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public String getString(String str, String str2) {
        return this.sharedPreferences.getString(str, str2);
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public void setDouble(String str, double d) {
        this.sharedPreferencesEditor.putLong(str, Double.doubleToRawLongBits(d));
        sharedPreferenceCommit();
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public double getDouble(String str, double d) {
        return Double.longBitsToDouble(this.sharedPreferences.getLong(str, Double.doubleToRawLongBits(d)));
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public void setLong(String str, long j) {
        this.sharedPreferencesEditor.putLong(str, j);
        sharedPreferenceCommit();
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public long getLong(String str, long j) {
        return this.sharedPreferences.getLong(str, j);
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public void setFloat(String str, float f) {
        this.sharedPreferencesEditor.putFloat(str, f);
        sharedPreferenceCommit();
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public float getFloat(String str, float f) {
        return this.sharedPreferences.getFloat(str, f);
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public void setBoolean(String str, boolean z) {
        this.sharedPreferencesEditor.putBoolean(str, z);
        sharedPreferenceCommit();
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public boolean getBoolean(String str, boolean z) {
        return this.sharedPreferences.getBoolean(str, z);
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public void setMap(String str, Map<String, String> map) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject(map);
            SharedPreferences.Editor editor = this.sharedPreferencesEditor;
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            editor.putString(str, string);
            sharedPreferenceCommit();
        } catch (NullPointerException unused) {
            Log.error(ServiceConstants.LOG_TAG, TAG, "Map contains null key.", new Object[0]);
        }
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public Map<String, String> getMap(String str) {
        String string = this.sharedPreferences.getString(str, null);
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
                    Log.error(ServiceConstants.LOG_TAG, TAG, String.format("Unable to convert jsonObject key %s into map, %s", next, e.getLocalizedMessage()), new Object[0]);
                }
            }
            return map;
        } catch (Exception e2) {
            Log.error(ServiceConstants.LOG_TAG, TAG, String.format("Failed to convert [%s] to String Map, %s", string, e2.getLocalizedMessage()), new Object[0]);
            return null;
        }
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public boolean contains(String str) {
        return this.sharedPreferences.contains(str);
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public void remove(String str) {
        this.sharedPreferencesEditor.remove(str);
        sharedPreferenceCommit();
    }

    @Override // com.adobe.marketing.mobile.services.NamedCollection
    public void removeAll() {
        this.sharedPreferencesEditor.clear();
        sharedPreferenceCommit();
    }

    private void sharedPreferenceCommit() {
        if (this.sharedPreferencesEditor.commit()) {
            return;
        }
        Log.error(ServiceConstants.LOG_TAG, TAG, "Android SharedPreference unable to commit the persisted data", new Object[0]);
    }
}
