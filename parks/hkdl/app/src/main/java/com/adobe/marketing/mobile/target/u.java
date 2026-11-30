package com.adobe.marketing.mobile.target;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class u {
    private final String a;
    private final String b;

    public u(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    static u a(Map<String, String> map) {
        if (z.d(map)) {
            ed.t.a("Target", "TargetProduct", "Cannot create TargetProduct object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            String strE = td.b.e(map, "id");
            if (!td.m.a(strE)) {
                return new u(strE, td.b.e(map, "categoryId"));
            }
            ed.t.a("Target", "TargetProduct", "Cannot create TargetProduct object, provided data Map doesn't contain valid product ID.", new Object[0]);
            return null;
        } catch (td.c unused) {
            ed.t.f("Target", "TargetProduct", "Cannot create TargetProduct object, provided data contains invalid fields.", new Object[0]);
            return null;
        }
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    Map<String, String> d() {
        HashMap map = new HashMap();
        map.put("id", this.a);
        map.put("categoryId", this.b);
        return map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            u uVar = (u) obj;
            String str = this.a;
            if (str == null ? uVar.a != null : !str.equals(uVar.a)) {
                return false;
            }
            String str2 = this.b;
            if (str2 != null) {
                return str2.equals(uVar.b);
            }
            if (uVar.b == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
