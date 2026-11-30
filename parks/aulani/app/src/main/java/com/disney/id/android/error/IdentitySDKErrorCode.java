package com.disney.id.android.error;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.OneIDError;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: IdentitySDKError.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/error/IdentitySDKErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "AGE_GATED", "ALREADY_LOGGED_IN", "ALREADY_OPTED_IN", "EMAIL_MISMATCH", "GUEST_MISSING", OneIDError.INVALID_CONFIG, "INVALID_EMAIL", "INVALID_JSON", "INVALID_LOCATION", "INVALID_PROMOTION_ID", OneIDError.INVALID_STATE, "INVALID_VALUE", OneIDError.LOW_TRUST, "MISSING_VALUE", "NO_CONNECTION", "NO_VALID_CAMPAIGN", "NOT_LOGGED_IN", "SERVICE_FAILURE", "TIMED_OUT", "UNKNOWN_ERROR", "USER_CANCELLED", OneIDError.USER_LOGGED_OUT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum IdentitySDKErrorCode {
    AGE_GATED,
    ALREADY_LOGGED_IN,
    ALREADY_OPTED_IN,
    EMAIL_MISMATCH,
    GUEST_MISSING,
    INVALID_CONFIG,
    INVALID_EMAIL,
    INVALID_JSON,
    INVALID_LOCATION,
    INVALID_PROMOTION_ID,
    INVALID_STATE,
    INVALID_VALUE,
    LOW_TRUST,
    MISSING_VALUE,
    NO_CONNECTION,
    NO_VALID_CAMPAIGN,
    NOT_LOGGED_IN,
    SERVICE_FAILURE,
    TIMED_OUT,
    UNKNOWN_ERROR,
    USER_CANCELLED,
    USER_LOGGED_OUT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<IdentitySDKErrorCode> getEntries() {
        return $ENTRIES;
    }
}
