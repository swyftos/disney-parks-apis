package p300x;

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
import p146l0.h;

/* JADX INFO: compiled from: StateObservable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class s0<T> implements c0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<Object> f60061b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f60060a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60062c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f60063d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<c0.a<? super T>, b<T>> f60064e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArraySet<b<T>> f60065f = new CopyOnWriteArraySet<>();

    /* JADX INFO: compiled from: StateObservable.java */
    static abstract class a {
        a() {
        }

        static a b(Throwable th) {
            return new C5657e(th);
        }

        public abstract Throwable a();
    }

    /* JADX INFO: compiled from: StateObservable.java */
    private static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Object f60066h = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f60067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c0.a<? super T> f60068b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicReference<Object> f60070d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicBoolean f60069c = new AtomicBoolean(true);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f60071e = f60066h;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f60072f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f60073g = false;

        b(AtomicReference<Object> atomicReference, Executor executor, c0.a<? super T> aVar) {
            this.f60070d = atomicReference;
            this.f60067a = executor;
            this.f60068b = aVar;
        }

        void a() {
            this.f60069c.set(false);
        }

        void b(int i10) {
            synchronized (this) {
                try {
                    if (this.f60069c.get()) {
                        if (i10 <= this.f60072f) {
                            return;
                        }
                        this.f60072f = i10;
                        if (this.f60073g) {
                            return;
                        }
                        this.f60073g = true;
                        try {
                            this.f60067a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f60073g = false;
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
                    if (!this.f60069c.get()) {
                        this.f60073g = false;
                        return;
                    }
                    Object obj = this.f60070d.get();
                    int i10 = this.f60072f;
                    while (true) {
                        if (!Objects.equals(this.f60071e, obj)) {
                            this.f60071e = obj;
                            if (obj instanceof a) {
                                this.f60068b.onError(((a) obj).a());
                            } else {
                                this.f60068b.a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i10 == this.f60072f || !this.f60069c.get()) {
                                    break;
                                    break;
                                } else {
                                    obj = this.f60070d.get();
                                    i10 = this.f60072f;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    this.f60073g = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    s0(Object obj, boolean z10) {
        if (!z10) {
            this.f60061b = new AtomicReference<>(obj);
        } else {
            h.b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f60061b = new AtomicReference<>(a.b((Throwable) obj));
        }
    }

    private void d(c0.a<? super T> aVar) {
        b<T> bVarRemove = this.f60064e.remove(aVar);
        if (bVarRemove != null) {
            bVarRemove.a();
            this.f60065f.remove(bVarRemove);
        }
    }

    private void f(Object obj) {
        Iterator<b<T>> it;
        int i10;
        synchronized (this.f60060a) {
            try {
                if (Objects.equals(this.f60061b.getAndSet(obj), obj)) {
                    return;
                }
                int i11 = this.f60062c + 1;
                this.f60062c = i11;
                if (this.f60063d) {
                    return;
                }
                this.f60063d = true;
                Iterator<b<T>> it2 = this.f60065f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        it2.next().b(i11);
                    } else {
                        synchronized (this.f60060a) {
                            try {
                                if (this.f60062c == i11) {
                                    this.f60063d = false;
                                    return;
                                } else {
                                    it = this.f60065f.iterator();
                                    i10 = this.f60062c;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        it2 = it;
                        i11 = i10;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p300x.c0
    public void a(Executor executor, c0.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f60060a) {
            d(aVar);
            bVar = new b<>(this.f60061b, executor, aVar);
            this.f60064e.put(aVar, bVar);
            this.f60065f.add(bVar);
        }
        bVar.b(0);
    }

    @Override // p300x.c0
    public void b(c0.a<? super T> aVar) {
        synchronized (this.f60060a) {
            d(aVar);
        }
    }

    public f<T> c() {
        Object obj = this.f60061b.get();
        return obj instanceof a ? n.n(((a) obj).a()) : n.p(obj);
    }

    void e(T t10) {
        f(t10);
    }
}
