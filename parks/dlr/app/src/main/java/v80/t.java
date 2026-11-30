package v80;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Singleton
public class t implements s {
    private static volatile u e;
    private final f90.a a;
    private final f90.a b;
    private final b90.e c;
    private final c90.r d;

    @Inject
    t(f90.a aVar, f90.a aVar2, b90.e eVar, c90.r rVar, c90.v vVar) {
        this.a = aVar;
        this.b = aVar2;
        this.c = eVar;
        this.d = rVar;
        vVar.c();
    }

    private i b(n nVar) {
        return i.a().i(this.a.getTime()).k(this.b.getTime()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }

    public static t c() {
        u uVar = e;
        if (uVar != null) {
            return uVar.n();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<t80.c> d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(t80.c.b("proto"));
    }

    public static void f(Context context) {
        if (e == null) {
            synchronized (t.class) {
                try {
                    if (e == null) {
                        e = e.q().setApplicationContext(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // v80.s
    public void a(n nVar, t80.j jVar) {
        this.c.a(nVar.f().f(nVar.c().c()), b(nVar), jVar);
    }

    public c90.r e() {
        return this.d;
    }

    public t80.i g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
