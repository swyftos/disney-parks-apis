package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import com.it_nomads.fluttersecurestorage.FlutterSecureStorageConfig;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
@FunctionalInterface
interface KeyCipherFunction {
    KeyCipher apply(Context context, FlutterSecureStorageConfig flutterSecureStorageConfig) throws Exception;
}
