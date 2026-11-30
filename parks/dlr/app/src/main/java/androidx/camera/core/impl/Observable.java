package androidx.camera.core.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface Observable<T> {

    public interface Observer<T> {
        void onError(Throwable th);

        void onNewData(T t5);
    }

    void addObserver(Executor executor, Observer<? super T> observer);

    com.google.common.util.concurrent.p<T> fetchData();

    void removeObserver(Observer<? super T> observer);
}
