package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.AdobeCallback;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class v {
    private final String a;
    private final o b;
    private final String c;
    private String d;
    private AdobeCallback<String> e;

    public v(String str, o oVar, String str2, AdobeCallback<String> adobeCallback) {
        this.a = str;
        this.b = oVar;
        this.c = str2;
        this.e = adobeCallback;
    }

    static v a(Map<String, Object> map) {
        if (z.d(map)) {
            ed.t.a("Target", "TargetProduct", "Cannot create TargetRequest object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            String strE = td.b.e(map, "name");
            Map mapJ = td.b.j(Object.class, map, "targetparams");
            String strE2 = td.b.e(map, "defaultContent");
            String strE3 = td.b.e(map, "responsePairId");
            v vVar = new v(strE, o.a(mapJ), strE2, null);
            vVar.h(strE3);
            return vVar;
        } catch (td.c unused) {
            ed.t.f("Target", "TargetProduct", "Cannot create TargetRequest object, provided data contains invalid fields.", new Object[0]);
            return null;
        }
    }

    public AdobeCallback<String> b() {
        return this.e;
    }

    public a c() {
        return null;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        v vVar = (v) obj;
        String str = this.a;
        if (str == null ? vVar.a != null : !str.equals(vVar.a)) {
            return false;
        }
        o oVar = this.b;
        if (oVar == null ? vVar.b != null : !oVar.equals(vVar.b)) {
            return false;
        }
        String str2 = this.c;
        if (str2 == null ? vVar.c != null : !str2.equals(vVar.c)) {
            return false;
        }
        String str3 = this.d;
        if (str3 == null ? vVar.d != null : !str3.equals(vVar.d)) {
            return false;
        }
        AdobeCallback<String> adobeCallback = this.e;
        return adobeCallback == null ? vVar.e == null : adobeCallback.equals(vVar.e);
    }

    String f() {
        return this.d;
    }

    o g() {
        return this.b;
    }

    public void h(String str) {
        this.d = str;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.e, null, this.c, this.d);
    }

    public Map<String, Object> i() {
        HashMap map = new HashMap();
        map.put("name", this.a);
        map.put("defaultContent", this.c);
        map.put("responsePairId", this.d);
        o oVar = this.b;
        if (oVar != null) {
            map.put("targetparams", oVar.g());
        }
        return map;
    }
}
