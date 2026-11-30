package apptentive.com.android.encryption;

import kotlin.Metadata;
import org.jivesoftware.smackx.workgroup.packet.UserID;

/* JADX INFO: compiled from: KeyResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/encryption/KeyResolver;", "", "resolveKey", "Lapptentive/com/android/encryption/EncryptionKey;", "resolveMultiUserWrapperKey", UserID.ELEMENT_NAME, "", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface KeyResolver {
    EncryptionKey resolveKey();

    EncryptionKey resolveMultiUserWrapperKey(String user);
}
