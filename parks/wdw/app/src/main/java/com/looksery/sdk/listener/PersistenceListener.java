package com.looksery.sdk.listener;

/* JADX INFO: loaded from: classes3.dex */
public interface PersistenceListener {
    void requestRestore(String str);

    void requestSave(String str, byte[] bArr);
}
