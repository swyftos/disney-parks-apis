package id0;

import java.util.Iterator;
import java.util.Set;
import oc0.q;

/* JADX INFO: loaded from: classes35.dex */
public class c implements i {
    private final String a;
    private final d b;

    c(Set<f> set, d dVar) {
        this.a = c(set);
        this.b = dVar;
    }

    public static /* synthetic */ i a(oc0.d dVar) {
        return new c(dVar.a(f.class), d.a());
    }

    public static oc0.c<i> b() {
        return oc0.c.c(i.class).b(q.m(f.class)).e(new oc0.g() { // from class: id0.b
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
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

    @Override // id0.i
    public String getUserAgent() {
        if (this.b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + c(this.b.b());
    }
}
