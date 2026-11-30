package com.disney.wdpro.transportation.car_finder_ui.util;

import android.content.Context;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0002J\u001e\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\tH\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/util/AESDecryptionHandler;", "Lcom/disney/wdpro/transportation/car_finder_ui/util/DecryptionHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "decryptAssetFile", "", "assetName", "getEncryptedInputStream", "Ljava/io/InputStream;", "getOutputStream", "Ljava/io/ByteArrayOutputStream;", "inputStream", "cipher", "Ljavax/crypto/Cipher;", "initCipher", "getInputStream", "path", "getSecretKey", "", "getInitialVector", "decryptFile", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@Instrumented
public final class AESDecryptionHandler implements DecryptionHandler {
    public static final int AUTHENTICATION_TAG_LENGTH = 128;
    public static final int CHAR_VALUE = 65;

    @NotNull
    public static final String CIPHER_TRANSFORMATION = "AES/GCM/NoPadding";

    @NotNull
    public static final String DECRYPTION_ALGORITHM = "AES";

    @NotNull
    public static final String EMPTY_STRING = "";
    public static final int KEY_LENGTH = 16;
    public static final int MOD = 2;
    public static final int ZERO = 0;

    @NotNull
    private final Context context;

    @Inject
    public AESDecryptionHandler(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final InputStream getEncryptedInputStream(String assetName) throws IOException {
        InputStream inputStreamOpen = this.context.getAssets().open(assetName);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return inputStreamOpen;
    }

    private final byte[] getInitialVector() {
        return CollectionsKt.toByteArray(ArraysKt.reversed(getSecretKey()));
    }

    private final InputStream getInputStream(String path) {
        InputStream resourceAsStream = this.context.getClass().getResourceAsStream(path);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        return null;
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

    private final byte[] getSecretKey() {
        String str = "";
        int i = 1;
        while (i < 17) {
            str = str + ((i % 2 != 0 || i >= 16) ? (char) (i + 65) : String.valueOf(3.141592653589793d).charAt(i));
            i++;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    private final Cipher initCipher() {
        try {
            Cipher cipher = Cipher.getInstance(CIPHER_TRANSFORMATION);
            cipher.init(2, new SecretKeySpec(getSecretKey(), DECRYPTION_ALGORITHM), new GCMParameterSpec(AUTHENTICATION_TAG_LENGTH, getInitialVector()));
            return cipher;
        } catch (Exception unused) {
            LogInstrumentation.i("cipher", "Unable to initialize cipher");
            return null;
        }
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.util.DecryptionHandler
    @NotNull
    public String decryptAssetFile(@NotNull String assetName) throws IOException {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        ByteArrayOutputStream outputStream = getOutputStream(getEncryptedInputStream(assetName), initCipher());
        if (outputStream == null) {
            return "";
        }
        String string = outputStream.toString(StandardCharsets.UTF_8.name());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.util.DecryptionHandler
    @NotNull
    public String decryptFile(@NotNull String path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        ByteArrayOutputStream outputStream = getOutputStream(getInputStream(path), initCipher());
        if (outputStream == null) {
            return "";
        }
        String string = outputStream.toString(StandardCharsets.UTF_8.name());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }
}
