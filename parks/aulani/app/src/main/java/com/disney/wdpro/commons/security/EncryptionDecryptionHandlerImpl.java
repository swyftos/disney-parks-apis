package com.disney.wdpro.commons.security;

import android.util.Base64;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EncryptionDecryptionHandlerImpl.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commons/security/EncryptionDecryptionHandlerImpl;", "Lcom/disney/wdpro/commons/security/EncryptionDecryptionHandler;", "()V", "CIPHER_TRANSFORMATION", "", "ENCRYPTION_ALGORITHM", "GCM_IV_LENGTH", "", "GCM_TAG_LENGTH", "cipher", "Ljavax/crypto/Cipher;", "kotlin.jvm.PlatformType", "iv", "", "ivSpec", "Ljavax/crypto/spec/GCMParameterSpec;", "key", "Ljavax/crypto/SecretKey;", "decryptString", "encryptedText", "encryptSting", "plaintext", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class EncryptionDecryptionHandlerImpl implements EncryptionDecryptionHandler {
    private static final String ENCRYPTION_ALGORITHM = "AES";
    private static final int GCM_IV_LENGTH = 12;
    private static final int GCM_TAG_LENGTH = 16;
    private static final byte[] iv;
    private static final GCMParameterSpec ivSpec;
    public static final EncryptionDecryptionHandlerImpl INSTANCE = new EncryptionDecryptionHandlerImpl();
    private static final SecretKey key = new SecretKeySpec(new byte[16], "AES");
    private static final String CIPHER_TRANSFORMATION = "AES/GCM/NoPadding";
    private static final Cipher cipher = Cipher.getInstance(CIPHER_TRANSFORMATION);

    private EncryptionDecryptionHandlerImpl() {
    }

    static {
        byte[] bArr = new byte[12];
        iv = bArr;
        ivSpec = new GCMParameterSpec(128, bArr);
    }

    @Override // com.disney.wdpro.commons.security.EncryptionDecryptionHandler
    public String encryptSting(String plaintext) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        if (plaintext.length() == 0) {
            return "";
        }
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = iv;
        secureRandom.nextBytes(bArr);
        Cipher cipher2 = cipher;
        cipher2.init(1, key, ivSpec);
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = plaintext.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDoFinal = cipher2.doFinal(bytes);
        byte[] bArr2 = new byte[bArr.length + bArrDoFinal.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(bArrDoFinal, 0, bArr2, bArr.length, bArrDoFinal.length);
        String strEncodeToString = Base64.encodeToString(bArr2, 1);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(encrypted, Base64.NO_PADDING)");
        return strEncodeToString;
    }

    @Override // com.disney.wdpro.commons.security.EncryptionDecryptionHandler
    public String decryptString(String encryptedText) {
        Intrinsics.checkNotNullParameter(encryptedText, "encryptedText");
        if (encryptedText.length() == 0) {
            return "";
        }
        try {
            byte[] bArrDecode = Base64.decode(encryptedText, 1);
            Cipher cipher2 = cipher;
            cipher2.init(2, key, ivSpec);
            byte[] bArrDoFinal = cipher2.doFinal(bArrDecode, 12, bArrDecode.length - 12);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipherText");
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            return new String(bArrDoFinal, charset);
        } catch (Exception unused) {
            return encryptedText;
        }
    }
}
