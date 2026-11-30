package apptentive.com.android.encryption;

import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/encryption/EncryptionKey;", "", "key", "Ljavax/crypto/SecretKey;", "transformation", "", "(Ljavax/crypto/SecretKey;Ljava/lang/String;)V", "getKey", "()Ljavax/crypto/SecretKey;", "getTransformation", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EncryptionKey {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final EncryptionKey NO_OP;

    @Nullable
    private final SecretKey key;

    @NotNull
    private final String transformation;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/encryption/EncryptionKey$Companion;", "", "()V", "NO_OP", "Lapptentive/com/android/encryption/EncryptionKey;", "getNO_OP", "()Lapptentive/com/android/encryption/EncryptionKey;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EncryptionKey getNO_OP() {
            return EncryptionKey.NO_OP;
        }

        private Companion() {
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        NO_OP = new EncryptionKey(defaultConstructorMarker, defaultConstructorMarker, 3, defaultConstructorMarker);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EncryptionKey() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ EncryptionKey copy$default(EncryptionKey encryptionKey, SecretKey secretKey, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            secretKey = encryptionKey.key;
        }
        if ((i6 & 2) != 0) {
            str = encryptionKey.transformation;
        }
        return encryptionKey.copy(secretKey, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SecretKey getKey() {
        return this.key;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransformation() {
        return this.transformation;
    }

    @NotNull
    public final EncryptionKey copy(@Nullable SecretKey key, @NotNull String transformation) {
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        return new EncryptionKey(key, transformation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncryptionKey)) {
            return false;
        }
        EncryptionKey encryptionKey = (EncryptionKey) other;
        return Intrinsics.areEqual(this.key, encryptionKey.key) && Intrinsics.areEqual(this.transformation, encryptionKey.transformation);
    }

    @Nullable
    public final SecretKey getKey() {
        return this.key;
    }

    @NotNull
    public final String getTransformation() {
        return this.transformation;
    }

    public int hashCode() {
        SecretKey secretKey = this.key;
        return ((secretKey == null ? 0 : secretKey.hashCode()) * 31) + this.transformation.hashCode();
    }

    @NotNull
    public String toString() {
        return "EncryptionKey(key=" + this.key + ", transformation=" + this.transformation + ')';
    }

    public EncryptionKey(@Nullable SecretKey secretKey, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "transformation");
        this.key = secretKey;
        this.transformation = str;
    }

    public /* synthetic */ EncryptionKey(SecretKey secretKey, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : secretKey, (i6 & 2) != 0 ? "" : str);
    }
}
