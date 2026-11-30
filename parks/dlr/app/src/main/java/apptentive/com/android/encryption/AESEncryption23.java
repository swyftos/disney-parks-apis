package apptentive.com.android.encryption;

import fb.d;
import fb.g;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0016\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\fJ\b\u0010\u0014\u001a\u00020\u000fH\u0002J\u000e\u0010\u0015\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/encryption/AESEncryption23;", "Lapptentive/com/android/encryption/Encryption;", "keyInfo", "Lapptentive/com/android/encryption/EncryptionKey;", "(Lapptentive/com/android/encryption/EncryptionKey;)V", "secureRandom", "Ljava/security/SecureRandom;", "decrypt", "", "inputStream", "Ljava/io/InputStream;", "decodeIVLength", "", "data", "decryptCipherForIv", "Ljavax/crypto/Cipher;", "iv", "decryptPayloadData", "encrypt", "includeIVLength", "encryptCipherForIv", "encryptPayloadData", "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AESEncryption23 implements Encryption {

    @Deprecated
    public static final int CIPHER_CHUNK = 512;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int IV_LENGTH = 16;

    @NotNull
    private final EncryptionKey keyInfo;

    @NotNull
    private final SecureRandom secureRandom;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/encryption/AESEncryption23$Companion;", "", "()V", "CIPHER_CHUNK", "", "IV_LENGTH", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AESEncryption23(@NotNull EncryptionKey encryptionKey) {
        Intrinsics.checkNotNullParameter(encryptionKey, "keyInfo");
        this.keyInfo = encryptionKey;
        this.secureRandom = new SecureRandom();
    }

    private final Cipher decryptCipherForIv(byte[] iv) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(this.keyInfo.getTransformation());
        cipher.init(2, this.keyInfo.getKey(), new IvParameterSpec(iv));
        Intrinsics.checkNotNullExpressionValue(cipher, "getInstance((keyInfo.tra…ameterSpec(iv))\n        }");
        return cipher;
    }

    private final Cipher encryptCipherForIv() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr = new byte[16];
        this.secureRandom.nextBytes(bArr);
        Cipher cipher = Cipher.getInstance(this.keyInfo.getTransformation());
        cipher.init(1, this.keyInfo.getKey(), new IvParameterSpec(bArr));
        Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(keyInfo.tran…ameterSpec(iv))\n        }");
        return cipher;
    }

    @Override // apptentive.com.android.encryption.Encryption
    @NotNull
    public byte[] decrypt(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return decrypt(new ByteArrayInputStream(data), true);
    }

    @NotNull
    public final byte[] decryptPayloadData(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return decrypt(new ByteArrayInputStream(data), false);
    }

    @Override // apptentive.com.android.encryption.Encryption
    @NotNull
    public byte[] encrypt(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return encrypt(data, true);
    }

    @NotNull
    public final byte[] encryptPayloadData(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return encrypt(data, false);
    }

    @NotNull
    public final byte[] encrypt(@NotNull byte[] data, boolean includeIVLength) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(data, "data");
        Cipher cipherEncryptCipherForIv = encryptCipherForIv();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (includeIVLength) {
            byteArrayOutputStream.write(cipherEncryptCipherForIv.getIV().length);
        }
        byteArrayOutputStream.write(cipherEncryptCipherForIv.getIV());
        CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, cipherEncryptCipherForIv);
        int i6 = 0;
        while (i6 < data.length) {
            try {
                try {
                    int iMin = Math.min(512, data.length - i6);
                    cipherOutputStream.write(data, i6, iMin);
                    i6 += iMin;
                } catch (Exception e6) {
                    d.e(g.a.f(), "Encryption failed " + e6.getMessage(), e6);
                    throw new EncryptionException("Encryption failed", e6);
                }
            } catch (Throwable th) {
                cipherOutputStream.close();
                throw th;
            }
        }
        cipherOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
        return byteArray;
    }

    @Override // apptentive.com.android.encryption.Encryption
    @NotNull
    public byte[] decrypt(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        return decrypt(inputStream, true);
    }

    @NotNull
    public final byte[] decrypt(@NotNull InputStream inputStream, boolean decodeIVLength) {
        int i6;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (decodeIVLength) {
            try {
                i6 = inputStream.read();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } else {
            i6 = 16;
        }
        byte[] bArr = new byte[i6];
        inputStream.read(bArr);
        CipherInputStream cipherInputStream = new CipherInputStream(inputStream, decryptCipherForIv(bArr));
        try {
            try {
                byte[] bArr2 = new byte[512];
                while (true) {
                    int i7 = cipherInputStream.read(bArr2);
                    if (i7 != -1) {
                        byteArrayOutputStream.write(bArr2, 0, i7);
                    } else {
                        cipherInputStream.close();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                        return byteArray;
                    }
                }
            } catch (Throwable th3) {
                cipherInputStream.close();
                throw th3;
            }
        } catch (Exception e6) {
            d.e(g.a.f(), "Decryption failed. " + e6.getMessage(), e6);
            throw new EncryptionException("Decryption failed", e6);
        }
    }
}
