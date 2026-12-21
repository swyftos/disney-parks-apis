package com.disney.wdpro.commons.security;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u000b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/commons/security/AESDecryptionHandler;", "Lcom/disney/wdpro/commons/security/DecryptionHandler;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "assetName", "Ljava/io/InputStream;", "getEncryptedInputStream", "(Ljava/lang/String;)Ljava/io/InputStream;", "inputStream", "Ljavax/crypto/Cipher;", "cipher", "Ljava/io/ByteArrayOutputStream;", "getOutputStream", "(Ljava/io/InputStream;Ljavax/crypto/Cipher;)Ljava/io/ByteArrayOutputStream;", "initCipher", "()Ljavax/crypto/Cipher;", "path", "getInputStream", "", "getSecretKey", "()[B", "getInitialVector", "decryptAssetFile", "(Ljava/lang/String;)Ljava/lang/String;", "decryptFile", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AESDecryptionHandler implements DecryptionHandler {
    private final Context context;

    @Inject
    public AESDecryptionHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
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
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(getSecretKey(), "AES"), new GCMParameterSpec(128, getInitialVector()));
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
