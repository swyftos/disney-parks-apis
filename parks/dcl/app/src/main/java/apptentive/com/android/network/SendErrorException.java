package apptentive.com.android.network;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SendErrorException.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/network/SendErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", AnalyticsAttribute.STATUS_CODE_ATTRIBUTE, "", "statusMessage", AnalyticsConstants.WEB_FLOW_ERROR_TYPE, "errorMessage", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "I", "getStatusCode", "()I", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "getErrorType", "getErrorMessage", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SendErrorException extends Exception {
    private final String errorMessage;
    private final String errorType;
    private final int statusCode;
    private final String statusMessage;

    public /* synthetic */ SendErrorException(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public SendErrorException(int i, String statusMessage, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        StringBuilder sb = new StringBuilder();
        sb.append("Send error: ");
        sb.append(i);
        sb.append(" (");
        sb.append(statusMessage);
        sb.append(')');
        if (str2 == null || str2.length() <= 0) {
            str3 = "";
        } else {
            str3 = ": " + str2;
        }
        sb.append(str3);
        super(sb.toString());
        this.statusCode = i;
        this.statusMessage = statusMessage;
        this.errorType = str;
        this.errorMessage = str2;
    }
}
