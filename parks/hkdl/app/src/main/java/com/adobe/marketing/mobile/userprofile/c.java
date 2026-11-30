package com.adobe.marketing.mobile.userprofile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import ed.k0;
import ed.t;
import ed.v;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class c {
    private final v a;
    private Map<String, Object> b = new HashMap();

    c() throws b {
        v vVarA = k0.f().d().a("ADBUserProfile");
        this.a = vVarA;
        if (vVarA == null) {
            throw new b("Failed to create a NamedCollection service with the collection name [ADBUserProfile]");
        }
    }

    private void g(String str, Object obj) {
        if (obj == null) {
            this.b.remove(str);
        } else {
            this.b.put(str, obj);
        }
    }

    void a(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.b.remove(it.next());
        }
    }

    Object b(String str) {
        return this.b.get(str);
    }

    Map<String, Object> c() {
        return Collections.unmodifiableMap(this.b);
    }

    Map<String, Object> d(String str) {
        try {
            return td.b.j(Object.class, this.b, str);
        } catch (td.c unused) {
            return null;
        }
    }

    boolean e() {
        String string = this.a.getString("user_profile", "{}");
        if (string == null) {
            return true;
        }
        try {
            this.b = a.a(new JSONObject(string));
            return true;
        } catch (JSONException e) {
            t.b("UserProfile", "PersistentProfileData", "Could not load persistent profile data: %s", e);
            return false;
        }
    }

    boolean f() {
        try {
            if (this.a == null) {
                return false;
            }
            String string = JSONObjectInstrumentation.toString(new JSONObject(this.b));
            this.a.setString("user_profile", string);
            t.e("UserProfile", "PersistentProfileData", "Profile Data is persisted : %s", string);
            return true;
        } catch (Exception e) {
            t.b("UserProfile", "PersistentProfileData", "Profile Data is not persisted : %s", e);
            return false;
        }
    }

    void h(Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            g(entry.getKey(), entry.getValue());
        }
    }
}
