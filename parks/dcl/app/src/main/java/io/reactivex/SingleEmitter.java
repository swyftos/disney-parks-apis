package io.reactivex;

/* JADX INFO: loaded from: classes3.dex */
public interface SingleEmitter<T> {
    void onError(Throwable th);

    void onSuccess(T t);
}
