package p125j6;

import C5.d;
import C5.g;
import C5.q;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DefaultUserAgentPublisher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f37599b;

    c(Set<f> set, d dVar) {
        this.f37598a = c(set);
        this.f37599b = dVar;
    }

    public static /* synthetic */ i a(d dVar) {
        return new c(dVar.c(f.class), d.a());
    }

    public static C5.c<i> b() {
        return C5.c.e(i.class).b(q.n(f.class)).f(new g() { // from class: j6.b
            @Override // C5.g
            public final Object a(d dVar) {
                return c.a(dVar);
            }
        }).d();
    }

    private static String c(Set<f> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<f> it = set.iterator();
        while (it.hasNext()) {
            f next = it.next();
            sb2.append(next.b());
            sb2.append('/');
            sb2.append(next.c());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // p125j6.i
    public String getUserAgent() {
        if (this.f37599b.b().isEmpty()) {
            return this.f37598a;
        }
        return this.f37598a + ' ' + c(this.f37599b.b());
    }
}
