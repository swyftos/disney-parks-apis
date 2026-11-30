package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public class StorageCipherImplementationGCM implements StorageCipher {
    private static final int AUTHENTICATION_TAG_SIZE = 128;
    private static final String KEY_ALGORITHM = "AES";
    private static final String SHARED_PREFERENCES_KEY = "AESVGhpcyBpcyB0aGUga2V5IGZvciBhIHNlY3VyZSBzdG9yYWdlIEFFUyBLZXkK";
    private static final String SHARED_PREFERENCES_NAME = "FlutterSecureKeyStorage";
    private static final int keySize = 16;
    private final Cipher cipher;
    private final Key secretKey;
    private final SecureRandom secureRandom;

    protected int getIvSize() {
        return 12;
    }

    public StorageCipherImplementationGCM(Context context, KeyCipher keyCipher, Cipher cipher) throws Exception {
        SecureRandom secureRandom = new SecureRandom();
        this.secureRandom = secureRandom;
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String string = sharedPreferences.getString(SHARED_PREFERENCES_KEY, null);
        this.cipher = getCipher();
        if (string != null) {
            this.secretKey = keyCipher.unwrap(Base64.decode(string, 0), KEY_ALGORITHM);
            return;
        }
        byte[] bArr = new byte[16];
        secureRandom.nextBytes(bArr);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, KEY_ALGORITHM);
        this.secretKey = secretKeySpec;
        editorEdit.putString(SHARED_PREFERENCES_KEY, Base64.encodeToString(keyCipher.wrap(secretKeySpec), 0));
        editorEdit.apply();
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.StorageCipher
    public void deleteKey(Context context) {
        context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit().remove(SHARED_PREFERENCES_KEY).apply();
    }

    protected Cipher getCipher() throws Exception {
        return Cipher.getInstance("AES/GCM/NoPadding");
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.StorageCipher
    public byte[] encrypt(byte[] bArr) throws Exception {
        int ivSize = getIvSize();
        byte[] bArr2 = new byte[ivSize];
        this.secureRandom.nextBytes(bArr2);
        this.cipher.init(1, this.secretKey, getParameterSpec(bArr2));
        byte[] bArrDoFinal = this.cipher.doFinal(bArr);
        byte[] bArr3 = new byte[bArrDoFinal.length + ivSize];
        System.arraycopy(bArr2, 0, bArr3, 0, ivSize);
        System.arraycopy(bArrDoFinal, 0, bArr3, ivSize, bArrDoFinal.length);
        return bArr3;
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.StorageCipher
    public byte[] decrypt(byte[] bArr) throws Exception {
        int ivSize = getIvSize();
        byte[] bArr2 = new byte[ivSize];
        System.arraycopy(bArr, 0, bArr2, 0, ivSize);
        AlgorithmParameterSpec parameterSpec = getParameterSpec(bArr2);
        int length = bArr.length - getIvSize();
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, ivSize, bArr3, 0, length);
        this.cipher.init(2, this.secretKey, parameterSpec);
        return this.cipher.doFinal(bArr3);
    }

    protected AlgorithmParameterSpec getParameterSpec(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }
}
