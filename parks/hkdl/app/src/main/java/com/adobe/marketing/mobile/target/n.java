package com.adobe.marketing.mobile.target;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class n {
    private final String a;
    private final double b;
    private final List<String> c;

    public n(String str, double d, List<String> list) {
        this.a = str;
        this.b = d;
        this.c = list;
    }

    static n a(Map<String, Object> map) {
        if (z.d(map)) {
            ed.t.a("Target", "TargetOrder", "Cannot create TargetOrder object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            String strE = td.b.e(map, "id");
            if (!td.m.a(strE)) {
                return new n(strE, td.b.c(map, "total"), td.b.f(map, "purchasedProductIds"));
            }
            ed.t.a("Target", "TargetOrder", "Cannot create TargetOrder object, provided data Map doesn't contain valid order ID.", new Object[0]);
            return null;
        } catch (td.c e) {
            ed.t.f("Target", "TargetOrder", "Cannot create TargetOrder object, provided data contains invalid fields (%s).", e.getLocalizedMessage());
            return null;
        }
    }

    public String b() {
        return this.a;
    }

    public List<String> c() {
        return this.c;
    }

    public double d() {
        return this.b;
    }

    Map<String, Object> e() {
        HashMap map = new HashMap();
        map.put("id", this.a);
        map.put("total", Double.valueOf(this.b));
        map.put("purchasedProductIds", this.c);
        return map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            n nVar = (n) obj;
            String str = this.a;
            if (str == null ? nVar.a != null : !str.equals(nVar.a)) {
                return false;
            }
            if (this.b != nVar.b) {
                return false;
            }
            List<String> list = this.c;
            if (list != null) {
                return list.equals(nVar.c);
            }
            if (nVar.c == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, Double.valueOf(this.b), this.c);
    }
}
