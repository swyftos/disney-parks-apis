package gq0;

import java.security.PublicKey;
import javax.crypto.SecretKey;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\fJ\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0004J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0015\u0010\u0017J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0015\u0010\u000fJ\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u001f\u0010\u0011J'\u0010\"\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H&¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H&¢\u0006\u0004\b$\u0010#¨\u0006%"}, d2 = {"Lcom/inmobile/sse/core/crypto/ICrypto;", "", "", "createRsaKeyIfNotExisting", "()V", "Ljavax/crypto/SecretKey;", "secretKey", "", "data", "decryptAes", "(Ljavax/crypto/SecretKey;[B)[B", "iv", "(Ljavax/crypto/SecretKey;[B[B)[B", "", "keyAlias", "(Ljava/lang/String;[B)[B", "decryptRsa", "([B)[B", "destroyAesKey", "(Ljava/lang/String;)V", "destroyRsaKey", "encryptAes", "Lcom/inmobile/sse/core/crypto/AesEncryptionResult;", "([B)Lcom/inmobile/sse/core/crypto/AesEncryptionResult;", "publicKeyBytes", "encryptRsa", "([B[B)[B", "generateAesKey", "Ljava/security/PublicKey;", "getRsaPublicKey", "()Ljava/security/PublicKey;", "signRsa", "signatureBytes", "", "verifySignatureLegacy", "([B[B[B)Z", "verifySignatureWithPSS", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface i0 {
    byte[] a(String str, byte[] bArr);

    g0 b(byte[] bArr);

    void c();

    byte[] d(SecretKey secretKey, byte[] bArr, byte[] bArr2);

    boolean e(byte[] bArr, byte[] bArr2, byte[] bArr3);

    byte[] f(String str, byte[] bArr);

    void g(String str);

    byte[] h(byte[] bArr);

    void i(String str);

    void j();

    PublicKey k();

    byte[] l(byte[] bArr);

    boolean m(byte[] bArr, byte[] bArr2, byte[] bArr3);

    byte[] n(byte[] bArr, byte[] bArr2);
}
