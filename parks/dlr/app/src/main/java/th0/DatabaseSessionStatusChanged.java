package th0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.SessionStatus;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: th0.p, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0081\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b+\u0010&R\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b#\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b'\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b \u0010\u0013¨\u0006."}, d2 = {"Lth0/p;", "", "", "id", "sessionId", "channelAddressIdentifier", "Ljava/util/UUID;", "conversationId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "sessionStatus", "", "sessionStartTime", "sessionStatusPrev", "sessionEndTime", "sessionEndedByRole", "parentEntryId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "g", "d", "Ljava/util/UUID;", "()Ljava/util/UUID;", "e", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "i", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "f", "J", "h", "()J", "j", "Ljava/lang/Long;", "()Ljava/lang/Long;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseSessionStatusChanged {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String sessionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String channelAddressIdentifier;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final UUID conversationId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final SessionStatus sessionStatus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long sessionStartTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private final SessionStatus sessionStatusPrev;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    private final Long sessionEndTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    private final String sessionEndedByRole;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentEntryId;

    public DatabaseSessionStatusChanged(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull UUID uuid, @NotNull SessionStatus sessionStatus, long j, @Nullable SessionStatus sessionStatus2, @Nullable Long l, @Nullable String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "sessionId");
        Intrinsics.checkNotNullParameter(str3, "channelAddressIdentifier");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(sessionStatus, "sessionStatus");
        Intrinsics.checkNotNullParameter(str5, "parentEntryId");
        this.id = str;
        this.sessionId = str2;
        this.channelAddressIdentifier = str3;
        this.conversationId = uuid;
        this.sessionStatus = sessionStatus;
        this.sessionStartTime = j;
        this.sessionStatusPrev = sessionStatus2;
        this.sessionEndTime = l;
        this.sessionEndedByRole = str4;
        this.parentEntryId = str5;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChannelAddressIdentifier() {
        return this.channelAddressIdentifier;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getSessionEndTime() {
        return this.sessionEndTime;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseSessionStatusChanged)) {
            return false;
        }
        DatabaseSessionStatusChanged databaseSessionStatusChanged = (DatabaseSessionStatusChanged) other;
        return Intrinsics.areEqual(this.id, databaseSessionStatusChanged.id) && Intrinsics.areEqual(this.sessionId, databaseSessionStatusChanged.sessionId) && Intrinsics.areEqual(this.channelAddressIdentifier, databaseSessionStatusChanged.channelAddressIdentifier) && Intrinsics.areEqual(this.conversationId, databaseSessionStatusChanged.conversationId) && this.sessionStatus == databaseSessionStatusChanged.sessionStatus && this.sessionStartTime == databaseSessionStatusChanged.sessionStartTime && this.sessionStatusPrev == databaseSessionStatusChanged.sessionStatusPrev && Intrinsics.areEqual(this.sessionEndTime, databaseSessionStatusChanged.sessionEndTime) && Intrinsics.areEqual(this.sessionEndedByRole, databaseSessionStatusChanged.sessionEndedByRole) && Intrinsics.areEqual(this.parentEntryId, databaseSessionStatusChanged.parentEntryId);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSessionEndedByRole() {
        return this.sessionEndedByRole;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getSessionStartTime() {
        return this.sessionStartTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.channelAddressIdentifier.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + this.sessionStatus.hashCode()) * 31) + Long.hashCode(this.sessionStartTime)) * 31;
        SessionStatus sessionStatus = this.sessionStatusPrev;
        int iHashCode2 = (iHashCode + (sessionStatus == null ? 0 : sessionStatus.hashCode())) * 31;
        Long l = this.sessionEndTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.sessionEndedByRole;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.parentEntryId.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final SessionStatus getSessionStatus() {
        return this.sessionStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final SessionStatus getSessionStatusPrev() {
        return this.sessionStatusPrev;
    }

    @NotNull
    public String toString() {
        return "DatabaseSessionStatusChanged(id=" + this.id + ", sessionId=" + this.sessionId + ", channelAddressIdentifier=" + this.channelAddressIdentifier + ", conversationId=" + this.conversationId + ", sessionStatus=" + this.sessionStatus + ", sessionStartTime=" + this.sessionStartTime + ", sessionStatusPrev=" + this.sessionStatusPrev + ", sessionEndTime=" + this.sessionEndTime + ", sessionEndedByRole=" + this.sessionEndedByRole + ", parentEntryId=" + this.parentEntryId + ")";
    }
}
