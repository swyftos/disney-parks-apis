package apptentive.com.android.feedback.backend;

import apptentive.com.android.feedback.payload.PayloadData;
import fb.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/backend/PayloadRequestSender;", "", "Lapptentive/com/android/feedback/payload/PayloadData;", "payload", "Lkotlin/Function1;", "Lfb/l;", "Lapptentive/com/android/feedback/backend/PayloadResponse;", "", "callback", "sendPayloadRequest", "(Lapptentive/com/android/feedback/payload/PayloadData;Lkotlin/jvm/functions/Function1;)V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PayloadRequestSender {
    void sendPayloadRequest(@NotNull PayloadData payload, @NotNull Function1<? super l<PayloadResponse>, Unit> callback);
}
