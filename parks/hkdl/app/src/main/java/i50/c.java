package i50;

import com.disney.wdpro.service.utils.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Li50/c;", "Ljava/io/Serializable;", "", "", Constants.VALUE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "NO_PARK_PASS", "NO_TICKET", "LOAD_ERROR", "INVALID_PARK_ADMISSION", "INVALID_PARK_PASS_TIME", "INVALID_PARK_TICKET", "NO_VALID_ENTITLEMENT", "STACKED_ENTITLEMENT", "NON_MODIFIABLE_ENTITLEMENT", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum c implements Serializable {
    NO_PARK_PASS("NO_PARK_PASS"),
    NO_TICKET("NO_TICKET"),
    LOAD_ERROR("LOAD_ERROR"),
    INVALID_PARK_ADMISSION("INVALID_PARK_ADMISSION"),
    INVALID_PARK_PASS_TIME("INVALID_PARK_PASS_TIME"),
    INVALID_PARK_TICKET("INVALID_PARK_TICKET"),
    NO_VALID_ENTITLEMENT("NO_VALID_ENTITLEMENT"),
    STACKED_ENTITLEMENT("STACK_ENTITLEMENT"),
    NON_MODIFIABLE_ENTITLEMENT("NON_MODIFIABLE_ENTITLEMENT");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    c(String str) {
        this.value = str;
    }

    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
