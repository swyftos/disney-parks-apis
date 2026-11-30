package com.looksery.sdk.listener;

import com.looksery.sdk.exception.LookserySdkException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface LookseryNativeExceptionListener {
    void onExceptionInNativeCode(LookserySdkException lookserySdkException);
}
