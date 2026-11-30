package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.security.Key;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public class StorageCipherImplementationAES23 implements StorageCipher {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int AUTHENTICATION_TAG_SIZE = 128;
    private static final String KEYSTORE_IV_NAME = "BVGhpcyBpcyB0aGUga2V5IGZvciBhIHNlY3VyZSBzdG9yYWdlIEFFUyBLZXkK";
    private static final String KEY_ALGORITHM = "AES";
    private static final String SHARED_PREFERENCES_NAME = "FlutterSecureKeyStorage";
    private static final int defaultIvSize = 12;
    private static final int keySize = 32;
    private final Key secretKey;
    private final SecureRandom secureRandom = new SecureRandom();
    private final Cipher cipher = getCipher();

    public StorageCipherImplementationAES23(Context context, KeyCipher keyCipher, Cipher cipher) throws Exception {
        this.secretKey = loadOrGenerateApplicationKey(context, cipher);
    }

    private SecretKey loadOrGenerateApplicationKey(Context context, Cipher cipher) throws Exception {
        if (cipher == null) {
            cipher = getCipher();
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0);
        String string = sharedPreferences.getString(KEYSTORE_IV_NAME, null);
        if (string != null) {
            return new SecretKeySpec(cipher.doFinal(Base64.decode(string, 0)), KEY_ALGORITHM);
        }
        byte[] bArrGenerateIV = generateIV(32);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrGenerateIV, KEY_ALGORITHM);
        byte[] bArrDoFinal = cipher.doFinal(bArrGenerateIV);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(KEYSTORE_IV_NAME, Base64.encodeToString(bArrDoFinal, 0));
        editorEdit.apply();
        return secretKeySpec;
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.StorageCipher
    public void deleteKey(Context context) {
        context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit().remove(KEYSTORE_IV_NAME).apply();
    }

    protected Cipher getCipher() throws Exception {
        return Cipher.getInstance("AES/GCM/NoPadding");
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.StorageCipher
    public byte[] encrypt(byte[] bArr) throws Exception {
        byte[] bArrGenerateIV = generateIV(12);
        this.cipher.init(1, this.secretKey, new GCMParameterSpec(128, bArrGenerateIV));
        byte[] bArrDoFinal = this.cipher.doFinal(bArr);
        byte[] bArr2 = new byte[bArrGenerateIV.length + bArrDoFinal.length];
        System.arraycopy(bArrGenerateIV, 0, bArr2, 0, bArrGenerateIV.length);
        System.arraycopy(bArrDoFinal, 0, bArr2, bArrGenerateIV.length, bArrDoFinal.length);
        return bArr2;
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.StorageCipher
    public byte[] decrypt(byte[] bArr) throws Exception {
        byte[] bArr2 = new byte[12];
        System.arraycopy(bArr, 0, bArr2, 0, 12);
        int length = bArr.length - 12;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 12, bArr3, 0, length);
        this.cipher.init(2, this.secretKey, new GCMParameterSpec(128, bArr2));
        return this.cipher.doFinal(bArr3);
    }

    public byte[] generateIV(int i) {
        byte[] bArr = new byte[i];
        this.secureRandom.nextBytes(bArr);
        return bArr;
    }
}
