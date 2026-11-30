package c50;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lc50/a;", "", "<init>", "(Ljava/lang/String;I)V", "NULL_SWID", "ILLEGAL_ARGUMENT", "INVALID_QR_CODE", "INVALID_OTP_CODE", "ERROR_LINKING_ACCOUNT", "ERROR_LINKING_CHILD_ACCOUNT", "NETWORK_ERROR", "UNKNOWN", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum a {
    NULL_SWID,
    ILLEGAL_ARGUMENT,
    INVALID_QR_CODE,
    INVALID_OTP_CODE,
    ERROR_LINKING_ACCOUNT,
    ERROR_LINKING_CHILD_ACCOUNT,
    NETWORK_ERROR,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }
}
