package apptentive.com.android.feedback.payload;

import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PayloadQueue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/feedback/payload/PayloadQueue;", "", "deletePayloadAndAssociatedFiles", "", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lapptentive/com/android/feedback/payload/PayloadData;", "enqueuePayload", "invalidateCredential", "tag", "", "nextUnsentPayload", "updateCredential", "credentialProvider", "Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PayloadQueue {
    void deletePayloadAndAssociatedFiles(PayloadData payload);

    void enqueuePayload(PayloadData payload);

    void invalidateCredential(String tag);

    PayloadData nextUnsentPayload();

    void updateCredential(ConversationCredentialProvider credentialProvider);
}
