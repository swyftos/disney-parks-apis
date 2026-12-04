package com.allegion.accesssdk.listeners;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface IAlListener<R> {

    @FunctionalInterface
    public interface Error<E extends Throwable> {
        void onError(E e);
    }

    @FunctionalInterface
    public interface Success<R> {
        void onSuccess(R r);
    }

    void onError(Throwable th);

    void onSuccess(R r);
}
