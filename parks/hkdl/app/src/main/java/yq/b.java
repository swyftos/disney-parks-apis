package yq;

import com.disney.id.android.uxproxy.UXProxyConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lyq/b;", "Ljava/io/Serializable;", "", "partySize", "I", "a", "()I", "quotedWaitTime", "b", "Lyq/b$a;", UXProxyConstants.SemanticAction.STATUS_KEY, "Lyq/b$a;", "c", "()Lyq/b$a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements Serializable {
    private final int partySize;
    private final int quotedWaitTime;
    private final a status;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lyq/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "Capacity", "Operating", "Disabled", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        Capacity,
        Operating,
        Disabled;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getQuotedWaitTime() {
        return this.quotedWaitTime;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getStatus() {
        return this.status;
    }
}
