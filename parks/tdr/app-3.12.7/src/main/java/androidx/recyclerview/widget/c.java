package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: AsyncDifferConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f21619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f21620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h.f<T> f21621c;

    /* JADX INFO: compiled from: AsyncDifferConfig.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Object f21622d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Executor f21623e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Executor f21624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Executor f21625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h.f<T> f21626c;

        public a(h.f<T> fVar) {
            this.f21626c = fVar;
        }

        public c<T> a() {
            if (this.f21625b == null) {
                synchronized (f21622d) {
                    try {
                        if (f21623e == null) {
                            f21623e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f21625b = f21623e;
            }
            return new c<>(this.f21624a, this.f21625b, this.f21626c);
        }
    }

    c(Executor executor, Executor executor2, h.f<T> fVar) {
        this.f21619a = executor;
        this.f21620b = executor2;
        this.f21621c = fVar;
    }

    public Executor a() {
        return this.f21620b;
    }

    public h.f<T> b() {
        return this.f21621c;
    }

    public Executor c() {
        return this.f21619a;
    }
}
