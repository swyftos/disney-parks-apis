package com.salesforce.android.smi.remote.internal.dto.response;

import com.salesforce.android.smi.network.data.domain.conversation.CoreConversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.squareup.moshi.Json;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0004\b\f\u0010\rJ%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0000¢\u0006\u0002\b\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005HÆ\u0003JP\u0010$\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006,"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/response/InternalCoreConversation;", "", "identifier", "Ljava/util/UUID;", "participants", "", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "startTimestamp", "", "endTimestamp", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "<init>", "(Ljava/util/UUID;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;)V", "getIdentifier", "()Ljava/util/UUID;", "getParticipants", "()Ljava/util/List;", "getStartTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndTimestamp", "getActiveModalities", "greaterThanZeroOrNull", "getGreaterThanZeroOrNull", "(Ljava/lang/Long;)Ljava/lang/Long;", "toCoreConversation", "Lcom/salesforce/android/smi/network/data/domain/conversation/CoreConversation;", "developerName", "", "toCoreConversation$remote_release", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/UUID;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;)Lcom/salesforce/android/smi/remote/internal/dto/response/InternalCoreConversation;", "equals", "", "other", "hashCode", "", "toString", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalCoreConversation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalCoreConversation.kt\ncom/salesforce/android/smi/remote/internal/dto/response/InternalCoreConversation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final /* data */ class InternalCoreConversation {

    @NotNull
    private final List<Modality> activeModalities;

    @Nullable
    private final Long endTimestamp;

    @NotNull
    private final UUID identifier;

    @NotNull
    private final List<CoreParticipant> participants;

    @Nullable
    private final Long startTimestamp;

    /* JADX WARN: Multi-variable type inference failed */
    public InternalCoreConversation(@Json(name = "conversationId") @NotNull UUID uuid, @NotNull List<CoreParticipant> list, @Nullable Long l, @Nullable Long l2, @Json(name = "conversationModes") @NotNull List<? extends Modality> list2) {
        Intrinsics.checkNotNullParameter(uuid, "identifier");
        Intrinsics.checkNotNullParameter(list, "participants");
        Intrinsics.checkNotNullParameter(list2, "activeModalities");
        this.identifier = uuid;
        this.participants = list;
        this.startTimestamp = l;
        this.endTimestamp = l2;
        this.activeModalities = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InternalCoreConversation copy$default(InternalCoreConversation internalCoreConversation, UUID uuid, List list, Long l, Long l2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = internalCoreConversation.identifier;
        }
        if ((i & 2) != 0) {
            list = internalCoreConversation.participants;
        }
        if ((i & 4) != 0) {
            l = internalCoreConversation.startTimestamp;
        }
        if ((i & 8) != 0) {
            l2 = internalCoreConversation.endTimestamp;
        }
        if ((i & 16) != 0) {
            list2 = internalCoreConversation.activeModalities;
        }
        List list3 = list2;
        Long l3 = l;
        return internalCoreConversation.copy(uuid, list, l3, l2, list3);
    }

    private final Long getGreaterThanZeroOrNull(Long l) {
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CoreConversation toCoreConversation$remote_release$default(InternalCoreConversation internalCoreConversation, String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return internalCoreConversation.toCoreConversation$remote_release(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final List<CoreParticipant> component2() {
        return this.participants;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getStartTimestamp() {
        return this.startTimestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getEndTimestamp() {
        return this.endTimestamp;
    }

    @NotNull
    public final List<Modality> component5() {
        return this.activeModalities;
    }

    @NotNull
    public final InternalCoreConversation copy(@Json(name = "conversationId") @NotNull UUID identifier, @NotNull List<CoreParticipant> participants, @Nullable Long startTimestamp, @Nullable Long endTimestamp, @Json(name = "conversationModes") @NotNull List<? extends Modality> activeModalities) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(participants, "participants");
        Intrinsics.checkNotNullParameter(activeModalities, "activeModalities");
        return new InternalCoreConversation(identifier, participants, startTimestamp, endTimestamp, activeModalities);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InternalCoreConversation)) {
            return false;
        }
        InternalCoreConversation internalCoreConversation = (InternalCoreConversation) other;
        return Intrinsics.areEqual(this.identifier, internalCoreConversation.identifier) && Intrinsics.areEqual(this.participants, internalCoreConversation.participants) && Intrinsics.areEqual(this.startTimestamp, internalCoreConversation.startTimestamp) && Intrinsics.areEqual(this.endTimestamp, internalCoreConversation.endTimestamp) && Intrinsics.areEqual(this.activeModalities, internalCoreConversation.activeModalities);
    }

    @NotNull
    public final List<Modality> getActiveModalities() {
        return this.activeModalities;
    }

    @Nullable
    public final Long getEndTimestamp() {
        return this.endTimestamp;
    }

    @NotNull
    public final UUID getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final List<CoreParticipant> getParticipants() {
        return this.participants;
    }

    @Nullable
    public final Long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int hashCode() {
        int iHashCode = ((this.identifier.hashCode() * 31) + this.participants.hashCode()) * 31;
        Long l = this.startTimestamp;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endTimestamp;
        return ((iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31) + this.activeModalities.hashCode();
    }

    @NotNull
    public final CoreConversation toCoreConversation$remote_release(@NotNull String developerName, @NotNull List<? extends Modality> activeModalities) {
        Intrinsics.checkNotNullParameter(developerName, "developerName");
        Intrinsics.checkNotNullParameter(activeModalities, "activeModalities");
        UUID uuid = this.identifier;
        List<CoreParticipant> list = this.participants;
        Long greaterThanZeroOrNull = getGreaterThanZeroOrNull(this.startTimestamp);
        Long greaterThanZeroOrNull2 = getGreaterThanZeroOrNull(this.endTimestamp);
        List<Modality> list2 = this.activeModalities;
        if (list2.isEmpty()) {
            list2 = null;
        }
        return new CoreConversation(uuid, developerName, list, greaterThanZeroOrNull, greaterThanZeroOrNull2, null, null, null, null, null, null, null, 0, list2 == null ? activeModalities : list2, null, null, 57312, null);
    }

    @NotNull
    public String toString() {
        return "InternalCoreConversation(identifier=" + this.identifier + ", participants=" + this.participants + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", activeModalities=" + this.activeModalities + ")";
    }

    public /* synthetic */ InternalCoreConversation(UUID uuid, List list, Long l, Long l2, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, list, (i & 4) != 0 ? Long.valueOf(new Date().getTime()) : l, (i & 8) != 0 ? null : l2, (i & 16) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
