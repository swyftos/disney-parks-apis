package co.ujet.android.api.response;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.twilio.voice.EventKeys;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lco/ujet/android/api/response/MessageResponse;", "", "<init>", "()V", "", "message", "Ljava/lang/String;", "b", "()Ljava/lang/String;", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "a", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class MessageResponse {

    @SerializedName(EventKeys.ERROR_CODE_KEY)
    private final String errorCode;

    @SerializedName("message")
    private final String message;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }
}
