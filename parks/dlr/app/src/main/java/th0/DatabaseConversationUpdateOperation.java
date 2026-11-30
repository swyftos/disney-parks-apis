package th0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityTransitionType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: th0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b\u001f\u0010\u0010R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006&"}, d2 = {"Lth0/a;", "", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "transitionType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "updateType", "", "parentEntryId", "", "id", "<init>", "(Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "d", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "e", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "Ljava/lang/String;", "J", "()J", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseConversationUpdateOperation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<Modality> activeModalities;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final ModalityTransitionType transitionType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final ConversationUpdateType updateType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentEntryId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long id;

    /* JADX WARN: Multi-variable type inference failed */
    public DatabaseConversationUpdateOperation(@NotNull List<? extends Modality> list, @NotNull ModalityTransitionType modalityTransitionType, @NotNull ConversationUpdateType conversationUpdateType, @NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(list, "activeModalities");
        Intrinsics.checkNotNullParameter(modalityTransitionType, "transitionType");
        Intrinsics.checkNotNullParameter(conversationUpdateType, "updateType");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        this.activeModalities = list;
        this.transitionType = modalityTransitionType;
        this.updateType = conversationUpdateType;
        this.parentEntryId = str;
        this.id = j;
    }

    @NotNull
    public final List<Modality> a() {
        return this.activeModalities;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ModalityTransitionType getTransitionType() {
        return this.transitionType;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final ConversationUpdateType getUpdateType() {
        return this.updateType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseConversationUpdateOperation)) {
            return false;
        }
        DatabaseConversationUpdateOperation databaseConversationUpdateOperation = (DatabaseConversationUpdateOperation) other;
        return Intrinsics.areEqual(this.activeModalities, databaseConversationUpdateOperation.activeModalities) && this.transitionType == databaseConversationUpdateOperation.transitionType && this.updateType == databaseConversationUpdateOperation.updateType && Intrinsics.areEqual(this.parentEntryId, databaseConversationUpdateOperation.parentEntryId) && this.id == databaseConversationUpdateOperation.id;
    }

    public int hashCode() {
        return (((((((this.activeModalities.hashCode() * 31) + this.transitionType.hashCode()) * 31) + this.updateType.hashCode()) * 31) + this.parentEntryId.hashCode()) * 31) + Long.hashCode(this.id);
    }

    @NotNull
    public String toString() {
        return "DatabaseConversationUpdateOperation(activeModalities=" + this.activeModalities + ", transitionType=" + this.transitionType + ", updateType=" + this.updateType + ", parentEntryId=" + this.parentEntryId + ", id=" + this.id + ")";
    }

    public /* synthetic */ DatabaseConversationUpdateOperation(List list, ModalityTransitionType modalityTransitionType, ConversationUpdateType conversationUpdateType, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, modalityTransitionType, conversationUpdateType, str, (i & 16) != 0 ? 0L : j);
    }
}
