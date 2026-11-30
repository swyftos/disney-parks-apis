package dd;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class v {
    private final List<r> a;

    public v(String str, d dVar) {
        this.a = w.b(str, dVar);
    }

    public String a(x xVar, a0 a0Var) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<r> it = this.a.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().a(xVar, a0Var));
        }
        return sb2.toString();
    }
}
