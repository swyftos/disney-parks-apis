package com.salesforce.android.smi.network.data.domain.conversation;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityTransitionType;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000eR\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000eR\u0014\u0010 \u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0018R\u0014\u0010\"\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0012R\u0014\u0010$\u001a\u0004\u0018\u00010%X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0012\u0010(\u001a\u00020)X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u000eR\u0014\u0010/\u001a\u0004\u0018\u000100X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0018\u00103\u001a\b\u0012\u0004\u0012\u00020-0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u000eR\u0014\u00105\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "", "identifier", "Ljava/util/UUID;", "getIdentifier", "()Ljava/util/UUID;", "developerName", "", "getDeveloperName", "()Ljava/lang/String;", "participants", "", "Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "getParticipants", "()Ljava/util/List;", "createdAt", "", "getCreatedAt", "()Ljava/lang/Long;", "endedAt", "getEndedAt", "inboundHighWatermarkEntry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "getInboundHighWatermarkEntry", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "outboundHighWatermarkEntry", "getOutboundHighWatermarkEntry", "preChatFields", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "getPreChatFields", "activeParticipants", "getActiveParticipants", "lastActivity", "getLastActivity", "preChatSubmissionTimestamp", "getPreChatSubmissionTimestamp", "termsAndConditions", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "getTermsAndConditions", "()Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "unreadMessageCount", "", "getUnreadMessageCount", "()I", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "getActiveModalities", "modalityTransitionType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "getModalityTransitionType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "supportedModalities", "getSupportedModalities", "status", "Lcom/salesforce/android/smi/network/data/domain/conversation/ConversationStatus;", "getStatus", "()Lcom/salesforce/android/smi/network/data/domain/conversation/ConversationStatus;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Conversation {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static ConversationStatus getStatus(@NotNull Conversation conversation) {
            Long createdAt = conversation.getCreatedAt();
            Long endedAt = conversation.getEndedAt();
            if (createdAt == null || createdAt.longValue() <= 0) {
                return ConversationStatus.Unknown;
            }
            if (endedAt == null || endedAt.longValue() <= 0) {
                return ConversationStatus.Open;
            }
            return endedAt.longValue() > createdAt.longValue() ? ConversationStatus.Closed : ConversationStatus.Unknown;
        }
    }

    @NotNull
    List<Modality> getActiveModalities();

    @NotNull
    List<Participant> getActiveParticipants();

    @Nullable
    Long getCreatedAt();

    @NotNull
    String getDeveloperName();

    @Nullable
    Long getEndedAt();

    @NotNull
    UUID getIdentifier();

    @Nullable
    ConversationEntry getInboundHighWatermarkEntry();

    @Nullable
    ConversationEntry getLastActivity();

    @Nullable
    ModalityTransitionType getModalityTransitionType();

    @Nullable
    ConversationEntry getOutboundHighWatermarkEntry();

    @NotNull
    List<Participant> getParticipants();

    @Nullable
    List<PreChatField> getPreChatFields();

    @Nullable
    Long getPreChatSubmissionTimestamp();

    @NotNull
    ConversationStatus getStatus();

    @NotNull
    List<Modality> getSupportedModalities();

    @Nullable
    TermsAndConditions getTermsAndConditions();

    int getUnreadMessageCount();
}
