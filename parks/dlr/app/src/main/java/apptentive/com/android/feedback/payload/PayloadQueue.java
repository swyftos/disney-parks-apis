package apptentive.com.android.feedback.payload;

import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/feedback/payload/PayloadQueue;", "", "deletePayloadAndAssociatedFiles", "", "payload", "Lapptentive/com/android/feedback/payload/PayloadData;", "enqueuePayload", "invalidateCredential", "tag", "", "nextUnsentPayload", "updateCredential", "credentialProvider", "Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PayloadQueue {
    void deletePayloadAndAssociatedFiles(@NotNull PayloadData payload);

    void enqueuePayload(@NotNull PayloadData payload);

    void invalidateCredential(@NotNull String tag);

    @Nullable
    PayloadData nextUnsentPayload();

    void updateCredential(@NotNull ConversationCredentialProvider credentialProvider);
}
