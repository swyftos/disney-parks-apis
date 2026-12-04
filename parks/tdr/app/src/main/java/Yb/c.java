package Yb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.exceptions.CompositeException;

/* JADX INFO: compiled from: OnSubscribeCombineLatest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class c<T, R> implements Tb.c.a<R> {
    final Tb.c<? extends T>[] a;
    final Iterable<? extends Tb.c<? extends T>> b;
    final Xb.f<? extends R> c;
    final int d;
    final boolean e;

    /* JADX INFO: compiled from: OnSubscribeCombineLatest.java */
    static final class a<T, R> extends Tb.g<T> {
        final b<T, R> e;
        final int f;
        final Yb.b<T> g = Yb.b.e();
        boolean h;

        public a(b<T, R> bVar, int i) {
            this.e = bVar;
            this.f = i;
            i(bVar.e);
        }

        @Override // Tb.d
        public void a() {
            if (this.h) {
                return;
            }
            this.h = true;
            this.e.e(null, this.f);
        }

        @Override // Tb.d
        public void e(T t) {
            if (this.h) {
                return;
            }
            this.e.e(this.g.f(t), this.f);
        }

        public void k(long j) {
            i(j);
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            if (this.h) {
                fc.d.b().a().a(th);
                return;
            }
            this.e.h(th);
            this.h = true;
            this.e.e(null, this.f);
        }
    }

    /* JADX INFO: compiled from: OnSubscribeCombineLatest.java */
    static final class b<T, R> extends AtomicInteger implements Tb.e, Tb.h {
        static final Object o = new Object();
        final Tb.g<? super R> a;
        final Xb.f<? extends R> b;
        final int c;
        final a<T, R>[] d;
        final int e;
        final Object[] f;
        final cc.c<Object> g;
        final boolean h;
        volatile boolean i;
        volatile boolean j;
        final AtomicLong k;
        final AtomicReference<Throwable> l;
        int m;
        int n;

        public b(Tb.g<? super R> gVar, Xb.f<? extends R> fVar, int i, int i2, boolean z) {
            this.a = gVar;
            this.b = fVar;
            this.c = i;
            this.e = i2;
            this.h = z;
            Object[] objArr = new Object[i];
            this.f = objArr;
            Arrays.fill(objArr, o);
            this.d = new a[i];
            this.g = new cc.c<>(i2);
            this.k = new AtomicLong();
            this.l = new AtomicReference<>();
        }

        void a(Queue<?> queue) {
            queue.clear();
            for (a<T, R> aVar : this.d) {
                aVar.d();
            }
        }

        @Override // Tb.h
        public boolean b() {
            return this.i;
        }

        boolean c(boolean z, boolean z2, Tb.g<?> gVar, Queue<?> queue, boolean z3) {
            if (this.i) {
                a(queue);
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.l.get();
                if (th != null) {
                    gVar.onError(th);
                } else {
                    gVar.a();
                }
                return true;
            }
            Throwable th2 = this.l.get();
            if (th2 != null) {
                a(queue);
                gVar.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            gVar.a();
            return true;
        }

        @Override // Tb.h
        public void d() {
            if (this.i) {
                return;
            }
            this.i = true;
            if (getAndIncrement() == 0) {
                a(this.g);
            }
        }

        void e(Object obj, int i) {
            boolean z;
            a<T, R> aVar = this.d[i];
            synchronized (this) {
                try {
                    Object[] objArr = this.f;
                    int length = objArr.length;
                    Object obj2 = objArr[i];
                    int i2 = this.m;
                    Object obj3 = o;
                    if (obj2 == obj3) {
                        i2++;
                        this.m = i2;
                    }
                    int i3 = this.n;
                    if (obj == null) {
                        i3++;
                        this.n = i3;
                    } else {
                        objArr[i] = aVar.g.d(obj);
                    }
                    z = i2 == length;
                    if (i3 == length || (obj == null && obj2 == obj3)) {
                        this.j = true;
                    } else if (obj != null && z) {
                        this.g.u(aVar, this.f.clone());
                    } else if (obj == null && this.l.get() != null && (obj2 == obj3 || !this.h)) {
                        this.j = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z || obj == null) {
                g();
            } else {
                aVar.k(1L);
            }
        }

        @Override // Tb.e
        public void f(long j) {
            if (j < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j);
            }
            if (j != 0) {
                Yb.a.b(this.k, j);
                g();
            }
        }

        void g() {
            long j;
            long j2;
            if (getAndIncrement() != 0) {
                return;
            }
            cc.c<Object> cVar = this.g;
            Tb.g<? super R> gVar = this.a;
            boolean z = this.h;
            AtomicLong atomicLong = this.k;
            int iAddAndGet = 1;
            while (!c(this.j, cVar.isEmpty(), gVar, cVar, z)) {
                long j3 = atomicLong.get();
                boolean z2 = j3 == Long.MAX_VALUE;
                long j4 = 0;
                long j5 = j3;
                long j6 = 0;
                while (true) {
                    if (j5 == j4) {
                        j = j4;
                        j2 = j6;
                        break;
                    }
                    long j7 = j6;
                    boolean z3 = this.j;
                    a aVar = (a) cVar.peek();
                    j = j4;
                    boolean z4 = aVar == null;
                    j2 = j7;
                    if (c(z3, z4, gVar, cVar, z)) {
                        return;
                    }
                    if (z4) {
                        break;
                    }
                    cVar.poll();
                    Object[] objArr = (Object[]) cVar.poll();
                    if (objArr == null) {
                        this.i = true;
                        a(cVar);
                        gVar.onError(new IllegalStateException("Broken queue?! Sender received but not the array."));
                        return;
                    }
                    try {
                        gVar.e(this.b.call(objArr));
                        aVar.k(1L);
                        j5--;
                        j6 = j2 - 1;
                        j4 = j;
                    } catch (Throwable th) {
                        this.i = true;
                        a(cVar);
                        gVar.onError(th);
                        return;
                    }
                }
                if (j2 != j && !z2) {
                    atomicLong.addAndGet(j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        void h(Throwable th) {
            Throwable th2;
            Throwable compositeException;
            AtomicReference<Throwable> atomicReference = this.l;
            do {
                th2 = atomicReference.get();
                if (th2 == null) {
                    compositeException = th;
                } else if (th2 instanceof CompositeException) {
                    ArrayList arrayList = new ArrayList(((CompositeException) th2).b());
                    arrayList.add(th);
                    compositeException = new CompositeException(arrayList);
                } else {
                    compositeException = new CompositeException(Arrays.asList(th2, th));
                }
            } while (!O.d.a(atomicReference, th2, compositeException));
        }

        public void i(Tb.c<? extends T>[] cVarArr) {
            a<T, R>[] aVarArr = this.d;
            int length = aVarArr.length;
            for (int i = 0; i < length; i++) {
                aVarArr[i] = new a<>(this, i);
            }
            lazySet(0);
            this.a.f(this);
            this.a.j(this);
            for (int i2 = 0; i2 < length && !this.i; i2++) {
                cVarArr[i2].t(aVarArr[i2]);
            }
        }
    }

    public c(Iterable<? extends Tb.c<? extends T>> iterable, Xb.f<? extends R> fVar) {
        this(null, iterable, fVar, bc.g.c, false);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super R> gVar) {
        int length;
        int i;
        Tb.c<? extends T>[] cVarArr = this.a;
        if (cVarArr == null) {
            Iterable<? extends Tb.c<? extends T>> iterable = this.b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                cVarArr = (Tb.c[]) list.toArray(new Tb.c[list.size()]);
                length = cVarArr.length;
            } else {
                Tb.c<? extends T>[] cVarArr2 = new Tb.c[8];
                int i2 = 0;
                for (Tb.c<? extends T> cVar : iterable) {
                    if (i2 == cVarArr2.length) {
                        Tb.c<? extends T>[] cVarArr3 = new Tb.c[(i2 >> 2) + i2];
                        System.arraycopy(cVarArr2, 0, cVarArr3, 0, i2);
                        cVarArr2 = cVarArr3;
                    }
                    cVarArr2[i2] = cVar;
                    i2++;
                }
                cVarArr = cVarArr2;
                i = i2;
            }
            if (i == 0) {
                gVar.a();
            } else {
                new b(gVar, this.c, i, this.d, this.e).i(cVarArr);
            }
        }
        length = cVarArr.length;
        i = length;
        if (i == 0) {
            gVar.a();
        } else {
            new b(gVar, this.c, i, this.d, this.e).i(cVarArr);
        }
    }

    public c(Tb.c<? extends T>[] cVarArr, Iterable<? extends Tb.c<? extends T>> iterable, Xb.f<? extends R> fVar, int i, boolean z) {
        this.a = cVarArr;
        this.b = iterable;
        this.c = fVar;
        this.d = i;
        this.e = z;
    }
}
