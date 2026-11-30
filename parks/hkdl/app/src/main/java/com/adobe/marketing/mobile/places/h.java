package com.adobe.marketing.mobile.places;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class h {
    private String a;
    private String b;
    private double c;
    private double d;
    private int e;
    private boolean f;
    private String g;
    private int h;
    private Map<String, String> i;

    protected h(h hVar) {
        if (hVar == null) {
            return;
        }
        this.a = hVar.a;
        this.b = hVar.b;
        this.c = hVar.c;
        this.d = hVar.d;
        this.e = hVar.e;
        this.f = hVar.f;
        this.h = hVar.h;
        this.g = hVar.g;
        this.i = hVar.i;
    }

    private void g(JSONObject jSONObject) throws JSONException {
        this.a = jSONObject.getString("regionid");
        this.b = jSONObject.getString("regionname");
        this.c = jSONObject.getDouble("latitude");
        this.d = jSONObject.getDouble("longitude");
        this.e = jSONObject.getInt("radius");
        this.f = jSONObject.getBoolean("useriswithin");
        this.h = jSONObject.getInt("weight");
        this.g = jSONObject.optString("libraryid", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("regionmetadata");
        if (jSONObjectOptJSONObject != null) {
            this.i = p.c(jSONObjectOptJSONObject);
        }
    }

    public boolean a(h hVar) {
        if (hVar != null) {
            int i = hVar.h;
            int i2 = this.h;
            if (i < i2) {
                return false;
            }
            return i != i2 || hVar.e >= this.e;
        }
        return true;
    }

    public boolean b() {
        return this.f;
    }

    boolean c(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            h hVar = (h) obj;
            if (Double.compare(hVar.c, this.c) == 0 && Double.compare(hVar.d, this.d) == 0 && Double.compare(hVar.e, this.e) == 0 && this.a.equals(hVar.a) && this.b.equals(hVar.b) && this.h == hVar.h && this.g.equals(hVar.g) && this.f == hVar.f) {
                return true;
            }
        }
        return false;
    }

    public String d() {
        return this.a;
    }

    public Map<String, String> e() {
        return this.i;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (!c(hVar)) {
            return false;
        }
        Map<String, String> map = this.i;
        if (map != null) {
            return map.equals(hVar.i);
        }
        return hVar.i == null;
    }

    public String f() {
        return this.b;
    }

    protected void h(Map<String, String> map) {
        this.i = map;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        long jDoubleToLongBits = Double.doubleToLongBits(this.c);
        int i = (iHashCode * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.d);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.e);
        int i3 = ((i2 * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        Map<String, String> map = this.i;
        return i3 + (map != null ? map.hashCode() : 0);
    }

    public void i(boolean z) {
        this.f = z;
    }

    String j() {
        return JSONObjectInstrumentation.toString(new JSONObject(k()));
    }

    Map<String, Object> k() {
        HashMap map = new HashMap();
        map.put("regionid", this.a);
        map.put("regionname", this.b);
        map.put("latitude", Double.valueOf(this.c));
        map.put("longitude", Double.valueOf(this.d));
        map.put("radius", Integer.valueOf(this.e));
        map.put("regionmetadata", this.i);
        map.put("useriswithin", Boolean.valueOf(this.f));
        map.put("libraryid", this.g);
        map.put("weight", Integer.valueOf(this.h));
        return map;
    }

    protected h(String str) throws JSONException {
        g(new JSONObject(str));
    }

    protected h(JSONObject jSONObject) throws JSONException {
        g(jSONObject);
    }

    protected h(String str, String str2, double d, double d2, int i, String str3, int i2, Map<String, String> map) {
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = d2;
        this.e = i;
        this.g = str3;
        this.h = i2;
        this.i = map;
    }

    protected h(String str, String str2, double d, double d2, int i, String str3, int i2) {
        this(str, str2, d, d2, i, str3, i2, null);
    }
}
