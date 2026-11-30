package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.context.SessionContext;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityConnection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.progressIndicators.ProgressIndicator;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingToken;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenMessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenValidationResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.EstimatedWaitTime;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingWorkType;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0013\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001cR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0013\u001d\u001e\u001f !\"#$%&'()*+,-./¨\u00060"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "", "id", "", "getId", "()Ljava/lang/String;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "MessagePayload", "MessageUpdatedPayload", "TypingIndicatorPayload", "TypingStartedIndicatorPayload", "TypingStoppedIndicatorPayload", "ProgressIndicatorPayload", "StreamingTokenPayload", "ParticipantChangedPayload", "RoutingResultPayload", "RoutingWorkResultPayload", "AcknowledgeDeliveryPayload", "AcknowledgeReadPayload", "CloseConversationPayload", "QueuePositionPayload", "SessionStatusChangedPayload", "SessionContextPayload", "ModalityConnectionPayload", "ConversationUpdatedPayload", "UnknownEntryPayload", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$AcknowledgeDeliveryPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$AcknowledgeReadPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$CloseConversationPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ConversationUpdatedPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessageUpdatedPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ModalityConnectionPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ParticipantChangedPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ProgressIndicatorPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$QueuePositionPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingResultPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingWorkResultPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionStatusChangedPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$TypingIndicatorPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$TypingStartedIndicatorPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$TypingStoppedIndicatorPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$UnknownEntryPayload;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface EntryPayload {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$AcknowledgeDeliveryPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "acknowledgedConversationEntryIdentifier", "acknowledgementTimestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getAcknowledgedConversationEntryIdentifier", "getAcknowledgementTimestamp", "()J", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AcknowledgeDeliveryPayload implements EntryPayload {

        @NotNull
        private final String acknowledgedConversationEntryIdentifier;
        private final long acknowledgementTimestamp;

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;

        public AcknowledgeDeliveryPayload(@NotNull String str, @NotNull String str2, long j) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "acknowledgedConversationEntryIdentifier");
            this.id = str;
            this.acknowledgedConversationEntryIdentifier = str2;
            this.acknowledgementTimestamp = j;
            this.entryType = ConversationEntryType.DeliveryAcknowledgement;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @NotNull
        public final String getAcknowledgedConversationEntryIdentifier() {
            return this.acknowledgedConversationEntryIdentifier;
        }

        public final long getAcknowledgementTimestamp() {
            return this.acknowledgementTimestamp;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$AcknowledgeReadPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "acknowledgedConversationEntryIdentifier", "acknowledgementTimestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getAcknowledgedConversationEntryIdentifier", "getAcknowledgementTimestamp", "()J", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AcknowledgeReadPayload implements EntryPayload {

        @NotNull
        private final String acknowledgedConversationEntryIdentifier;
        private final long acknowledgementTimestamp;

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;

        public AcknowledgeReadPayload(@NotNull String str, @NotNull String str2, long j) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "acknowledgedConversationEntryIdentifier");
            this.id = str;
            this.acknowledgedConversationEntryIdentifier = str2;
            this.acknowledgementTimestamp = j;
            this.entryType = ConversationEntryType.ReadAcknowledgement;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @NotNull
        public final String getAcknowledgedConversationEntryIdentifier() {
            return this.acknowledgedConversationEntryIdentifier;
        }

        public final long getAcknowledgementTimestamp() {
            return this.acknowledgementTimestamp;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$CloseConversationPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "conversationId", "Ljava/util/UUID;", "<init>", "(Ljava/lang/String;Ljava/util/UUID;)V", "getId", "()Ljava/lang/String;", "getConversationId", "()Ljava/util/UUID;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CloseConversationPayload implements EntryPayload {

        @NotNull
        private final UUID conversationId;

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;

        public CloseConversationPayload(@NotNull String str, @Json(name = "conversationIdentifier") @NotNull UUID uuid) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(uuid, "conversationId");
            this.id = str;
            this.conversationId = uuid;
            this.entryType = ConversationEntryType.CloseConversation;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @NotNull
        public final UUID getConversationId() {
            return this.conversationId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u00020\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ConversationUpdatedPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "updates", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation;", "updatedBy", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;)V", "getId", "()Ljava/lang/String;", "getUpdates", "()Ljava/util/List;", "getUpdatedBy", "()Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ConversationUpdatedPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;

        @NotNull
        private final CoreParticipant updatedBy;

        @NotNull
        private final List<ConversationUpdateOperation> updates;

        /* JADX WARN: Multi-variable type inference failed */
        public ConversationUpdatedPayload(@NotNull String str, @NotNull List<? extends ConversationUpdateOperation> list, @NotNull CoreParticipant coreParticipant) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(list, "updates");
            Intrinsics.checkNotNullParameter(coreParticipant, "updatedBy");
            this.id = str;
            this.updates = list;
            this.updatedBy = coreParticipant;
            this.entryType = ConversationEntryType.ConversationUpdated;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        @NotNull
        public final CoreParticipant getUpdatedBy() {
            return this.updatedBy;
        }

        @NotNull
        public final List<ConversationUpdateOperation> getUpdates() {
            return this.updates;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessageUpdatedPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "updatedMessage", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;)V", "getId", "()Ljava/lang/String;", "getUpdatedMessage", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MessageUpdatedPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;

        @NotNull
        private final Message updatedMessage;

        public MessageUpdatedPayload(@NotNull String str, @NotNull Message message) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(message, "updatedMessage");
            this.id = str;
            this.updatedMessage = message;
            this.entryType = ConversationEntryType.MessageUpdated;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        @NotNull
        public final Message getUpdatedMessage() {
            return this.updatedMessage;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ModalityConnectionPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "modalityConnection", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection;)V", "getId", "()Ljava/lang/String;", "getModalityConnection", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ModalityConnectionPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private final ModalityConnection modalityConnection;

        @NotNull
        private ConversationEntryType serializableEntryType;

        public ModalityConnectionPayload(@NotNull String str, @NotNull ModalityConnection modalityConnection) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(modalityConnection, "modalityConnection");
            this.id = str;
            this.modalityConnection = modalityConnection;
            this.entryType = ConversationEntryType.ModalityConnection;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        public final ModalityConnection getModalityConnection() {
            return this.modalityConnection;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ProgressIndicatorPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "progressIndicator", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/progressIndicators/ProgressIndicator;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/progressIndicators/ProgressIndicator;)V", "getId", "()Ljava/lang/String;", "getProgressIndicator", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/progressIndicators/ProgressIndicator;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ProgressIndicatorPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private final ProgressIndicator progressIndicator;

        @NotNull
        private ConversationEntryType serializableEntryType;

        public ProgressIndicatorPayload(@NotNull String str, @NotNull ProgressIndicator progressIndicator) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(progressIndicator, "progressIndicator");
            this.id = str;
            this.progressIndicator = progressIndicator;
            this.entryType = ConversationEntryType.ProgressIndicator;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        public final ProgressIndicator getProgressIndicator() {
            return this.progressIndicator;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$QueuePositionPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "pendingServiceRoutingId", "workItemId", "position", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getPendingServiceRoutingId", "getWorkItemId", "getPosition", "()I", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class QueuePositionPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private final String pendingServiceRoutingId;
        private final int position;

        @NotNull
        private ConversationEntryType serializableEntryType;

        @NotNull
        private final String workItemId;

        public QueuePositionPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, int i) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "pendingServiceRoutingId");
            Intrinsics.checkNotNullParameter(str3, "workItemId");
            this.id = str;
            this.pendingServiceRoutingId = str2;
            this.workItemId = str3;
            this.position = i;
            this.entryType = ConversationEntryType.QueuePosition;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        public final String getPendingServiceRoutingId() {
            return this.pendingServiceRoutingId;
        }

        public final int getPosition() {
            return this.position;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        @NotNull
        public final String getWorkItemId() {
            return this.workItemId;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingWorkResultPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "workType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingWorkType;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingWorkType;)V", "getId", "()Ljava/lang/String;", "getWorkType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingWorkType;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RoutingWorkResultPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;

        @NotNull
        private final RoutingWorkType workType;

        public RoutingWorkResultPayload(@NotNull String str, @NotNull RoutingWorkType routingWorkType) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(routingWorkType, "workType");
            this.id = str;
            this.workType = routingWorkType;
            this.entryType = ConversationEntryType.RoutingWorkResult;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        @NotNull
        public final RoutingWorkType getWorkType() {
            return this.workType;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "sessionContext", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext;)V", "getId", "()Ljava/lang/String;", "getSessionContext", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SessionContextPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;

        @NotNull
        private final SessionContext sessionContext;

        public SessionContextPayload(@NotNull String str, @NotNull SessionContext sessionContext) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(sessionContext, "sessionContext");
            this.id = str;
            this.sessionContext = sessionContext;
            this.entryType = ConversationEntryType.SessionContext;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        @NotNull
        public final SessionContext getSessionContext() {
            return this.sessionContext;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$TypingIndicatorPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "startedTimestamp", "", "<init>", "(Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getStartedTimestamp", "()J", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TypingIndicatorPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;
        private final long startedTimestamp;

        public TypingIndicatorPayload(@NotNull String str, long j) {
            Intrinsics.checkNotNullParameter(str, "id");
            this.id = str;
            this.startedTimestamp = j;
            this.entryType = ConversationEntryType.TypingIndicator;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        public final long getStartedTimestamp() {
            return this.startedTimestamp;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$TypingStartedIndicatorPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "timestamp", "", "<init>", "(Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getTimestamp", "()J", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TypingStartedIndicatorPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;
        private final long timestamp;

        public TypingStartedIndicatorPayload(@NotNull String str, long j) {
            Intrinsics.checkNotNullParameter(str, "id");
            this.id = str;
            this.timestamp = j;
            this.entryType = ConversationEntryType.TypingStartedIndicator;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$TypingStoppedIndicatorPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "timestamp", "", "<init>", "(Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getTimestamp", "()J", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TypingStoppedIndicatorPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;
        private final long timestamp;

        public TypingStoppedIndicatorPayload(@NotNull String str, long j) {
            Intrinsics.checkNotNullParameter(str, "id");
            this.id = str;
            this.timestamp = j;
            this.entryType = ConversationEntryType.TypingStoppedIndicator;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$UnknownEntryPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UnknownEntryPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        public UnknownEntryPayload(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "id");
            this.id = str;
            this.entryType = ConversationEntryType.UnknownEntry;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }
    }

    @NotNull
    ConversationEntryType getEntryType();

    @NotNull
    String getId();

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u00020\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ParticipantChangedPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "entries", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantChangedEntry;", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "setEntries", "(Ljava/util/List;)V", "getActiveModalities", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ParticipantChangedPayload implements EntryPayload {

        @Nullable
        private final List<Modality> activeModalities;

        @NotNull
        private List<ParticipantChangedEntry> entries;

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;

        /* JADX WARN: Multi-variable type inference failed */
        public ParticipantChangedPayload(@NotNull String str, @NotNull List<ParticipantChangedEntry> list, @Nullable List<? extends Modality> list2) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(list, "entries");
            this.id = str;
            this.entries = list;
            this.activeModalities = list2;
            this.entryType = ConversationEntryType.ParticipantChanged;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Nullable
        public final List<Modality> getActiveModalities() {
            return this.activeModalities;
        }

        @NotNull
        public final List<ParticipantChangedEntry> getEntries() {
            return this.entries;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        public final void setEntries(@NotNull List<ParticipantChangedEntry> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.entries = list;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }

        public /* synthetic */ ParticipantChangedPayload(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, (i & 4) != 0 ? null : list2);
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "streamingToken", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingToken;", "relatedStreamingTokens", "", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingToken;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getStreamingToken", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingToken;", "getRelatedStreamingTokens", "()Ljava/util/List;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "text", "getText$annotations", "()V", "getText", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEntryPayload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryPayload.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,413:1\n1056#2:414\n808#2,11:415\n808#2,11:426\n1617#2,9:437\n1869#2:446\n1870#2:448\n1626#2:449\n1#3:447\n*S KotlinDebug\n*F\n+ 1 EntryPayload.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload\n*L\n194#1:414\n197#1:415,11\n205#1:426,11\n206#1:437,9\n206#1:446\n206#1:448\n206#1:449\n206#1:447\n*E\n"})
    public static final class StreamingTokenPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @Nullable
        private final transient List<StreamingToken> relatedStreamingTokens;

        @NotNull
        private ConversationEntryType serializableEntryType;

        @NotNull
        private final StreamingToken streamingToken;

        /* JADX WARN: Multi-variable type inference failed */
        public StreamingTokenPayload(@NotNull String str, @NotNull StreamingToken streamingToken, @Nullable List<? extends StreamingToken> list) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(streamingToken, "streamingToken");
            this.id = str;
            this.streamingToken = streamingToken;
            this.relatedStreamingTokens = list;
            this.entryType = ConversationEntryType.StreamingToken;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Json(ignore = true)
        public static /* synthetic */ void getText$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @Nullable
        public final List<StreamingToken> getRelatedStreamingTokens() {
            return this.relatedStreamingTokens;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        @NotNull
        public final StreamingToken getStreamingToken() {
            return this.streamingToken;
        }

        @Nullable
        public final String getText() {
            List listSortedWith;
            StreamingTokenValidationResult result;
            List<StreamingToken> list = this.relatedStreamingTokens;
            if (list == null || (listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload$StreamingTokenPayload$special$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((StreamingToken) t).getSequenceNumber()), Integer.valueOf(((StreamingToken) t2).getSequenceNumber()));
                }
            })) == null) {
                return null;
            }
            List list2 = listSortedWith;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (obj instanceof StreamingToken.StreamingTokenValidation) {
                    arrayList.add(obj);
                }
            }
            StreamingToken.StreamingTokenValidation streamingTokenValidation = (StreamingToken.StreamingTokenValidation) CollectionsKt.firstOrNull(arrayList);
            if (Intrinsics.areEqual((streamingTokenValidation == null || (result = streamingTokenValidation.getResult()) == null) ? null : Boolean.valueOf(result.getValid()), Boolean.FALSE)) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof StreamingToken.MessageStreamingToken) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                StreamingTokenMessageFormat token = ((StreamingToken.MessageStreamingToken) it.next()).getToken();
                StreamingTokenMessageFormat.StreamingTextFormat streamingTextFormat = token instanceof StreamingTokenMessageFormat.StreamingTextFormat ? (StreamingTokenMessageFormat.StreamingTextFormat) token : null;
                String text = streamingTextFormat != null ? streamingTextFormat.getText() : null;
                if (text != null) {
                    arrayList3.add(text);
                }
            }
            return CollectionsKt.joinToString$default(arrayList3, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }

        public /* synthetic */ StreamingTokenPayload(String str, StreamingToken streamingToken, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, streamingToken, (i & 4) != 0 ? null : list);
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0014\u0010 \u001a\u00020!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R$\u0010$\u001a\u00020!8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b%\u0010&\u001a\u0004\b'\u0010#\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionStatusChangedPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "sessionId", "channelAddressIdentifier", "conversationId", "Ljava/util/UUID;", "sessionStatus", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "sessionStartTime", "", "sessionStatusPrev", "sessionEndTime", "sessionEndedByRole", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;Ljava/lang/Long;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSessionId", "getChannelAddressIdentifier", "getConversationId", "()Ljava/util/UUID;", "getSessionStatus", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "getSessionStartTime", "()J", "getSessionStatusPrev", "getSessionEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSessionEndedByRole", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SessionStatusChangedPayload implements EntryPayload {

        @NotNull
        private final String channelAddressIdentifier;

        @NotNull
        private final UUID conversationId;

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private ConversationEntryType serializableEntryType;

        @Nullable
        private final Long sessionEndTime;

        @Nullable
        private final String sessionEndedByRole;

        @NotNull
        private final String sessionId;
        private final long sessionStartTime;

        @NotNull
        private final SessionStatus sessionStatus;

        @Nullable
        private final SessionStatus sessionStatusPrev;

        public SessionStatusChangedPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @Json(name = "conversationIdentifier") @NotNull UUID uuid, @NotNull SessionStatus sessionStatus, long j, @Nullable SessionStatus sessionStatus2, @Nullable Long l, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "sessionId");
            Intrinsics.checkNotNullParameter(str3, "channelAddressIdentifier");
            Intrinsics.checkNotNullParameter(uuid, "conversationId");
            Intrinsics.checkNotNullParameter(sessionStatus, "sessionStatus");
            this.id = str;
            this.sessionId = str2;
            this.channelAddressIdentifier = str3;
            this.conversationId = uuid;
            this.sessionStatus = sessionStatus;
            this.sessionStartTime = j;
            this.sessionStatusPrev = sessionStatus2;
            this.sessionEndTime = l;
            this.sessionEndedByRole = str4;
            this.entryType = ConversationEntryType.SessionStatusChanged;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @NotNull
        public final String getChannelAddressIdentifier() {
            return this.channelAddressIdentifier;
        }

        @NotNull
        public final UUID getConversationId() {
            return this.conversationId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        @Nullable
        public final Long getSessionEndTime() {
            return this.sessionEndTime;
        }

        @Nullable
        public final String getSessionEndedByRole() {
            return this.sessionEndedByRole;
        }

        @NotNull
        public final String getSessionId() {
            return this.sessionId;
        }

        public final long getSessionStartTime() {
            return this.sessionStartTime;
        }

        @NotNull
        public final SessionStatus getSessionStatus() {
            return this.sessionStatus;
        }

        @Nullable
        public final SessionStatus getSessionStatusPrev() {
            return this.sessionStatusPrev;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }

        public /* synthetic */ SessionStatusChangedPayload(String str, String str2, String str3, UUID uuid, SessionStatus sessionStatus, long j, SessionStatus sessionStatus2, Long l, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, uuid, sessionStatus, j, (i & 64) != 0 ? null : sessionStatus2, (i & 128) != 0 ? null : l, (i & 256) != 0 ? null : str4);
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u00020\u00198\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingResultPayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "recordId", "failureType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "routingType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "failureReason", "estimatedWaitTime", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/EstimatedWaitTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/EstimatedWaitTime;)V", "getId", "()Ljava/lang/String;", "getRecordId", "getFailureType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "getRoutingType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "getFailureReason", "getEstimatedWaitTime", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/EstimatedWaitTime;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "isEwtAvailable", "", "()Z", "setEwtAvailable", "(Z)V", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RoutingResultPayload implements EntryPayload {

        @NotNull
        private final transient ConversationEntryType entryType;

        @Nullable
        private final EstimatedWaitTime estimatedWaitTime;

        @Nullable
        private final String failureReason;

        @NotNull
        private final RoutingFailureType failureType;

        @NotNull
        private final String id;
        private boolean isEwtAvailable;

        @Nullable
        private final String recordId;

        @NotNull
        private final RoutingType routingType;

        @NotNull
        private ConversationEntryType serializableEntryType;

        public RoutingResultPayload(@NotNull String str, @Nullable String str2, @NotNull RoutingFailureType routingFailureType, @NotNull RoutingType routingType, @Nullable String str3, @Nullable EstimatedWaitTime estimatedWaitTime) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(routingFailureType, "failureType");
            Intrinsics.checkNotNullParameter(routingType, "routingType");
            this.id = str;
            this.recordId = str2;
            this.failureType = routingFailureType;
            this.routingType = routingType;
            this.failureReason = str3;
            this.estimatedWaitTime = estimatedWaitTime;
            this.entryType = ConversationEntryType.RoutingResult;
            boolean z = false;
            if ((estimatedWaitTime != null ? Intrinsics.areEqual(estimatedWaitTime.isEWTRequested(), Boolean.TRUE) : false) && estimatedWaitTime.getEstimatedWaitTimeInSeconds() != null && estimatedWaitTime.getEstimatedWaitTimeInSeconds().intValue() >= 0) {
                z = true;
            }
            this.isEwtAvailable = z;
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Nullable
        public final EstimatedWaitTime getEstimatedWaitTime() {
            return this.estimatedWaitTime;
        }

        @Nullable
        public final String getFailureReason() {
            return this.failureReason;
        }

        @NotNull
        public final RoutingFailureType getFailureType() {
            return this.failureType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @Nullable
        public final String getRecordId() {
            return this.recordId;
        }

        @NotNull
        public final RoutingType getRoutingType() {
            return this.routingType;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        /* JADX INFO: renamed from: isEwtAvailable, reason: from getter */
        public final boolean getIsEwtAvailable() {
            return this.isEwtAvailable;
        }

        public final void setEwtAvailable(boolean z) {
            this.isEwtAvailable = z;
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }

        public /* synthetic */ RoutingResultPayload(String str, String str2, RoutingFailureType routingFailureType, RoutingType routingType, String str3, EstimatedWaitTime estimatedWaitTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, routingFailureType, routingType, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : estimatedWaitTime);
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010%\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0010R(\u0010(\u001a\u0004\u0018\u00010\u00042\b\u0010'\u001a\u0004\u0018\u00010\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010+R@\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-\u0018\u00010,2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-\u0018\u00010,@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u00103\u001a\u0004\u0018\u00010\u00042\b\u0010'\u001a\u0004\u0018\u00010\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u000e\"\u0004\b5\u0010+R*\u00106\u001a\u0004\u0018\u00010\n2\b\u0010'\u001a\u0004\u0018\u00010\n@VX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b6\u0010\u0015\"\u0004\b7\u00108R4\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001092\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000109@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010@\u001a\u00020\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bA\u0010B\u001a\u0004\bC\u0010\u001a\"\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "id", "", "abstractMessage", "messageReason", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "identifier", "wasRevised", "", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getAbstractMessage", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "getMessageReason", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "getIdentifier", "getWasRevised", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "entryType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "inReplyToMessageId", "getInReplyToMessageId", "messageType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "getMessageType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "content", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "getContent", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "reply", "getReply", "value", "channelAddressIdentifier", "getChannelAddressIdentifier", "setChannelAddressIdentifier", "(Ljava/lang/String;)V", "", "", "routingAttributes", "getRoutingAttributes", "()Ljava/util/Map;", "setRoutingAttributes", "(Ljava/util/Map;)V", "language", "getLanguage", "setLanguage", "isNewMessagingSession", "setNewMessagingSession", "(Ljava/lang/Boolean;)V", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "context", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "serializableEntryType", "getSerializableEntryType$data_release$annotations", "()V", "getSerializableEntryType$data_release", "setSerializableEntryType$data_release", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MessagePayload implements Message, EntryPayload {

        @NotNull
        private final Message abstractMessage;

        @Nullable
        private transient String channelAddressIdentifier;

        @NotNull
        private final transient MessageFormat content;

        @Nullable
        private List<SessionContextPayload> context;

        @NotNull
        private final transient ConversationEntryType entryType;

        @NotNull
        private final String id;

        @NotNull
        private final transient String identifier;

        @Nullable
        private final transient String inReplyToMessageId;

        @Nullable
        private transient Boolean isNewMessagingSession;

        @Nullable
        private transient String language;

        @Nullable
        private final MessageReason messageReason;

        @NotNull
        private final transient Message.ConversationEntryMessageType messageType;

        @Nullable
        private final transient Message reply;

        @Nullable
        private transient Map<String, ? extends Object> routingAttributes;

        @NotNull
        private ConversationEntryType serializableEntryType;

        @Nullable
        private final Boolean wasRevised;

        public MessagePayload(@NotNull String str, @NotNull Message message, @Nullable MessageReason messageReason, @NotNull String str2, @Nullable Boolean bool) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(message, "abstractMessage");
            Intrinsics.checkNotNullParameter(str2, "identifier");
            this.id = str;
            this.abstractMessage = message;
            this.messageReason = messageReason;
            this.identifier = str2;
            this.wasRevised = bool;
            this.entryType = ConversationEntryType.Message;
            this.inReplyToMessageId = message.getInReplyToMessageId();
            this.messageType = message.getMessageType();
            this.content = message.getContent();
            this.reply = message.getReply();
            this.channelAddressIdentifier = message.getChannelAddressIdentifier();
            this.routingAttributes = message.getRoutingAttributes();
            this.language = message.getLanguage();
            this.isNewMessagingSession = message.getIsNewMessagingSession();
            this.context = message.getContext();
            this.serializableEntryType = getEntryType();
        }

        @Json(name = "entryType")
        public static /* synthetic */ void getSerializableEntryType$data_release$annotations() {
        }

        @NotNull
        public final Message getAbstractMessage() {
            return this.abstractMessage;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getChannelAddressIdentifier() {
            return this.channelAddressIdentifier;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public MessageFormat getContent() {
            return this.content;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public List<SessionContextPayload> getContext() {
            return this.context;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public ConversationEntryType getEntryType() {
            return this.entryType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message, com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        public final String getIdentifier() {
            return this.identifier;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getInReplyToMessageId() {
            return this.inReplyToMessageId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getLanguage() {
            return this.language;
        }

        @Nullable
        public final MessageReason getMessageReason() {
            return this.messageReason;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public Message.ConversationEntryMessageType getMessageType() {
            return this.messageType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Message getReply() {
            return this.reply;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Map<String, Object> getRoutingAttributes() {
            return this.routingAttributes;
        }

        @NotNull
        /* JADX INFO: renamed from: getSerializableEntryType$data_release, reason: from getter */
        public final ConversationEntryType getSerializableEntryType() {
            return this.serializableEntryType;
        }

        @Nullable
        public final Boolean getWasRevised() {
            return this.wasRevised;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        /* JADX INFO: renamed from: isNewMessagingSession, reason: from getter */
        public Boolean getIsNewMessagingSession() {
            return this.isNewMessagingSession;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setChannelAddressIdentifier(@Nullable String str) {
            this.channelAddressIdentifier = str;
            this.abstractMessage.setChannelAddressIdentifier(str);
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setContext(@Nullable List<SessionContextPayload> list) {
            this.context = list;
            this.abstractMessage.setContext(list);
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setLanguage(@Nullable String str) {
            this.language = str;
            this.abstractMessage.setLanguage(str);
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setNewMessagingSession(@Nullable Boolean bool) {
            this.isNewMessagingSession = bool;
            this.abstractMessage.setNewMessagingSession(bool);
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setRoutingAttributes(@Nullable Map<String, ? extends Object> map) {
            this.routingAttributes = map;
            this.abstractMessage.setRoutingAttributes(map);
        }

        public final void setSerializableEntryType$data_release(@NotNull ConversationEntryType conversationEntryType) {
            Intrinsics.checkNotNullParameter(conversationEntryType, "<set-?>");
            this.serializableEntryType = conversationEntryType;
        }

        public /* synthetic */ MessagePayload(String str, Message message, MessageReason messageReason, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, message, (i & 4) != 0 ? null : messageReason, (i & 8) != 0 ? str : str2, (i & 16) != 0 ? null : bool);
        }
    }
}
