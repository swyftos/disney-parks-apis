package p112x;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p098u.O;

/* JADX INFO: compiled from: QuirkSettingsHolder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h0 f21197b = h0.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0 f21198c = new i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0<h0> f21199a = a0.h(f21197b);

    /* JADX INFO: compiled from: QuirkSettingsHolder.java */
    private static class a<T> implements c0.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p062m0.a<T> f21200a;

        a(p062m0.a<T> aVar) {
            this.f21200a = aVar;
        }

        @Override // x.c0.a
        public void a(T t5) {
            this.f21200a.accept(t5);
        }

        @Override // x.c0.a
        public void onError(Throwable th) {
            O.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
        }
    }

    public static i0 b() {
        return f21198c;
    }

    public h0 a() {
        try {
            return (h0) this.f21199a.c().get();
        } catch (InterruptedException | ExecutionException e5) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e5);
        }
    }

    public void c(Executor executor, p062m0.a<h0> aVar) {
        this.f21199a.a(executor, new a(aVar));
    }

    public void d(h0 h0Var) {
        this.f21199a.g(h0Var);
    }
}
