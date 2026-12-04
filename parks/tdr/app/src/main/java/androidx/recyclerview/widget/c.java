package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: AsyncDifferConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f12268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h.f<T> f12269c;

    /* JADX INFO: compiled from: AsyncDifferConfig.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Object f12270d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Executor f12271e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Executor f12272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Executor f12273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h.f<T> f12274c;

        public a(h.f<T> fVar) {
            this.f12274c = fVar;
        }

        public c<T> a() {
            if (this.f12273b == null) {
                synchronized (f12270d) {
                    try {
                        if (f12271e == null) {
                            f12271e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f12273b = f12271e;
            }
            return new c<>(this.f12272a, this.f12273b, this.f12274c);
        }
    }

    c(Executor executor, Executor executor2, h.f<T> fVar) {
        this.f12267a = executor;
        this.f12268b = executor2;
        this.f12269c = fVar;
    }

    public Executor a() {
        return this.f12268b;
    }

    public h.f<T> b() {
        return this.f12269c;
    }

    public Executor c() {
        return this.f12267a;
    }
}
