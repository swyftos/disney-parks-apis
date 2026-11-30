package dd;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class h implements e {
    public final List<e> a;
    public final String b;

    public h(List<e> list, String str) {
        this.a = list;
        this.b = str;
    }

    private q b(c cVar, List<e> list) {
        for (e eVar : list) {
            if (eVar != null && !eVar.a(cVar).a()) {
                return new q(q.a.CONDITION_FAILED, "AND operation returned false.");
            }
        }
        return q.d;
    }

    private q c(c cVar, List<e> list) {
        for (e eVar : list) {
            if (eVar != null && eVar.a(cVar).a()) {
                return q.d;
            }
        }
        return new q(q.a.CONDITION_FAILED, "OR operation returned false.");
    }

    @Override // dd.e
    public q a(c cVar) {
        String str = this.b;
        if (str == null || str.isEmpty()) {
            return new q(q.a.MISSING_OPERATOR, "Null or empty operator for logical expression");
        }
        String str2 = this.b;
        str2.getClass();
        if (str2.equals("or")) {
            return c(cVar, this.a);
        }
        return !str2.equals("and") ? new q(q.a.MISSING_OPERATOR, String.format("Unknown conjunction operator - %s.", this.b)) : b(cVar, this.a);
    }
}
