package com.amazonaws.async;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface Callback<R> {
    void onError(Exception exc);

    void onResult(R r);
}
