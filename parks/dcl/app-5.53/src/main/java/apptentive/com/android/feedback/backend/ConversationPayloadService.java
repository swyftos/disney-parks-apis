package apptentive.com.android.feedback.backend;

import apptentive.com.android.feedback.payload.AuthenticationFailureException;
import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.feedback.payload.PayloadSendException;
import apptentive.com.android.feedback.payload.PayloadService;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.network.SendErrorException;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.Result;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationPayloadService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000b\u0012\u0004\u0012\u00020\u00060\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/backend/ConversationPayloadService;", "Lapptentive/com/android/feedback/payload/PayloadService;", "requestSender", "Lapptentive/com/android/feedback/backend/PayloadRequestSender;", "(Lapptentive/com/android/feedback/backend/PayloadRequestSender;)V", "sendPayload", "", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lapptentive/com/android/feedback/payload/PayloadData;", "callback", "Lkotlin/Function1;", "Lapptentive/com/android/util/Result;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConversationPayloadService implements PayloadService {
    private final PayloadRequestSender requestSender;

    public ConversationPayloadService(PayloadRequestSender payloadRequestSender) {
        Intrinsics.checkNotNullParameter(payloadRequestSender, "requestSender");
        this.requestSender = payloadRequestSender;
    }

    @Override // apptentive.com.android.feedback.payload.PayloadService
    public void sendPayload(final PayloadData payload, final Function1<? super Result<PayloadData>, Unit> callback) {
        Intrinsics.checkNotNullParameter(payload, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.requestSender.sendPayloadRequest(payload, new Function1<Result<? extends PayloadResponse>, Unit>() { // from class: apptentive.com.android.feedback.backend.ConversationPayloadService.sendPayload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Result<PayloadResponse>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Result<PayloadResponse> result) {
                String jsonField;
                String jsonField2;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result instanceof Result.Success) {
                    callback.invoke(new Result.Success(payload));
                    return;
                }
                if (result instanceof Result.Error) {
                    Result.Error error = (Result.Error) result;
                    if (error.getError() instanceof SendErrorException) {
                        Throwable error2 = error.getError();
                        Intrinsics.checkNotNull(error2, "null cannot be cast to non-null type apptentive.com.android.network.SendErrorException");
                        if (((SendErrorException) error2).getStatusCode() == 401 && payload.isEncrypted()) {
                            Log.v(LogTags.INSTANCE.getPAYLOADS(), "Authentication failed for payload: " + payload + " with error " + error.getError());
                            Throwable error3 = error.getError();
                            Intrinsics.checkNotNull(error3, "null cannot be cast to non-null type apptentive.com.android.network.SendErrorException");
                            String errorType = ((SendErrorException) error3).getErrorType();
                            Function1<Result<PayloadData>, Unit> function1 = callback;
                            PayloadData payloadData = payload;
                            PayloadData payloadData2 = payload;
                            String str = "";
                            if (errorType == null || (jsonField = StringUtilsKt.parseJsonField(errorType, "error_type")) == null) {
                                jsonField = "";
                            }
                            if (errorType != null && (jsonField2 = StringUtilsKt.parseJsonField(errorType, AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR)) != null) {
                                str = jsonField2;
                            }
                            function1.invoke(new Result.Error(payloadData, new AuthenticationFailureException(payloadData2, jsonField, str, error.getError())));
                            return;
                        }
                        callback.invoke(new Result.Error(payload, new PayloadSendException(payload, null, error.getError(), 2, null)));
                        return;
                    }
                    callback.invoke(new Result.Error(payload, error.getError()));
                }
            }
        });
    }
}
