package rp0;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a implements b {
    private static final b.a c = new b.a(7, "No Audience (aud) claim present.");
    private Set<String> a;
    private boolean b;

    public a(Set<String> set, boolean z) {
        this.a = set;
        this.b = z;
    }

    @Override // rp0.b
    public b.a a(k kVar) throws qp0.c {
        qp0.b bVarC = kVar.c();
        if (!bVarC.o()) {
            if (this.b) {
                return c;
            }
            return null;
        }
        List<String> listB = bVarC.b();
        Iterator<String> it = listB.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (this.a.contains(it.next())) {
                z = true;
            }
        }
        if (z) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Audience (aud) claim ");
        sb.append(listB);
        if (this.a.isEmpty()) {
            sb.append(" present in the JWT but no expected audience value(s) were provided to the JWT Consumer.");
        } else {
            sb.append(" doesn't contain an acceptable identifier.");
        }
        sb.append(" Expected ");
        if (this.a.size() == 1) {
            sb.append(this.a.iterator().next());
        } else {
            sb.append("one of ");
            sb.append(this.a);
        }
        sb.append(" as an aud value.");
        return new b.a(8, sb.toString());
    }
}
