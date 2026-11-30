package dp;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Ldp/c;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "STATE_LOCATION_REMINDER", "STATE_TOO_FAR_AWAY", "ACTION_OPEN_SETTINGS", "ACTION_DISMISS_LOCATION_REMINDER", "ACTION_DISMISS", "ACTION_CLOSE", "ACTION_USER_SETTINGS", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum c {
    STATE_LOCATION_REMINDER,
    STATE_TOO_FAR_AWAY,
    ACTION_OPEN_SETTINGS,
    ACTION_DISMISS_LOCATION_REMINDER,
    ACTION_DISMISS,
    ACTION_CLOSE,
    ACTION_USER_SETTINGS;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }
}
