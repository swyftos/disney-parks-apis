package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c<T> {
    private final Executor a;
    private final Executor b;
    private final h.f<T> c;

    public static final class a<T> {
        private static final Object d = new Object();
        private static Executor e;
        private Executor a;
        private Executor b;
        private final h.f<T> c;

        public a(h.f<T> fVar) {
            this.c = fVar;
        }

        public c<T> a() {
            if (this.b == null) {
                synchronized (d) {
                    try {
                        if (e == null) {
                            e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.b = e;
            }
            return new c<>(this.a, this.b, this.c);
        }
    }

    c(Executor executor, Executor executor2, h.f<T> fVar) {
        this.a = executor;
        this.b = executor2;
        this.c = fVar;
    }

    public Executor a() {
        return this.b;
    }

    public h.f<T> b() {
        return this.c;
    }

    public Executor c() {
        return this.a;
    }
}
