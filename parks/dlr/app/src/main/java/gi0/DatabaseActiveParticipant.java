package gi0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gi0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001f¨\u0006 "}, d2 = {"Lgi0/a;", "", "Ljava/util/UUID;", "conversationId", "", "subject", "entryId", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "supportedModalities", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/UUID;", "getConversationId", "()Ljava/util/UUID;", "b", "Ljava/lang/String;", "c", "getEntryId", "d", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseActiveParticipant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final UUID conversationId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String subject;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String entryId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final List<Modality> supportedModalities;

    /* JADX WARN: Multi-variable type inference failed */
    public DatabaseActiveParticipant(@NotNull UUID uuid, @NotNull String str, @NotNull String str2, @Nullable List<? extends Modality> list) {
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(str, "subject");
        Intrinsics.checkNotNullParameter(str2, "entryId");
        this.conversationId = uuid;
        this.subject = str;
        this.entryId = str2;
        this.supportedModalities = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    @Nullable
    public final List<Modality> b() {
        return this.supportedModalities;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseActiveParticipant)) {
            return false;
        }
        DatabaseActiveParticipant databaseActiveParticipant = (DatabaseActiveParticipant) other;
        return Intrinsics.areEqual(this.conversationId, databaseActiveParticipant.conversationId) && Intrinsics.areEqual(this.subject, databaseActiveParticipant.subject) && Intrinsics.areEqual(this.entryId, databaseActiveParticipant.entryId) && Intrinsics.areEqual(this.supportedModalities, databaseActiveParticipant.supportedModalities);
    }

    public int hashCode() {
        int iHashCode = ((((this.conversationId.hashCode() * 31) + this.subject.hashCode()) * 31) + this.entryId.hashCode()) * 31;
        List<Modality> list = this.supportedModalities;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "DatabaseActiveParticipant(conversationId=" + this.conversationId + ", subject=" + this.subject + ", entryId=" + this.entryId + ", supportedModalities=" + this.supportedModalities + ")";
    }
}
