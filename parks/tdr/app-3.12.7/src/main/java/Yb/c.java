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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class c<T, R> implements Tb.c.a<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Tb.c<? extends T>[] f13784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<? extends Tb.c<? extends T>> f13785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Xb.f<? extends R> f13786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f13787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f13788e;

    /* JADX INFO: compiled from: OnSubscribeCombineLatest.java */
    static final class a<T, R> extends Tb.g<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final b<T, R> f13789e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f13790f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Yb.b<T> f13791g = Yb.b.e();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f13792h;

        public a(b<T, R> bVar, int i10) {
            this.f13789e = bVar;
            this.f13790f = i10;
            i(bVar.f13798e);
        }

        @Override // Tb.d
        public void a() {
            if (this.f13792h) {
                return;
            }
            this.f13792h = true;
            this.f13789e.e(null, this.f13790f);
        }

        @Override // Tb.d
        public void e(T t10) {
            if (this.f13792h) {
                return;
            }
            this.f13789e.e(this.f13791g.f(t10), this.f13790f);
        }

        public void k(long j10) {
            i(j10);
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            if (this.f13792h) {
                fc.d.b().a().a(th);
                return;
            }
            this.f13789e.h(th);
            this.f13792h = true;
            this.f13789e.e(null, this.f13790f);
        }
    }

    /* JADX INFO: compiled from: OnSubscribeCombineLatest.java */
    static final class b<T, R> extends AtomicInteger implements Tb.e, Tb.h {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final Object f13793o = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Tb.g<? super R> f13794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Xb.f<? extends R> f13795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f13796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final a<T, R>[] f13797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f13798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Object[] f13799f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final cc.c<Object> f13800g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final boolean f13801h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f13802i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f13803j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final AtomicLong f13804k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final AtomicReference<Throwable> f13805l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f13806m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f13807n;

        public b(Tb.g<? super R> gVar, Xb.f<? extends R> fVar, int i10, int i11, boolean z10) {
            this.f13794a = gVar;
            this.f13795b = fVar;
            this.f13796c = i10;
            this.f13798e = i11;
            this.f13801h = z10;
            Object[] objArr = new Object[i10];
            this.f13799f = objArr;
            Arrays.fill(objArr, f13793o);
            this.f13797d = new a[i10];
            this.f13800g = new cc.c<>(i11);
            this.f13804k = new AtomicLong();
            this.f13805l = new AtomicReference<>();
        }

        void a(Queue<?> queue) {
            queue.clear();
            for (a<T, R> aVar : this.f13797d) {
                aVar.d();
            }
        }

        @Override // Tb.h
        public boolean b() {
            return this.f13802i;
        }

        boolean c(boolean z10, boolean z11, Tb.g<?> gVar, Queue<?> queue, boolean z12) {
            if (this.f13802i) {
                a(queue);
                return true;
            }
            if (!z10) {
                return false;
            }
            if (z12) {
                if (!z11) {
                    return false;
                }
                Throwable th = this.f13805l.get();
                if (th != null) {
                    gVar.onError(th);
                } else {
                    gVar.a();
                }
                return true;
            }
            Throwable th2 = this.f13805l.get();
            if (th2 != null) {
                a(queue);
                gVar.onError(th2);
                return true;
            }
            if (!z11) {
                return false;
            }
            gVar.a();
            return true;
        }

        @Override // Tb.h
        public void d() {
            if (this.f13802i) {
                return;
            }
            this.f13802i = true;
            if (getAndIncrement() == 0) {
                a(this.f13800g);
            }
        }

        void e(Object obj, int i10) {
            boolean z10;
            a<T, R> aVar = this.f13797d[i10];
            synchronized (this) {
                try {
                    Object[] objArr = this.f13799f;
                    int length = objArr.length;
                    Object obj2 = objArr[i10];
                    int i11 = this.f13806m;
                    Object obj3 = f13793o;
                    if (obj2 == obj3) {
                        i11++;
                        this.f13806m = i11;
                    }
                    int i12 = this.f13807n;
                    if (obj == null) {
                        i12++;
                        this.f13807n = i12;
                    } else {
                        objArr[i10] = aVar.f13791g.d(obj);
                    }
                    z10 = i11 == length;
                    if (i12 == length || (obj == null && obj2 == obj3)) {
                        this.f13803j = true;
                    } else if (obj != null && z10) {
                        this.f13800g.u(aVar, this.f13799f.clone());
                    } else if (obj == null && this.f13805l.get() != null && (obj2 == obj3 || !this.f13801h)) {
                        this.f13803j = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z10 || obj == null) {
                g();
            } else {
                aVar.k(1L);
            }
        }

        @Override // Tb.e
        public void f(long j10) {
            if (j10 < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j10);
            }
            if (j10 != 0) {
                Yb.a.b(this.f13804k, j10);
                g();
            }
        }

        void g() {
            long j10;
            long j11;
            if (getAndIncrement() != 0) {
                return;
            }
            cc.c<Object> cVar = this.f13800g;
            Tb.g<? super R> gVar = this.f13794a;
            boolean z10 = this.f13801h;
            AtomicLong atomicLong = this.f13804k;
            int iAddAndGet = 1;
            while (!c(this.f13803j, cVar.isEmpty(), gVar, cVar, z10)) {
                long j12 = atomicLong.get();
                boolean z11 = j12 == Long.MAX_VALUE;
                long j13 = 0;
                long j14 = j12;
                long j15 = 0;
                while (true) {
                    if (j14 == j13) {
                        j10 = j13;
                        j11 = j15;
                        break;
                    }
                    long j16 = j15;
                    boolean z12 = this.f13803j;
                    a aVar = (a) cVar.peek();
                    j10 = j13;
                    boolean z13 = aVar == null;
                    j11 = j16;
                    if (c(z12, z13, gVar, cVar, z10)) {
                        return;
                    }
                    if (z13) {
                        break;
                    }
                    cVar.poll();
                    Object[] objArr = (Object[]) cVar.poll();
                    if (objArr == null) {
                        this.f13802i = true;
                        a(cVar);
                        gVar.onError(new IllegalStateException("Broken queue?! Sender received but not the array."));
                        return;
                    }
                    try {
                        gVar.e(this.f13795b.call(objArr));
                        aVar.k(1L);
                        j14--;
                        j15 = j11 - 1;
                        j13 = j10;
                    } catch (Throwable th) {
                        this.f13802i = true;
                        a(cVar);
                        gVar.onError(th);
                        return;
                    }
                }
                if (j11 != j10 && !z11) {
                    atomicLong.addAndGet(j11);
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
            AtomicReference<Throwable> atomicReference = this.f13805l;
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
            a<T, R>[] aVarArr = this.f13797d;
            int length = aVarArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                aVarArr[i10] = new a<>(this, i10);
            }
            lazySet(0);
            this.f13794a.f(this);
            this.f13794a.j(this);
            for (int i11 = 0; i11 < length && !this.f13802i; i11++) {
                cVarArr[i11].t(aVarArr[i11]);
            }
        }
    }

    public c(Iterable<? extends Tb.c<? extends T>> iterable, Xb.f<? extends R> fVar) {
        this(null, iterable, fVar, bc.g.f22932c, false);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super R> gVar) {
        int length;
        int i10;
        Tb.c<? extends T>[] cVarArr = this.f13784a;
        if (cVarArr == null) {
            Iterable<? extends Tb.c<? extends T>> iterable = this.f13785b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                cVarArr = (Tb.c[]) list.toArray(new Tb.c[list.size()]);
                length = cVarArr.length;
            } else {
                Tb.c<? extends T>[] cVarArr2 = new Tb.c[8];
                int i11 = 0;
                for (Tb.c<? extends T> cVar : iterable) {
                    if (i11 == cVarArr2.length) {
                        Tb.c<? extends T>[] cVarArr3 = new Tb.c[(i11 >> 2) + i11];
                        System.arraycopy(cVarArr2, 0, cVarArr3, 0, i11);
                        cVarArr2 = cVarArr3;
                    }
                    cVarArr2[i11] = cVar;
                    i11++;
                }
                cVarArr = cVarArr2;
                i10 = i11;
            }
            if (i10 == 0) {
                gVar.a();
            } else {
                new b(gVar, this.f13786c, i10, this.f13787d, this.f13788e).i(cVarArr);
            }
        }
        length = cVarArr.length;
        i10 = length;
        if (i10 == 0) {
            gVar.a();
        } else {
            new b(gVar, this.f13786c, i10, this.f13787d, this.f13788e).i(cVarArr);
        }
    }

    public c(Tb.c<? extends T>[] cVarArr, Iterable<? extends Tb.c<? extends T>> iterable, Xb.f<? extends R> fVar, int i10, boolean z10) {
        this.f13784a = cVarArr;
        this.f13785b = iterable;
        this.f13786c = fVar;
        this.f13787d = i10;
        this.f13788e = z10;
    }
}
