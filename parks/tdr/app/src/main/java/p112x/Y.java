package p112x;

import androidx.p005lifecycle.t;
import androidx.p005lifecycle.u;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p062m0.h;

/* JADX INFO: compiled from: LiveDataObservable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class Y<T> implements c0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t<b<T>> f21161a = new t<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<c0.a<? super T>, a<T>> f21162b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LiveDataObservable.java */
    static final class a<T> implements u<b<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f21163a = new AtomicBoolean(true);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c0.a<? super T> f21164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f21165c;

        a(Executor executor, c0.a<? super T> aVar) {
            this.f21165c = executor;
            this.f21164b = aVar;
        }

        public static /* synthetic */ void a(a aVar, b bVar) {
            if (aVar.f21163a.get()) {
                if (bVar.a()) {
                    aVar.f21164b.a((Object) bVar.d());
                } else {
                    h.g(bVar.c());
                    aVar.f21164b.onError(bVar.c());
                }
            }
        }

        void c() {
            this.f21163a.set(false);
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(final b<T> bVar) {
            this.f21165c.execute(new Runnable() { // from class: x.X
                @Override // java.lang.Runnable
                public final void run() {
                    Y.a.a(this.f21159a, bVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: LiveDataObservable.java */
    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f21166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f21167b;

        private b(T t5, Throwable th) {
            this.f21166a = t5;
            this.f21167b = th;
        }

        static <T> b<T> b(T t5) {
            return new b<>(t5, null);
        }

        public boolean a() {
            return this.f21167b == null;
        }

        public Throwable c() {
            return this.f21167b;
        }

        public T d() {
            if (a()) {
                return this.f21166a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[Result: <");
            if (a()) {
                str = "Value: " + this.f21166a;
            } else {
                str = "Error: " + this.f21167b;
            }
            sb.append(str);
            sb.append(">]");
            return sb.toString();
        }
    }

    public static /* synthetic */ void d(Y y4, a aVar, a aVar2) {
        if (aVar != null) {
            y4.f21161a.n(aVar);
        }
        y4.f21161a.j(aVar2);
    }

    @Override // p112x.c0
    public void a(Executor executor, c0.a<? super T> aVar) {
        synchronized (this.f21162b) {
            try {
                final a<T> aVar2 = this.f21162b.get(aVar);
                if (aVar2 != null) {
                    aVar2.c();
                }
                final a<T> aVar3 = new a<>(executor, aVar);
                this.f21162b.put(aVar, aVar3);
                p122z.a.d().execute(new Runnable() { // from class: x.V
                    @Override // java.lang.Runnable
                    public final void run() {
                        Y.d(this.f21154a, aVar2, aVar3);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p112x.c0
    public void b(c0.a<? super T> aVar) {
        synchronized (this.f21162b) {
            try {
                final a<T> aVarRemove = this.f21162b.remove(aVar);
                if (aVarRemove != null) {
                    aVarRemove.c();
                    p122z.a.d().execute(new Runnable() { // from class: x.W
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f21157a.f21161a.n(aVarRemove);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(T t5) {
        this.f21161a.m(b.b(t5));
    }
}
