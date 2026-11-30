package hq0;

import java.util.Queue;
import org.slf4j.helpers.m;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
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

    @Override // org.slf4j.Logger
    public boolean a() {
        return true;
    }

    @Override // org.slf4j.Logger
    public boolean b() {
        return true;
    }

    @Override // org.slf4j.Logger
    public boolean d() {
        return true;
    }

    @Override // org.slf4j.Logger
    public boolean e() {
        return true;
    }

    @Override // org.slf4j.Logger
    public boolean f() {
        return true;
    }

    @Override // org.slf4j.helpers.a, org.slf4j.Logger
    public String getName() {
        return this.b;
    }

    @Override // org.slf4j.helpers.a
    protected void i(b bVar, gq0.d dVar, String str, Object[] objArr, Throwable th) {
        d dVar2 = new d();
        dVar2.k(System.currentTimeMillis());
        dVar2.e(bVar);
        dVar2.f(this.c);
        dVar2.g(this.b);
        if (dVar != null) {
            dVar2.a(dVar);
        }
        dVar2.h(str);
        dVar2.i(Thread.currentThread().getName());
        dVar2.d(objArr);
        dVar2.j(th);
        this.d.add(dVar2);
    }
}
