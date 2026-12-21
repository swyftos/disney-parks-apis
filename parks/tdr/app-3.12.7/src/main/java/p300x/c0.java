package p300x;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface c0<T> {

    /* JADX INFO: compiled from: Observable.java */
    public interface a<T> {
        void a(T t10);

        void onError(Throwable th);
    }

    void a(Executor executor, a<? super T> aVar);

    void b(a<? super T> aVar);
}
