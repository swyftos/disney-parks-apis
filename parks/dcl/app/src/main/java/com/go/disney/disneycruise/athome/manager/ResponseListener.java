package com.go.disney.disneycruise.athome.manager;

/* JADX INFO: loaded from: classes5.dex */
public interface ResponseListener<T> {
    void onError(String msg);

    void onSuccess(T t);
}
