package com.adobe.marketing.mobile.target;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class o {
    private final Map<String, String> a;
    private final Map<String, String> b;
    private final u c;
    private final n d;

    public static class b {
        private Map<String, String> a;
        private Map<String, String> b;
        private u c;
        private n d;

        public o e() {
            return new o(this);
        }

        public b f(n nVar) {
            this.d = nVar;
            return this;
        }

        public b g(Map<String, String> map) {
            this.a = map;
            return this;
        }

        public b h(u uVar) {
            this.c = uVar;
            return this;
        }

        public b i(Map<String, String> map) {
            this.b = map;
            return this;
        }
    }

    static o a(Map<String, Object> map) {
        if (z.d(map)) {
            ed.t.a("Target", "TargetParameters", "Cannot create TargetParameters object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            Map<String, String> mapG = td.b.g(map, "parameters");
            Map<String, String> mapG2 = td.b.g(map, "profileParameters");
            Map<String, String> mapG3 = td.b.g(map, "product");
            return new b().g(mapG).i(mapG2).f(n.a(td.b.j(Object.class, map, "order"))).h(u.a(mapG3)).e();
        } catch (td.c unused) {
            ed.t.f("Target", "TargetParameters", "Cannot create TargetProduct object, provided data contains invalid fields.", new Object[0]);
            return null;
        }
    }

    static o f(List<o> list) {
        b bVar = new b();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (list == null) {
            return bVar.e();
        }
        u uVar = null;
        n nVar = null;
        for (o oVar : list) {
            if (oVar != null) {
                try {
                    Map<String, String> map3 = oVar.a;
                    if (map3 != null && map3.size() > 0) {
                        map.putAll(oVar.a);
                        map.remove("");
                    }
                } catch (Exception e) {
                    ed.t.f("Target", "TargetParameters", "Failed to merge parameters, (%s)", e);
                }
                try {
                    Map<String, String> map4 = oVar.b;
                    if (map4 != null && map4.size() > 0) {
                        map2.putAll(oVar.b);
                        map2.remove("");
                    }
                } catch (Exception e2) {
                    ed.t.f("Target", "TargetParameters", "Failed to merge profile parameters, (%s)", e2);
                }
                u uVar2 = oVar.c;
                if (uVar2 != null) {
                    uVar = uVar2;
                }
                n nVar2 = oVar.d;
                if (nVar2 != null) {
                    nVar = nVar2;
                }
            }
        }
        return bVar.g(map).i(map2).h(uVar).f(nVar).e();
    }

    public n b() {
        return this.d;
    }

    public Map<String, String> c() {
        return this.a;
    }

    public u d() {
        return this.c;
    }

    public Map<String, String> e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            o oVar = (o) obj;
            Map<String, String> map = this.a;
            if (map == null ? oVar.a != null : !map.equals(oVar.a)) {
                return false;
            }
            Map<String, String> map2 = this.b;
            if (map2 == null ? oVar.b != null : !map2.equals(oVar.b)) {
                return false;
            }
            n nVar = this.d;
            if (nVar == null ? oVar.d != null : !nVar.equals(oVar.d)) {
                return false;
            }
            u uVar = this.c;
            if (uVar != null) {
                return uVar.equals(oVar.c);
            }
            if (oVar.c == null) {
                return true;
            }
        }
        return false;
    }

    public Map<String, Object> g() {
        HashMap map = new HashMap();
        map.put("parameters", this.a);
        map.put("profileParameters", this.b);
        n nVar = this.d;
        if (nVar != null) {
            map.put("order", nVar.e());
        }
        u uVar = this.c;
        if (uVar != null) {
            map.put("product", uVar.d());
        }
        return map;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.d, this.c);
    }

    private o(b bVar) {
        this.a = bVar.a == null ? new HashMap<>() : bVar.a;
        this.b = bVar.b == null ? new HashMap<>() : bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
    }
}
