package apptentive.com.android.encryption;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getEncryptionStatus", "Lapptentive/com/android/encryption/EncryptionStatus;", "", "apptentive-core_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class EncryptionStatusKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final EncryptionStatus getEncryptionStatus(boolean z) throws NoWhenBranchMatchedException {
        if (z) {
            return Encrypted.INSTANCE;
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return NotEncrypted.INSTANCE;
    }
}
