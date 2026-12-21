package apptentive.com.android.feedback.backend;

import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.util.Result;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ConversationPayloadService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/backend/PayloadRequestSender;", "", "sendPayloadRequest", "", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lapptentive/com/android/feedback/payload/PayloadData;", "callback", "Lkotlin/Function1;", "Lapptentive/com/android/util/Result;", "Lapptentive/com/android/feedback/backend/PayloadResponse;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PayloadRequestSender {
    void sendPayloadRequest(PayloadData payload, Function1<? super Result<PayloadResponse>, Unit> callback);
}
