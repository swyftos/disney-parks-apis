package p112x;

import A.n;
import com.google.common.util.concurrent.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p062m0.h;

/* JADX INFO: compiled from: StateObservable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class s0<T> implements c0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<Object> f21266b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21265a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21267c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21268d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<c0.a<? super T>, b<T>> f21269e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArraySet<b<T>> f21270f = new CopyOnWriteArraySet<>();

    /* JADX INFO: compiled from: StateObservable.java */
    static abstract class a {
        a() {
        }

        static a b(Throwable th) {
            return new C1444e(th);
        }

        public abstract Throwable a();
    }

    /* JADX INFO: compiled from: StateObservable.java */
    private static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Object f21271h = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f21272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c0.a<? super T> f21273b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicReference<Object> f21275d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicBoolean f21274c = new AtomicBoolean(true);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f21276e = f21271h;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f21277f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f21278g = false;

        b(AtomicReference<Object> atomicReference, Executor executor, c0.a<? super T> aVar) {
            this.f21275d = atomicReference;
            this.f21272a = executor;
            this.f21273b = aVar;
        }

        void a() {
            this.f21274c.set(false);
        }

        void b(int i5) {
            synchronized (this) {
                try {
                    if (this.f21274c.get()) {
                        if (i5 <= this.f21277f) {
                            return;
                        }
                        this.f21277f = i5;
                        if (this.f21278g) {
                            return;
                        }
                        this.f21278g = true;
                        try {
                            this.f21272a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f21278g = false;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.f21274c.get()) {
                        this.f21278g = false;
                        return;
                    }
                    Object obj = this.f21275d.get();
                    int i5 = this.f21277f;
                    while (true) {
                        if (!Objects.equals(this.f21276e, obj)) {
                            this.f21276e = obj;
                            if (obj instanceof a) {
                                this.f21273b.onError(((a) obj).a());
                            } else {
                                this.f21273b.a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i5 == this.f21277f || !this.f21274c.get()) {
                                    break;
                                    break;
                                } else {
                                    obj = this.f21275d.get();
                                    i5 = this.f21277f;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    this.f21278g = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    s0(Object obj, boolean z4) {
        if (!z4) {
            this.f21266b = new AtomicReference<>(obj);
        } else {
            h.b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f21266b = new AtomicReference<>(a.b((Throwable) obj));
        }
    }

    private void d(c0.a<? super T> aVar) {
        b<T> bVarRemove = this.f21269e.remove(aVar);
        if (bVarRemove != null) {
            bVarRemove.a();
            this.f21270f.remove(bVarRemove);
        }
    }

    private void f(Object obj) {
        Iterator<b<T>> it;
        int i5;
        synchronized (this.f21265a) {
            try {
                if (Objects.equals(this.f21266b.getAndSet(obj), obj)) {
                    return;
                }
                int i6 = this.f21267c + 1;
                this.f21267c = i6;
                if (this.f21268d) {
                    return;
                }
                this.f21268d = true;
                Iterator<b<T>> it2 = this.f21270f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        it2.next().b(i6);
                    } else {
                        synchronized (this.f21265a) {
                            try {
                                if (this.f21267c == i6) {
                                    this.f21268d = false;
                                    return;
                                } else {
                                    it = this.f21270f.iterator();
                                    i5 = this.f21267c;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        it2 = it;
                        i6 = i5;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p112x.c0
    public void a(Executor executor, c0.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f21265a) {
            d(aVar);
            bVar = new b<>(this.f21266b, executor, aVar);
            this.f21269e.put(aVar, bVar);
            this.f21270f.add(bVar);
        }
        bVar.b(0);
    }

    @Override // p112x.c0
    public void b(c0.a<? super T> aVar) {
        synchronized (this.f21265a) {
            d(aVar);
        }
    }

    public f<T> c() {
        Object obj = this.f21266b.get();
        return obj instanceof a ? n.n(((a) obj).a()) : n.p(obj);
    }

    void e(T t5) {
        f(t5);
    }
}
