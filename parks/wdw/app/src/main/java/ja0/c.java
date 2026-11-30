package ja0;

import ba0.j;
import da0.o;
import da0.t;
import ea0.m;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;
import ka0.x;

/* JADX INFO: loaded from: classes30.dex */
public class c implements e {
    private static final Logger f = Logger.getLogger(t.class.getName());
    private final x a;
    private final Executor b;
    private final ea0.e c;
    private final la0.d d;
    private final ma0.b e;

    @Inject
    public c(Executor executor, ea0.e eVar, x xVar, la0.d dVar, ma0.b bVar) {
        this.b = executor;
        this.c = eVar;
        this.a = xVar;
        this.d = dVar;
        this.e = bVar;
    }

    public static /* synthetic */ Object b(c cVar, o oVar, da0.i iVar) {
        cVar.d.w(oVar, iVar);
        cVar.a.b(oVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final o oVar, j jVar, da0.i iVar) {
        cVar.getClass();
        try {
            m mVar = cVar.c.get(oVar.b());
            if (mVar == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f.warning(str);
                jVar.a(new IllegalArgumentException(str));
            } else {
                final da0.i iVarA = mVar.a(iVar);
                cVar.e.a(new ma0.b.a() { // from class: ja0.b
                    @Override // ma0.b.a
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

    @Override // ja0.e
    public void a(final o oVar, final da0.i iVar, final j jVar) {
        this.b.execute(new Runnable() { // from class: ja0.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.a, oVar, jVar, iVar);
            }
        });
    }
}
