package rh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityTransitionType;
import ei0.DatabaseTermsAndConditions;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: rh0.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0081\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010*R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b+\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b,\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b2\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u00103\u001a\u0004\b4\u00105R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00106\u001a\u0004\b\"\u00107R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u00108\u001a\u0004\b1\u00109¨\u0006:"}, d2 = {"Lrh0/c;", "", "Ljava/util/UUID;", "identifier", "", "developerName", "", "createdAt", "endedAt", "inboundHighWatermarkEntryId", "outboundHighWatermarkEntryId", "lastActivityTimestamp", "preChatSubmissionTimestamp", "Lei0/d;", "termsAndConditions", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "modalityTransitionType", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lei0/d;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;)V", "existing", "l", "(Lrh0/c;)Lrh0/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/UUID;", "e", "()Ljava/util/UUID;", "b", "Ljava/lang/String;", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "d", "f", "i", "g", "J", "()J", "h", "j", "Lei0/d;", "k", "()Lei0/d;", "Ljava/util/List;", "()Ljava/util/List;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseConversation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseConversation.kt\ncom/salesforce/android/smi/database/room/model/DatabaseConversation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
public final /* data */ class DatabaseConversation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final UUID identifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String developerName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final Long createdAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final Long endedAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final String inboundHighWatermarkEntryId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private final String outboundHighWatermarkEntryId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final long lastActivityTimestamp;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    private final Long preChatSubmissionTimestamp;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseTermsAndConditions termsAndConditions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    private final List<Modality> activeModalities;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    private final ModalityTransitionType modalityTransitionType;

    /* JADX WARN: Multi-variable type inference failed */
    public DatabaseConversation(@NotNull UUID uuid, @NotNull String str, @Nullable Long l, @Nullable Long l2, @Nullable String str2, @Nullable String str3, long j, @Nullable Long l3, @Nullable DatabaseTermsAndConditions databaseTermsAndConditions, @Nullable List<? extends Modality> list, @Nullable ModalityTransitionType modalityTransitionType) {
        Intrinsics.checkNotNullParameter(uuid, "identifier");
        Intrinsics.checkNotNullParameter(str, "developerName");
        this.identifier = uuid;
        this.developerName = str;
        this.createdAt = l;
        this.endedAt = l2;
        this.inboundHighWatermarkEntryId = str2;
        this.outboundHighWatermarkEntryId = str3;
        this.lastActivityTimestamp = j;
        this.preChatSubmissionTimestamp = l3;
        this.termsAndConditions = databaseTermsAndConditions;
        this.activeModalities = list;
        this.modalityTransitionType = modalityTransitionType;
    }

    @Nullable
    public final List<Modality> a() {
        return this.activeModalities;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeveloperName() {
        return this.developerName;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getEndedAt() {
        return this.endedAt;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final UUID getIdentifier() {
        return this.identifier;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseConversation)) {
            return false;
        }
        DatabaseConversation databaseConversation = (DatabaseConversation) other;
        return Intrinsics.areEqual(this.identifier, databaseConversation.identifier) && Intrinsics.areEqual(this.developerName, databaseConversation.developerName) && Intrinsics.areEqual(this.createdAt, databaseConversation.createdAt) && Intrinsics.areEqual(this.endedAt, databaseConversation.endedAt) && Intrinsics.areEqual(this.inboundHighWatermarkEntryId, databaseConversation.inboundHighWatermarkEntryId) && Intrinsics.areEqual(this.outboundHighWatermarkEntryId, databaseConversation.outboundHighWatermarkEntryId) && this.lastActivityTimestamp == databaseConversation.lastActivityTimestamp && Intrinsics.areEqual(this.preChatSubmissionTimestamp, databaseConversation.preChatSubmissionTimestamp) && Intrinsics.areEqual(this.termsAndConditions, databaseConversation.termsAndConditions) && Intrinsics.areEqual(this.activeModalities, databaseConversation.activeModalities) && this.modalityTransitionType == databaseConversation.modalityTransitionType;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getInboundHighWatermarkEntryId() {
        return this.inboundHighWatermarkEntryId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getLastActivityTimestamp() {
        return this.lastActivityTimestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final ModalityTransitionType getModalityTransitionType() {
        return this.modalityTransitionType;
    }

    public int hashCode() {
        int iHashCode = ((this.identifier.hashCode() * 31) + this.developerName.hashCode()) * 31;
        Long l = this.createdAt;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endedAt;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.inboundHighWatermarkEntryId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.outboundHighWatermarkEntryId;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.lastActivityTimestamp)) * 31;
        Long l3 = this.preChatSubmissionTimestamp;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        DatabaseTermsAndConditions databaseTermsAndConditions = this.termsAndConditions;
        int iHashCode7 = (iHashCode6 + (databaseTermsAndConditions == null ? 0 : databaseTermsAndConditions.hashCode())) * 31;
        List<Modality> list = this.activeModalities;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        ModalityTransitionType modalityTransitionType = this.modalityTransitionType;
        return iHashCode8 + (modalityTransitionType != null ? modalityTransitionType.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getOutboundHighWatermarkEntryId() {
        return this.outboundHighWatermarkEntryId;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final Long getPreChatSubmissionTimestamp() {
        return this.preChatSubmissionTimestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final DatabaseTermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    @NotNull
    public final DatabaseConversation l(@NotNull DatabaseConversation existing) {
        Intrinsics.checkNotNullParameter(existing, "existing");
        UUID uuid = this.identifier;
        String str = this.developerName;
        Long l = this.createdAt;
        if (l == null) {
            l = existing.createdAt;
        }
        Long l2 = l;
        Long l3 = this.endedAt;
        if (l3 == null) {
            l3 = existing.endedAt;
        }
        Long l4 = l3;
        String str2 = this.inboundHighWatermarkEntryId;
        if (str2 == null) {
            str2 = existing.inboundHighWatermarkEntryId;
        }
        String str3 = str2;
        String str4 = this.outboundHighWatermarkEntryId;
        if (str4 == null) {
            str4 = existing.outboundHighWatermarkEntryId;
        }
        String str5 = str4;
        long jMax = Math.max(this.lastActivityTimestamp, existing.lastActivityTimestamp);
        Long l5 = this.preChatSubmissionTimestamp;
        if (l5 == null) {
            l5 = existing.preChatSubmissionTimestamp;
        }
        Long l6 = l5;
        DatabaseTermsAndConditions databaseTermsAndConditions = this.termsAndConditions;
        if (databaseTermsAndConditions == null) {
            databaseTermsAndConditions = existing.termsAndConditions;
        }
        DatabaseTermsAndConditions databaseTermsAndConditions2 = databaseTermsAndConditions;
        List<Modality> list = this.activeModalities;
        if (list == null) {
            list = existing.activeModalities;
        } else {
            if (list.isEmpty()) {
                list = null;
            }
            if (list == null) {
                list = existing.activeModalities;
            }
        }
        List<Modality> list2 = list;
        ModalityTransitionType modalityTransitionType = this.modalityTransitionType;
        if (modalityTransitionType == null) {
            modalityTransitionType = existing.modalityTransitionType;
        }
        return new DatabaseConversation(uuid, str, l2, l4, str3, str5, jMax, l6, databaseTermsAndConditions2, list2, modalityTransitionType);
    }

    @NotNull
    public String toString() {
        return "DatabaseConversation(identifier=" + this.identifier + ", developerName=" + this.developerName + ", createdAt=" + this.createdAt + ", endedAt=" + this.endedAt + ", inboundHighWatermarkEntryId=" + this.inboundHighWatermarkEntryId + ", outboundHighWatermarkEntryId=" + this.outboundHighWatermarkEntryId + ", lastActivityTimestamp=" + this.lastActivityTimestamp + ", preChatSubmissionTimestamp=" + this.preChatSubmissionTimestamp + ", termsAndConditions=" + this.termsAndConditions + ", activeModalities=" + this.activeModalities + ", modalityTransitionType=" + this.modalityTransitionType + ")";
    }
}
