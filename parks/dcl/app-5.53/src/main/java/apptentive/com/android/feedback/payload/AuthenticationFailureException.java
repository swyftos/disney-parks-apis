package apptentive.com.android.feedback.payload;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationFailureException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lapptentive/com/android/feedback/payload/AuthenticationFailureException;", "Lapptentive/com/android/feedback/payload/PayloadSendException;", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lapptentive/com/android/feedback/payload/PayloadData;", "errorType", "", "errorMessage", "cause", "", "(Lapptentive/com/android/feedback/payload/PayloadData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorMessage", "()Ljava/lang/String;", "getErrorType", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AuthenticationFailureException extends PayloadSendException {
    private final String errorMessage;
    private final String errorType;

    public /* synthetic */ AuthenticationFailureException(PayloadData payloadData, String str, String str2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(payloadData, str, str2, (i & 8) != 0 ? null : th);
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationFailureException(PayloadData payloadData, String str, String str2, Throwable th) {
        super(payloadData, str2, th);
        Intrinsics.checkNotNullParameter(payloadData, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        Intrinsics.checkNotNullParameter(str, "errorType");
        Intrinsics.checkNotNullParameter(str2, "errorMessage");
        this.errorType = str;
        this.errorMessage = str2;
    }
}
