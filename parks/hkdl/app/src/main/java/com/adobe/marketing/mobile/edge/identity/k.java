package com.adobe.marketing.mobile.edge.identity;

import ed.t;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class k {
    private final String a;
    private final a b;
    private final boolean c;

    public k(String str, a aVar, boolean z) {
        if (str == null) {
            throw new IllegalArgumentException("id must be non-null");
        }
        this.a = str;
        this.b = aVar == null ? a.AMBIGUOUS : aVar;
        this.c = z;
    }

    static k a(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        try {
            return new k(td.b.e(map, "id"), a.fromString(td.b.q(map, "authenticatedState", a.AMBIGUOUS.getName())), td.b.l(map, "primary", false));
        } catch (IllegalArgumentException e) {
            t.a("EdgeIdentity", "IdentityItem", "Failed to create IdentityItem from data as 'id' is null. %s", e.getLocalizedMessage());
            return null;
        } catch (td.c unused) {
            t.a("EdgeIdentity", "IdentityItem", "Failed to create IdentityItem from data.", new Object[0]);
            return null;
        }
    }

    public String b() {
        return this.a;
    }

    Map<String, Object> c() {
        HashMap map = new HashMap();
        String str = this.a;
        if (str != null) {
            map.put("id", str);
        }
        a aVar = this.b;
        if (aVar != null) {
            map.put("authenticatedState", aVar.getName());
        } else {
            map.put("authenticatedState", a.AMBIGUOUS.getName());
        }
        map.put("primary", Boolean.valueOf(this.c));
        return map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        return this.a.equalsIgnoreCase(((k) obj).a);
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{\"id\": \"");
        sb2.append(this.a);
        sb2.append("\", \"");
        sb2.append("authenticatedState");
        sb2.append("\": \"");
        a aVar = this.b;
        sb2.append(aVar == null ? "null" : aVar.getName());
        sb2.append("\", \"");
        sb2.append("primary");
        sb2.append("\": ");
        sb2.append(this.c);
        sb2.append("}");
        return sb2.toString();
    }

    public k(String str) {
        this(str, a.AMBIGUOUS, false);
    }

    public k(k kVar) {
        this(kVar.a, kVar.b, kVar.c);
    }
}
