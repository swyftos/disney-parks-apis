package t90;

import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class v {
    private final Executor a;
    private final u90.d b;
    private final x c;
    private final v90.b d;

    @Inject
    v(Executor executor, u90.d dVar, x xVar, v90.b bVar) {
        this.a = executor;
        this.b = dVar;
        this.c = xVar;
        this.d = bVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator<m90.o> it = vVar.b.P0().iterator();
        while (it.hasNext()) {
            vVar.c.a(it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.a.execute(new Runnable() { // from class: t90.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.a;
                vVar.d.a(new v90.b.a() { // from class: t90.u
                    @Override // v90.b.a
                    public final Object execute() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
