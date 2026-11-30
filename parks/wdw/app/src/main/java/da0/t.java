package da0;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes30.dex */
@Singleton
public class t implements s {
    private static volatile u e;
    private final na0.a a;
    private final na0.a b;
    private final ja0.e c;
    private final ka0.r d;

    @Inject
    t(na0.a aVar, na0.a aVar2, ja0.e eVar, ka0.r rVar, ka0.v vVar) {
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

    private static Set<ba0.c> d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(ba0.c.b("proto"));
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

    @Override // da0.s
    public void a(n nVar, ba0.j jVar) {
        this.c.a(nVar.f().f(nVar.c().c()), b(nVar), jVar);
    }

    public ka0.r e() {
        return this.d;
    }

    public ba0.i g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
