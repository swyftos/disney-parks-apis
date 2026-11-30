package rh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingToken;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0018\u0010\t\u001a\u00020\u0006*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\r\u001a\u0004\u0018\u00010\n*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "", "isDirty", "Lrh0/d;", "c", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Z)Lrh0/d;", "", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Ljava/lang/String;", "transcriptedIdentifier", "", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Ljava/lang/Long;", "transcriptedTimestamp", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {
    private static final String a(ConversationEntry conversationEntry) {
        EntryPayload payload = conversationEntry.getPayload();
        EntryPayload.StreamingTokenPayload streamingTokenPayload = payload instanceof EntryPayload.StreamingTokenPayload ? (EntryPayload.StreamingTokenPayload) payload : null;
        StreamingToken streamingToken = streamingTokenPayload != null ? streamingTokenPayload.getStreamingToken() : null;
        if (streamingToken instanceof StreamingToken.MessageStreamingToken) {
            return ((StreamingToken.MessageStreamingToken) streamingToken).getTargetMessageIdentifier();
        }
        return streamingToken instanceof StreamingToken.StreamingTokenValidation ? ((StreamingToken.StreamingTokenValidation) streamingToken).getTargetMessageIdentifier() : conversationEntry.getIdentifier();
    }

    private static final Long b(ConversationEntry conversationEntry) {
        EntryPayload payload = conversationEntry.getPayload();
        if ((payload instanceof EntryPayload.StreamingTokenPayload ? (EntryPayload.StreamingTokenPayload) payload : null) != null) {
            return null;
        }
        CoreConversationEntry coreConversationEntry = conversationEntry instanceof CoreConversationEntry ? (CoreConversationEntry) conversationEntry : null;
        if (coreConversationEntry != null) {
            return coreConversationEntry.getTranscriptedTimestamp();
        }
        return null;
    }

    @NotNull
    public static final DatabaseConversationEntry c(@NotNull ConversationEntry conversationEntry, boolean z) {
        Intrinsics.checkNotNullParameter(conversationEntry, "<this>");
        String senderDisplayName = conversationEntry.getSenderDisplayName();
        UUID conversationId = conversationEntry.getConversationId();
        String strA = a(conversationEntry);
        ConversationEntryType entryType = conversationEntry.getEntryType();
        Long lB = b(conversationEntry);
        long timestamp = conversationEntry.getTimestamp();
        ConversationEntryStatus status = conversationEntry.getStatus();
        Modality modality = conversationEntry.getModality();
        NetworkError error = conversationEntry.getError();
        return new DatabaseConversationEntry(senderDisplayName, conversationId, strA, entryType, lB, timestamp, status, modality, error != null ? m.a(error) : null, null, z, 512, null);
    }
}
