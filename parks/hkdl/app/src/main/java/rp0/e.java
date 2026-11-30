package rp0;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e implements b {
    private Set<String> a;
    private boolean b;

    public e(String str, boolean z) {
        if (str != null) {
            this.a = Collections.singleton(str);
        }
        this.b = z;
    }

    private String b() {
        if (this.a.size() == 1) {
            return this.a.iterator().next();
        }
        return "one of " + this.a;
    }

    @Override // rp0.b
    public b.a a(k kVar) throws qp0.c {
        String strI = kVar.c().i();
        if (strI == null) {
            if (!this.b) {
                return null;
            }
            return new b.a(11, "No Issuer (iss) claim present but was expecting " + b());
        }
        Set<String> set = this.a;
        if (set == null || set.contains(strI)) {
            return null;
        }
        return new b.a(12, "Issuer (iss) claim value (" + strI + ") doesn't match expected value of " + b());
    }
}
