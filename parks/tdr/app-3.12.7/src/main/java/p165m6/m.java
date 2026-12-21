package p165m6;

import java.util.Map;
import java.util.Set;
import p190o6.g;

/* JADX INFO: compiled from: JsonObject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class m extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<String, k> f47881a = new g<>();

    public m B(String str) {
        return (m) this.f47881a.get(str);
    }

    public boolean C(String str) {
        return this.f47881a.containsKey(str);
    }

    public k D(String str) {
        return this.f47881a.remove(str);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof m) && ((m) obj).f47881a.equals(this.f47881a);
        }
        return true;
    }

    public int hashCode() {
        return this.f47881a.hashCode();
    }

    public void t(String str, k kVar) {
        g<String, k> gVar = this.f47881a;
        if (kVar == null) {
            kVar = l.f47880a;
        }
        gVar.put(str, kVar);
    }

    public void u(String str, Number number) {
        t(str, number == null ? l.f47880a : new o(number));
    }

    public void v(String str, String str2) {
        t(str, str2 == null ? l.f47880a : new o(str2));
    }

    @Override // p165m6.k
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public m a() {
        m mVar = new m();
        for (Map.Entry<String, k> entry : this.f47881a.entrySet()) {
            mVar.t(entry.getKey(), entry.getValue().a());
        }
        return mVar;
    }

    public Set<Map.Entry<String, k>> x() {
        return this.f47881a.entrySet();
    }

    public k y(String str) {
        return this.f47881a.get(str);
    }
}
