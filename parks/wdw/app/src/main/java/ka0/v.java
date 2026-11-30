package ka0;

import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class v {
    private final Executor a;
    private final la0.d b;
    private final x c;
    private final ma0.b d;

    @Inject
    v(Executor executor, la0.d dVar, x xVar, ma0.b bVar) {
        this.a = executor;
        this.b = dVar;
        this.c = xVar;
        this.d = bVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator<da0.o> it = vVar.b.O0().iterator();
        while (it.hasNext()) {
            vVar.c.b(it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.a.execute(new Runnable() { // from class: ka0.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.a;
                vVar.d.a(new ma0.b.a() { // from class: ka0.u
                    @Override // ma0.b.a
                    public final Object execute() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
