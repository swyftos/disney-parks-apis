package pu;

import hu.f;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lpu/b;", "", "", "value", "navigationId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "getNavigationId", "MAGIC_BAND_PLUS", "MAGIC_BANDS", "MATCHED_ADMISSION", "MEP", "PIN", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum b {
    MAGIC_BAND_PLUS("MAGICBAND_PLUS", "MBPLUS"),
    MAGIC_BANDS("MAGICBAND", f.MB_PREFIX),
    MATCHED_ADMISSION("ADMISSION_CARD", "CARD"),
    MEP("MAIN_ENTRANCE_PASS", "MEP"),
    PIN("PIN", "PIN");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String navigationId;

    @NotNull
    private final String value;

    b(String str, String str2) {
        this.value = str;
        this.navigationId = str2;
    }

    @NotNull
    public static EnumEntries<b> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getNavigationId() {
        return this.navigationId;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
