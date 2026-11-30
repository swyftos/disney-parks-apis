package zs;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lzs/c;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "INTERACTIVE_WAS_COMPLETED", "INTERACTIVE_WAS_PROMPTED", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum c {
    INTERACTIVE_WAS_COMPLETED,
    INTERACTIVE_WAS_PROMPTED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }
}
