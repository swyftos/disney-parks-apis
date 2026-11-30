package ac0;

import gb0.q;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class c implements i {
    private final String a;
    private final d b;

    c(Set<f> set, d dVar) {
        this.a = c(set);
        this.b = dVar;
    }

    public static /* synthetic */ i a(gb0.d dVar) {
        return new c(dVar.b(f.class), d.a());
    }

    public static gb0.c<i> b() {
        return gb0.c.e(i.class).b(q.m(f.class)).e(new gb0.g() { // from class: ac0.b
            @Override // gb0.g
            public final Object a(gb0.d dVar) {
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

    @Override // ac0.i
    public String getUserAgent() {
        if (this.b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + c(this.b.b());
    }
}
