package kj0;

import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingToken;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.EstimatedWaitTime;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mj0.DatabaseConversationUpdatedWithRelated;
import mj0.DatabaseEntriesWithRelated;
import mj0.DatabaseRoutingResult;
import mj0.DatabaseRoutingWorkResult;
import mj0.DatabaseSessionStatusChanged;
import nj0.DatabaseMessageWithRelated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0012\u001a\u00020\u0011*\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lkj0/f;", "Lkj0/i;", "conversation", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "d", "(Lkj0/f;Lkj0/i;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "", "outboundHighWatermark", "inboundHighWatermark", "c", "(Lkj0/f;Ljava/lang/Long;Ljava/lang/Long;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "a", "(Lkj0/f;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "Lkj0/d;", "", "isLocal", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "b", "(Lkj0/d;Ljava/lang/Long;Ljava/lang/Long;Z)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseConversationEntryWithRelated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseConversationEntryWithRelated.kt\ncom/salesforce/android/smi/database/room/model/DatabaseConversationEntryWithRelatedKt\n+ 2 DatabaseParticipant.kt\ncom/salesforce/android/smi/database/room/model/DatabaseParticipantKt\n*L\n1#1,195:1\n40#2,22:196\n*S KotlinDebug\n*F\n+ 1 DatabaseConversationEntryWithRelated.kt\ncom/salesforce/android/smi/database/room/model/DatabaseConversationEntryWithRelatedKt\n*L\n87#1:196,22\n*E\n"})
public final class g {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConversationEntryType.values().length];
            try {
                iArr[ConversationEntryType.MessageUpdated.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConversationEntryType.Message.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConversationEntryType.RoutingResult.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConversationEntryType.RoutingWorkResult.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConversationEntryType.SessionStatusChanged.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ConversationEntryType.ParticipantChanged.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ConversationEntryType.StreamingToken.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ConversationEntryType.ConversationUpdated.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ConversationEntryType.UnknownEntry.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final EntryPayload a(DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated) throws NoWhenBranchMatchedException {
        EntryPayload messagePayload;
        List listEmptyList;
        EntryPayload routingWorkResultPayload = null;
        switch (a.a[databaseConversationEntryWithRelated.getConversationEntry().getEntryType().ordinal()]) {
            case 1:
            case 2:
                DatabaseMessageWithRelated abstractMessage = databaseConversationEntryWithRelated.getAbstractMessage();
                if (abstractMessage != null) {
                    messagePayload = new EntryPayload.MessagePayload(databaseConversationEntryWithRelated.getConversationEntry().getEntryId(), nj0.d.e(abstractMessage, databaseConversationEntryWithRelated.getReply(), databaseConversationEntryWithRelated.getConversationEntry().getIdentifier()), abstractMessage.getBase().getMessageReason(), databaseConversationEntryWithRelated.getAbstractMessage().getBase().getIdentifier(), databaseConversationEntryWithRelated.getAbstractMessage().getBase().getWasRevised());
                    routingWorkResultPayload = messagePayload;
                }
                break;
            case 3:
                DatabaseRoutingResult routingResult = databaseConversationEntryWithRelated.getRoutingResult();
                if (routingResult != null) {
                    String id = routingResult.getId();
                    String recordId = routingResult.getRecordId();
                    RoutingFailureType failureType = routingResult.getFailureType();
                    RoutingType routingType = routingResult.getRoutingType();
                    String failureReason = routingResult.getFailureReason();
                    EstimatedWaitTime estimatedWaitTime = routingResult.getEstimatedWaitTime();
                    if (estimatedWaitTime == null) {
                        estimatedWaitTime = new EstimatedWaitTime(null, null, 3, null);
                    }
                    messagePayload = new EntryPayload.RoutingResultPayload(id, recordId, failureType, routingType, failureReason, estimatedWaitTime);
                    routingWorkResultPayload = messagePayload;
                }
                break;
            case 4:
                DatabaseRoutingWorkResult routingWorkResult = databaseConversationEntryWithRelated.getRoutingWorkResult();
                if (routingWorkResult != null) {
                    routingWorkResultPayload = new EntryPayload.RoutingWorkResultPayload(routingWorkResult.getId(), routingWorkResult.getWorkType());
                }
                break;
            case 5:
                DatabaseSessionStatusChanged sessionStatusChanged = databaseConversationEntryWithRelated.getSessionStatusChanged();
                if (sessionStatusChanged != null) {
                    messagePayload = new EntryPayload.SessionStatusChangedPayload(sessionStatusChanged.getId(), sessionStatusChanged.getSessionId(), sessionStatusChanged.getChannelAddressIdentifier(), sessionStatusChanged.getConversationId(), sessionStatusChanged.getSessionStatus(), sessionStatusChanged.getSessionStartTime(), sessionStatusChanged.getSessionStatusPrev(), sessionStatusChanged.getSessionEndTime(), sessionStatusChanged.getSessionEndedByRole());
                    routingWorkResultPayload = messagePayload;
                }
                break;
            case 6:
                String entryId = databaseConversationEntryWithRelated.getConversationEntry().getEntryId();
                List<DatabaseEntriesWithRelated> listD = databaseConversationEntryWithRelated.d();
                if (listD == null || (listEmptyList = mj0.g.d(listD, null, 1, null)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                messagePayload = new EntryPayload.ParticipantChangedPayload(entryId, listEmptyList, null, 4, null);
                routingWorkResultPayload = messagePayload;
                break;
            case 7:
                List<vj0.a> listE = databaseConversationEntryWithRelated.e();
                List<StreamingToken> listC = listE != null ? vj0.b.c(listE) : null;
                StreamingToken streamingToken = listC != null ? (StreamingToken) CollectionsKt.firstOrNull(listC) : null;
                if (streamingToken != null) {
                    routingWorkResultPayload = new EntryPayload.StreamingTokenPayload(databaseConversationEntryWithRelated.getConversationEntry().getEntryId(), streamingToken, listC);
                }
                break;
            case 8:
                DatabaseConversationUpdatedWithRelated conversationUpdated = databaseConversationEntryWithRelated.getConversationUpdated();
                if (conversationUpdated != null) {
                    routingWorkResultPayload = mj0.d.b(conversationUpdated);
                }
                break;
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                routingWorkResultPayload = new EntryPayload.UnknownEntryPayload(databaseConversationEntryWithRelated.getConversationEntry().getEntryId());
                break;
        }
        return routingWorkResultPayload == null ? new EntryPayload.UnknownEntryPayload(databaseConversationEntryWithRelated.getConversationEntry().getEntryId()) : routingWorkResultPayload;
    }

    private static final ConversationEntryStatus b(DatabaseConversationEntry databaseConversationEntry, Long l, Long l2, boolean z) {
        Long transcriptedTimestamp = databaseConversationEntry.getTranscriptedTimestamp();
        if (z && transcriptedTimestamp != null && l != null && transcriptedTimestamp.longValue() <= l.longValue()) {
            return ConversationEntryStatus.Read;
        }
        if (z || transcriptedTimestamp == null || l2 == null || transcriptedTimestamp.longValue() > l2.longValue()) {
            return (z && transcriptedTimestamp == null && databaseConversationEntry.getStatus() == ConversationEntryStatus.Sending && new Date().getTime() - databaseConversationEntry.getTimestamp() > 5000) ? ConversationEntryStatus.Error : databaseConversationEntry.getStatus();
        }
        return ConversationEntryStatus.Read;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final ConversationEntry c(@NotNull DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated, @Nullable Long l, @Nullable Long l2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(databaseConversationEntryWithRelated, "<this>");
        String senderDisplayName = databaseConversationEntryWithRelated.getConversationEntry().getSenderDisplayName();
        UUID conversationId = databaseConversationEntryWithRelated.getConversationEntry().getConversationId();
        DatabaseParticipant participant = new DatabaseParticipantWithRelated(databaseConversationEntryWithRelated.getSender()).getParticipant();
        CoreParticipant coreParticipant = new CoreParticipant(participant.getSubject(), participant.getIsLocal(), participant.getApp(), ParticipantRoleType.INSTANCE.enumValueOf(participant.getRole()), participant.getContext(), participant.getDisplayName(), null);
        EntryPayload entryPayloadA = a(databaseConversationEntryWithRelated);
        ConversationEntryType entryType = databaseConversationEntryWithRelated.getConversationEntry().getEntryType();
        String identifier = databaseConversationEntryWithRelated.getConversationEntry().getIdentifier();
        Long transcriptedTimestamp = databaseConversationEntryWithRelated.getConversationEntry().getTranscriptedTimestamp();
        long timestamp = databaseConversationEntryWithRelated.getConversationEntry().getTimestamp();
        ConversationEntryStatus conversationEntryStatusB = b(databaseConversationEntryWithRelated.getConversationEntry(), l, l2, databaseConversationEntryWithRelated.getSender().getIsLocal());
        DatabaseNetworkError error = databaseConversationEntryWithRelated.getConversationEntry().getError();
        return new CoreConversationEntry(senderDisplayName, conversationId, coreParticipant, entryPayloadA, entryType, identifier, transcriptedTimestamp, timestamp, conversationEntryStatusB, error != null ? m.b(error) : null, databaseConversationEntryWithRelated.getConversationEntry().getModality());
    }

    @NotNull
    public static final ConversationEntry d(@NotNull DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated, @NotNull DatabaseConversationWithRelated databaseConversationWithRelated) {
        DatabaseConversationEntry conversationEntry;
        DatabaseConversationEntry conversationEntry2;
        Intrinsics.checkNotNullParameter(databaseConversationEntryWithRelated, "<this>");
        Intrinsics.checkNotNullParameter(databaseConversationWithRelated, "conversation");
        DatabaseConversationEntryWithRelated outboundHighWatermarkEntry = databaseConversationWithRelated.getOutboundHighWatermarkEntry();
        Long lValueOf = null;
        Long lValueOf2 = (outboundHighWatermarkEntry == null || (conversationEntry2 = outboundHighWatermarkEntry.getConversationEntry()) == null) ? null : Long.valueOf(conversationEntry2.getTimestamp());
        DatabaseConversationEntryWithRelated inboundHighWatermarkEntry = databaseConversationWithRelated.getInboundHighWatermarkEntry();
        if (inboundHighWatermarkEntry != null && (conversationEntry = inboundHighWatermarkEntry.getConversationEntry()) != null) {
            lValueOf = Long.valueOf(conversationEntry.getTimestamp());
        }
        return c(databaseConversationEntryWithRelated, lValueOf2, lValueOf);
    }
}
