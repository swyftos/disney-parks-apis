package apptentive.com.android.network;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnexpectedResponseException.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/network/UnexpectedResponseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", AnalyticsAttribute.STATUS_CODE_ATTRIBUTE, "", "statusMessage", "errorMessage", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "I", "getStatusCode", "()I", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "getErrorMessage", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class UnexpectedResponseException extends Exception {
    private final String errorMessage;
    private final int statusCode;
    private final String statusMessage;

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public UnexpectedResponseException(int i, String statusMessage, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected response ");
        sb.append(i);
        sb.append(" (");
        sb.append(statusMessage);
        sb.append(')');
        if (str == null || str.length() <= 0) {
            str2 = "";
        } else {
            str2 = ": " + str;
        }
        sb.append(str2);
        super(sb.toString());
        this.statusCode = i;
        this.statusMessage = statusMessage;
        this.errorMessage = str;
    }
}
