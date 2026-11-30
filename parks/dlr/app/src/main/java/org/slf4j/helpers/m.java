package org.slf4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import org.slf4j.Logger;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class m implements Logger {
    private final String a;
    private volatile Logger b;
    private Boolean c;
    private Method d;
    private hq0.a e;
    private final Queue<hq0.d> f;
    public final boolean g;

    public m(String str, Queue<hq0.d> queue, boolean z) {
        this.a = str;
        this.f = queue;
        this.g = z;
    }

    private Logger h() {
        if (this.e == null) {
            this.e = new hq0.a(this, this.f);
        }
        return this.e;
    }

    @Override // org.slf4j.Logger
    public boolean a() {
        return g().a();
    }

    @Override // org.slf4j.Logger
    public boolean b() {
        return g().b();
    }

    @Override // org.slf4j.Logger
    public boolean c(hq0.b bVar) {
        return g().c(bVar);
    }

    @Override // org.slf4j.Logger
    public boolean d() {
        return g().d();
    }

    @Override // org.slf4j.Logger
    public void debug(String str) {
        g().debug(str);
    }

    @Override // org.slf4j.Logger
    public boolean e() {
        return g().e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a.equals(((m) obj).a);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object obj) {
        g().error(str, obj);
    }

    @Override // org.slf4j.Logger
    public boolean f() {
        return g().f();
    }

    public Logger g() {
        if (this.b != null) {
            return this.b;
        }
        return this.g ? f.b : h();
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean i() {
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.d = this.b.getClass().getMethod("log", hq0.c.class);
            this.c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.c = Boolean.FALSE;
        }
        return this.c.booleanValue();
    }

    @Override // org.slf4j.Logger
    public void info(String str) {
        g().info(str);
    }

    public boolean j() {
        return this.b instanceof f;
    }

    public boolean k() {
        return this.b == null;
    }

    public void l(hq0.c cVar) {
        if (i()) {
            try {
                this.d.invoke(this.b, cVar);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    public void m(Logger logger) {
        this.b = logger;
    }

    @Override // org.slf4j.Logger
    public void trace(String str) {
        g().trace(str);
    }

    @Override // org.slf4j.Logger
    public void warn(String str) {
        g().warn(str);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object obj) {
        g().debug(str, obj);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object obj, Object obj2) {
        g().error(str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object obj) {
        g().info(str, obj);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object obj) {
        g().trace(str, obj);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object obj) {
        g().warn(str, obj);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object obj, Object obj2) {
        g().debug(str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object... objArr) {
        g().error(str, objArr);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object obj, Object obj2) {
        g().info(str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object obj, Object obj2) {
        g().trace(str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object obj, Object obj2) {
        g().warn(str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object... objArr) {
        g().debug(str, objArr);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Throwable th) {
        g().error(str, th);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object... objArr) {
        g().warn(str, objArr);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Throwable th) {
        g().debug(str, th);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Throwable th) {
        g().warn(str, th);
    }
}
