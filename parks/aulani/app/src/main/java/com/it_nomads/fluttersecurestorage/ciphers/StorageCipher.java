package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public interface StorageCipher {
    byte[] decrypt(byte[] bArr) throws Exception;

    void deleteKey(Context context) throws Exception;

    byte[] encrypt(byte[] bArr) throws Exception;
}
