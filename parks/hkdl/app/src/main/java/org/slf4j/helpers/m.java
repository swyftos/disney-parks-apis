package org.slf4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class m implements dq0.c {
    private final String a;
    private volatile dq0.c b;
    private Boolean c;
    private Method d;
    private eq0.a e;
    private final Queue<eq0.d> f;
    public final boolean g;

    public m(String str, Queue<eq0.d> queue, boolean z) {
        this.a = str;
        this.f = queue;
        this.g = z;
    }

    private dq0.c x() {
        if (this.e == null) {
            this.e = new eq0.a(this, this.f);
        }
        return this.e;
    }

    public boolean A() {
        return this.b == null;
    }

    public void B(eq0.c cVar) {
        if (y()) {
            try {
                this.d.invoke(this.b, cVar);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    public void C(dq0.c cVar) {
        this.b = cVar;
    }

    @Override // dq0.c
    public void a(String str, Object obj, Object obj2) {
        w().a(str, obj, obj2);
    }

    @Override // dq0.c
    public void b(String str, Object obj, Object obj2) {
        w().b(str, obj, obj2);
    }

    @Override // dq0.c
    public boolean c() {
        return w().c();
    }

    @Override // dq0.c
    public void d(String str, Object obj, Object obj2) {
        w().d(str, obj, obj2);
    }

    @Override // dq0.c
    public void debug(String str) {
        w().debug(str);
    }

    @Override // dq0.c
    public void e(String str, Object... objArr) {
        w().e(str, objArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a.equals(((m) obj).a);
    }

    @Override // dq0.c
    public void error(String str, Throwable th) {
        w().error(str, th);
    }

    @Override // dq0.c
    public void f(String str, Throwable th) {
        w().f(str, th);
    }

    @Override // dq0.c
    public void g(String str, Object obj, Object obj2) {
        w().g(str, obj, obj2);
    }

    @Override // dq0.c
    public String getName() {
        return this.a;
    }

    @Override // dq0.c
    public void h(String str, Object obj) {
        w().h(str, obj);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // dq0.c
    public void i(String str, Object obj) {
        w().i(str, obj);
    }

    @Override // dq0.c
    public void info(String str) {
        w().info(str);
    }

    @Override // dq0.c
    public boolean j() {
        return w().j();
    }

    @Override // dq0.c
    public boolean k(eq0.b bVar) {
        return w().k(bVar);
    }

    @Override // dq0.c
    public void l(String str, Object obj, Object obj2) {
        w().l(str, obj, obj2);
    }

    @Override // dq0.c
    public void m(String str, Object obj) {
        w().m(str, obj);
    }

    @Override // dq0.c
    public void n(String str, Object obj) {
        w().n(str, obj);
    }

    @Override // dq0.c
    public void o(String str, Throwable th) {
        w().o(str, th);
    }

    @Override // dq0.c
    public void p(String str) {
        w().p(str);
    }

    @Override // dq0.c
    public boolean q() {
        return w().q();
    }

    @Override // dq0.c
    public boolean r() {
        return w().r();
    }

    @Override // dq0.c
    public void s(String str, Object... objArr) {
        w().s(str, objArr);
    }

    @Override // dq0.c
    public boolean t() {
        return w().t();
    }

    @Override // dq0.c
    public void u(String str, Object... objArr) {
        w().u(str, objArr);
    }

    @Override // dq0.c
    public void v(String str, Object obj) {
        w().v(str, obj);
    }

    public dq0.c w() {
        if (this.b != null) {
            return this.b;
        }
        return this.g ? f.b : x();
    }

    @Override // dq0.c
    public void warn(String str) {
        w().warn(str);
    }

    public boolean y() {
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.d = this.b.getClass().getMethod("log", eq0.c.class);
            this.c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.c = Boolean.FALSE;
        }
        return this.c.booleanValue();
    }

    public boolean z() {
        return this.b instanceof f;
    }
}
