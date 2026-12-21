package apptentive.com.android.encryption;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyResolverNoOp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lapptentive/com/android/encryption/KeyResolverNoOp;", "Lapptentive/com/android/encryption/KeyResolver;", "()V", "resolveKey", "Lapptentive/com/android/encryption/EncryptionKey;", "resolveMultiUserWrapperKey", "user", "", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KeyResolverNoOp implements KeyResolver {
    @Override // apptentive.com.android.encryption.KeyResolver
    public EncryptionKey resolveKey() {
        return EncryptionKey.INSTANCE.getNO_OP();
    }

    @Override // apptentive.com.android.encryption.KeyResolver
    public EncryptionKey resolveMultiUserWrapperKey(String user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return EncryptionKey.INSTANCE.getNO_OP();
    }
}
