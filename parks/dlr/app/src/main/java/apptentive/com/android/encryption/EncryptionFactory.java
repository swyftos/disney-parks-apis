package apptentive.com.android.encryption;

import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lapptentive/com/android/encryption/EncryptionFactory;", "", "()V", "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EncryptionFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\n¨\u0006\f"}, d2 = {"Lapptentive/com/android/encryption/EncryptionFactory$Companion;", "", "()V", "getEncryption", "Lapptentive/com/android/encryption/Encryption;", "shouldEncryptStorage", "", "oldEncryptionSetting", "Lapptentive/com/android/encryption/EncryptionStatus;", "key", "Lapptentive/com/android/encryption/EncryptionKey;", "getEncryptionKey", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Encryption getEncryption$default(Companion companion, boolean z5, EncryptionStatus encryptionStatus, EncryptionKey encryptionKey, int i6, Object obj) throws EncryptionException {
            if ((i6 & 4) != 0) {
                encryptionKey = companion.getEncryptionKey();
            }
            return companion.getEncryption(z5, encryptionStatus, encryptionKey);
        }

        @NotNull
        public final Encryption getEncryption(boolean shouldEncryptStorage, @NotNull EncryptionStatus oldEncryptionSetting, @NotNull EncryptionKey key) {
            Intrinsics.checkNotNullParameter(oldEncryptionSetting, "oldEncryptionSetting");
            Intrinsics.checkNotNullParameter(key, "key");
            if (key.getKey() == null) {
                return new EncryptionNoOp();
            }
            if (shouldEncryptStorage && (Intrinsics.areEqual(oldEncryptionSetting, NoEncryptionStatus.INSTANCE) || Intrinsics.areEqual(oldEncryptionSetting, Encrypted.INSTANCE))) {
                return new AESEncryption23(key);
            }
            if (Intrinsics.areEqual(oldEncryptionSetting, Encrypted.INSTANCE)) {
                return new AESEncryption23(key);
            }
            return Intrinsics.areEqual(oldEncryptionSetting, NotEncrypted.INSTANCE) ? new EncryptionNoOp() : new EncryptionNoOp();
        }

        @NotNull
        public final EncryptionKey getEncryptionKey() throws EncryptionException {
            try {
                return KeyResolverFactory.INSTANCE.getKeyResolver().resolveKey();
            } catch (EncryptionException e6) {
                d.e(g.a.f(), "Key creation failure, cannot apply encryption", e6);
                return EncryptionKey.INSTANCE.getNO_OP();
            }
        }

        private Companion() {
        }
    }
}
