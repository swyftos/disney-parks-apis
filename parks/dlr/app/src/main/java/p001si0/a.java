package p001si0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lsi0/a;", "", "", EADetailsManagerImpl.TYPE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Ping", "ConversationMessage", "ChoicesResponseMessage", "ConversationTypingStartedIndicator", "ConversationTypingStoppedIndicator", "ConversationTypingIndicator", "ConversationParticipantChanged", "ConversationDeliveryAcknowledgement", "ConversationReadAcknowledgement", "ConversationRoutingResult", "ConversationRoutingWorkResult", "ConversationProgressIndicator", "ConversationStreamingToken", "ConversationMessageUpdated", "ConversationCloseConversation", "ConversationQueuePosition", "ConversationSessionStatusChanged", "ConversationSessionContext", "ConversationUpdated", "ConversationModalityConnection", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum a {
    Ping("ping"),
    ConversationMessage("CONVERSATION_MESSAGE"),
    ChoicesResponseMessage("CHOICES_RESPONSE_MESSAGE"),
    ConversationTypingStartedIndicator("CONVERSATION_TYPING_STARTED_INDICATOR"),
    ConversationTypingStoppedIndicator("CONVERSATION_TYPING_STOPPED_INDICATOR"),
    ConversationTypingIndicator("CONVERSATION_TYPING_INDICATOR"),
    ConversationParticipantChanged("CONVERSATION_PARTICIPANT_CHANGED"),
    ConversationDeliveryAcknowledgement("CONVERSATION_DELIVERY_ACKNOWLEDGEMENT"),
    ConversationReadAcknowledgement("CONVERSATION_READ_ACKNOWLEDGEMENT"),
    ConversationRoutingResult("CONVERSATION_ROUTING_RESULT"),
    ConversationRoutingWorkResult("CONVERSATION_ROUTING_WORK_RESULT"),
    ConversationProgressIndicator("CONVERSATION_PROGRESS_INDICATOR"),
    ConversationStreamingToken("CONVERSATION_STREAMING_TOKEN"),
    ConversationMessageUpdated("CONVERSATION_MESSAGE_UPDATED"),
    ConversationCloseConversation("CONVERSATION_CLOSE_CONVERSATION"),
    ConversationQueuePosition("CONVERSATION_QUEUE_POSITION"),
    ConversationSessionStatusChanged("CONVERSATION_SESSION_STATUS_CHANGED"),
    ConversationSessionContext("CONVERSATION_SESSION_CONTEXT"),
    ConversationUpdated("CONVERSATION_CONVERSATION_UPDATED"),
    ConversationModalityConnection("CONVERSATION_MODALITY_CONNECTION");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String type;

    a(String str) {
        this.type = str;
    }

    @NotNull
    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
