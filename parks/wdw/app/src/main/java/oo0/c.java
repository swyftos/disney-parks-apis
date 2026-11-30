package oo0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lsi0/c;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "Unknown", "Offline", "Connected", "common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum c {
    Unknown(0),
    Offline(1),
    Connected(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    c(int i) {
    }

    @NotNull
    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }
}
