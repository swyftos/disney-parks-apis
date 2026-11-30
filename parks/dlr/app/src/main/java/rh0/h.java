package rh0;

import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "Lrh0/c;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;)Lrh0/c;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseConversation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseConversation.kt\ncom/salesforce/android/smi/database/room/model/DatabaseConversationKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1563#2:83\n1634#2,3:84\n1563#2:87\n1634#2,3:88\n*S KotlinDebug\n*F\n+ 1 DatabaseConversation.kt\ncom/salesforce/android/smi/database/room/model/DatabaseConversationKt\n*L\n77#1:83\n77#1:84,3\n81#1:87\n81#1:88,3\n*E\n"})
public final class h {
    @NotNull
    public static final DatabaseConversation a(@NotNull Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        UUID identifier = conversation.getIdentifier();
        String developerName = conversation.getDeveloperName();
        Long createdAt = conversation.getCreatedAt();
        Long endedAt = conversation.getEndedAt();
        ConversationEntry inboundHighWatermarkEntry = conversation.getInboundHighWatermarkEntry();
        String entryId = inboundHighWatermarkEntry != null ? inboundHighWatermarkEntry.getEntryId() : null;
        ConversationEntry outboundHighWatermarkEntry = conversation.getOutboundHighWatermarkEntry();
        String entryId2 = outboundHighWatermarkEntry != null ? outboundHighWatermarkEntry.getEntryId() : null;
        ConversationEntry lastActivity = conversation.getLastActivity();
        long timestamp = lastActivity != null ? lastActivity.getTimestamp() : 0L;
        Long preChatSubmissionTimestamp = conversation.getPreChatSubmissionTimestamp();
        TermsAndConditions termsAndConditions = conversation.getTermsAndConditions();
        return new DatabaseConversation(identifier, developerName, createdAt, endedAt, entryId, entryId2, timestamp, preChatSubmissionTimestamp, termsAndConditions != null ? ei0.e.a(termsAndConditions) : null, conversation.getActiveModalities(), conversation.getModalityTransitionType());
    }
}
