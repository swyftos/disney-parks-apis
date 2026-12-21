package p300x;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p261u.O;

/* JADX INFO: compiled from: QuirkSettingsHolder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h0 f59992b = h0.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0 f59993c = new i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0<h0> f59994a = a0.h(f59992b);

    /* JADX INFO: compiled from: QuirkSettingsHolder.java */
    private static class a<T> implements c0.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p146l0.a<T> f59995a;

        a(p146l0.a<T> aVar) {
            this.f59995a = aVar;
        }

        @Override // x.c0.a
        public void a(T t10) {
            this.f59995a.accept(t10);
        }

        @Override // x.c0.a
        public void onError(Throwable th) {
            O.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
        }
    }

    public static i0 b() {
        return f59993c;
    }

    public h0 a() {
        try {
            return this.f59994a.c().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e10);
        }
    }

    public void c(Executor executor, p146l0.a<h0> aVar) {
        this.f59994a.a(executor, new a(aVar));
    }

    public void d(h0 h0Var) {
        this.f59994a.g(h0Var);
    }
}
