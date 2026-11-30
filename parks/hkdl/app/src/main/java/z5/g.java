package z5;

import android.os.Looper;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f24771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f24772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a<T> f24773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T f24774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private T f24775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24776f;

    public interface a<T> {
        void a(T t6, T t7);
    }

    public g(T t6, Looper looper, Looper looper2, i iVar, a<T> aVar) {
        this.f24771a = iVar.c(looper, null);
        this.f24772b = iVar.c(looper2, null);
        this.f24774d = t6;
        this.f24775e = t6;
        this.f24773c = aVar;
    }

    public static /* synthetic */ void a(final g gVar, com.google.common.base.h hVar) {
        final T t6 = (T) hVar.apply(gVar.f24775e);
        gVar.f24775e = t6;
        gVar.f(new Runnable() { // from class: z5.f
            @Override // java.lang.Runnable
            public final void run() {
                g.c(this.f24769a, t6);
            }
        });
    }

    public static /* synthetic */ void b(g gVar, Object obj) {
        if (gVar.f24776f == 0) {
            gVar.i(obj);
        }
    }

    public static /* synthetic */ void c(g gVar, Object obj) {
        int i6 = gVar.f24776f - 1;
        gVar.f24776f = i6;
        if (i6 == 0) {
            gVar.i(obj);
        }
    }

    private void f(Runnable runnable) {
        if (this.f24772b.i().getThread().isAlive()) {
            this.f24772b.j(runnable);
        }
    }

    private void i(T t6) {
        T t7 = this.f24774d;
        this.f24774d = t6;
        if (t7.equals(t6)) {
            return;
        }
        this.f24773c.a(t7, t6);
    }

    public T d() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.f24772b.i()) {
            return this.f24774d;
        }
        com.google.common.base.p.y(looperMyLooper == this.f24771a.i());
        return this.f24775e;
    }

    public void e(Runnable runnable) {
        if (this.f24771a.i().getThread().isAlive()) {
            this.f24771a.j(runnable);
        }
    }

    public void g(final T t6) {
        this.f24775e = t6;
        f(new Runnable() { // from class: z5.d
            @Override // java.lang.Runnable
            public final void run() {
                g.b(this.f24747a, t6);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h(com.google.common.base.h<T, T> hVar, final com.google.common.base.h<T, T> hVar2) {
        com.google.common.base.p.y(Looper.myLooper() == this.f24772b.i());
        this.f24776f++;
        e(new Runnable() { // from class: z5.e
            @Override // java.lang.Runnable
            public final void run() {
                g.a(this.f24760a, hVar2);
            }
        });
        i(hVar.apply(this.f24774d));
    }
}
