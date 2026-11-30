package eq0;

import dq0.g;
import java.util.Queue;
import org.slf4j.helpers.m;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a extends org.slf4j.helpers.d {
    private static final long serialVersionUID = -176083308134819629L;
    String b;
    m c;
    Queue<d> d;

    public a(m mVar, Queue<d> queue) {
        this.c = mVar;
        this.b = mVar.getName();
        this.d = queue;
    }

    @Override // dq0.c
    public boolean c() {
        return true;
    }

    @Override // org.slf4j.helpers.a, dq0.c
    public String getName() {
        return this.b;
    }

    @Override // dq0.c
    public boolean j() {
        return true;
    }

    @Override // dq0.c
    public boolean q() {
        return true;
    }

    @Override // dq0.c
    public boolean r() {
        return true;
    }

    @Override // dq0.c
    public boolean t() {
        return true;
    }

    @Override // org.slf4j.helpers.a
    protected void y(b bVar, g gVar, String str, Object[] objArr, Throwable th) {
        d dVar = new d();
        dVar.k(System.currentTimeMillis());
        dVar.e(bVar);
        dVar.f(this.c);
        dVar.g(this.b);
        if (gVar != null) {
            dVar.a(gVar);
        }
        dVar.h(str);
        dVar.i(Thread.currentThread().getName());
        dVar.d(objArr);
        dVar.j(th);
        this.d.add(dVar);
    }
}
