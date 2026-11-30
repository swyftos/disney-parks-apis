package com.disney.wdpro.self_encode_core.utils;

import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.io.Serializable;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AESEncryptionAndDecryption.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J$\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0006J$\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0006J\"\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0006J\u001c\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/self_encode_core/utils/AESEncryptionAndDecryption;", "", "()V", "getIVParam", "Ljavax/crypto/spec/IvParameterSpec;", "pxIvParam", "", "symmetricAESEncrypt", "psUserData", "diversifiedKey", "symmetricDecryptForAES", "psCipherData", "symmetricDecryptForAuthenticateAES", "symmetricEncrypt", "psMasterKey", "Companion", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AESEncryptionAndDecryption {
    public static final String AES = "AES";
    public static final String AES_CRYPTO_PROVIDER = "AES/CBC/NoPadding";
    private static final byte[] IV;
    private static final IvParameterSpec IV_PARAMS;
    public static final String TAG = "EncryptionAndDecryption";

    @Inject
    public AESEncryptionAndDecryption() {
    }

    static {
        byte[] bArr = new byte[16];
        IV = bArr;
        IV_PARAMS = new IvParameterSpec(bArr);
    }

    private final IvParameterSpec getIVParam(byte[] pxIvParam) {
        if (pxIvParam != null) {
            return new IvParameterSpec(pxIvParam);
        }
        return IV_PARAMS;
    }

    public final byte[] symmetricDecryptForAuthenticateAES(byte[] psCipherData, byte[] pxIvParam, byte[] diversifiedKey) throws GeneralSecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(psCipherData, "psCipherData");
        Intrinsics.checkNotNullParameter(diversifiedKey, "diversifiedKey");
        SecretKeySpec secretKeySpec = new SecretKeySpec(diversifiedKey, AES);
        Cipher cipher = Cipher.getInstance(AES_CRYPTO_PROVIDER);
        cipher.init(2, secretKeySpec, getIVParam(pxIvParam));
        return cipher.doFinal(psCipherData);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0017  */
    public final byte[] symmetricEncrypt(byte[] psUserData, byte[] psMasterKey) {
        String string;
        byte[] bArrDoFinal;
        Log.i(TAG, " START: symmetricEncrypt() ");
        if (psUserData != null) {
            try {
                string = Arrays.toString(psUserData);
                Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
                if (string == null) {
                    string = "";
                }
                Log.i(TAG, "DATA to Encrypt:" + string);
                SecretKeySpec secretKeySpec = new SecretKeySpec(psMasterKey, AES);
                Cipher cipher = Cipher.getInstance(AES_CRYPTO_PROVIDER);
                cipher.init(1, secretKeySpec, IV_PARAMS);
                bArrDoFinal = cipher.doFinal(psUserData);
            } catch (Exception e) {
                Log.d(TAG, "MediaEncodingErrorCode.RFID_ENCRYPT_DECRYPT_ERROR" + e.getMessage());
                bArrDoFinal = null;
            }
        } else {
            string = "";
            Log.i(TAG, "DATA to Encrypt:" + string);
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(psMasterKey, AES);
            Cipher cipher2 = Cipher.getInstance(AES_CRYPTO_PROVIDER);
            cipher2.init(1, secretKeySpec2, IV_PARAMS);
            bArrDoFinal = cipher2.doFinal(psUserData);
        }
        Log.i(TAG, " END: symmetricEncrypt() ");
        return bArrDoFinal;
    }

    public final byte[] symmetricAESEncrypt(byte[] psUserData, byte[] pxIvParam, byte[] diversifiedKey) {
        String str;
        byte[] bArrDoFinal;
        IvParameterSpec ivParameterSpec;
        Intrinsics.checkNotNullParameter(diversifiedKey, "diversifiedKey");
        Log.i(TAG, "START:symmetricAESEncrypt");
        if (psUserData == null) {
            str = "";
        } else {
            try {
                String string = Arrays.toString(psUserData);
                Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
                str = string + " " + psUserData.length;
            } catch (Exception e) {
                Log.d(TAG, "MediaEncodingErrorCode.RFID_ENCRYPT_DECRYPT_ERROR" + e.getMessage());
                bArrDoFinal = null;
            }
        }
        Log.i(TAG, " (a+b) DATA to Encrypt:" + str);
        Log.i(TAG, " <<<< DIVERSIFIED KEY USED:" + ByteOperationUtil.toHexString(diversifiedKey));
        SecretKeySpec secretKeySpec = new SecretKeySpec(diversifiedKey, AES);
        Cipher cipher = Cipher.getInstance(AES_CRYPTO_PROVIDER);
        if (pxIvParam == null || pxIvParam.length == 0) {
            ivParameterSpec = IV_PARAMS;
        } else {
            Log.i(TAG, " IV PARAM IS SET >>>> " + ByteOperationUtil.toHexString(pxIvParam));
            ivParameterSpec = new IvParameterSpec(pxIvParam);
        }
        cipher.init(1, secretKeySpec, ivParameterSpec);
        bArrDoFinal = cipher.doFinal(psUserData);
        Log.i(TAG, "END:symmetricAESEncrypt");
        return bArrDoFinal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final byte[] symmetricDecryptForAES(byte[] psCipherData, byte[] pxIvParam, byte[] diversifiedKey) throws Exception {
        IvParameterSpec ivParameterSpec;
        Intrinsics.checkNotNullParameter(diversifiedKey, "diversifiedKey");
        Log.i(TAG, "START:symmetricDecryptForAES");
        try {
            Intrinsics.checkNotNull(psCipherData);
            Log.i(TAG, " <<<<<    DATA TO DECRYPT:" + ByteOperationUtil.toHexString(psCipherData));
            SecretKeySpec secretKeySpec = new SecretKeySpec(diversifiedKey, AES);
            Cipher cipher = Cipher.getInstance(AES_CRYPTO_PROVIDER);
            if (pxIvParam == null || pxIvParam.length == 0) {
                ivParameterSpec = IV_PARAMS;
            } else {
                Log.d(TAG, " IV PARAM IS SET >>>> " + ByteOperationUtil.toHexString(pxIvParam));
                ivParameterSpec = new IvParameterSpec(pxIvParam);
            }
            cipher.init(2, secretKeySpec, ivParameterSpec);
            byte[] bArrDoFinal = cipher.doFinal(psCipherData);
            Log.i(TAG, " <<<<< DECRYPTED DATA:" + (bArrDoFinal != 0 ? (Serializable) bArrDoFinal : ""));
            Log.i(TAG, "END:symmetricDecryptForAES");
            return bArrDoFinal;
        } catch (Exception e) {
            throw new Exception("MediaEncodingErrorCode.RFID_ENCRYPT_DECRYPT_ERROR" + e.getMessage());
        }
    }
}
