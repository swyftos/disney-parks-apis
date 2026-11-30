package androidx.camera.core.impl;

import com.google.common.util.concurrent.p;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface Observable<T> {

    public interface Observer<T> {
        void onError(Throwable th);

        void onNewData(T t6);
    }

    void addObserver(Executor executor, Observer<T> observer);

    p<T> fetchData();

    void removeObserver(Observer<T> observer);
}
