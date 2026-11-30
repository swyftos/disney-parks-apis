package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantChangedEntry;", "", "participant", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "operation", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "displayName", "", "menuMetadata", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantClientMenu;", "supportedModalities", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantClientMenu;Ljava/util/List;)V", "getParticipant", "()Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "getOperation", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "getDisplayName", "()Ljava/lang/String;", "getMenuMetadata", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantClientMenu;", "getSupportedModalities", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ParticipantChangedEntry {

    @NotNull
    private final String displayName;

    @Nullable
    private final ParticipantClientMenu menuMetadata;

    @NotNull
    private final ParticipantChangedOperation operation;

    @NotNull
    private final CoreParticipant participant;

    @Nullable
    private final List<Modality> supportedModalities;

    /* JADX WARN: Multi-variable type inference failed */
    public ParticipantChangedEntry(@NotNull CoreParticipant coreParticipant, @NotNull ParticipantChangedOperation participantChangedOperation, @NotNull String str, @Nullable ParticipantClientMenu participantClientMenu, @Nullable List<? extends Modality> list) {
        Intrinsics.checkNotNullParameter(coreParticipant, "participant");
        Intrinsics.checkNotNullParameter(participantChangedOperation, "operation");
        Intrinsics.checkNotNullParameter(str, "displayName");
        this.participant = coreParticipant;
        this.operation = participantChangedOperation;
        this.displayName = str;
        this.menuMetadata = participantClientMenu;
        this.supportedModalities = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParticipantChangedEntry copy$default(ParticipantChangedEntry participantChangedEntry, CoreParticipant coreParticipant, ParticipantChangedOperation participantChangedOperation, String str, ParticipantClientMenu participantClientMenu, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            coreParticipant = participantChangedEntry.participant;
        }
        if ((i & 2) != 0) {
            participantChangedOperation = participantChangedEntry.operation;
        }
        if ((i & 4) != 0) {
            str = participantChangedEntry.displayName;
        }
        if ((i & 8) != 0) {
            participantClientMenu = participantChangedEntry.menuMetadata;
        }
        if ((i & 16) != 0) {
            list = participantChangedEntry.supportedModalities;
        }
        List list2 = list;
        String str2 = str;
        return participantChangedEntry.copy(coreParticipant, participantChangedOperation, str2, participantClientMenu, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CoreParticipant getParticipant() {
        return this.participant;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ParticipantChangedOperation getOperation() {
        return this.operation;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ParticipantClientMenu getMenuMetadata() {
        return this.menuMetadata;
    }

    @Nullable
    public final List<Modality> component5() {
        return this.supportedModalities;
    }

    @NotNull
    public final ParticipantChangedEntry copy(@NotNull CoreParticipant participant, @NotNull ParticipantChangedOperation operation, @NotNull String displayName, @Nullable ParticipantClientMenu menuMetadata, @Nullable List<? extends Modality> supportedModalities) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new ParticipantChangedEntry(participant, operation, displayName, menuMetadata, supportedModalities);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParticipantChangedEntry)) {
            return false;
        }
        ParticipantChangedEntry participantChangedEntry = (ParticipantChangedEntry) other;
        return Intrinsics.areEqual(this.participant, participantChangedEntry.participant) && this.operation == participantChangedEntry.operation && Intrinsics.areEqual(this.displayName, participantChangedEntry.displayName) && Intrinsics.areEqual(this.menuMetadata, participantChangedEntry.menuMetadata) && Intrinsics.areEqual(this.supportedModalities, participantChangedEntry.supportedModalities);
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final ParticipantClientMenu getMenuMetadata() {
        return this.menuMetadata;
    }

    @NotNull
    public final ParticipantChangedOperation getOperation() {
        return this.operation;
    }

    @NotNull
    public final CoreParticipant getParticipant() {
        return this.participant;
    }

    @Nullable
    public final List<Modality> getSupportedModalities() {
        return this.supportedModalities;
    }

    public int hashCode() {
        int iHashCode = ((((this.participant.hashCode() * 31) + this.operation.hashCode()) * 31) + this.displayName.hashCode()) * 31;
        ParticipantClientMenu participantClientMenu = this.menuMetadata;
        int iHashCode2 = (iHashCode + (participantClientMenu == null ? 0 : participantClientMenu.hashCode())) * 31;
        List<Modality> list = this.supportedModalities;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParticipantChangedEntry(participant=" + this.participant + ", operation=" + this.operation + ", displayName=" + this.displayName + ", menuMetadata=" + this.menuMetadata + ", supportedModalities=" + this.supportedModalities + ")";
    }

    public /* synthetic */ ParticipantChangedEntry(CoreParticipant coreParticipant, ParticipantChangedOperation participantChangedOperation, String str, ParticipantClientMenu participantClientMenu, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coreParticipant, participantChangedOperation, str, (i & 8) != 0 ? null : participantClientMenu, (i & 16) != 0 ? null : list);
    }
}
