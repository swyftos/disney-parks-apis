package A;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ListFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class p<V> implements com.google.common.util.concurrent.f<List<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<? extends com.google.common.util.concurrent.f<? extends V>> f40a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<V> f41b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f42c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicInteger f43d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<List<V>> f44e = androidx.concurrent.futures.c.a(new a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.concurrent.futures.c.a<List<V>> f45f;

    /* JADX INFO: compiled from: ListFuture.java */
    class a implements androidx.concurrent.futures.c.InterfaceC0199c<List<V>> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0199c
        public Object a(androidx.concurrent.futures.c.a<List<V>> aVar) {
            p146l0.h.j(p.this.f45f == null, "The result can only set once!");
            p.this.f45f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    /* JADX INFO: compiled from: ListFuture.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVar = p.this;
            pVar.f41b = null;
            pVar.f40a = null;
        }
    }

    /* JADX INFO: compiled from: ListFuture.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f48a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f49b;

        c(int i10, com.google.common.util.concurrent.f fVar) {
            this.f48a = i10;
            this.f49b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.e(this.f48a, this.f49b);
        }
    }

    p(List<? extends com.google.common.util.concurrent.f<? extends V>> list, boolean z10, Executor executor) {
        this.f40a = (List) p146l0.h.g(list);
        this.f41b = new ArrayList(list.size());
        this.f42c = z10;
        this.f43d = new AtomicInteger(list.size());
        d(executor);
    }

    private void a() throws InterruptedException {
        List<? extends com.google.common.util.concurrent.f<? extends V>> list = this.f40a;
        if (list == null || isDone()) {
            return;
        }
        for (com.google.common.util.concurrent.f<? extends V> fVar : list) {
            while (!fVar.isDone()) {
                try {
                    fVar.get();
                } catch (Error e10) {
                    throw e10;
                } catch (InterruptedException e11) {
                    throw e11;
                } catch (Throwable unused) {
                    if (this.f42c) {
                        return;
                    }
                }
            }
        }
    }

    private void d(Executor executor) {
        i(new b(), p326z.a.a());
        if (this.f40a.isEmpty()) {
            this.f45f.c(new ArrayList(this.f41b));
            return;
        }
        for (int i10 = 0; i10 < this.f40a.size(); i10++) {
            this.f41b.add(null);
        }
        List<? extends com.google.common.util.concurrent.f<? extends V>> list = this.f40a;
        for (int i11 = 0; i11 < list.size(); i11++) {
            com.google.common.util.concurrent.f<? extends V> fVar = list.get(i11);
            fVar.i(new c(i11, fVar), executor);
        }
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<V> get() throws ExecutionException, InterruptedException {
        a();
        return this.f44e.get();
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<V> get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f44e.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        List<? extends com.google.common.util.concurrent.f<? extends V>> list = this.f40a;
        if (list != null) {
            Iterator<? extends com.google.common.util.concurrent.f<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z10);
            }
        }
        return this.f44e.cancel(z10);
    }

    void e(int i10, Future<? extends V> future) {
        androidx.concurrent.futures.c.a<List<V>> aVar;
        ArrayList arrayList;
        List<V> list = this.f41b;
        if (isDone() || list == null) {
            p146l0.h.j(this.f42c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            p146l0.h.j(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i10, (V) n.m(future));
                            int iDecrementAndGet = this.f43d.decrementAndGet();
                            p146l0.h.j(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                List<V> list2 = this.f41b;
                                if (list2 != null) {
                                    this.f45f.c(new ArrayList(list2));
                                } else {
                                    p146l0.h.i(isDone());
                                }
                            }
                        } catch (ExecutionException e10) {
                            if (this.f42c) {
                                this.f45f.f(e10.getCause());
                            }
                            int iDecrementAndGet2 = this.f43d.decrementAndGet();
                            p146l0.h.j(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet2 == 0) {
                                List<V> list3 = this.f41b;
                                if (list3 != null) {
                                    aVar = this.f45f;
                                    arrayList = new ArrayList(list3);
                                    aVar.c(arrayList);
                                    return;
                                }
                                p146l0.h.i(isDone());
                            }
                        }
                    } catch (CancellationException unused) {
                        if (this.f42c) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.f43d.decrementAndGet();
                        p146l0.h.j(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List<V> list4 = this.f41b;
                            if (list4 != null) {
                                aVar = this.f45f;
                                arrayList = new ArrayList(list4);
                                aVar.c(arrayList);
                                return;
                            }
                            p146l0.h.i(isDone());
                        }
                    }
                } catch (Error e11) {
                    this.f45f.f(e11);
                    int iDecrementAndGet4 = this.f43d.decrementAndGet();
                    p146l0.h.j(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List<V> list5 = this.f41b;
                        if (list5 != null) {
                            aVar = this.f45f;
                            arrayList = new ArrayList(list5);
                            aVar.c(arrayList);
                            return;
                        }
                        p146l0.h.i(isDone());
                    }
                }
            } catch (RuntimeException e12) {
                if (this.f42c) {
                    this.f45f.f(e12);
                }
                int iDecrementAndGet5 = this.f43d.decrementAndGet();
                p146l0.h.j(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List<V> list6 = this.f41b;
                    if (list6 != null) {
                        aVar = this.f45f;
                        arrayList = new ArrayList(list6);
                        aVar.c(arrayList);
                        return;
                    }
                    p146l0.h.i(isDone());
                }
            }
        } catch (Throwable th) {
            int iDecrementAndGet6 = this.f43d.decrementAndGet();
            p146l0.h.j(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.f41b;
                if (list7 != null) {
                    this.f45f.c(new ArrayList(list7));
                } else {
                    p146l0.h.i(isDone());
                }
            }
            throw th;
        }
    }

    @Override // com.google.common.util.concurrent.f
    public void i(Runnable runnable, Executor executor) {
        this.f44e.i(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f44e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f44e.isDone();
    }
}
