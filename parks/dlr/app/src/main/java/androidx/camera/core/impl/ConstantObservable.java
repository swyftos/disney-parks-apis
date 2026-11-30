package androidx.camera.core.impl;

import androidx.camera.core.impl.utils.futures.Futures;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class ConstantObservable<T> implements Observable<T> {
    private static final ConstantObservable<Object> NULL_OBSERVABLE = new ConstantObservable<>(null);
    private static final String TAG = "ConstantObservable";
    private final com.google.common.util.concurrent.p<T> mValueFuture;

    private ConstantObservable(T t5) {
        this.mValueFuture = Futures.immediateFuture(t5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(ConstantObservable constantObservable, Observable.Observer observer) {
        constantObservable.getClass();
        try {
            observer.onNewData(constantObservable.mValueFuture.get());
        } catch (InterruptedException | ExecutionException e6) {
            observer.onError(e6);
        }
    }

    public static <U> Observable<U> withValue(U u5) {
        return u5 == null ? NULL_OBSERVABLE : new ConstantObservable(u5);
    }

    @Override // androidx.camera.core.impl.Observable
    public void addObserver(Executor executor, final Observable.Observer<? super T> observer) {
        this.mValueFuture.addListener(new Runnable() { // from class: androidx.camera.core.impl.i
            @Override // java.lang.Runnable
            public final void run() {
                ConstantObservable.a(this.f2292a, observer);
            }
        }, executor);
    }

    @Override // androidx.camera.core.impl.Observable
    public com.google.common.util.concurrent.p<T> fetchData() {
        return this.mValueFuture;
    }

    @Override // androidx.camera.core.impl.Observable
    public void removeObserver(Observable.Observer<? super T> observer) {
    }
}
