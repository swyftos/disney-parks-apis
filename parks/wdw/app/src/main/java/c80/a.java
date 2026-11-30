package c80;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00132\u00020\u0001:\u0001\u0007B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\fJ+\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\f¨\u0006\u0014"}, d2 = {"Lc80/a;", "", "<init>", "()V", "", "pxIvParam", "Ljavax/crypto/spec/IvParameterSpec;", "a", "([B)Ljavax/crypto/spec/IvParameterSpec;", "psCipherData", "diversifiedKey", "d", "([B[B[B)[B", "psUserData", "psMasterKey", "e", "([B[B)[B", "b", "c", "Companion", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class a {

    @NotNull
    public static final String AES = "AES";

    @NotNull
    public static final String AES_CRYPTO_PROVIDER = "AES/CBC/NoPadding";

    @NotNull
    private static final byte[] IV;

    @NotNull
    private static final IvParameterSpec IV_PARAMS;

    @NotNull
    public static final String TAG = "EncryptionAndDecryption";

    static {
        byte[] bArr = new byte[16];
        IV = bArr;
        IV_PARAMS = new IvParameterSpec(bArr);
    }

    @Inject
    public a() {
    }

    private final IvParameterSpec a(byte[] pxIvParam) {
        return pxIvParam != null ? new IvParameterSpec(pxIvParam) : IV_PARAMS;
    }

    @Nullable
    public final byte[] b(@Nullable byte[] psUserData, @Nullable byte[] pxIvParam, @NotNull byte[] diversifiedKey) {
        String str;
        byte[] bArrDoFinal;
        IvParameterSpec ivParameterSpec;
        Intrinsics.checkNotNullParameter(diversifiedKey, "diversifiedKey");
        LogInstrumentation.i(TAG, "START:symmetricAESEncrypt");
        if (psUserData == null) {
            str = "";
        } else {
            try {
                String string = Arrays.toString(psUserData);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                str = string + " " + psUserData.length;
            } catch (Exception e) {
                LogInstrumentation.d(TAG, "MediaEncodingErrorCode.RFID_ENCRYPT_DECRYPT_ERROR" + e.getMessage());
                bArrDoFinal = null;
            }
        }
        LogInstrumentation.i(TAG, " (a+b) DATA to Encrypt:" + str);
        LogInstrumentation.i(TAG, " <<<< DIVERSIFIED KEY USED:" + b.g(diversifiedKey));
        SecretKeySpec secretKeySpec = new SecretKeySpec(diversifiedKey, AES);
        Cipher cipher = Cipher.getInstance(AES_CRYPTO_PROVIDER);
        if (pxIvParam == null || pxIvParam.length == 0) {
            ivParameterSpec = IV_PARAMS;
        } else {
            LogInstrumentation.i(TAG, " IV PARAM IS SET >>>> " + b.g(pxIvParam));
            ivParameterSpec = new IvParameterSpec(pxIvParam);
        }
        cipher.init(1, secretKeySpec, ivParameterSpec);
        bArrDoFinal = cipher.doFinal(psUserData);
        LogInstrumentation.i(TAG, "END:symmetricAESEncrypt");
        return bArrDoFinal;
    }

    @Nullable
    public final byte[] c(@Nullable byte[] psCipherData, @Nullable byte[] pxIvParam, @NotNull byte[] diversifiedKey) throws Exception {
        IvParameterSpec ivParameterSpec;
        Intrinsics.checkNotNullParameter(diversifiedKey, "diversifiedKey");
        LogInstrumentation.i(TAG, "START:symmetricDecryptForAES");
        try {
            Intrinsics.checkNotNull(psCipherData);
            LogInstrumentation.i(TAG, " <<<<<    DATA TO DECRYPT:" + b.g(psCipherData));
            SecretKeySpec secretKeySpec = new SecretKeySpec(diversifiedKey, AES);
            Cipher cipher = Cipher.getInstance(AES_CRYPTO_PROVIDER);
            if (pxIvParam == null || pxIvParam.length == 0) {
                ivParameterSpec = IV_PARAMS;
            } else {
                LogInstrumentation.d(TAG, " IV PARAM IS SET >>>> " + b.g(pxIvParam));
                ivParameterSpec = new IvParameterSpec(pxIvParam);
            }
            cipher.init(2, secretKeySpec, ivParameterSpec);
            byte[] bArrDoFinal = cipher.doFinal(psCipherData);
            LogInstrumentation.i(TAG, " <<<<< DECRYPTED DATA:" + (bArrDoFinal != null ? bArrDoFinal : ""));
            LogInstrumentation.i(TAG, "END:symmetricDecryptForAES");
            return bArrDoFinal;
        } catch (Exception e) {
            throw new Exception("MediaEncodingErrorCode.RFID_ENCRYPT_DECRYPT_ERROR" + e.getMessage());
        }
    }

    @Nullable
    public final byte[] d(@NotNull byte[] psCipherData, @Nullable byte[] pxIvParam, @NotNull byte[] diversifiedKey) throws GeneralSecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(psCipherData, "psCipherData");
        Intrinsics.checkNotNullParameter(diversifiedKey, "diversifiedKey");
        SecretKeySpec secretKeySpec = new SecretKeySpec(diversifiedKey, AES);
        Cipher cipher = Cipher.getInstance(AES_CRYPTO_PROVIDER);
        cipher.init(2, secretKeySpec, a(pxIvParam));
        return cipher.doFinal(psCipherData);
    }

    @Nullable
    public final byte[] e(@Nullable byte[] psUserData, @Nullable byte[] psMasterKey) {
        String string;
        byte[] bArrDoFinal;
        LogInstrumentation.i(TAG, " START: symmetricEncrypt() ");
        if (psUserData != null) {
            try {
                string = Arrays.toString(psUserData);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (string == null) {
                    string = "";
                }
                LogInstrumentation.i(TAG, "DATA to Encrypt:" + string);
                SecretKeySpec secretKeySpec = new SecretKeySpec(psMasterKey, AES);
                Cipher cipher = Cipher.getInstance(AES_CRYPTO_PROVIDER);
                cipher.init(1, secretKeySpec, IV_PARAMS);
                bArrDoFinal = cipher.doFinal(psUserData);
            } catch (Exception e) {
                LogInstrumentation.d(TAG, "MediaEncodingErrorCode.RFID_ENCRYPT_DECRYPT_ERROR" + e.getMessage());
                bArrDoFinal = null;
            }
        } else {
            string = "";
            LogInstrumentation.i(TAG, "DATA to Encrypt:" + string);
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(psMasterKey, AES);
            Cipher cipher2 = Cipher.getInstance(AES_CRYPTO_PROVIDER);
            cipher2.init(1, secretKeySpec2, IV_PARAMS);
            bArrDoFinal = cipher2.doFinal(psUserData);
        }
        LogInstrumentation.i(TAG, " END: symmetricEncrypt() ");
        return bArrDoFinal;
    }
}
