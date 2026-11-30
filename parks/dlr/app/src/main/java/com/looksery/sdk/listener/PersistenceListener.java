package com.looksery.sdk.listener;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface PersistenceListener {
    void requestRestore(String str);

    void requestSave(String str, byte[] bArr);
}
