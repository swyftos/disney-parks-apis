package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload;

import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = false)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "", "<init>", "(Ljava/lang/String;I)V", LSEventsConstantsKt.MESSAGE, "ParticipantChanged", "TypingIndicator", "TypingStartedIndicator", "TypingStoppedIndicator", "ProgressIndicator", "DeliveryAcknowledgement", "ReadAcknowledgement", "RoutingResult", "RoutingWorkResult", "StreamingToken", "MessageUpdated", "CloseConversation", "QueuePosition", "SessionStatusChanged", "SessionContext", "ConversationUpdated", "ModalityConnection", "UnknownEntry", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ConversationEntryType {
    Message,
    ParticipantChanged,
    TypingIndicator,
    TypingStartedIndicator,
    TypingStoppedIndicator,
    ProgressIndicator,
    DeliveryAcknowledgement,
    ReadAcknowledgement,
    RoutingResult,
    RoutingWorkResult,
    StreamingToken,
    MessageUpdated,
    CloseConversation,
    QueuePosition,
    SessionStatusChanged,
    SessionContext,
    ConversationUpdated,
    ModalityConnection,
    UnknownEntry;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<ConversationEntryType> getEntries() {
        return $ENTRIES;
    }
}
