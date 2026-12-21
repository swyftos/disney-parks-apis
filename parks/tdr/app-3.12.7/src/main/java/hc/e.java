package hc;

import Tb.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SubjectSubscriptionManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
final class e<T> extends AtomicReference<b<T>> implements Tb.c.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f34306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f34307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Xb.b<c<T>> f34308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Xb.b<c<T>> f34309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Xb.b<c<T>> f34310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Yb.b<T> f34311f;

    /* JADX INFO: compiled from: SubjectSubscriptionManager.java */
    class a implements Xb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f34312a;

        a(c cVar) {
            this.f34312a = cVar;
        }

        @Override // Xb.a
        public void call() {
            e.this.h(this.f34312a);
        }
    }

    /* JADX INFO: compiled from: SubjectSubscriptionManager.java */
    protected static final class b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c[] f34314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final b f34315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final b f34316e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f34317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c[] f34318b;

        static {
            c[] cVarArr = new c[0];
            f34314c = cVarArr;
            f34315d = new b(true, cVarArr);
            f34316e = new b(false, cVarArr);
        }

        public b(boolean z10, c[] cVarArr) {
            this.f34317a = z10;
            this.f34318b = cVarArr;
        }

        public b a(c cVar) {
            c[] cVarArr = this.f34318b;
            int length = cVarArr.length;
            c[] cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
            return new b(this.f34317a, cVarArr2);
        }

        public b b(c cVar) {
            c[] cVarArr = this.f34318b;
            int length = cVarArr.length;
            if (length == 1 && cVarArr[0] == cVar) {
                return f34316e;
            }
            if (length != 0) {
                int i10 = length - 1;
                c[] cVarArr2 = new c[i10];
                int i11 = 0;
                for (c cVar2 : cVarArr) {
                    if (cVar2 != cVar) {
                        if (i11 != i10) {
                            cVarArr2[i11] = cVar2;
                            i11++;
                        }
                    }
                }
                if (i11 == 0) {
                    return f34316e;
                }
                if (i11 < i10) {
                    c[] cVarArr3 = new c[i11];
                    System.arraycopy(cVarArr2, 0, cVarArr3, 0, i11);
                    cVarArr2 = cVarArr3;
                }
                return new b(this.f34317a, cVarArr2);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: SubjectSubscriptionManager.java */
    protected static final class c<T> implements Tb.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g<? super T> f34319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f34320b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f34321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List<Object> f34322d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f34323e;

        public c(g<? super T> gVar) {
            this.f34319a = gVar;
        }

        @Override // Tb.d
        public void a() {
            this.f34319a.a();
        }

        protected void b(Object obj, Yb.b<T> bVar) {
            if (obj != null) {
                bVar.a(this.f34319a, obj);
            }
        }

        protected void c(Object obj, Yb.b<T> bVar) {
            synchronized (this) {
                if (this.f34320b && !this.f34321c) {
                    this.f34320b = false;
                    this.f34321c = obj != null;
                    if (obj != null) {
                        d(null, obj, bVar);
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0038  */
        /* JADX WARN: Code duplicated, block: B:42:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        protected void d(List<Object> list, Object obj, Yb.b<T> bVar) throws Throwable {
            boolean z10 = true;
            boolean z11 = true;
            while (true) {
                if (list != null) {
                    try {
                        Iterator<Object> it = list.iterator();
                        while (it.hasNext()) {
                            b(it.next(), bVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        z10 = false;
                        if (!z10) {
                            synchronized (this) {
                                this.f34321c = false;
                            }
                        }
                        throw th;
                    }
                }
                if (z11) {
                    b(obj, bVar);
                    z11 = false;
                }
                try {
                    synchronized (this) {
                        try {
                            list = this.f34322d;
                            this.f34322d = null;
                            if (list == null) {
                                this.f34321c = false;
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z10 = false;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th;
                } catch (Throwable th4) {
                    th = th4;
                    if (!z10) {
                        synchronized (this) {
                            this.f34321c = false;
                        }
                    }
                    throw th;
                }
            }
        }

        @Override // Tb.d
        public void e(T t10) {
            this.f34319a.e(t10);
        }

        protected void f(Object obj, Yb.b<T> bVar) {
            if (!this.f34323e) {
                synchronized (this) {
                    try {
                        this.f34320b = false;
                        if (this.f34321c) {
                            if (this.f34322d == null) {
                                this.f34322d = new ArrayList();
                            }
                            this.f34322d.add(obj);
                            return;
                        }
                        this.f34323e = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            bVar.a(this.f34319a, obj);
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            this.f34319a.onError(th);
        }
    }

    public e() {
        super(b.f34316e);
        this.f34307b = true;
        this.f34308c = Xb.c.a();
        this.f34309d = Xb.c.a();
        this.f34310e = Xb.c.a();
        this.f34311f = Yb.b.e();
    }

    boolean b(c<T> cVar) {
        b<T> bVar;
        do {
            bVar = get();
            if (bVar.f34317a) {
                this.f34310e.a(cVar);
                return false;
            }
        } while (!compareAndSet(bVar, bVar.a(cVar)));
        this.f34309d.a(cVar);
        return true;
    }

    void c(g<? super T> gVar, c<T> cVar) {
        gVar.f(ic.e.a(new a(cVar)));
    }

    @Override // Xb.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(g<? super T> gVar) {
        c<T> cVar = new c<>(gVar);
        c(gVar, cVar);
        this.f34308c.a(cVar);
        if (!gVar.b() && b(cVar) && gVar.b()) {
            h(cVar);
        }
    }

    Object e() {
        return this.f34306a;
    }

    c<T>[] f(Object obj) {
        i(obj);
        return get().f34318b;
    }

    c<T>[] g() {
        return get().f34318b;
    }

    void h(c<T> cVar) {
        b<T> bVar;
        b<T> bVarB;
        do {
            bVar = get();
            if (bVar.f34317a || (bVarB = bVar.b(cVar)) == bVar) {
                return;
            }
        } while (!compareAndSet(bVar, bVarB));
    }

    void i(Object obj) {
        this.f34306a = obj;
    }

    c<T>[] j(Object obj) {
        i(obj);
        this.f34307b = false;
        return get().f34317a ? b.f34314c : getAndSet(b.f34315d).f34318b;
    }
}
