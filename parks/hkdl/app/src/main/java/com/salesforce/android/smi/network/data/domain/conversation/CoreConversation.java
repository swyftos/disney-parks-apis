package com.salesforce.android.smi.network.data.domain.conversation;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityTransitionType;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010=\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010D\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010E\u001a\u00020\u0018HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007HÆ\u0003JÞ\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00072\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007HÆ\u0001¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010NHÖ\u0003J\t\u0010O\u001a\u00020\u0018HÖ\u0001J\t\u0010P\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b0\u0010'R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%¨\u0006Q"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversation/CoreConversation;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "identifier", "Ljava/util/UUID;", "developerName", "", "participants", "", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "createdAt", "", "endedAt", "inboundHighWatermarkEntry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "outboundHighWatermarkEntry", "preChatFields", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "activeParticipants", "Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "lastActivity", "preChatSubmissionTimestamp", "termsAndConditions", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "unreadMessageCount", "", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "modalityTransitionType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "supportedModalities", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ljava/util/List;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ljava/lang/Long;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;ILjava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;Ljava/util/List;)V", "getIdentifier", "()Ljava/util/UUID;", "getDeveloperName", "()Ljava/lang/String;", "getParticipants", "()Ljava/util/List;", "getCreatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndedAt", "getInboundHighWatermarkEntry", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "getOutboundHighWatermarkEntry", "getPreChatFields", "getActiveParticipants", "getLastActivity", "getPreChatSubmissionTimestamp", "getTermsAndConditions", "()Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "getUnreadMessageCount", "()I", "getActiveModalities", "getModalityTransitionType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "getSupportedModalities", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/util/UUID;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ljava/util/List;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ljava/lang/Long;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;ILjava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;Ljava/util/List;)Lcom/salesforce/android/smi/network/data/domain/conversation/CoreConversation;", "equals", "", "other", "", "hashCode", "toString", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CoreConversation implements Conversation {
    private final List<Modality> activeModalities;
    private final List<Participant> activeParticipants;
    private final Long createdAt;
    private final String developerName;
    private final Long endedAt;
    private final UUID identifier;
    private final ConversationEntry inboundHighWatermarkEntry;
    private final ConversationEntry lastActivity;
    private final ModalityTransitionType modalityTransitionType;
    private final ConversationEntry outboundHighWatermarkEntry;
    private final List<CoreParticipant> participants;
    private final List<PreChatField> preChatFields;
    private final Long preChatSubmissionTimestamp;
    private final List<Modality> supportedModalities;
    private final TermsAndConditions termsAndConditions;
    private final int unreadMessageCount;

    /* JADX WARN: Multi-variable type inference failed */
    public CoreConversation(UUID uuid, String str, List<CoreParticipant> list, Long l, Long l2, ConversationEntry conversationEntry, ConversationEntry conversationEntry2, List<? extends PreChatField> list2, List<? extends Participant> list3, ConversationEntry conversationEntry3, Long l3, TermsAndConditions termsAndConditions, int i, List<? extends Modality> list4, ModalityTransitionType modalityTransitionType, List<? extends Modality> list5) {
        Intrinsics.checkNotNullParameter(uuid, "identifier");
        Intrinsics.checkNotNullParameter(str, "developerName");
        Intrinsics.checkNotNullParameter(list, "participants");
        Intrinsics.checkNotNullParameter(list3, "activeParticipants");
        Intrinsics.checkNotNullParameter(list4, "activeModalities");
        Intrinsics.checkNotNullParameter(list5, "supportedModalities");
        this.identifier = uuid;
        this.developerName = str;
        this.participants = list;
        this.createdAt = l;
        this.endedAt = l2;
        this.inboundHighWatermarkEntry = conversationEntry;
        this.outboundHighWatermarkEntry = conversationEntry2;
        this.preChatFields = list2;
        this.activeParticipants = list3;
        this.lastActivity = conversationEntry3;
        this.preChatSubmissionTimestamp = l3;
        this.termsAndConditions = termsAndConditions;
        this.unreadMessageCount = i;
        this.activeModalities = list4;
        this.modalityTransitionType = modalityTransitionType;
        this.supportedModalities = list5;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ConversationEntry getLastActivity() {
        return this.lastActivity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getPreChatSubmissionTimestamp() {
        return this.preChatSubmissionTimestamp;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    public final List<Modality> component14() {
        return this.activeModalities;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final ModalityTransitionType getModalityTransitionType() {
        return this.modalityTransitionType;
    }

    public final List<Modality> component16() {
        return this.supportedModalities;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeveloperName() {
        return this.developerName;
    }

    public final List<CoreParticipant> component3() {
        return this.participants;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getEndedAt() {
        return this.endedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ConversationEntry getInboundHighWatermarkEntry() {
        return this.inboundHighWatermarkEntry;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ConversationEntry getOutboundHighWatermarkEntry() {
        return this.outboundHighWatermarkEntry;
    }

    public final List<PreChatField> component8() {
        return this.preChatFields;
    }

    public final List<Participant> component9() {
        return this.activeParticipants;
    }

    public final CoreConversation copy(UUID identifier, String developerName, List<CoreParticipant> participants, Long createdAt, Long endedAt, ConversationEntry inboundHighWatermarkEntry, ConversationEntry outboundHighWatermarkEntry, List<? extends PreChatField> preChatFields, List<? extends Participant> activeParticipants, ConversationEntry lastActivity, Long preChatSubmissionTimestamp, TermsAndConditions termsAndConditions, int unreadMessageCount, List<? extends Modality> activeModalities, ModalityTransitionType modalityTransitionType, List<? extends Modality> supportedModalities) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(developerName, "developerName");
        Intrinsics.checkNotNullParameter(participants, "participants");
        Intrinsics.checkNotNullParameter(activeParticipants, "activeParticipants");
        Intrinsics.checkNotNullParameter(activeModalities, "activeModalities");
        Intrinsics.checkNotNullParameter(supportedModalities, "supportedModalities");
        return new CoreConversation(identifier, developerName, participants, createdAt, endedAt, inboundHighWatermarkEntry, outboundHighWatermarkEntry, preChatFields, activeParticipants, lastActivity, preChatSubmissionTimestamp, termsAndConditions, unreadMessageCount, activeModalities, modalityTransitionType, supportedModalities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoreConversation)) {
            return false;
        }
        CoreConversation coreConversation = (CoreConversation) other;
        return Intrinsics.areEqual(this.identifier, coreConversation.identifier) && Intrinsics.areEqual(this.developerName, coreConversation.developerName) && Intrinsics.areEqual(this.participants, coreConversation.participants) && Intrinsics.areEqual(this.createdAt, coreConversation.createdAt) && Intrinsics.areEqual(this.endedAt, coreConversation.endedAt) && Intrinsics.areEqual(this.inboundHighWatermarkEntry, coreConversation.inboundHighWatermarkEntry) && Intrinsics.areEqual(this.outboundHighWatermarkEntry, coreConversation.outboundHighWatermarkEntry) && Intrinsics.areEqual(this.preChatFields, coreConversation.preChatFields) && Intrinsics.areEqual(this.activeParticipants, coreConversation.activeParticipants) && Intrinsics.areEqual(this.lastActivity, coreConversation.lastActivity) && Intrinsics.areEqual(this.preChatSubmissionTimestamp, coreConversation.preChatSubmissionTimestamp) && Intrinsics.areEqual(this.termsAndConditions, coreConversation.termsAndConditions) && this.unreadMessageCount == coreConversation.unreadMessageCount && Intrinsics.areEqual(this.activeModalities, coreConversation.activeModalities) && this.modalityTransitionType == coreConversation.modalityTransitionType && Intrinsics.areEqual(this.supportedModalities, coreConversation.supportedModalities);
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public List<Modality> getActiveModalities() {
        return this.activeModalities;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public List<Participant> getActiveParticipants() {
        return this.activeParticipants;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public Long getCreatedAt() {
        return this.createdAt;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public String getDeveloperName() {
        return this.developerName;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public Long getEndedAt() {
        return this.endedAt;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public UUID getIdentifier() {
        return this.identifier;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public ConversationEntry getInboundHighWatermarkEntry() {
        return this.inboundHighWatermarkEntry;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public ConversationEntry getLastActivity() {
        return this.lastActivity;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public ModalityTransitionType getModalityTransitionType() {
        return this.modalityTransitionType;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public ConversationEntry getOutboundHighWatermarkEntry() {
        return this.outboundHighWatermarkEntry;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public List<CoreParticipant> getParticipants() {
        return this.participants;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public List<PreChatField> getPreChatFields() {
        return this.preChatFields;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public Long getPreChatSubmissionTimestamp() {
        return this.preChatSubmissionTimestamp;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public /* bridge */ ConversationStatus getStatus() {
        return Conversation.DefaultImpls.getStatus(this);
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public List<Modality> getSupportedModalities() {
        return this.supportedModalities;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.Conversation
    public int getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    public int hashCode() {
        int iHashCode = ((((this.identifier.hashCode() * 31) + this.developerName.hashCode()) * 31) + this.participants.hashCode()) * 31;
        Long l = this.createdAt;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endedAt;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        ConversationEntry conversationEntry = this.inboundHighWatermarkEntry;
        int iHashCode4 = (iHashCode3 + (conversationEntry == null ? 0 : conversationEntry.hashCode())) * 31;
        ConversationEntry conversationEntry2 = this.outboundHighWatermarkEntry;
        int iHashCode5 = (iHashCode4 + (conversationEntry2 == null ? 0 : conversationEntry2.hashCode())) * 31;
        List<PreChatField> list = this.preChatFields;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.activeParticipants.hashCode()) * 31;
        ConversationEntry conversationEntry3 = this.lastActivity;
        int iHashCode7 = (iHashCode6 + (conversationEntry3 == null ? 0 : conversationEntry3.hashCode())) * 31;
        Long l3 = this.preChatSubmissionTimestamp;
        int iHashCode8 = (iHashCode7 + (l3 == null ? 0 : l3.hashCode())) * 31;
        TermsAndConditions termsAndConditions = this.termsAndConditions;
        int iHashCode9 = (((((iHashCode8 + (termsAndConditions == null ? 0 : termsAndConditions.hashCode())) * 31) + Integer.hashCode(this.unreadMessageCount)) * 31) + this.activeModalities.hashCode()) * 31;
        ModalityTransitionType modalityTransitionType = this.modalityTransitionType;
        return ((iHashCode9 + (modalityTransitionType != null ? modalityTransitionType.hashCode() : 0)) * 31) + this.supportedModalities.hashCode();
    }

    public String toString() {
        return "CoreConversation(identifier=" + this.identifier + ", developerName=" + this.developerName + ", participants=" + this.participants + ", createdAt=" + this.createdAt + ", endedAt=" + this.endedAt + ", inboundHighWatermarkEntry=" + this.inboundHighWatermarkEntry + ", outboundHighWatermarkEntry=" + this.outboundHighWatermarkEntry + ", preChatFields=" + this.preChatFields + ", activeParticipants=" + this.activeParticipants + ", lastActivity=" + this.lastActivity + ", preChatSubmissionTimestamp=" + this.preChatSubmissionTimestamp + ", termsAndConditions=" + this.termsAndConditions + ", unreadMessageCount=" + this.unreadMessageCount + ", activeModalities=" + this.activeModalities + ", modalityTransitionType=" + this.modalityTransitionType + ", supportedModalities=" + this.supportedModalities + ")";
    }

    public /* synthetic */ CoreConversation(UUID uuid, String str, List list, Long l, Long l2, ConversationEntry conversationEntry, ConversationEntry conversationEntry2, List list2, List list3, ConversationEntry conversationEntry3, Long l3, TermsAndConditions termsAndConditions, int i, List list4, ModalityTransitionType modalityTransitionType, List list5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, str, list, (i2 & 8) != 0 ? null : l, (i2 & 16) != 0 ? null : l2, (i2 & 32) != 0 ? null : conversationEntry, (i2 & 64) != 0 ? null : conversationEntry2, (i2 & 128) != 0 ? null : list2, (i2 & 256) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 512) != 0 ? null : conversationEntry3, (i2 & 1024) != 0 ? null : l3, (i2 & 2048) != 0 ? null : termsAndConditions, (i2 & 4096) != 0 ? 0 : i, (i2 & 8192) != 0 ? CollectionsKt.listOf(Modality.Messaging) : list4, (i2 & 16384) != 0 ? null : modalityTransitionType, (i2 & 32768) != 0 ? CollectionsKt.listOf(Modality.Messaging) : list5);
    }
}
