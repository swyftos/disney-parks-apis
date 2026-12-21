package apptentive.com.android.encryption;

import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EncryptionFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lapptentive/com/android/encryption/EncryptionFactory;", "", "()V", "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EncryptionFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: EncryptionFactory.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\n¨\u0006\f"}, d2 = {"Lapptentive/com/android/encryption/EncryptionFactory$Companion;", "", "()V", "getEncryption", "Lapptentive/com/android/encryption/Encryption;", "shouldEncryptStorage", "", "oldEncryptionSetting", "Lapptentive/com/android/encryption/EncryptionStatus;", "key", "Lapptentive/com/android/encryption/EncryptionKey;", "getEncryptionKey", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EncryptionKey getEncryptionKey() throws EncryptionException {
            try {
                return KeyResolverFactory.INSTANCE.getKeyResolver().resolveKey();
            } catch (EncryptionException e) {
                Log.e(LogTags.INSTANCE.getCRYPTOGRAPHY(), "Key creation failure, cannot apply encryption", e);
                return EncryptionKey.INSTANCE.getNO_OP();
            }
        }

        public static /* synthetic */ Encryption getEncryption$default(Companion companion, boolean z, EncryptionStatus encryptionStatus, EncryptionKey encryptionKey, int i, Object obj) throws EncryptionException {
            if ((i & 4) != 0) {
                encryptionKey = companion.getEncryptionKey();
            }
            return companion.getEncryption(z, encryptionStatus, encryptionKey);
        }

        public final Encryption getEncryption(boolean shouldEncryptStorage, EncryptionStatus oldEncryptionSetting, EncryptionKey key) {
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
            if (Intrinsics.areEqual(oldEncryptionSetting, NotEncrypted.INSTANCE)) {
                return new EncryptionNoOp();
            }
            return new EncryptionNoOp();
        }
    }
}
