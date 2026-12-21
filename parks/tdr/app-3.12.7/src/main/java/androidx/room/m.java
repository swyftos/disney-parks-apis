package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SharedSQLiteStatement.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f22029a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f22030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile S1.f f22031c;

    public m(f fVar) {
        this.f22030b = fVar;
    }

    private S1.f c() {
        return this.f22030b.d(d());
    }

    private S1.f e(boolean z10) {
        if (!z10) {
            return c();
        }
        if (this.f22031c == null) {
            this.f22031c = c();
        }
        return this.f22031c;
    }

    public S1.f a() {
        b();
        return e(this.f22029a.compareAndSet(false, true));
    }

    protected void b() {
        this.f22030b.a();
    }

    protected abstract String d();

    public void f(S1.f fVar) {
        if (fVar == this.f22031c) {
            this.f22029a.set(false);
        }
    }
}
