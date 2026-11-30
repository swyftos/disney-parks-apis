package i50;

import com.disney.wdpro.service.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Li50/f;", "", "", Constants.VALUE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "PARK_PASS", "TICKET", "RESORT_RESERVATION", "PACKAGE_RESERVATION", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum f {
    PARK_PASS("PARK_PASS"),
    TICKET("TICKET"),
    RESORT_RESERVATION("RESORT_RESERVATION"),
    PACKAGE_RESERVATION("PACKAGE_RESERVATION");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    f(String str) {
        this.value = str;
    }

    public static EnumEntries<f> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
