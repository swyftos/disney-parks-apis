package iv;

import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Liv/b;", "", "", UXProxyConstants.FlowControl.TYPE_KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "INFO", InternalSDKError.ErrorCodeNames.ERROR, "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum b {
    INFO(OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO),
    ERROR("error");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    b(String str) {
        this.type = str;
    }

    public static EnumEntries<b> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
