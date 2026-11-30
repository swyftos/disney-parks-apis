package sn;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lsn/c;", "", "", "entryPointId", "localEntryPointId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getEntryPointId", "()Ljava/lang/String;", "getLocalEntryPointId", "VOTING", "FALCON", "experiences-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum c {
    VOTING("woc70", "woc70-local"),
    FALCON("falcon", "falcon-local");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String entryPointId;

    @NotNull
    private final String localEntryPointId;

    c(String str, String str2) {
        this.entryPointId = str;
        this.localEntryPointId = str2;
    }

    @NotNull
    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getEntryPointId() {
        return this.entryPointId;
    }

    @NotNull
    public final String getLocalEntryPointId() {
        return this.localEntryPointId;
    }
}
