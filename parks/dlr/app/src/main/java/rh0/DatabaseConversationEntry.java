package rh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: rh0.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\"\b\u0081\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010$R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b!\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b-\u00105R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b'\u00107R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b\"\u0010\u0018R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:¨\u0006;"}, d2 = {"Lrh0/d;", "", "", "senderDisplayName", "Ljava/util/UUID;", "conversationId", "identifier", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "entryType", "", "transcriptedTimestamp", "timestamp", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "modality", "Lrh0/l;", "error", "entryId", "", "isDirty", "<init>", "(Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;Ljava/lang/Long;JLcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;Lrh0/l;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "g", "b", "Ljava/util/UUID;", "()Ljava/util/UUID;", "c", "e", "d", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "Ljava/lang/Long;", "j", "()Ljava/lang/Long;", "f", "J", "i", "()J", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "h", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "Lrh0/l;", "()Lrh0/l;", "k", "Z", "()Z", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseConversationEntry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String senderDisplayName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final UUID conversationId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String identifier;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final ConversationEntryType entryType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final Long transcriptedTimestamp;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long timestamp;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    private final ConversationEntryStatus status;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    private final Modality modality;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseNetworkError error;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    private final String entryId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final boolean isDirty;

    public DatabaseConversationEntry(@NotNull String str, @NotNull UUID uuid, @NotNull String str2, @NotNull ConversationEntryType conversationEntryType, @Nullable Long l, long j, @NotNull ConversationEntryStatus conversationEntryStatus, @Nullable Modality modality, @Nullable DatabaseNetworkError databaseNetworkError, @NotNull String str3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "senderDisplayName");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(str2, "identifier");
        Intrinsics.checkNotNullParameter(conversationEntryType, "entryType");
        Intrinsics.checkNotNullParameter(conversationEntryStatus, "status");
        Intrinsics.checkNotNullParameter(str3, "entryId");
        this.senderDisplayName = str;
        this.conversationId = uuid;
        this.identifier = str2;
        this.entryType = conversationEntryType;
        this.transcriptedTimestamp = l;
        this.timestamp = j;
        this.status = conversationEntryStatus;
        this.modality = modality;
        this.error = databaseNetworkError;
        this.entryId = str3;
        this.isDirty = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEntryId() {
        return this.entryId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ConversationEntryType getEntryType() {
        return this.entryType;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final DatabaseNetworkError getError() {
        return this.error;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseConversationEntry)) {
            return false;
        }
        DatabaseConversationEntry databaseConversationEntry = (DatabaseConversationEntry) other;
        return Intrinsics.areEqual(this.senderDisplayName, databaseConversationEntry.senderDisplayName) && Intrinsics.areEqual(this.conversationId, databaseConversationEntry.conversationId) && Intrinsics.areEqual(this.identifier, databaseConversationEntry.identifier) && this.entryType == databaseConversationEntry.entryType && Intrinsics.areEqual(this.transcriptedTimestamp, databaseConversationEntry.transcriptedTimestamp) && this.timestamp == databaseConversationEntry.timestamp && this.status == databaseConversationEntry.status && this.modality == databaseConversationEntry.modality && Intrinsics.areEqual(this.error, databaseConversationEntry.error) && Intrinsics.areEqual(this.entryId, databaseConversationEntry.entryId) && this.isDirty == databaseConversationEntry.isDirty;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Modality getModality() {
        return this.modality;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSenderDisplayName() {
        return this.senderDisplayName;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final ConversationEntryStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((this.senderDisplayName.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.identifier.hashCode()) * 31) + this.entryType.hashCode()) * 31;
        Long l = this.transcriptedTimestamp;
        int iHashCode2 = (((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.timestamp)) * 31) + this.status.hashCode()) * 31;
        Modality modality = this.modality;
        int iHashCode3 = (iHashCode2 + (modality == null ? 0 : modality.hashCode())) * 31;
        DatabaseNetworkError databaseNetworkError = this.error;
        return ((((iHashCode3 + (databaseNetworkError != null ? databaseNetworkError.hashCode() : 0)) * 31) + this.entryId.hashCode()) * 31) + Boolean.hashCode(this.isDirty);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final Long getTranscriptedTimestamp() {
        return this.transcriptedTimestamp;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsDirty() {
        return this.isDirty;
    }

    @NotNull
    public String toString() {
        return "DatabaseConversationEntry(senderDisplayName=" + this.senderDisplayName + ", conversationId=" + this.conversationId + ", identifier=" + this.identifier + ", entryType=" + this.entryType + ", transcriptedTimestamp=" + this.transcriptedTimestamp + ", timestamp=" + this.timestamp + ", status=" + this.status + ", modality=" + this.modality + ", error=" + this.error + ", entryId=" + this.entryId + ", isDirty=" + this.isDirty + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DatabaseConversationEntry(String str, UUID uuid, String str2, ConversationEntryType conversationEntryType, Long l, long j, ConversationEntryStatus conversationEntryStatus, Modality modality, DatabaseNetworkError databaseNetworkError, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String strValueOf;
        ConversationEntryStatus conversationEntryStatus2 = (i & 64) != 0 ? ConversationEntryStatus.Sent : conversationEntryStatus;
        Modality modality2 = (i & 128) != 0 ? null : modality;
        DatabaseNetworkError databaseNetworkError2 = (i & 256) != 0 ? null : databaseNetworkError;
        if ((i & 512) != 0) {
            str4 = (l == null || (strValueOf = String.valueOf(l.longValue())) == null) ? str2 : strValueOf;
        } else {
            str4 = str3;
        }
        this(str, uuid, str2, conversationEntryType, l, j, conversationEntryStatus2, modality2, databaseNetworkError2, str4, (i & 1024) != 0 ? true : z);
    }
}
