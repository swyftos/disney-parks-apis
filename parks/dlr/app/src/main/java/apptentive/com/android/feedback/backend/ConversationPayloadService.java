package apptentive.com.android.feedback.backend;

import apptentive.com.android.feedback.payload.AuthenticationFailureException;
import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.feedback.payload.PayloadSendException;
import apptentive.com.android.feedback.payload.PayloadService;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import bb.x;
import fb.d;
import fb.g;
import fb.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/backend/ConversationPayloadService;", "Lapptentive/com/android/feedback/payload/PayloadService;", "Lapptentive/com/android/feedback/backend/PayloadRequestSender;", "requestSender", "<init>", "(Lapptentive/com/android/feedback/backend/PayloadRequestSender;)V", "Lapptentive/com/android/feedback/payload/PayloadData;", "payload", "Lkotlin/Function1;", "Lfb/l;", "", "callback", "sendPayload", "(Lapptentive/com/android/feedback/payload/PayloadData;Lkotlin/jvm/functions/Function1;)V", "Lapptentive/com/android/feedback/backend/PayloadRequestSender;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConversationPayloadService implements PayloadService {

    @NotNull
    private final PayloadRequestSender requestSender;

    public ConversationPayloadService(@NotNull PayloadRequestSender payloadRequestSender) {
        Intrinsics.checkNotNullParameter(payloadRequestSender, "requestSender");
        this.requestSender = payloadRequestSender;
    }

    @Override // apptentive.com.android.feedback.payload.PayloadService
    public void sendPayload(@NotNull final PayloadData payload, @NotNull final Function1<? super l<PayloadData>, Unit> callback) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.requestSender.sendPayloadRequest(payload, new Function1<l<? extends PayloadResponse>, Unit>() { // from class: apptentive.com.android.feedback.backend.ConversationPayloadService.sendPayload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<PayloadResponse>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull l<PayloadResponse> lVar) {
                String jsonField;
                String jsonField2;
                Intrinsics.checkNotNullParameter(lVar, "result");
                if (lVar instanceof l.Success) {
                    callback.invoke(new l.Success(payload, null, 2, null));
                    return;
                }
                if (lVar instanceof l.Error) {
                    l.Error error = (l.Error) lVar;
                    if (!(error.getError() instanceof x)) {
                        callback.invoke(new l.Error(payload, error.getError()));
                        return;
                    }
                    Throwable error2 = error.getError();
                    Intrinsics.checkNotNull(error2, "null cannot be cast to non-null type apptentive.com.android.network.SendErrorException");
                    if (((x) error2).getStatusCode() != 401 || !payload.isEncrypted()) {
                        callback.invoke(new l.Error(payload, new PayloadSendException(payload, null, error.getError(), 2, null)));
                        return;
                    }
                    d.l(g.a.s(), "Authentication failed for payload: " + payload + " with error " + error.getError());
                    Throwable error3 = error.getError();
                    Intrinsics.checkNotNull(error3, "null cannot be cast to non-null type apptentive.com.android.network.SendErrorException");
                    String errorType = ((x) error3).getErrorType();
                    Function1<l<PayloadData>, Unit> function1 = callback;
                    PayloadData payloadData = payload;
                    PayloadData payloadData2 = payload;
                    String str = "";
                    if (errorType == null || (jsonField = StringUtilsKt.parseJsonField(errorType, "error_type")) == null) {
                        jsonField = "";
                    }
                    if (errorType != null && (jsonField2 = StringUtilsKt.parseJsonField(errorType, "error")) != null) {
                        str = jsonField2;
                    }
                    function1.invoke(new l.Error(payloadData, new AuthenticationFailureException(payloadData2, jsonField, str, error.getError())));
                }
            }
        });
    }
}
