package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SharedSQLiteStatement.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f12677a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f12678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile T1.f f12679c;

    public m(f fVar) {
        this.f12678b = fVar;
    }

    private T1.f c() {
        return this.f12678b.d(d());
    }

    private T1.f e(boolean z4) {
        if (!z4) {
            return c();
        }
        if (this.f12679c == null) {
            this.f12679c = c();
        }
        return this.f12679c;
    }

    public T1.f a() {
        b();
        return e(this.f12677a.compareAndSet(false, true));
    }

    protected void b() {
        this.f12678b.a();
    }

    protected abstract String d();

    public void f(T1.f fVar) {
        if (fVar == this.f12679c) {
            this.f12677a.set(false);
        }
    }
}
