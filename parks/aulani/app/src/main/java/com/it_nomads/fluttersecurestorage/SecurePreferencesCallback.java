package com.it_nomads.fluttersecurestorage;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public interface SecurePreferencesCallback<T> {
    void onError(Exception exc);

    void onSuccess(T t);
}
