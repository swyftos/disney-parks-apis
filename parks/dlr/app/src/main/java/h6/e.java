package h6;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e<T> {
    private final p a;
    private final p b;
    private final a<T> c;
    private T d;
    private T e;
    private int f;

    public interface a<T> {
        void a(T t, T t2);
    }

    public e(T t, Looper looper, Looper looper2, g gVar, a<T> aVar) {
        this.a = gVar.createHandler(looper, null);
        this.b = gVar.createHandler(looper2, null);
        this.d = t;
        this.e = t;
        this.c = aVar;
    }

    public static /* synthetic */ void a(final e eVar, com.google.common.base.k kVar) {
        final T t = (T) kVar.apply(eVar.e);
        eVar.e = t;
        eVar.f(new Runnable() { // from class: h6.d
            @Override // java.lang.Runnable
            public final void run() {
                e.c(this.a, t);
            }
        });
    }

    public static /* synthetic */ void b(e eVar, Object obj) {
        if (eVar.f == 0) {
            eVar.i(obj);
        }
    }

    public static /* synthetic */ void c(e eVar, Object obj) {
        int i = eVar.f - 1;
        eVar.f = i;
        if (i == 0) {
            eVar.i(obj);
        }
    }

    private void f(Runnable runnable) {
        if (this.b.getLooper().getThread().isAlive()) {
            this.b.post(runnable);
        }
    }

    private void i(T t) {
        T t2 = this.d;
        this.d = t;
        if (t2.equals(t)) {
            return;
        }
        this.c.a(t2, t);
    }

    public T d() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.b.getLooper()) {
            return this.d;
        }
        com.google.common.base.s.y(looperMyLooper == this.a.getLooper());
        return this.e;
    }

    public void e(Runnable runnable) {
        if (this.a.getLooper().getThread().isAlive()) {
            this.a.post(runnable);
        }
    }

    public void g(final T t) {
        this.e = t;
        f(new Runnable() { // from class: h6.b
            @Override // java.lang.Runnable
            public final void run() {
                e.b(this.a, t);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h(com.google.common.base.k<T, T> kVar, final com.google.common.base.k<T, T> kVar2) {
        com.google.common.base.s.y(Looper.myLooper() == this.b.getLooper());
        this.f++;
        e(new Runnable() { // from class: h6.c
            @Override // java.lang.Runnable
            public final void run() {
                e.a(this.a, kVar2);
            }
        });
        i(kVar.apply(this.d));
    }
}
