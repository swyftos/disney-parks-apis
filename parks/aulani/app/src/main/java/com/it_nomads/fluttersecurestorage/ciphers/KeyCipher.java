package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import java.security.Key;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public interface KeyCipher {
    void deleteKey() throws Exception;

    Cipher getCipher(Context context) throws Exception;

    Key unwrap(byte[] bArr, String str) throws Exception;

    byte[] wrap(Key key) throws Exception;
}
