package p047q6;

import java.util.Map;
import java.util.Set;
import p053s6.g;

/* JADX INFO: compiled from: JsonObject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class m extends k {
    private final g<String, k> a = new g<>();

    public boolean C(String str) {
        return this.a.containsKey(str);
    }

    public k D(String str) {
        return this.a.remove(str);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof m) && ((m) obj).a.equals(this.a);
        }
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void t(String str, k kVar) {
        g<String, k> gVar = this.a;
        if (kVar == null) {
            kVar = l.a;
        }
        gVar.put(str, kVar);
    }

    public void u(String str, Number number) {
        t(str, number == null ? l.a : new o(number));
    }

    public void v(String str, String str2) {
        t(str, str2 == null ? l.a : new o(str2));
    }

    @Override // p047q6.k
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public m a() {
        m mVar = new m();
        for (Map.Entry<String, k> entry : this.a.entrySet()) {
            mVar.t(entry.getKey(), entry.getValue().a());
        }
        return mVar;
    }

    public Set<Map.Entry<String, k>> x() {
        return this.a.entrySet();
    }

    public k y(String str) {
        return this.a.get(str);
    }

    public m z(String str) {
        return (m) this.a.get(str);
    }
}
