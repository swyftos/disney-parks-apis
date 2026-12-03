package hc;

import Tb.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SubjectSubscriptionManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
final class e<T> extends AtomicReference<b<T>> implements Tb.c.a<T> {
    volatile Object a;
    boolean b;
    Xb.b<c<T>> c;
    Xb.b<c<T>> d;
    Xb.b<c<T>> e;
    public final Yb.b<T> f;

    /* JADX INFO: compiled from: SubjectSubscriptionManager.java */
    class a implements Xb.a {
        final /* synthetic */ c a;

        a(c cVar) {
            this.a = cVar;
        }

        @Override // Xb.a
        public void call() {
            e.this.h(this.a);
        }
    }

    /* JADX INFO: compiled from: SubjectSubscriptionManager.java */
    protected static final class b<T> {
        static final c[] c;
        static final b d;
        static final b e;
        final boolean a;
        final c[] b;

        static {
            c[] cVarArr = new c[0];
            c = cVarArr;
            d = new b(true, cVarArr);
            e = new b(false, cVarArr);
        }

        public b(boolean z, c[] cVarArr) {
            this.a = z;
            this.b = cVarArr;
        }

        public b a(c cVar) {
            c[] cVarArr = this.b;
            int length = cVarArr.length;
            c[] cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
            return new b(this.a, cVarArr2);
        }

        public b b(c cVar) {
            c[] cVarArr = this.b;
            int length = cVarArr.length;
            if (length == 1 && cVarArr[0] == cVar) {
                return e;
            }
            if (length != 0) {
                int i = length - 1;
                c[] cVarArr2 = new c[i];
                int i2 = 0;
                for (c cVar2 : cVarArr) {
                    if (cVar2 != cVar) {
                        if (i2 != i) {
                            cVarArr2[i2] = cVar2;
                            i2++;
                        }
                    }
                }
                if (i2 == 0) {
                    return e;
                }
                if (i2 < i) {
                    c[] cVarArr3 = new c[i2];
                    System.arraycopy(cVarArr2, 0, cVarArr3, 0, i2);
                    cVarArr2 = cVarArr3;
                }
                return new b(this.a, cVarArr2);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: SubjectSubscriptionManager.java */
    protected static final class c<T> implements Tb.d<T> {
        final g<? super T> a;
        boolean b = true;
        boolean c;
        List<Object> d;
        boolean e;

        public c(g<? super T> gVar) {
            this.a = gVar;
        }

        @Override // Tb.d
        public void a() {
            this.a.a();
        }

        protected void b(Object obj, Yb.b<T> bVar) {
            if (obj != null) {
                bVar.a(this.a, obj);
            }
        }

        protected void c(Object obj, Yb.b<T> bVar) {
            synchronized (this) {
                if (this.b && !this.c) {
                    this.b = false;
                    this.c = obj != null;
                    if (obj != null) {
                        d(null, obj, bVar);
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0038  */
        /* JADX WARN: Code duplicated, block: B:42:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        protected void d(List<Object> list, Object obj, Yb.b<T> bVar) throws Throwable {
            boolean z = true;
            boolean z2 = true;
            while (true) {
                if (list != null) {
                    try {
                        Iterator<Object> it = list.iterator();
                        while (it.hasNext()) {
                            b(it.next(), bVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        if (!z) {
                            synchronized (this) {
                                this.c = false;
                            }
                        }
                        throw th;
                    }
                }
                if (z2) {
                    b(obj, bVar);
                    z2 = false;
                }
                try {
                    synchronized (this) {
                        try {
                            list = this.d;
                            this.d = null;
                            if (list == null) {
                                this.c = false;
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = false;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th;
                } catch (Throwable th4) {
                    th = th4;
                    if (!z) {
                        synchronized (this) {
                            this.c = false;
                        }
                    }
                    throw th;
                }
            }
        }

        @Override // Tb.d
        public void e(T t) {
            this.a.e(t);
        }

        protected void f(Object obj, Yb.b<T> bVar) {
            if (!this.e) {
                synchronized (this) {
                    try {
                        this.b = false;
                        if (this.c) {
                            if (this.d == null) {
                                this.d = new ArrayList();
                            }
                            this.d.add(obj);
                            return;
                        }
                        this.e = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            bVar.a(this.a, obj);
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            this.a.onError(th);
        }
    }

    public e() {
        super(b.e);
        this.b = true;
        this.c = Xb.c.a();
        this.d = Xb.c.a();
        this.e = Xb.c.a();
        this.f = Yb.b.e();
    }

    boolean b(c<T> cVar) {
        b<T> bVar;
        do {
            bVar = get();
            if (bVar.a) {
                this.e.a(cVar);
                return false;
            }
        } while (!compareAndSet(bVar, bVar.a(cVar)));
        this.d.a(cVar);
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
        this.c.a(cVar);
        if (!gVar.b() && b(cVar) && gVar.b()) {
            h(cVar);
        }
    }

    Object e() {
        return this.a;
    }

    c<T>[] f(Object obj) {
        i(obj);
        return get().b;
    }

    c<T>[] g() {
        return get().b;
    }

    void h(c<T> cVar) {
        b<T> bVar;
        b<T> bVarB;
        do {
            bVar = get();
            if (bVar.a || (bVarB = bVar.b(cVar)) == bVar) {
                return;
            }
        } while (!compareAndSet(bVar, bVarB));
    }

    void i(Object obj) {
        this.a = obj;
    }

    c<T>[] j(Object obj) {
        i(obj);
        this.b = false;
        return get().a ? b.c : getAndSet(b.d).b;
    }
}
