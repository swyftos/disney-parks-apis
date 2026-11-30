package s90;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;
import k90.j;
import m90.o;
import m90.t;
import n90.m;
import t90.x;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class c implements e {
    private static final Logger f = Logger.getLogger(t.class.getName());
    private final x a;
    private final Executor b;
    private final n90.e c;
    private final u90.d d;
    private final v90.b e;

    @Inject
    public c(Executor executor, n90.e eVar, x xVar, u90.d dVar, v90.b bVar) {
        this.b = executor;
        this.c = eVar;
        this.a = xVar;
        this.d = dVar;
        this.e = bVar;
    }

    public static /* synthetic */ Object b(c cVar, o oVar, m90.i iVar) {
        cVar.d.N0(oVar, iVar);
        cVar.a.a(oVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final o oVar, j jVar, m90.i iVar) {
        cVar.getClass();
        try {
            m mVar = cVar.c.get(oVar.b());
            if (mVar == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f.warning(str);
                jVar.a(new IllegalArgumentException(str));
            } else {
                final m90.i iVarA = mVar.a(iVar);
                cVar.e.a(new v90.b.a() { // from class: s90.b
                    @Override // v90.b.a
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

    @Override // s90.e
    public void a(final o oVar, final m90.i iVar, final j jVar) {
        this.b.execute(new Runnable() { // from class: s90.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.a, oVar, jVar, iVar);
            }
        });
    }
}
