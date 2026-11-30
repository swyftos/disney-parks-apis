package b90;

import c90.x;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;
import t80.j;
import v80.o;
import v80.t;
import w80.m;

/* JADX INFO: loaded from: classes28.dex */
public class c implements e {
    private static final Logger f = Logger.getLogger(t.class.getName());
    private final x a;
    private final Executor b;
    private final w80.e c;
    private final d90.d d;
    private final e90.b e;

    @Inject
    public c(Executor executor, w80.e eVar, x xVar, d90.d dVar, e90.b bVar) {
        this.b = executor;
        this.c = eVar;
        this.a = xVar;
        this.d = dVar;
        this.e = bVar;
    }

    public static /* synthetic */ Object b(c cVar, o oVar, v80.i iVar) {
        cVar.d.I(oVar, iVar);
        cVar.a.a(oVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final o oVar, j jVar, v80.i iVar) {
        cVar.getClass();
        try {
            m mVar = cVar.c.get(oVar.b());
            if (mVar == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f.warning(str);
                jVar.a(new IllegalArgumentException(str));
            } else {
                final v80.i iVarA = mVar.a(iVar);
                cVar.e.a(new e90.b.a() { // from class: b90.b
                    @Override // e90.b.a
                    public final Object execute() {
                        return c.b(this.a, oVar, iVarA);
                    }
                });
                jVar.a(null);
            }
        } catch (Exception e) {
            f.warning("Error scheduling event " + e.getMessage());
            jVar.a(e);
        }
    }

    @Override // b90.e
    public void a(final o oVar, final v80.i iVar, final j jVar) {
        this.b.execute(new Runnable() { // from class: b90.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.a, oVar, jVar, iVar);
            }
        });
    }
}
