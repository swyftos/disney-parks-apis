package com.adobe.marketing.mobile.edge.identity;

import ed.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class l {
    private final Map<String, List<k>> a = new HashMap();

    private void c(k kVar, String str, boolean z) {
        if (td.m.a(kVar.b())) {
            t.a("EdgeIdentity", "IdentityMap", "Unable to add IdentityItem to IdentityMap with null or empty identifier value: %s", kVar);
            return;
        }
        List<k> arrayList = this.a.containsKey(str) ? this.a.get(str) : new ArrayList<>();
        int iIndexOf = arrayList.indexOf(kVar);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, kVar);
        } else if (z) {
            arrayList.add(0, kVar);
        } else {
            arrayList.add(kVar);
        }
        this.a.put(str, arrayList);
    }

    static l f(Map<String, Object> map) {
        Map mapV;
        if (td.h.a(map) || (mapV = td.b.v(Object.class, map, "identityMap", null)) == null) {
            return null;
        }
        l lVar = new l();
        for (String str : mapV.keySet()) {
            List listU = td.b.u(Object.class, mapV, str, null);
            if (listU != null) {
                Iterator it = listU.iterator();
                while (it.hasNext()) {
                    k kVarA = k.a((Map) it.next());
                    if (kVarA != null) {
                        lVar.c(kVarA, str, false);
                    }
                }
            }
        }
        return lVar;
    }

    private void l(k kVar, String str) {
        if (this.a.containsKey(str)) {
            List<k> list = this.a.get(str);
            list.remove(kVar);
            if (list.isEmpty()) {
                this.a.remove(str);
            }
        }
    }

    public void a(k kVar, String str) {
        b(kVar, str, false);
    }

    void b(k kVar, String str, boolean z) {
        if (kVar == null) {
            t.a("EdgeIdentity", "IdentityMap", "Add item ignored as must contain a non-null IdentityItem.", new Object[0]);
        } else if (td.m.a(str)) {
            t.a("EdgeIdentity", "IdentityMap", "Add item ignored as must contain a non-null/non-empty namespace.", new Object[0]);
        } else {
            c(kVar, str, z);
        }
    }

    Map<String, Object> d(boolean z) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (String str : this.a.keySet()) {
            ArrayList arrayList = new ArrayList();
            Iterator<k> it = this.a.get(str).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().c());
            }
            map2.put(str, arrayList);
        }
        if (map2.isEmpty() && !z) {
            return map;
        }
        map.put("identityMap", map2);
        return map;
    }

    boolean e(String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : this.a.keySet()) {
            if (str.equalsIgnoreCase(str2)) {
                arrayList.add(str2);
                z = true;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.a.remove((String) it.next());
        }
        return z;
    }

    public List<k> g(String str) {
        List<k> list;
        ArrayList arrayList = new ArrayList();
        if (!td.m.a(str) && (list = this.a.get(str)) != null) {
            Iterator<k> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new k(it.next()));
            }
        }
        return arrayList;
    }

    public boolean h() {
        return this.a.isEmpty();
    }

    void i(l lVar) {
        if (lVar == null) {
            return;
        }
        for (String str : lVar.a.keySet()) {
            Iterator<k> it = lVar.a.get(str).iterator();
            while (it.hasNext()) {
                a(it.next(), str);
            }
        }
    }

    void j(l lVar) {
        if (lVar == null) {
            return;
        }
        for (String str : lVar.a.keySet()) {
            Iterator<k> it = lVar.a.get(str).iterator();
            while (it.hasNext()) {
                k(it.next(), str);
            }
        }
    }

    public void k(k kVar, String str) {
        if (kVar == null) {
            t.a("EdgeIdentity", "IdentityMap", "Remove item ignored as must contain a non-null IdentityItem.", new Object[0]);
        } else if (td.m.a(str)) {
            t.a("EdgeIdentity", "IdentityMap", "Remove item ignored as must contain a non-null/non-empty namespace.", new Object[0]);
        } else {
            l(kVar, str);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{\"");
        sb2.append("identityMap");
        sb2.append("\": {");
        for (Map.Entry<String, List<k>> entry : this.a.entrySet()) {
            sb2.append("\"");
            sb2.append(entry.getKey());
            sb2.append("\": [");
            Iterator<k> it = entry.getValue().iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(",");
            }
            if (!entry.getValue().isEmpty()) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            sb2.append("],");
        }
        if (!this.a.isEmpty()) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        sb2.append("}}");
        return sb2.toString();
    }
}
