package apptentive.com.android.feedback.utils;

import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.EncryptionKey;
import apptentive.com.android.encryption.KeyResolver23;
import apptentive.com.android.encryption.KeyResolverFactory;
import java.math.BigInteger;
import java.security.MessageDigest;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.workgroup.packet.UserID;

/* JADX INFO: compiled from: EncryptionUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001\u001a\f\u0010\u0006\u001a\u00020\u0005*\u00020\u0005H\u0007\u001a\f\u0010\u0007\u001a\u00020\u0002*\u00020\bH\u0000\u001a\u0010\u0010\t\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0001\u001a\u0018\u0010\n\u001a\u00060\u0002j\u0002`\u0003*\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0001*\n\u0010\u000b\"\u00020\u00022\u00020\u0002¨\u0006\f"}, d2 = {"getEncryptionKey", "Lapptentive/com/android/encryption/EncryptionKey;", "", "Lapptentive/com/android/feedback/utils/SecretKeyBytes;", UserID.ELEMENT_NAME, "", "sha256", "toByteArray", "Ljavax/crypto/SecretKey;", "toEncryptionKey", "toSecretKeyBytes", "SecretKeyBytes", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class EncryptionUtilsKt {
    public static final String sha256(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String string = new BigInteger(1, messageDigest.digest(bytes)).toString(16);
        Intrinsics.checkNotNullExpressionValue(string, "BigInteger(1, md.digest(…yteArray())).toString(16)");
        return StringsKt.padStart(string, 32, '0');
    }

    public static final byte[] toByteArray(SecretKey secretKey) {
        Intrinsics.checkNotNullParameter(secretKey, "<this>");
        byte[] encoded = secretKey.getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "encoded");
        return encoded;
    }

    public static final EncryptionKey toEncryptionKey(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new EncryptionKey(new SecretKeySpec(bArr, KeyResolver23.ALGORITHM), KeyResolver23.INSTANCE.getTransformation());
    }

    public static final EncryptionKey getEncryptionKey(byte[] bArr, String user) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(user, "user");
        return new EncryptionKey(new SecretKeySpec(new AESEncryption23(new KeyResolver23().resolveMultiUserWrapperKey(user)).decrypt(bArr), KeyResolver23.ALGORITHM), KeyResolver23.INSTANCE.getTransformation());
    }

    public static final byte[] toSecretKeyBytes(SecretKey secretKey, String user) {
        Intrinsics.checkNotNullParameter(secretKey, "<this>");
        Intrinsics.checkNotNullParameter(user, "user");
        return new AESEncryption23(KeyResolverFactory.INSTANCE.getKeyResolver().resolveMultiUserWrapperKey(user)).encrypt(toByteArray(secretKey));
    }
}
