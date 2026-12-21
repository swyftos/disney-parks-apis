package p300x;

import androidx.p013lifecycle.t;
import androidx.p013lifecycle.u;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p146l0.h;

/* JADX INFO: compiled from: LiveDataObservable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class Y<T> implements c0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t<b<T>> f59956a = new t<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<c0.a<? super T>, a<T>> f59957b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LiveDataObservable.java */
    static final class a<T> implements u<b<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f59958a = new AtomicBoolean(true);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c0.a<? super T> f59959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f59960c;

        a(Executor executor, c0.a<? super T> aVar) {
            this.f59960c = executor;
            this.f59959b = aVar;
        }

        public static /* synthetic */ void a(a aVar, b bVar) {
            if (aVar.f59958a.get()) {
                if (bVar.a()) {
                    aVar.f59959b.a((Object) bVar.d());
                } else {
                    h.g(bVar.c());
                    aVar.f59959b.onError(bVar.c());
                }
            }
        }

        void c() {
            this.f59958a.set(false);
        }

        @Override // androidx.p013lifecycle.u
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(final b<T> bVar) {
            this.f59960c.execute(new Runnable() { // from class: x.X
                @Override // java.lang.Runnable
                public final void run() {
                    Y.a.a(this.f59954a, bVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: LiveDataObservable.java */
    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f59961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f59962b;

        private b(T t10, Throwable th) {
            this.f59961a = t10;
            this.f59962b = th;
        }

        static <T> b<T> b(T t10) {
            return new b<>(t10, null);
        }

        public boolean a() {
            return this.f59962b == null;
        }

        public Throwable c() {
            return this.f59962b;
        }

        public T d() {
            if (a()) {
                return this.f59961a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (a()) {
                str = "Value: " + this.f59961a;
            } else {
                str = "Error: " + this.f59962b;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }
    }

    public static /* synthetic */ void d(Y y10, a aVar, a aVar2) {
        if (aVar != null) {
            y10.f59956a.n(aVar);
        }
        y10.f59956a.j(aVar2);
    }

    @Override // p300x.c0
    public void a(Executor executor, c0.a<? super T> aVar) {
        synchronized (this.f59957b) {
            try {
                final a<T> aVar2 = this.f59957b.get(aVar);
                if (aVar2 != null) {
                    aVar2.c();
                }
                final a<T> aVar3 = new a<>(executor, aVar);
                this.f59957b.put(aVar, aVar3);
                p326z.a.d().execute(new Runnable() { // from class: x.V
                    @Override // java.lang.Runnable
                    public final void run() {
                        Y.d(this.f59949a, aVar2, aVar3);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p300x.c0
    public void b(c0.a<? super T> aVar) {
        synchronized (this.f59957b) {
            try {
                final a<T> aVarRemove = this.f59957b.remove(aVar);
                if (aVarRemove != null) {
                    aVarRemove.c();
                    p326z.a.d().execute(new Runnable() { // from class: x.W
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f59952a.f59956a.n(aVarRemove);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(T t10) {
        this.f59956a.m(b.b(t10));
    }
}
