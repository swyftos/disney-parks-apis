package p112x;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface c0<T> {

    /* JADX INFO: compiled from: Observable.java */
    public interface a<T> {
        void a(T t5);

        void onError(Throwable th);
    }

    void a(Executor executor, a<? super T> aVar);

    void b(a<? super T> aVar);
}
