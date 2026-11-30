package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class LiveDataObservable<T> implements Observable<T> {
    final r0<Result<T>> mLiveData = new r0<>();
    private final Map<Observable.Observer<? super T>, LiveDataObserverAdapter<T>> mObservers = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    static final class LiveDataObserverAdapter<T> implements s0<Result<T>> {
        final AtomicBoolean mActive = new AtomicBoolean(true);
        final Executor mExecutor;
        final Observable.Observer<? super T> mObserver;

        LiveDataObserverAdapter(Executor executor, Observable.Observer<? super T> observer) {
            this.mExecutor = executor;
            this.mObserver = observer;
        }

        public static /* synthetic */ void a(LiveDataObserverAdapter liveDataObserverAdapter, Result result) {
            if (liveDataObserverAdapter.mActive.get()) {
                if (result.completedSuccessfully()) {
                    liveDataObserverAdapter.mObserver.onNewData((Object) result.getValue());
                } else {
                    x4.j.j(result.getError());
                    liveDataObserverAdapter.mObserver.onError(result.getError());
                }
            }
        }

        void disable() {
            this.mActive.set(false);
        }

        public void onChanged(final Result<T> result) {
            this.mExecutor.execute(new Runnable() { // from class: androidx.camera.core.impl.s
                @Override // java.lang.Runnable
                public final void run() {
                    LiveDataObservable.LiveDataObserverAdapter.a(this.f2311a, result);
                }
            });
        }
    }

    public static final class Result<T> {
        private final Throwable mError;
        private final T mValue;

        private Result(T t5, Throwable th) {
            this.mValue = t5;
            this.mError = th;
        }

        static <T> Result<T> fromError(Throwable th) {
            return new Result<>(null, (Throwable) x4.j.j(th));
        }

        static <T> Result<T> fromValue(T t5) {
            return new Result<>(t5, null);
        }

        public boolean completedSuccessfully() {
            return this.mError == null;
        }

        public Throwable getError() {
            return this.mError;
        }

        public T getValue() {
            if (completedSuccessfully()) {
                return this.mValue;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[Result: <");
            if (completedSuccessfully()) {
                str = "Value: " + this.mValue;
            } else {
                str = "Error: " + this.mError;
            }
            sb.append(str);
            sb.append(">]");
            return sb.toString();
        }
    }

    public static /* synthetic */ Object a(final LiveDataObservable liveDataObservable, final androidx.concurrent.futures.c.a aVar) {
        liveDataObservable.getClass();
        CameraXExecutors.mainThreadExecutor().execute(new Runnable() { // from class: androidx.camera.core.impl.q
            @Override // java.lang.Runnable
            public final void run() {
                LiveDataObservable.c(this.f2308a, aVar);
            }
        });
        return liveDataObservable + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void c(LiveDataObservable liveDataObservable, androidx.concurrent.futures.c.a aVar) {
        Result result = (Result) liveDataObservable.mLiveData.getValue();
        if (result == null) {
            aVar.f(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (result.completedSuccessfully()) {
            aVar.c(result.getValue());
        } else {
            x4.j.j(result.getError());
            aVar.f(result.getError());
        }
    }

    public static /* synthetic */ void d(LiveDataObservable liveDataObservable, LiveDataObserverAdapter liveDataObserverAdapter, LiveDataObserverAdapter liveDataObserverAdapter2) {
        if (liveDataObserverAdapter != null) {
            liveDataObservable.mLiveData.removeObserver(liveDataObserverAdapter);
        }
        liveDataObservable.mLiveData.observeForever(liveDataObserverAdapter2);
    }

    @Override // androidx.camera.core.impl.Observable
    public void addObserver(Executor executor, Observable.Observer<? super T> observer) {
        synchronized (this.mObservers) {
            try {
                final LiveDataObserverAdapter<T> liveDataObserverAdapter = this.mObservers.get(observer);
                if (liveDataObserverAdapter != null) {
                    liveDataObserverAdapter.disable();
                }
                final LiveDataObserverAdapter<T> liveDataObserverAdapter2 = new LiveDataObserverAdapter<>(executor, observer);
                this.mObservers.put(observer, liveDataObserverAdapter2);
                CameraXExecutors.mainThreadExecutor().execute(new Runnable() { // from class: androidx.camera.core.impl.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveDataObservable.d(this.f2305a, liveDataObserverAdapter, liveDataObserverAdapter2);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.Observable
    public com.google.common.util.concurrent.p<T> fetchData() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.core.impl.r
            @Override // androidx.concurrent.futures.c.InterfaceC0082c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return LiveDataObservable.a(this.f2310a, aVar);
            }
        });
    }

    public m0<Result<T>> getLiveData() {
        return this.mLiveData;
    }

    public void postError(Throwable th) {
        this.mLiveData.postValue(Result.fromError(th));
    }

    public void postValue(T t5) {
        this.mLiveData.postValue(Result.fromValue(t5));
    }

    @Override // androidx.camera.core.impl.Observable
    public void removeObserver(Observable.Observer<? super T> observer) {
        synchronized (this.mObservers) {
            try {
                final LiveDataObserverAdapter<T> liveDataObserverAdapterRemove = this.mObservers.remove(observer);
                if (liveDataObserverAdapterRemove != null) {
                    liveDataObserverAdapterRemove.disable();
                    CameraXExecutors.mainThreadExecutor().execute(new Runnable() { // from class: androidx.camera.core.impl.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f2303a.mLiveData.removeObserver(liveDataObserverAdapterRemove);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
