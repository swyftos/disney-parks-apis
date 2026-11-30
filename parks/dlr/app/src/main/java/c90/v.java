package c90;

import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class v {
    private final Executor a;
    private final d90.d b;
    private final x c;
    private final e90.b d;

    @Inject
    v(Executor executor, d90.d dVar, x xVar, e90.b bVar) {
        this.a = executor;
        this.b = dVar;
        this.c = xVar;
        this.d = bVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator<v80.o> it = vVar.b.Q0().iterator();
        while (it.hasNext()) {
            vVar.c.a(it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.a.execute(new Runnable() { // from class: c90.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.a;
                vVar.d.a(new e90.b.a() { // from class: c90.u
                    @Override // e90.b.a
                    public final Object execute() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
