package p175n4;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p071f4.j;
import p097h4.i;
import p097h4.o;
import p097h4.t;
import p110i4.e;
import p110i4.m;
import p188o4.x;
import p201p4.InterfaceC4787d;
import p214q4.a;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f48831f = Logger.getLogger(t.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f48832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f48833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f48834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC4787d f48835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f48836e;

    @p139k7.a
    public c(Executor executor, e eVar, x xVar, InterfaceC4787d interfaceC4787d, a aVar) {
        this.f48833b = executor;
        this.f48834c = eVar;
        this.f48832a = xVar;
        this.f48835d = interfaceC4787d;
        this.f48836e = aVar;
    }

    public static /* synthetic */ Object b(c cVar, o oVar, i iVar) {
        cVar.f48835d.A0(oVar, iVar);
        cVar.f48832a.b(oVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final o oVar, j jVar, i iVar) {
        cVar.getClass();
        try {
            m mVar = cVar.f48834c.get(oVar.b());
            if (mVar == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f48831f.warning(str);
                jVar.a(new IllegalArgumentException(str));
            } else {
                final i iVarA = mVar.a(iVar);
                cVar.f48836e.h(new a.InterfaceC0472a() { // from class: n4.b
                    @Override // p214q4.a.InterfaceC0472a
                    public final Object execute() {
                        return c.b(this.f48828a, oVar, iVarA);
                    }
                });
                jVar.a(null);
            }
        } catch (Exception e10) {
            f48831f.warning("Error scheduling event " + e10.getMessage());
            jVar.a(e10);
        }
    }

    @Override // p175n4.e
    public void a(final o oVar, final i iVar, final j jVar) {
        this.f48833b.execute(new Runnable() { // from class: n4.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.f48824a, oVar, jVar, iVar);
            }
        });
    }
}
