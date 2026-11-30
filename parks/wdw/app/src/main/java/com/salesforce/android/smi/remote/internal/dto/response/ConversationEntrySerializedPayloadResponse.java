package com.salesforce.android.smi.remote.internal.dto.response;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b&J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014¨\u0006'"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;", "", "senderDisplayName", "", "sender", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "payload", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "identifier", "clientTimestamp", "", "timestamp", "status", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;Ljava/lang/String;JJLcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;)V", "getSender", "()Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "getPayload", "()Ljava/lang/String;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getIdentifier", "getClientTimestamp", "()J", "getTimestamp", "getStatus", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "entryId", "getEntryId", "getSenderDisplayName", "toCoreConversationEntry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "conversationId", "Ljava/util/UUID;", "entryPayload", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "toCoreConversationEntry$remote_release", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConversationEntrySerializedPayloadResponse {
    private final long clientTimestamp;

    @NotNull
    private final String entryId;

    @NotNull
    private final ConversationEntryType entryType;

    @NotNull
    private final String identifier;

    @NotNull
    private final String payload;

    @NotNull
    private final CoreParticipant sender;

    @NotNull
    private final String senderDisplayName;

    @NotNull
    private final transient ConversationEntryStatus status;
    private final long timestamp;

    public ConversationEntrySerializedPayloadResponse(@Nullable String str, @NotNull CoreParticipant coreParticipant, @Json(name = "entryPayload") @NotNull String str2, @NotNull ConversationEntryType conversationEntryType, @NotNull String str3, long j, @Json(name = "transcriptedTimestamp") long j2, @NotNull ConversationEntryStatus conversationEntryStatus) {
        Intrinsics.checkNotNullParameter(coreParticipant, "sender");
        Intrinsics.checkNotNullParameter(str2, "payload");
        Intrinsics.checkNotNullParameter(conversationEntryType, "entryType");
        Intrinsics.checkNotNullParameter(str3, "identifier");
        Intrinsics.checkNotNullParameter(conversationEntryStatus, "status");
        this.sender = coreParticipant;
        this.payload = str2;
        this.entryType = conversationEntryType;
        this.identifier = str3;
        this.clientTimestamp = j;
        this.timestamp = j2;
        this.status = conversationEntryStatus;
        this.entryId = String.valueOf(j2);
        this.senderDisplayName = str == null ? "" : str;
    }

    public final long getClientTimestamp() {
        return this.clientTimestamp;
    }

    @NotNull
    public final String getEntryId() {
        return this.entryId;
    }

    @NotNull
    public final ConversationEntryType getEntryType() {
        return this.entryType;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final String getPayload() {
        return this.payload;
    }

    @NotNull
    public final CoreParticipant getSender() {
        return this.sender;
    }

    @NotNull
    public final String getSenderDisplayName() {
        return this.senderDisplayName;
    }

    @NotNull
    public final ConversationEntryStatus getStatus() {
        return this.status;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final CoreConversationEntry toCoreConversationEntry$remote_release(@NotNull UUID conversationId, @NotNull EntryPayload entryPayload) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(entryPayload, "entryPayload");
        return toCoreConversationEntry$remote_release(conversationId, entryPayload, this.status);
    }

    @NotNull
    public final CoreConversationEntry toCoreConversationEntry$remote_release(@NotNull UUID conversationId, @NotNull EntryPayload entryPayload, @NotNull ConversationEntryStatus status) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(entryPayload, "entryPayload");
        Intrinsics.checkNotNullParameter(status, "status");
        return new CoreConversationEntry(this.senderDisplayName, conversationId, this.sender, entryPayload, this.entryType, this.identifier, Long.valueOf(this.timestamp), this.timestamp, status, null, null, 1536, null);
    }

    public /* synthetic */ ConversationEntrySerializedPayloadResponse(String str, CoreParticipant coreParticipant, String str2, ConversationEntryType conversationEntryType, String str3, long j, long j2, ConversationEntryStatus conversationEntryStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, coreParticipant, str2, conversationEntryType, str3, j, j2, (i & 128) != 0 ? ConversationEntryStatus.Sent : conversationEntryStatus);
    }
}
