package androidx.camera.core.impl.utils.futures;

import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import com.google.common.util.concurrent.p;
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
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class ListFuture<V> implements p<List<V>> {
    private final boolean mAllMustSucceed;
    List<? extends p<? extends V>> mFutures;
    private final AtomicInteger mRemaining;
    private final p<List<V>> mResult = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c<List<V>>() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.1
        @Override // androidx.concurrent.futures.c.InterfaceC0082c
        public Object attachCompleter(androidx.concurrent.futures.c.a<List<V>> aVar) {
            j.m(ListFuture.this.mResultNotifier == null, "The result can only set once!");
            ListFuture.this.mResultNotifier = aVar;
            return "ListFuture[" + this + "]";
        }
    });
    androidx.concurrent.futures.c.a<List<V>> mResultNotifier;
    List<V> mValues;

    ListFuture(List<? extends p<? extends V>> list, boolean z5, Executor executor) {
        this.mFutures = (List) j.j(list);
        this.mValues = new ArrayList(list.size());
        this.mAllMustSucceed = z5;
        this.mRemaining = new AtomicInteger(list.size());
        init(executor);
    }

    private void callAllGets() throws InterruptedException {
        List<? extends p<? extends V>> list = this.mFutures;
        if (list == null || isDone()) {
            return;
        }
        for (p<? extends V> pVar : list) {
            while (!pVar.isDone()) {
                try {
                    pVar.get();
                } catch (Error e6) {
                    throw e6;
                } catch (InterruptedException e7) {
                    throw e7;
                } catch (Throwable unused) {
                    if (this.mAllMustSucceed) {
                        return;
                    }
                }
            }
        }
    }

    private void init(Executor executor) {
        addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.2
            @Override // java.lang.Runnable
            public void run() {
                ListFuture listFuture = ListFuture.this;
                listFuture.mValues = null;
                listFuture.mFutures = null;
            }
        }, CameraXExecutors.directExecutor());
        if (this.mFutures.isEmpty()) {
            this.mResultNotifier.c(new ArrayList(this.mValues));
            return;
        }
        for (int i6 = 0; i6 < this.mFutures.size(); i6++) {
            this.mValues.add(null);
        }
        List<? extends p<? extends V>> list = this.mFutures;
        for (final int i7 = 0; i7 < list.size(); i7++) {
            final p<? extends V> pVar = list.get(i7);
            pVar.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.3
                @Override // java.lang.Runnable
                public void run() {
                    ListFuture.this.setOneValue(i7, pVar);
                }
            }, executor);
        }
    }

    public void addListener(Runnable runnable, Executor executor) {
        this.mResult.addListener(runnable, executor);
    }

    public boolean cancel(boolean z5) {
        List<? extends p<? extends V>> list = this.mFutures;
        if (list != null) {
            Iterator<? extends p<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z5);
            }
        }
        return this.mResult.cancel(z5);
    }

    public boolean isCancelled() {
        return this.mResult.isCancelled();
    }

    public boolean isDone() {
        return this.mResult.isDone();
    }

    void setOneValue(int i6, Future<? extends V> future) {
        androidx.concurrent.futures.c.a<List<V>> aVar;
        ArrayList arrayList;
        List<V> list = this.mValues;
        if (isDone() || list == null) {
            j.m(this.mAllMustSucceed, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            j.m(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i6, (V) Futures.getUninterruptibly(future));
                            int iDecrementAndGet = this.mRemaining.decrementAndGet();
                            j.m(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                List<V> list2 = this.mValues;
                                if (list2 != null) {
                                    this.mResultNotifier.c(new ArrayList(list2));
                                } else {
                                    j.l(isDone());
                                }
                            }
                        } catch (ExecutionException e6) {
                            if (this.mAllMustSucceed) {
                                this.mResultNotifier.f(e6.getCause());
                            }
                            int iDecrementAndGet2 = this.mRemaining.decrementAndGet();
                            j.m(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet2 == 0) {
                                List<V> list3 = this.mValues;
                                if (list3 != null) {
                                    aVar = this.mResultNotifier;
                                    arrayList = new ArrayList(list3);
                                    aVar.c(arrayList);
                                    return;
                                }
                                j.l(isDone());
                            }
                        }
                    } catch (CancellationException unused) {
                        if (this.mAllMustSucceed) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.mRemaining.decrementAndGet();
                        j.m(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List<V> list4 = this.mValues;
                            if (list4 != null) {
                                aVar = this.mResultNotifier;
                                arrayList = new ArrayList(list4);
                                aVar.c(arrayList);
                                return;
                            }
                            j.l(isDone());
                        }
                    }
                } catch (Error e7) {
                    this.mResultNotifier.f(e7);
                    int iDecrementAndGet4 = this.mRemaining.decrementAndGet();
                    j.m(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List<V> list5 = this.mValues;
                        if (list5 != null) {
                            aVar = this.mResultNotifier;
                            arrayList = new ArrayList(list5);
                            aVar.c(arrayList);
                            return;
                        }
                        j.l(isDone());
                    }
                }
            } catch (RuntimeException e8) {
                if (this.mAllMustSucceed) {
                    this.mResultNotifier.f(e8);
                }
                int iDecrementAndGet5 = this.mRemaining.decrementAndGet();
                j.m(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List<V> list6 = this.mValues;
                    if (list6 != null) {
                        aVar = this.mResultNotifier;
                        arrayList = new ArrayList(list6);
                        aVar.c(arrayList);
                        return;
                    }
                    j.l(isDone());
                }
            }
        } catch (Throwable th) {
            int iDecrementAndGet6 = this.mRemaining.decrementAndGet();
            j.m(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.mValues;
                if (list7 != null) {
                    this.mResultNotifier.c(new ArrayList(list7));
                } else {
                    j.l(isDone());
                }
            }
            throw th;
        }
    }

    public List<V> get() throws ExecutionException, InterruptedException {
        callAllGets();
        return (List) this.mResult.get();
    }

    public List<V> get(long j6, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (List) this.mResult.get(j6, timeUnit);
    }
}
