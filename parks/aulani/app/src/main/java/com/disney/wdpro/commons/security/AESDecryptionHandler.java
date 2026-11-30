package com.disney.wdpro.commons.security;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: AESDecryptionHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\bH\u0002J\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/commons/security/AESDecryptionHandler;", "Lcom/disney/wdpro/commons/security/DecryptionHandler;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "decryptAssetFile", "", "assetName", "decryptFile", "path", "getEncryptedInputStream", "Ljava/io/InputStream;", "getInitialVector", "", "getInputStream", "getOutputStream", "Ljava/io/ByteArrayOutputStream;", "inputStream", "cipher", "Ljavax/crypto/Cipher;", "getSecretKey", "initCipher", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AESDecryptionHandler implements DecryptionHandler {
    private static final int AUTHENTICATION_TAG_LENGTH = 128;
    private static final String CIPHER_TRANSFORMATION = "AES/GCM/NoPadding";
    private static final String DECRYPTION_ALGORITHM = "AES";
    private static final String PROVIDER = "BC";
    private final Context context;

    @Inject
    public AESDecryptionHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.commons.security.DecryptionHandler
    public String decryptAssetFile(String assetName) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        ByteArrayOutputStream outputStream = getOutputStream(getEncryptedInputStream(assetName), initCipher());
        if (outputStream != null) {
            String string = outputStream.toString(StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(string, "outputStream.toString(St…ardCharsets.UTF_8.name())");
            return string;
        }
        return "";
    }

    private final InputStream getEncryptedInputStream(String assetName) throws IOException {
        InputStream inputStreamOpen = this.context.getAssets().open(assetName);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "context.assets.open(assetName)");
        return inputStreamOpen;
    }

    private final ByteArrayOutputStream getOutputStream(InputStream inputStream, Cipher cipher) throws IOException {
        if (inputStream == null) {
            return null;
        }
        CipherInputStream cipherInputStream = new CipherInputStream(inputStream, cipher);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = cipherInputStream.read(); i != -1; i = cipherInputStream.read()) {
            byteArrayOutputStream.write(i);
        }
        cipherInputStream.close();
        byteArrayOutputStream.close();
        return byteArrayOutputStream;
    }

    private final Cipher initCipher() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(CIPHER_TRANSFORMATION);
        cipher.init(2, new SecretKeySpec(getSecretKey(), "AES"), new GCMParameterSpec(AUTHENTICATION_TAG_LENGTH, getInitialVector()));
        return cipher;
    }

    private final InputStream getInputStream(String path) {
        InputStream resourceAsStream = this.context.getClass().getResourceAsStream(path);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        return null;
    }

    private final byte[] getSecretKey() {
        String str = "";
        int i = 1;
        while (i < 17) {
            str = str + ((i % 2 != 0 || i >= 16) ? (char) (i + 65) : String.valueOf(3.141592653589793d).charAt(i));
            i++;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    private final byte[] getInitialVector() {
        return CollectionsKt.toByteArray(ArraysKt.reversed(getSecretKey()));
    }

    @Override // com.disney.wdpro.commons.security.DecryptionHandler
    public String decryptFile(String path) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(path, "path");
        ByteArrayOutputStream outputStream = getOutputStream(getInputStream(path), initCipher());
        if (outputStream != null) {
            String string = outputStream.toString(StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(string, "outputStream.toString(St…ardCharsets.UTF_8.name())");
            return string;
        }
        return "";
    }
}
