package bd0;

import hc0.q;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class c implements i {
    private final String a;
    private final d b;

    c(Set<f> set, d dVar) {
        this.a = c(set);
        this.b = dVar;
    }

    public static /* synthetic */ i a(hc0.d dVar) {
        return new c(dVar.a(f.class), d.a());
    }

    public static hc0.c<i> b() {
        return hc0.c.e(i.class).b(q.m(f.class)).e(new hc0.g() { // from class: bd0.b
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return c.a(dVar);
            }
        }).d();
    }

    private static String c(Set<f> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<f> it = set.iterator();
        while (it.hasNext()) {
            f next = it.next();
            sb.append(next.b());
            sb.append('/');
            sb.append(next.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // bd0.i
    public String getUserAgent() {
        if (this.b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + c(this.b.b());
    }
}
