package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
@FunctionalInterface
interface StorageCipherFunction {
    StorageCipher apply(Context context, KeyCipher keyCipher, Cipher cipher) throws Exception;
}
