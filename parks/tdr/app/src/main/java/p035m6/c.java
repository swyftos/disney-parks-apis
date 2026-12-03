package p035m6;

import F5.d;
import F5.g;
import F5.q;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DefaultUserAgentPublisher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c implements i {
    private final String a;
    private final d b;

    c(Set<f> set, d dVar) {
        this.a = c(set);
        this.b = dVar;
    }

    public static /* synthetic */ i a(d dVar) {
        return new c(dVar.b(f.class), d.a());
    }

    public static F5.c<i> b() {
        return F5.c.e(i.class).b(q.n(f.class)).f(new g() { // from class: m6.b
            @Override // F5.g
            public final Object a(d dVar) {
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

    @Override // p035m6.i
    public String getUserAgent() {
        if (this.b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + c(this.b.b());
    }
}
