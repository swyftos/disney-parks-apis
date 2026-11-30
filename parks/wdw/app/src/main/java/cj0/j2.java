package cj0;

import android.net.Uri;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.MessageReason;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.SessionStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationClaim;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetailsType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedReferenceType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType.ExperienceTypeChoicesResponse;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputValue;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.Value;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResultType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityTransitionType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenValidationResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.EstimatedWaitTime;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingWorkType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatLabels;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kj0.DatabaseConversation;
import kj0.DatabaseConversationEntry;
import kj0.DatabaseConversationEntryWithRelated;
import kj0.DatabaseConversationWithRelated;
import kj0.DatabaseNetworkError;
import kj0.DatabaseParticipant;
import kj0.DatabaseParticipantWithRelated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import mj0.DatabaseConversationUpdateOperation;
import mj0.DatabaseConversationUpdated;
import mj0.DatabaseConversationUpdatedWithRelated;
import mj0.DatabaseEntriesWithRelated;
import mj0.DatabaseParticipantMenuWithRelated;
import mj0.DatabaseRoutingResult;
import mj0.DatabaseRoutingWorkResult;
import mj0.DatabaseSessionStatusChanged;
import mj0.DatabaseUnknownEntry;
import nj0.DatabaseCancelAction;
import nj0.DatabaseMessageWithRelated;
import oj0.DatabaseAttachment;
import oj0.DatabaseCarouselWithRelated;
import oj0.DatabaseItemWithInteractions;
import oj0.DatabaseItemWithInteractionsWithRelated;
import oj0.DatabaseOptionItem;
import oj0.DatabaseRichLink;
import oj0.DatabaseWebView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pj0.DatabaseCitation;
import pj0.DatabaseCitationWithRelated;
import pj0.DatabaseCitedDetails;
import pj0.DatabaseCitedDetailsWithRelated;
import pj0.DatabaseCitedInlineMetadata;
import pj0.DatabaseCitedReference;
import qj0.DatabaseErrorDetail;
import qj0.DatabaseErrorMessage;
import qj0.DatabaseErrorMessageWithRelated;
import rj0.DatabaseExperienceType;
import rj0.DatabaseExperienceTypeChoices;
import rj0.DatabaseExperienceTypeResponse;
import sj0.DatabaseFormInputsWithRelated;
import sj0.DatabaseSingleInputSectionWithRelated;
import uj0.DatabaseAttachmentUploadResult;
import wj0.ConversationInboundHighWatermarkUpdate;
import wj0.ConversationOutboundHighWatermarkUpdate;
import xj0.DatabasePreChatField;
import xj0.DatabasePreChatFieldWithRelated;
import xj0.DatabaseTermsAndConditions;
import yj0.DatabaseChoiceListValue;
import zj0.DatabaseActiveParticipant;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 ÿ\u00012\u00020\u0001:\u0002ù\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0016\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001e\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000f0\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0014J-\u0010 \u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\rH\u0002¢\u0006\u0004\b \u0010\u0014J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#J-\u0010%\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010$0\rH\u0002¢\u0006\u0004\b%\u0010\u0014J1\u0010'\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u000f0\rH\u0002¢\u0006\u0004\b'\u0010\u0014J1\u0010(\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u000f0\rH\u0002¢\u0006\u0004\b(\u0010\u0014J+\u0010*\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u000f0)H\u0002¢\u0006\u0004\b*\u0010+J1\u0010-\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u000f0\rH\u0002¢\u0006\u0004\b-\u0010\u0014J1\u0010.\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u000f0\rH\u0002¢\u0006\u0004\b.\u0010\u0014J-\u00100\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010/0\rH\u0002¢\u0006\u0004\b0\u0010\u0014J-\u00102\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u0001010\rH\u0002¢\u0006\u0004\b2\u0010\u0014J-\u00104\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u0001030\rH\u0002¢\u0006\u0004\b4\u0010\u0014J+\u00105\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u000f0)H\u0002¢\u0006\u0004\b5\u0010+J\u0017\u00107\u001a\u0002062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u00108J'\u0010:\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001090)H\u0002¢\u0006\u0004\b:\u0010+J'\u0010<\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0)H\u0002¢\u0006\u0004\b<\u0010+J\u0017\u0010>\u001a\u00020=2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020@2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020C2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bD\u0010EJ'\u0010G\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0)H\u0002¢\u0006\u0004\bG\u0010+J\u0017\u0010I\u001a\u00020H2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bI\u0010JJ1\u0010L\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0\u000f0\rH\u0002¢\u0006\u0004\bL\u0010\u0014J\u0017\u0010N\u001a\u00020M2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bN\u0010OJ-\u0010Q\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010P0\rH\u0002¢\u0006\u0004\bQ\u0010\u0014J+\u0010R\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u000f0)H\u0002¢\u0006\u0004\bR\u0010+J\u0017\u0010T\u001a\u00020S2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020V2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bW\u0010XJ1\u0010Z\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0\u000f0\rH\u0002¢\u0006\u0004\bZ\u0010\u0014J1\u0010\\\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u000f0\rH\u0002¢\u0006\u0004\b\\\u0010\u0014J\u0017\u0010^\u001a\u00020]2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b^\u0010_J1\u0010a\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0\u000f0\rH\u0002¢\u0006\u0004\ba\u0010\u0014J\u0017\u0010c\u001a\u00020b2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bc\u0010dJ-\u0010f\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010e0\rH\u0002¢\u0006\u0004\bf\u0010\u0014J\u0017\u0010h\u001a\u00020g2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bh\u0010iJ'\u0010k\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0)H\u0002¢\u0006\u0004\bk\u0010+J+\u0010m\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020l0\u000f0)H\u0002¢\u0006\u0004\bm\u0010+J\u0017\u0010o\u001a\u00020n2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bo\u0010pJ'\u0010r\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010q0)H\u0002¢\u0006\u0004\br\u0010+J1\u0010t\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0\u000f0\rH\u0002¢\u0006\u0004\bt\u0010\u0014J-\u0010v\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010u0\rH\u0002¢\u0006\u0004\bv\u0010\u0014J-\u0010x\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010w0\rH\u0002¢\u0006\u0004\bx\u0010\u0014J1\u0010z\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020y0\u000f0\rH\u0002¢\u0006\u0004\bz\u0010\u0014J-\u0010|\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010{0\rH\u0002¢\u0006\u0004\b|\u0010\u0014J\u0017\u0010~\u001a\u00020}2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b~\u0010\u007fJ0\u0010\u0081\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010\rH\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u0014J0\u0010\u0083\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00010\rH\u0002¢\u0006\u0005\b\u0083\u0001\u0010\u0014J\u001b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001b\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J0\u0010\u008b\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010\rH\u0002¢\u0006\u0005\b\u008b\u0001\u0010\u0014J)\u0010\u008c\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0)H\u0002¢\u0006\u0005\b\u008c\u0001\u0010+J0\u0010\u008e\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u008d\u00010\rH\u0002¢\u0006\u0005\b\u008e\u0001\u0010\u0014J\u001b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J4\u0010\u0093\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0092\u00010\u000f0\rH\u0002¢\u0006\u0005\b\u0093\u0001\u0010\u0014J0\u0010\u0094\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010\rH\u0002¢\u0006\u0005\b\u0094\u0001\u0010\u0014J\u001b\u0010\u0096\u0001\u001a\u00030\u0095\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001b\u0010\u0099\u0001\u001a\u00030\u0098\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J0\u0010\u009c\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u009b\u00010\rH\u0002¢\u0006\u0005\b\u009c\u0001\u0010\u0014J\u001b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J0\u0010¡\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010 \u00010\rH\u0002¢\u0006\u0005\b¡\u0001\u0010\u0014J\u001b\u0010£\u0001\u001a\u00030¢\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J0\u0010¦\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010¥\u00010\rH\u0002¢\u0006\u0005\b¦\u0001\u0010\u0014J/\u0010§\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\rH\u0002¢\u0006\u0005\b§\u0001\u0010\u0014J\u001a\u0010¨\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001b\u0010«\u0001\u001a\u00030ª\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J4\u0010®\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u00ad\u00010\u000f0\rH\u0002¢\u0006\u0005\b®\u0001\u0010\u0014J0\u0010°\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010¯\u00010\rH\u0002¢\u0006\u0005\b°\u0001\u0010\u0014J\u001b\u0010²\u0001\u001a\u00030±\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J4\u0010µ\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030´\u00010\u000f0\rH\u0002¢\u0006\u0005\bµ\u0001\u0010\u0014J0\u0010·\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010¶\u00010\rH\u0002¢\u0006\u0005\b·\u0001\u0010\u0014J\u001b\u0010¹\u0001\u001a\u00030¸\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001b\u0010¼\u0001\u001a\u00030»\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J0\u0010¿\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0015\u0010\u0011\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010¾\u00010\rH\u0002¢\u0006\u0005\b¿\u0001\u0010\u0014J4\u0010Á\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030À\u00010\u000f0\rH\u0002¢\u0006\u0005\bÁ\u0001\u0010\u0014J*\u0010Â\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u000f\u0010\u0011\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¾\u00010)H\u0002¢\u0006\u0005\bÂ\u0001\u0010+J4\u0010Ã\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¾\u00010\u000f0\rH\u0002¢\u0006\u0005\bÃ\u0001\u0010\u0014J4\u0010Ä\u0001\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¾\u00010\u000f0\rH\u0002¢\u0006\u0005\bÄ\u0001\u0010\u0014J\u001e\u0010È\u0001\u001a\u00030Ç\u00012\b\u0010Æ\u0001\u001a\u00030Å\u0001H\u0096@¢\u0006\u0006\bÈ\u0001\u0010É\u0001J,\u0010Ë\u0001\u001a\n\u0012\u0005\u0012\u00030Ç\u00010Ê\u00012\u000f\u0010Æ\u0001\u001a\n\u0012\u0005\u0012\u00030Å\u00010Ê\u0001H\u0096@¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u001e\u0010Î\u0001\u001a\u00030Í\u00012\b\u0010Æ\u0001\u001a\u00030Å\u0001H\u0096@¢\u0006\u0006\bÎ\u0001\u0010É\u0001J\u001e\u0010Ñ\u0001\u001a\u00030Í\u00012\b\u0010Ð\u0001\u001a\u00030Ï\u0001H\u0096@¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u001e\u0010Õ\u0001\u001a\u00030Í\u00012\b\u0010Ô\u0001\u001a\u00030Ó\u0001H\u0096@¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J \u0010Ú\u0001\u001a\u0005\u0018\u00010Ù\u00012\b\u0010Ø\u0001\u001a\u00030×\u0001H\u0096@¢\u0006\u0006\bÚ\u0001\u0010Û\u0001JO\u0010á\u0001\u001a\n\u0012\u0005\u0012\u00030Ù\u00010Ê\u00012\b\u0010Ü\u0001\u001a\u00030Í\u00012\n\u0010Ø\u0001\u001a\u0005\u0018\u00010×\u00012\b\u0010Ý\u0001\u001a\u00030Ç\u00012\b\u0010ß\u0001\u001a\u00030Þ\u00012\b\u0010à\u0001\u001a\u00030Þ\u0001H\u0096@¢\u0006\u0006\bá\u0001\u0010â\u0001JU\u0010ä\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ù\u00010Ê\u00010ã\u00012\b\u0010Ü\u0001\u001a\u00030Í\u00012\n\u0010Ø\u0001\u001a\u0005\u0018\u00010×\u00012\b\u0010Ý\u0001\u001a\u00030Ç\u00012\b\u0010ß\u0001\u001a\u00030Þ\u00012\b\u0010à\u0001\u001a\u00030Þ\u0001H\u0016¢\u0006\u0006\bä\u0001\u0010å\u0001J(\u0010ç\u0001\u001a\u00030Í\u00012\b\u0010Ø\u0001\u001a\u00030×\u00012\b\u0010æ\u0001\u001a\u00030Ç\u0001H\u0096@¢\u0006\u0006\bç\u0001\u0010è\u0001J(\u0010ê\u0001\u001a\u00030Í\u00012\b\u0010Ø\u0001\u001a\u00030×\u00012\b\u0010é\u0001\u001a\u00030Ç\u0001H\u0096@¢\u0006\u0006\bê\u0001\u0010è\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u001f\u0010ð\u0001\u001a\n\u0012\u0005\u0012\u00030Å\u00010í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0018\u0010ô\u0001\u001a\u00030ñ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001f\u0010ø\u0001\u001a\n\u0012\u0005\u0012\u00030Å\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u001f\u0010ú\u0001\u001a\n\u0012\u0005\u0012\u00030Å\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010÷\u0001R\u001f\u0010ü\u0001\u001a\n\u0012\u0005\u0012\u00030Ï\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010÷\u0001R\u001f\u0010þ\u0001\u001a\n\u0012\u0005\u0012\u00030Ó\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010÷\u0001¨\u0006\u0080\u0002"}, d2 = {"Lcj0/j2;", "Lcj0/y;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "_value", "", "P0", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;)Ljava/lang/String;", "Lq9/b;", "_connection", "Landroidx/collection/a;", "Lm9/a;", "", "Lkj0/q;", "_map", "", "z2", "(Lq9/b;Landroidx/collection/a;)V", "Lyj0/a;", "p1", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "U0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "T0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "Lxj0/c;", "H2", "Lkj0/o;", "x2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "C0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "Loj0/a;", "h1", "Loj0/i;", "n2", "p2", "Landroidx/collection/b0;", "r2", "(Lq9/b;Landroidx/collection/b0;)V", "Loj0/h;", "h2", "j1", "Loj0/e;", "n1", "Loj0/k;", "L2", "Loj0/m;", "d3", "t2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "M0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "Lsj0/d$b$a;", "R2", "Lsj0/d$a;", "L1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "c1", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "b1", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "d1", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "Lsj0/d$c;", "Z2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;", "Y0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;", "Lsj0/k;", "V2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "K0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "Lsj0/c;", "b2", "v2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "N0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "e1", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "Lsj0/h;", "f2", "Ltj0/f;", "J2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormError$ErrorType;", "I0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormError$ErrorType;", "Ltj0/a;", "Z1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "L0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "Ltj0/e;", "d2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReferenceType;", "E0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReferenceType;", "Lpj0/i;", "x1", "Lpj0/g;", "v1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetailsType;", "D0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetailsType;", "Lpj0/f;", "t1", "Lpj0/c;", "r1", "Lrj0/a;", "T1", "Lrj0/b;", "V1", "Lqj0/a;", "P1", "Lqj0/e;", "R1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "J0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "Lrj0/e;", "X1", "Lnj0/a;", "l1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "F0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "O0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "Lnj0/e;", "j2", "B2", "Lmj0/k;", "F2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "S0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "Lmj0/h;", "N1", "l2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "V0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "W0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "Lmj0/l;", "N2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingWorkType;", "X0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingWorkType;", "Lmj0/n;", "P2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "Z0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "Lmj0/p;", "T2", "D2", "Q0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "H0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "Lmj0/a;", "H1", "Lmj0/e;", "J1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenType;", "a1", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenType;", "Lvj0/a;", "X2", "Lmj0/r;", "b3", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "G0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "R0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "Lkj0/f;", "z1", "Lzj0/a;", "f1", "B1", "D1", "F1", "Lkj0/c;", "obj", "", "h3", "(Lkj0/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "n3", "Lwj0/b;", "conversationInboundHighWatermarkUpdate", "q", "(Lwj0/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwj0/c;", "conversationOutboundHighWatermarkUpdate", "r", "(Lwj0/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/UUID;", "conversationId", "Lkj0/i;", "j", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "limit", "timestamp", "", "orderByActivityDescending", "isOlderThanTimestamp", "k", "(ILjava/util/UUID;JZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpo0/i;", "m", "(ILjava/util/UUID;JZZ)Lpo0/i;", "lastActivityTimestamp", "p", "(Ljava/util/UUID;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endedAt", "o", "b", "Landroidx/room/f0;", "Landroidx/room/j;", "c", "Landroidx/room/j;", "__insertAdapterOfDatabaseConversation", "Lbj0/f$a$a;", "d", "Lbj0/f$a$a;", "__modalityTypeConverter", "Landroidx/room/h;", "e", "Landroidx/room/h;", "__deleteAdapterOfDatabaseConversation", "f", "__updateAdapterOfDatabaseConversation", "g", "__updateAdapterOfConversationInboundHighWatermarkUpdateAsDatabaseConversation", "h", "__updateAdapterOfConversationOutboundHighWatermarkUpdateAsDatabaseConversation", "i", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/ConversationDao_Impl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,6656:1\n1#2:6657\n*E\n"})
public final class j2 extends y {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseConversation> __insertAdapterOfDatabaseConversation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final bj0.f.Companion.C0011a __modalityTypeConverter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseConversation> __deleteAdapterOfDatabaseConversation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseConversation> __updateAdapterOfDatabaseConversation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<ConversationInboundHighWatermarkUpdate> __updateAdapterOfConversationInboundHighWatermarkUpdateAsDatabaseConversation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<ConversationOutboundHighWatermarkUpdate> __updateAdapterOfConversationOutboundHighWatermarkUpdateAsDatabaseConversation;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"cj0/j2$a", "Landroidx/room/j;", "Lkj0/c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lkj0/c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConversationDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/ConversationDao_Impl$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,6656:1\n1#2:6657\n*E\n"})
    public static final class a extends androidx.room.j<DatabaseConversation> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseConversation entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.g(1, m9.v.b(entity.getIdentifier()));
            statement.R0(2, entity.getDeveloperName());
            Long createdAt = entity.getCreatedAt();
            if (createdAt == null) {
                statement.h(3);
            } else {
                statement.f(3, createdAt.longValue());
            }
            Long endedAt = entity.getEndedAt();
            if (endedAt == null) {
                statement.h(4);
            } else {
                statement.f(4, endedAt.longValue());
            }
            String inboundHighWatermarkEntryId = entity.getInboundHighWatermarkEntryId();
            if (inboundHighWatermarkEntryId == null) {
                statement.h(5);
            } else {
                statement.R0(5, inboundHighWatermarkEntryId);
            }
            String outboundHighWatermarkEntryId = entity.getOutboundHighWatermarkEntryId();
            if (outboundHighWatermarkEntryId == null) {
                statement.h(6);
            } else {
                statement.R0(6, outboundHighWatermarkEntryId);
            }
            statement.f(7, entity.getLastActivityTimestamp());
            Long preChatSubmissionTimestamp = entity.getPreChatSubmissionTimestamp();
            if (preChatSubmissionTimestamp == null) {
                statement.h(8);
            } else {
                statement.f(8, preChatSubmissionTimestamp.longValue());
            }
            String strB = j2.this.__modalityTypeConverter.b(entity.a());
            if (strB == null) {
                statement.h(9);
            } else {
                statement.R0(9, strB);
            }
            ModalityTransitionType modalityTransitionType = entity.getModalityTransitionType();
            if (modalityTransitionType == null) {
                statement.h(10);
            } else {
                statement.R0(10, j2.this.P0(modalityTransitionType));
            }
            DatabaseTermsAndConditions termsAndConditions = entity.getTermsAndConditions();
            if (termsAndConditions == null) {
                statement.h(11);
                statement.h(12);
                statement.h(13);
                statement.h(14);
                statement.h(15);
                return;
            }
            statement.f(11, termsAndConditions.getIsTermsAndConditionsEnabled() ? 1L : 0L);
            Boolean isTermsAndConditionsRequired = termsAndConditions.getIsTermsAndConditionsRequired();
            Integer numValueOf = isTermsAndConditionsRequired != null ? Integer.valueOf(isTermsAndConditionsRequired.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.h(12);
            } else {
                statement.f(12, numValueOf.intValue());
            }
            String label = termsAndConditions.getLabel();
            if (label == null) {
                statement.h(13);
            } else {
                statement.R0(13, label);
            }
            statement.f(14, termsAndConditions.getIsChecked() ? 1L : 0L);
            statement.R0(15, bj0.e.a(termsAndConditions.getErrorType()));
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseConversation` (`identifier`,`developerName`,`createdAt`,`endedAt`,`inboundHighWatermarkEntryId`,`outboundHighWatermarkEntryId`,`lastActivityTimestamp`,`preChatSubmissionTimestamp`,`activeModalities`,`modalityTransitionType`,`isTermsAndConditionsEnabled`,`isTermsAndConditionsRequired`,`label`,`isChecked`,`errorType`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"cj0/j2$b", "Landroidx/room/h;", "Lkj0/c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lkj0/c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseConversation> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseConversation entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.g(1, m9.v.b(entity.getIdentifier()));
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseConversation` WHERE `identifier` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"cj0/j2$c", "Landroidx/room/h;", "Lkj0/c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lkj0/c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConversationDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/ConversationDao_Impl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,6656:1\n1#2:6657\n*E\n"})
    public static final class c extends androidx.room.h<DatabaseConversation> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseConversation entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.g(1, m9.v.b(entity.getIdentifier()));
            statement.R0(2, entity.getDeveloperName());
            Long createdAt = entity.getCreatedAt();
            if (createdAt == null) {
                statement.h(3);
            } else {
                statement.f(3, createdAt.longValue());
            }
            Long endedAt = entity.getEndedAt();
            if (endedAt == null) {
                statement.h(4);
            } else {
                statement.f(4, endedAt.longValue());
            }
            String inboundHighWatermarkEntryId = entity.getInboundHighWatermarkEntryId();
            if (inboundHighWatermarkEntryId == null) {
                statement.h(5);
            } else {
                statement.R0(5, inboundHighWatermarkEntryId);
            }
            String outboundHighWatermarkEntryId = entity.getOutboundHighWatermarkEntryId();
            if (outboundHighWatermarkEntryId == null) {
                statement.h(6);
            } else {
                statement.R0(6, outboundHighWatermarkEntryId);
            }
            statement.f(7, entity.getLastActivityTimestamp());
            Long preChatSubmissionTimestamp = entity.getPreChatSubmissionTimestamp();
            if (preChatSubmissionTimestamp == null) {
                statement.h(8);
            } else {
                statement.f(8, preChatSubmissionTimestamp.longValue());
            }
            String strB = j2.this.__modalityTypeConverter.b(entity.a());
            if (strB == null) {
                statement.h(9);
            } else {
                statement.R0(9, strB);
            }
            ModalityTransitionType modalityTransitionType = entity.getModalityTransitionType();
            if (modalityTransitionType == null) {
                statement.h(10);
            } else {
                statement.R0(10, j2.this.P0(modalityTransitionType));
            }
            DatabaseTermsAndConditions termsAndConditions = entity.getTermsAndConditions();
            if (termsAndConditions != null) {
                statement.f(11, termsAndConditions.getIsTermsAndConditionsEnabled() ? 1L : 0L);
                Boolean isTermsAndConditionsRequired = termsAndConditions.getIsTermsAndConditionsRequired();
                Integer numValueOf = isTermsAndConditionsRequired != null ? Integer.valueOf(isTermsAndConditionsRequired.booleanValue() ? 1 : 0) : null;
                if (numValueOf == null) {
                    statement.h(12);
                } else {
                    statement.f(12, numValueOf.intValue());
                }
                String label = termsAndConditions.getLabel();
                if (label == null) {
                    statement.h(13);
                } else {
                    statement.R0(13, label);
                }
                statement.f(14, termsAndConditions.getIsChecked() ? 1L : 0L);
                statement.R0(15, bj0.e.a(termsAndConditions.getErrorType()));
            } else {
                statement.h(11);
                statement.h(12);
                statement.h(13);
                statement.h(14);
                statement.h(15);
            }
            statement.g(16, m9.v.b(entity.getIdentifier()));
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseConversation` SET `identifier` = ?,`developerName` = ?,`createdAt` = ?,`endedAt` = ?,`inboundHighWatermarkEntryId` = ?,`outboundHighWatermarkEntryId` = ?,`lastActivityTimestamp` = ?,`preChatSubmissionTimestamp` = ?,`activeModalities` = ?,`modalityTransitionType` = ?,`isTermsAndConditionsEnabled` = ?,`isTermsAndConditionsRequired` = ?,`label` = ?,`isChecked` = ?,`errorType` = ? WHERE `identifier` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"cj0/j2$d", "Landroidx/room/h;", "Lwj0/b;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lwj0/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends androidx.room.h<ConversationInboundHighWatermarkUpdate> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, ConversationInboundHighWatermarkUpdate entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.g(1, m9.v.b(entity.getIdentifier()));
            statement.R0(2, entity.getInboundHighWatermarkEntryId());
            statement.g(3, m9.v.b(entity.getIdentifier()));
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseConversation` SET `identifier` = ?,`inboundHighWatermarkEntryId` = ? WHERE `identifier` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"cj0/j2$e", "Landroidx/room/h;", "Lwj0/c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lwj0/c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e extends androidx.room.h<ConversationOutboundHighWatermarkUpdate> {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, ConversationOutboundHighWatermarkUpdate entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.g(1, m9.v.b(entity.getIdentifier()));
            statement.R0(2, entity.getOutboundHighWatermarkEntryId());
            statement.g(3, m9.v.b(entity.getIdentifier()));
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseConversation` SET `identifier` = ?,`outboundHighWatermarkEntryId` = ? WHERE `identifier` = ?";
        }
    }

    /* JADX INFO: renamed from: cj0.j2$f, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcj0/j2$f;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class g {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ModalityTransitionType.values().length];
            try {
                iArr[ModalityTransitionType.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModalityTransitionType.Standard.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModalityTransitionType.ModalityNotSupported.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ModalityTransitionType.TransitionFailed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public j2(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__modalityTypeConverter = new bj0.f.Companion.C0011a();
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseConversation = new a();
        this.__deleteAdapterOfDatabaseConversation = new b();
        this.__updateAdapterOfDatabaseConversation = new c();
        this.__updateAdapterOfConversationInboundHighWatermarkUpdateAsDatabaseConversation = new d();
        this.__updateAdapterOfConversationOutboundHighWatermarkUpdateAsDatabaseConversation = new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.z1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.z2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void B1(final q9.b _connection, androidx.collection.b0<DatabaseConversationEntryWithRelated> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.r0
                public final Object invoke(Object obj) {
                    return j2.C1(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`modality`,`entryId`,`isDirty`,`errorMessage`,`errorCode` FROM `DatabaseConversationEntry` WHERE `transcriptedTimestamp` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "transcriptedTimestamp");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.a<String, DatabaseParticipant> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar2 = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseEntriesWithRelated>> aVar3 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar4 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar5 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseRoutingResult> aVar6 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseRoutingWorkResult> aVar7 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseSessionStatusChanged> aVar8 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseConversationUpdatedWithRelated> aVar9 = new androidx.collection.a<>();
            androidx.collection.a<String, List<vj0.a>> aVar10 = new androidx.collection.a<>();
            String str = "getValue(...)";
            androidx.collection.a<String, DatabaseUnknownEntry> aVar11 = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                int i3 = iC;
                aVar.put(dVarC0.L1(8), (Object) null);
                aVar2.put(dVarC0.L1(8), (Object) null);
                String strL1 = dVarC0.L1(8);
                if (!aVar3.containsKey(strL1)) {
                    aVar3.put(strL1, new ArrayList());
                }
                aVar4.put(dVarC0.L1(8), (Object) null);
                aVar5.put(dVarC0.L1(2), (Object) null);
                aVar6.put(dVarC0.L1(8), (Object) null);
                aVar7.put(dVarC0.L1(8), (Object) null);
                aVar8.put(dVarC0.L1(8), (Object) null);
                aVar9.put(dVarC0.L1(8), (Object) null);
                String strL2 = dVarC0.L1(2);
                if (!aVar10.containsKey(strL2)) {
                    aVar10.put(strL2, new ArrayList());
                }
                aVar11.put(dVarC0.L1(8), (Object) null);
                iC = i3;
            }
            int i4 = iC;
            Long l = null;
            dVarC0.reset();
            this = this;
            this.x2(_connection, aVar);
            this.j2(_connection, aVar2);
            this.N1(_connection, aVar3);
            this.l2(_connection, aVar4);
            this.l2(_connection, aVar5);
            this.N2(_connection, aVar6);
            this.P2(_connection, aVar7);
            this.T2(_connection, aVar8);
            this.J1(_connection, aVar9);
            this.X2(_connection, aVar10);
            this.b3(_connection, aVar11);
            while (dVarC0.A0()) {
                int i5 = i4;
                Long lValueOf = dVarC0.isNull(i5) ? l : Long.valueOf(dVarC0.getLong(i5));
                if (lValueOf != null) {
                    androidx.collection.a<String, DatabaseUnknownEntry> aVar12 = aVar11;
                    if (_map.c(lValueOf.longValue())) {
                        String strL3 = dVarC0.L1(0);
                        UUID uuidA = m9.v.a(dVarC0.getBlob(1));
                        String strL4 = dVarC0.L1(2);
                        ConversationEntryType conversationEntryTypeG0 = this.G0(dVarC0.L1(3));
                        Long lValueOf2 = dVarC0.isNull(4) ? null : Long.valueOf(dVarC0.getLong(4));
                        long j = dVarC0.getLong(5);
                        ConversationEntryStatus conversationEntryStatusA = bj0.a.a((int) dVarC0.getLong(6));
                        Modality modalityR0 = dVarC0.isNull(7) ? null : this.R0(dVarC0.L1(7));
                        String strL5 = dVarC0.L1(8);
                        boolean z = ((int) dVarC0.getLong(9)) != 0;
                        DatabaseConversationEntry databaseConversationEntry = new DatabaseConversationEntry(strL3, uuidA, strL4, conversationEntryTypeG0, lValueOf2, j, conversationEntryStatusA, modalityR0, (dVarC0.isNull(10) && dVarC0.isNull(11)) ? null : new DatabaseNetworkError(dVarC0.isNull(10) ? null : dVarC0.L1(10), dVarC0.isNull(11) ? null : Integer.valueOf((int) dVarC0.getLong(11))), strL5, z);
                        DatabaseParticipant databaseParticipant = (DatabaseParticipant) aVar.get(dVarC0.L1(8));
                        if (databaseParticipant == null) {
                            throw new IllegalStateException("Relationship item 'sender' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'entryId' and entityColumn named 'subject'.");
                        }
                        DatabaseMessageWithRelated databaseMessageWithRelated = (DatabaseMessageWithRelated) aVar2.get(dVarC0.L1(8));
                        Object value = MapsKt.getValue(aVar3, dVarC0.L1(8));
                        String str2 = str;
                        Intrinsics.checkNotNullExpressionValue(value, str2);
                        DatabaseMessageWithRelated databaseMessageWithRelated2 = (DatabaseMessageWithRelated) aVar4.get(dVarC0.L1(8));
                        DatabaseMessageWithRelated databaseMessageWithRelated3 = (DatabaseMessageWithRelated) aVar5.get(dVarC0.L1(2));
                        DatabaseRoutingResult databaseRoutingResult = (DatabaseRoutingResult) aVar6.get(dVarC0.L1(8));
                        DatabaseRoutingWorkResult databaseRoutingWorkResult = (DatabaseRoutingWorkResult) aVar7.get(dVarC0.L1(8));
                        DatabaseSessionStatusChanged databaseSessionStatusChanged = (DatabaseSessionStatusChanged) aVar8.get(dVarC0.L1(8));
                        DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated = (DatabaseConversationUpdatedWithRelated) aVar9.get(dVarC0.L1(8));
                        Object value2 = MapsKt.getValue(aVar10, dVarC0.L1(2));
                        Intrinsics.checkNotNullExpressionValue(value2, str2);
                        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated = new DatabaseConversationEntryWithRelated(databaseConversationEntry, databaseParticipant, databaseMessageWithRelated, (List) value, databaseMessageWithRelated2, databaseMessageWithRelated3, databaseRoutingResult, databaseRoutingWorkResult, databaseSessionStatusChanged, databaseConversationUpdatedWithRelated, (List) value2, (DatabaseUnknownEntry) aVar12.get(dVarC0.L1(8)));
                        aVar12 = aVar12;
                        str = str2;
                        _map.h(lValueOf.longValue(), databaseConversationEntryWithRelated);
                    }
                    aVar11 = aVar12;
                    l = null;
                    i4 = i5;
                } else {
                    i4 = i5;
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void B2(final q9.b _connection, androidx.collection.b0<DatabaseParticipant> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.m1
                public final Object invoke(Object obj) {
                    return j2.C2(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseParticipant`.`subject` AS `subject`,`DatabaseParticipant`.`isLocal` AS `isLocal`,`DatabaseParticipant`.`app` AS `app`,`DatabaseParticipant`.`role` AS `role`,`DatabaseParticipant`.`context` AS `context`,`DatabaseParticipant`.`displayName` AS `displayName`,_junction.`unitId` FROM `DatabaseEntriesParticipantCrossRef` AS _junction INNER JOIN `DatabaseParticipant` ON (_junction.`subject` = `DatabaseParticipant`.`subject`) WHERE _junction.`unitId` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        while (dVarC0.A0()) {
            try {
                long j = dVarC0.getLong(6);
                if (_map.c(j)) {
                    _map.h(j, new DatabaseParticipant(dVarC0.L1(0), ((int) dVarC0.getLong(1)) != 0, dVarC0.isNull(2) ? null : dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3), dVarC0.isNull(4) ? null : dVarC0.L1(4), dVarC0.L1(5)));
                }
            } catch (Throwable th) {
                dVarC0.close();
                throw th;
            }
        }
        dVarC0.close();
    }

    private final AttachmentUploadResultType C0(String _value) {
        int iHashCode = _value.hashCode();
        if (iHashCode != -1197109684) {
            if (iHashCode != 1031290441) {
                if (iHashCode == 1797970072 && _value.equals("PendingAttachmentUploadResult")) {
                    return AttachmentUploadResultType.PendingAttachmentUploadResult;
                }
            } else if (_value.equals("ErrorAttachmentUploadResult")) {
                return AttachmentUploadResultType.ErrorAttachmentUploadResult;
            }
        } else if (_value.equals("CompletedAttachmentUploadResult")) {
            return AttachmentUploadResultType.CompletedAttachmentUploadResult;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C1(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.B1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C2(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.B2(bVar, b0Var);
        return Unit.INSTANCE;
    }

    private final CitedDetailsType D0(String _value) {
        if (Intrinsics.areEqual(_value, "InlineMetadata")) {
            return CitedDetailsType.InlineMetadata;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void D1(final q9.b _connection, androidx.collection.a<m9.a, List<DatabaseConversationEntryWithRelated>> _map) {
        String str;
        DatabaseNetworkError databaseNetworkError;
        String str2 = "getValue(...)";
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.u0
                public final Object invoke(Object obj) {
                    return j2.E1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseConversationEntry`.`senderDisplayName` AS `senderDisplayName`,`DatabaseConversationEntry`.`conversationId` AS `conversationId`,`DatabaseConversationEntry`.`identifier` AS `identifier`,`DatabaseConversationEntry`.`entryType` AS `entryType`,`DatabaseConversationEntry`.`transcriptedTimestamp` AS `transcriptedTimestamp`,`DatabaseConversationEntry`.`timestamp` AS `timestamp`,`DatabaseConversationEntry`.`status` AS `status`,`DatabaseConversationEntry`.`modality` AS `modality`,`DatabaseConversationEntry`.`entryId` AS `entryId`,`DatabaseConversationEntry`.`isDirty` AS `isDirty`,`DatabaseConversationEntry`.`errorMessage` AS `errorMessage`,`DatabaseConversationEntry`.`errorCode` AS `errorCode`,_junction.`conversationId` FROM `DatabaseActiveParticipant` AS _junction INNER JOIN `DatabaseConversationEntry` ON (_junction.`entryId` = `DatabaseConversationEntry`.`entryId`) WHERE _junction.`conversationId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.g(i, ((m9.a) it.next()).a);
            i++;
        }
        try {
            androidx.collection.a<String, DatabaseParticipant> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar2 = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseEntriesWithRelated>> aVar3 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar4 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar5 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseRoutingResult> aVar6 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseRoutingWorkResult> aVar7 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseSessionStatusChanged> aVar8 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseConversationUpdatedWithRelated> aVar9 = new androidx.collection.a<>();
            androidx.collection.a<String, List<vj0.a>> aVar10 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseUnknownEntry> aVar11 = new androidx.collection.a<>();
            while (true) {
                str = str2;
                if (!dVarC0.A0()) {
                    break;
                }
                aVar.put(dVarC0.L1(8), (Object) null);
                aVar2.put(dVarC0.L1(8), (Object) null);
                String strL1 = dVarC0.L1(8);
                if (!aVar3.containsKey(strL1)) {
                    aVar3.put(strL1, new ArrayList());
                }
                aVar4.put(dVarC0.L1(8), (Object) null);
                aVar5.put(dVarC0.L1(2), (Object) null);
                aVar6.put(dVarC0.L1(8), (Object) null);
                aVar7.put(dVarC0.L1(8), (Object) null);
                aVar8.put(dVarC0.L1(8), (Object) null);
                aVar9.put(dVarC0.L1(8), (Object) null);
                String strL2 = dVarC0.L1(2);
                if (!aVar10.containsKey(strL2)) {
                    aVar10.put(strL2, new ArrayList());
                }
                aVar11.put(dVarC0.L1(8), (Object) null);
                str2 = str;
            }
            dVarC0.reset();
            this = this;
            this.x2(_connection, aVar);
            this.j2(_connection, aVar2);
            this.N1(_connection, aVar3);
            this.l2(_connection, aVar4);
            this.l2(_connection, aVar5);
            this.N2(_connection, aVar6);
            this.P2(_connection, aVar7);
            this.T2(_connection, aVar8);
            this.J1(_connection, aVar9);
            this.X2(_connection, aVar10);
            this.b3(_connection, aVar11);
            while (dVarC0.A0()) {
                List list = (List) _map.get(new m9.a(dVarC0.getBlob(12)));
                if (list != null) {
                    String strL3 = dVarC0.L1(0);
                    UUID uuidA = m9.v.a(dVarC0.getBlob(1));
                    String strL4 = dVarC0.L1(2);
                    ConversationEntryType conversationEntryTypeG0 = this.G0(dVarC0.L1(3));
                    Long lValueOf = dVarC0.isNull(4) ? null : Long.valueOf(dVarC0.getLong(4));
                    long j = dVarC0.getLong(5);
                    ConversationEntryStatus conversationEntryStatusA = bj0.a.a((int) dVarC0.getLong(6));
                    Modality modalityR0 = dVarC0.isNull(7) ? null : this.R0(dVarC0.L1(7));
                    String strL5 = dVarC0.L1(8);
                    boolean z = ((int) dVarC0.getLong(9)) != 0;
                    if (dVarC0.isNull(10) && dVarC0.isNull(11)) {
                        list = list;
                        databaseNetworkError = null;
                    } else {
                        databaseNetworkError = new DatabaseNetworkError(dVarC0.isNull(10) ? null : dVarC0.L1(10), dVarC0.isNull(11) ? null : Integer.valueOf((int) dVarC0.getLong(11)));
                    }
                    DatabaseConversationEntry databaseConversationEntry = new DatabaseConversationEntry(strL3, uuidA, strL4, conversationEntryTypeG0, lValueOf, j, conversationEntryStatusA, modalityR0, databaseNetworkError, strL5, z);
                    DatabaseParticipant databaseParticipant = (DatabaseParticipant) aVar.get(dVarC0.L1(8));
                    if (databaseParticipant == null) {
                        throw new IllegalStateException("Relationship item 'sender' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'entryId' and entityColumn named 'subject'.");
                    }
                    DatabaseMessageWithRelated databaseMessageWithRelated = (DatabaseMessageWithRelated) aVar2.get(dVarC0.L1(8));
                    Object value = MapsKt.getValue(aVar3, dVarC0.L1(8));
                    String str3 = str;
                    Intrinsics.checkNotNullExpressionValue(value, str3);
                    DatabaseMessageWithRelated databaseMessageWithRelated2 = (DatabaseMessageWithRelated) aVar4.get(dVarC0.L1(8));
                    DatabaseMessageWithRelated databaseMessageWithRelated3 = (DatabaseMessageWithRelated) aVar5.get(dVarC0.L1(2));
                    DatabaseRoutingResult databaseRoutingResult = (DatabaseRoutingResult) aVar6.get(dVarC0.L1(8));
                    DatabaseRoutingWorkResult databaseRoutingWorkResult = (DatabaseRoutingWorkResult) aVar7.get(dVarC0.L1(8));
                    DatabaseSessionStatusChanged databaseSessionStatusChanged = (DatabaseSessionStatusChanged) aVar8.get(dVarC0.L1(8));
                    DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated = (DatabaseConversationUpdatedWithRelated) aVar9.get(dVarC0.L1(8));
                    Object value2 = MapsKt.getValue(aVar10, dVarC0.L1(2));
                    Intrinsics.checkNotNullExpressionValue(value2, str3);
                    list.add(new DatabaseConversationEntryWithRelated(databaseConversationEntry, databaseParticipant, databaseMessageWithRelated, (List) value, databaseMessageWithRelated2, databaseMessageWithRelated3, databaseRoutingResult, databaseRoutingWorkResult, databaseSessionStatusChanged, databaseConversationUpdatedWithRelated, (List) value2, (DatabaseUnknownEntry) aVar11.get(dVarC0.L1(8))));
                    str = str3;
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void D2(final q9.b _connection, androidx.collection.a<String, DatabaseParticipant> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.p1
                public final Object invoke(Object obj) {
                    return j2.E2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `subject`,`isLocal`,`app`,`role`,`context`,`displayName` FROM `DatabaseParticipant` WHERE `subject` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "subject");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseParticipant(dVarC0.L1(0), ((int) dVarC0.getLong(1)) != 0, dVarC0.isNull(2) ? null : dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3), dVarC0.isNull(4) ? null : dVarC0.L1(4), dVarC0.L1(5)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final CitedReferenceType E0(String _value) {
        if (Intrinsics.areEqual(_value, "Link")) {
            return CitedReferenceType.Link;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.D1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.D2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Message.ConversationEntryMessageType F0(String _value) {
        switch (_value.hashCode()) {
            case -1889191166:
                if (_value.equals("FormResponseMessage")) {
                    return Message.ConversationEntryMessageType.FormResponseMessage;
                }
                break;
            case -1479821099:
                if (_value.equals("ChoicesMessage")) {
                    return Message.ConversationEntryMessageType.ChoicesMessage;
                }
                break;
            case -1443295364:
                if (_value.equals("StaticContentMessage")) {
                    return Message.ConversationEntryMessageType.StaticContentMessage;
                }
                break;
            case 896821975:
                if (_value.equals("StreamingToken")) {
                    return Message.ConversationEntryMessageType.StreamingToken;
                }
                break;
            case 1777627988:
                if (_value.equals("ChoicesResponseMessage")) {
                    return Message.ConversationEntryMessageType.ChoicesResponseMessage;
                }
                break;
            case 2145259139:
                if (_value.equals("FormMessage")) {
                    return Message.ConversationEntryMessageType.FormMessage;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void F1(final q9.b _connection, androidx.collection.a<m9.a, List<DatabaseConversationEntryWithRelated>> _map) {
        String str;
        DatabaseNetworkError databaseNetworkError;
        String str2 = "getValue(...)";
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.t0
                public final Object invoke(Object obj) {
                    return j2.G1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseConversationEntry`.`senderDisplayName` AS `senderDisplayName`,`DatabaseConversationEntry`.`conversationId` AS `conversationId`,`DatabaseConversationEntry`.`identifier` AS `identifier`,`DatabaseConversationEntry`.`entryType` AS `entryType`,`DatabaseConversationEntry`.`transcriptedTimestamp` AS `transcriptedTimestamp`,`DatabaseConversationEntry`.`timestamp` AS `timestamp`,`DatabaseConversationEntry`.`status` AS `status`,`DatabaseConversationEntry`.`modality` AS `modality`,`DatabaseConversationEntry`.`entryId` AS `entryId`,`DatabaseConversationEntry`.`isDirty` AS `isDirty`,`DatabaseConversationEntry`.`errorMessage` AS `errorMessage`,`DatabaseConversationEntry`.`errorCode` AS `errorCode`,_junction.`conversationId` FROM `DatabaseUnreadMessageConversationEntries` AS _junction INNER JOIN `DatabaseConversationEntry` ON (_junction.`entryId` = `DatabaseConversationEntry`.`entryId`) WHERE _junction.`conversationId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.g(i, ((m9.a) it.next()).a);
            i++;
        }
        try {
            androidx.collection.a<String, DatabaseParticipant> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar2 = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseEntriesWithRelated>> aVar3 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar4 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar5 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseRoutingResult> aVar6 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseRoutingWorkResult> aVar7 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseSessionStatusChanged> aVar8 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseConversationUpdatedWithRelated> aVar9 = new androidx.collection.a<>();
            androidx.collection.a<String, List<vj0.a>> aVar10 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseUnknownEntry> aVar11 = new androidx.collection.a<>();
            while (true) {
                str = str2;
                if (!dVarC0.A0()) {
                    break;
                }
                aVar.put(dVarC0.L1(8), (Object) null);
                aVar2.put(dVarC0.L1(8), (Object) null);
                String strL1 = dVarC0.L1(8);
                if (!aVar3.containsKey(strL1)) {
                    aVar3.put(strL1, new ArrayList());
                }
                aVar4.put(dVarC0.L1(8), (Object) null);
                aVar5.put(dVarC0.L1(2), (Object) null);
                aVar6.put(dVarC0.L1(8), (Object) null);
                aVar7.put(dVarC0.L1(8), (Object) null);
                aVar8.put(dVarC0.L1(8), (Object) null);
                aVar9.put(dVarC0.L1(8), (Object) null);
                String strL2 = dVarC0.L1(2);
                if (!aVar10.containsKey(strL2)) {
                    aVar10.put(strL2, new ArrayList());
                }
                aVar11.put(dVarC0.L1(8), (Object) null);
                str2 = str;
            }
            dVarC0.reset();
            this = this;
            this.x2(_connection, aVar);
            this.j2(_connection, aVar2);
            this.N1(_connection, aVar3);
            this.l2(_connection, aVar4);
            this.l2(_connection, aVar5);
            this.N2(_connection, aVar6);
            this.P2(_connection, aVar7);
            this.T2(_connection, aVar8);
            this.J1(_connection, aVar9);
            this.X2(_connection, aVar10);
            this.b3(_connection, aVar11);
            while (dVarC0.A0()) {
                List list = (List) _map.get(new m9.a(dVarC0.getBlob(12)));
                if (list != null) {
                    String strL3 = dVarC0.L1(0);
                    UUID uuidA = m9.v.a(dVarC0.getBlob(1));
                    String strL4 = dVarC0.L1(2);
                    ConversationEntryType conversationEntryTypeG0 = this.G0(dVarC0.L1(3));
                    Long lValueOf = dVarC0.isNull(4) ? null : Long.valueOf(dVarC0.getLong(4));
                    long j = dVarC0.getLong(5);
                    ConversationEntryStatus conversationEntryStatusA = bj0.a.a((int) dVarC0.getLong(6));
                    Modality modalityR0 = dVarC0.isNull(7) ? null : this.R0(dVarC0.L1(7));
                    String strL5 = dVarC0.L1(8);
                    boolean z = ((int) dVarC0.getLong(9)) != 0;
                    if (dVarC0.isNull(10) && dVarC0.isNull(11)) {
                        list = list;
                        databaseNetworkError = null;
                    } else {
                        databaseNetworkError = new DatabaseNetworkError(dVarC0.isNull(10) ? null : dVarC0.L1(10), dVarC0.isNull(11) ? null : Integer.valueOf((int) dVarC0.getLong(11)));
                    }
                    DatabaseConversationEntry databaseConversationEntry = new DatabaseConversationEntry(strL3, uuidA, strL4, conversationEntryTypeG0, lValueOf, j, conversationEntryStatusA, modalityR0, databaseNetworkError, strL5, z);
                    DatabaseParticipant databaseParticipant = (DatabaseParticipant) aVar.get(dVarC0.L1(8));
                    if (databaseParticipant == null) {
                        throw new IllegalStateException("Relationship item 'sender' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'entryId' and entityColumn named 'subject'.");
                    }
                    DatabaseMessageWithRelated databaseMessageWithRelated = (DatabaseMessageWithRelated) aVar2.get(dVarC0.L1(8));
                    Object value = MapsKt.getValue(aVar3, dVarC0.L1(8));
                    String str3 = str;
                    Intrinsics.checkNotNullExpressionValue(value, str3);
                    DatabaseMessageWithRelated databaseMessageWithRelated2 = (DatabaseMessageWithRelated) aVar4.get(dVarC0.L1(8));
                    DatabaseMessageWithRelated databaseMessageWithRelated3 = (DatabaseMessageWithRelated) aVar5.get(dVarC0.L1(2));
                    DatabaseRoutingResult databaseRoutingResult = (DatabaseRoutingResult) aVar6.get(dVarC0.L1(8));
                    DatabaseRoutingWorkResult databaseRoutingWorkResult = (DatabaseRoutingWorkResult) aVar7.get(dVarC0.L1(8));
                    DatabaseSessionStatusChanged databaseSessionStatusChanged = (DatabaseSessionStatusChanged) aVar8.get(dVarC0.L1(8));
                    DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated = (DatabaseConversationUpdatedWithRelated) aVar9.get(dVarC0.L1(8));
                    Object value2 = MapsKt.getValue(aVar10, dVarC0.L1(2));
                    Intrinsics.checkNotNullExpressionValue(value2, str3);
                    list.add(new DatabaseConversationEntryWithRelated(databaseConversationEntry, databaseParticipant, databaseMessageWithRelated, (List) value, databaseMessageWithRelated2, databaseMessageWithRelated3, databaseRoutingResult, databaseRoutingWorkResult, databaseSessionStatusChanged, databaseConversationUpdatedWithRelated, (List) value2, (DatabaseUnknownEntry) aVar11.get(dVarC0.L1(8))));
                    str = str3;
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void F2(final q9.b _connection, androidx.collection.a<String, DatabaseParticipantMenuWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.v1
                public final Object invoke(Object obj) {
                    return j2.G2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `entryId` FROM `DatabaseParticipantMenu` WHERE `entryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "entryId");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<String, List<DatabaseOptionItem>> aVar = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(0);
                if (!aVar.containsKey(strL1)) {
                    aVar.put(strL1, new ArrayList());
                }
            }
            dVarC0.reset();
            n2(_connection, aVar);
            while (dVarC0.A0()) {
                String strL2 = dVarC0.L1(iC);
                if (_map.containsKey(strL2)) {
                    mj0.i iVar = new mj0.i(dVarC0.L1(0));
                    Object value = MapsKt.getValue(aVar, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    _map.put(strL2, new DatabaseParticipantMenuWithRelated(iVar, (List) value));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ConversationEntryType G0(String _value) {
        switch (_value.hashCode()) {
            case -2061323073:
                if (_value.equals("ModalityConnection")) {
                    return ConversationEntryType.ModalityConnection;
                }
                break;
            case -1675388953:
                if (_value.equals(LSEventsConstantsKt.MESSAGE)) {
                    return ConversationEntryType.Message;
                }
                break;
            case -1433108926:
                if (_value.equals("ProgressIndicator")) {
                    return ConversationEntryType.ProgressIndicator;
                }
                break;
            case -1396839815:
                if (_value.equals("TypingStoppedIndicator")) {
                    return ConversationEntryType.TypingStoppedIndicator;
                }
                break;
            case -1275077992:
                if (_value.equals("ConversationUpdated")) {
                    return ConversationEntryType.ConversationUpdated;
                }
                break;
            case -1179132312:
                if (_value.equals("UnknownEntry")) {
                    return ConversationEntryType.UnknownEntry;
                }
                break;
            case -957147037:
                if (_value.equals("RoutingResult")) {
                    return ConversationEntryType.RoutingResult;
                }
                break;
            case -379355436:
                if (_value.equals("MessageUpdated")) {
                    return ConversationEntryType.MessageUpdated;
                }
                break;
            case 39721595:
                if (_value.equals("CloseConversation")) {
                    return ConversationEntryType.CloseConversation;
                }
                break;
            case 249406778:
                if (_value.equals("QueuePosition")) {
                    return ConversationEntryType.QueuePosition;
                }
                break;
            case 730912582:
                if (_value.equals("DeliveryAcknowledgement")) {
                    return ConversationEntryType.DeliveryAcknowledgement;
                }
                break;
            case 896821975:
                if (_value.equals("StreamingToken")) {
                    return ConversationEntryType.StreamingToken;
                }
                break;
            case 963050380:
                if (_value.equals("SessionStatusChanged")) {
                    return ConversationEntryType.SessionStatusChanged;
                }
                break;
            case 996857889:
                if (_value.equals("ParticipantChanged")) {
                    return ConversationEntryType.ParticipantChanged;
                }
                break;
            case 1233408356:
                if (_value.equals("ReadAcknowledgement")) {
                    return ConversationEntryType.ReadAcknowledgement;
                }
                break;
            case 1315538501:
                if (_value.equals("TypingStartedIndicator")) {
                    return ConversationEntryType.TypingStartedIndicator;
                }
                break;
            case 1339426360:
                if (_value.equals("TypingIndicator")) {
                    return ConversationEntryType.TypingIndicator;
                }
                break;
            case 1465575380:
                if (_value.equals("RoutingWorkResult")) {
                    return ConversationEntryType.RoutingWorkResult;
                }
                break;
            case 1721770585:
                if (_value.equals("SessionContext")) {
                    return ConversationEntryType.SessionContext;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.F1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.F2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final ConversationUpdateType H0(String _value) {
        if (Intrinsics.areEqual(_value, "ModalityUpdate")) {
            return ConversationUpdateType.ModalityUpdate;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void H1(final q9.b _connection, androidx.collection.a<String, List<DatabaseConversationUpdateOperation>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.a2
                public final Object invoke(Object obj) {
                    return j2.I1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `activeModalities`,`transitionType`,`updateType`,`parentEntryId`,`id` FROM `DatabaseConversationUpdateOperation` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    List<Modality> listA = this.__modalityTypeConverter.a(dVarC0.isNull(0) ? null : dVarC0.L1(0));
                    if (listA == null) {
                        throw new IllegalStateException("Expected NON-NULL 'kotlin.collections.List<com.salesforce.android.smi.network.`data`.domain.conversationEntry.entryPayload.message.component.modality.Modality>', but it was NULL.");
                    }
                    list.add(new DatabaseConversationUpdateOperation(listA, Q0(dVarC0.L1(1)), H0(dVarC0.L1(2)), dVarC0.L1(3), dVarC0.getLong(4)));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void H2(final q9.b _connection, androidx.collection.a<m9.a, List<DatabasePreChatFieldWithRelated>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.s0
                public final Object invoke(Object obj) {
                    return j2.I2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `name`,`order`,`type`,`required`,`maxLength`,`userInput`,`errorType`,`isHidden`,`conversationId`,`choiceListId`,`display` FROM `DatabasePreChatField` WHERE `conversationId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            dVarC0.g(i2, ((m9.a) it.next()).a);
            i2++;
        }
        try {
            int iC = m9.o.c(dVarC0, "conversationId");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<m9.a, List<DatabaseChoiceListValue>> aVar = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                m9.a aVar2 = new m9.a(dVarC0.getBlob(8));
                if (!aVar.containsKey(aVar2)) {
                    aVar.put(aVar2, new ArrayList());
                }
            }
            dVarC0.reset();
            p1(_connection, aVar);
            while (dVarC0.A0()) {
                List list = (List) _map.get(new m9.a(dVarC0.getBlob(iC)));
                if (list != null) {
                    DatabasePreChatField databasePreChatField = new DatabasePreChatField(dVarC0.L1(0), (int) dVarC0.getLong(i), new PreChatLabels(dVarC0.L1(10)), U0(dVarC0.L1(2)), ((int) dVarC0.getLong(3)) != 0 ? i : 0, (int) dVarC0.getLong(4), dVarC0.L1(5), T0(dVarC0.L1(6)), ((int) dVarC0.getLong(7)) != 0, m9.v.a(dVarC0.getBlob(8)), dVarC0.isNull(9) ? null : dVarC0.L1(9));
                    Object value = MapsKt.getValue(aVar, new m9.a(dVarC0.getBlob(8)));
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    list.add(new DatabasePreChatFieldWithRelated(databasePreChatField, (List) value));
                    i = 1;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final FormError.ErrorType I0(String _value) {
        switch (_value.hashCode()) {
            case -1943616152:
                if (_value.equals("InternalServerError")) {
                    return FormError.ErrorType.InternalServerError;
                }
                break;
            case -38579044:
                if (_value.equals("InvalidFormResponse")) {
                    return FormError.ErrorType.InvalidFormResponse;
                }
                break;
            case 1389763358:
                if (_value.equals("ApiResultErrorCode")) {
                    return FormError.ErrorType.ApiResultErrorCode;
                }
                break;
            case 1988561818:
                if (_value.equals("FormRequestExpired")) {
                    return FormError.ErrorType.FormRequestExpired;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.H1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.H2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final ExperienceTypeChoicesResponse.ExperienceTypeResponseType J0(String _value) {
        if (Intrinsics.areEqual(_value, "ExperienceTypeChoicesResponseSelection")) {
            return ExperienceTypeChoicesResponse.ExperienceTypeResponseType.ExperienceTypeChoicesResponseSelection;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void J1(final q9.b _connection, androidx.collection.a<String, DatabaseConversationUpdatedWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.z0
                public final Object invoke(Object obj) {
                    return j2.K1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `entryId`,`updatedBy` FROM `DatabaseConversationUpdated` WHERE `entryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "entryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.a<String, DatabaseParticipant> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseConversationUpdateOperation>> aVar2 = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                aVar.put(dVarC0.L1(1), (Object) null);
                String strL1 = dVarC0.L1(0);
                if (!aVar2.containsKey(strL1)) {
                    aVar2.put(strL1, new ArrayList());
                }
            }
            dVarC0.reset();
            D2(_connection, aVar);
            H1(_connection, aVar2);
            while (dVarC0.A0()) {
                String strL2 = dVarC0.L1(iC);
                if (_map.containsKey(strL2)) {
                    DatabaseConversationUpdated databaseConversationUpdated = new DatabaseConversationUpdated(dVarC0.L1(0), dVarC0.L1(1));
                    DatabaseParticipant databaseParticipant = (DatabaseParticipant) aVar.get(dVarC0.L1(1));
                    if (databaseParticipant == null) {
                        throw new IllegalStateException("Relationship item 'updatedBy' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'updatedBy' and entityColumn named 'subject'.");
                    }
                    Object value = MapsKt.getValue(aVar2, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    _map.put(strL2, new DatabaseConversationUpdatedWithRelated(databaseConversationUpdated, databaseParticipant, (List) value));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void J2(final q9.b _connection, androidx.collection.a<String, List<tj0.f>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.f2
                public final Object invoke(Object obj) {
                    return j2.K2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`recordReferenceId`,`isCreated`,`resultMessage` FROM `DatabaseRecordResult` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    list.add(new tj0.f(dVarC0.L1(0), dVarC0.L1(1), ((int) dVarC0.getLong(2)) != 0, dVarC0.isNull(3) ? null : dVarC0.L1(3)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final FormFormat.FormFormatType K0(String _value) {
        if (Intrinsics.areEqual(_value, "Inputs")) {
            return FormFormat.FormFormatType.Inputs;
        }
        if (Intrinsics.areEqual(_value, "ExperienceType")) {
            return FormFormat.FormFormatType.ExperienceType;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.J1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.J2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final FormResult.FormResultType L0(String _value) {
        int iHashCode = _value.hashCode();
        if (iHashCode != -356787589) {
            if (iHashCode != -112455858) {
                if (iHashCode == 433279169 && _value.equals("FormErrorResult")) {
                    return FormResult.FormResultType.FormErrorResult;
                }
            } else if (_value.equals("FormInputsResponse")) {
                return FormResult.FormResultType.FormInputsResponse;
            }
        } else if (_value.equals("FormRecordsResult")) {
            return FormResult.FormResultType.FormRecordsResult;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void L1(final q9.b _connection, androidx.collection.b0<sj0.d.a> _map) {
        if (_map.f()) {
            return;
        }
        int i = 0;
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.c0
                public final Object invoke(Object obj) {
                    return j2.M1(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentSectionId`,`id`,`label`,`hintText`,`required`,`dateFormat`,`startDate`,`minimumDate`,`maximumDate`,`inputType` FROM `DatabaseDatePickerInput` WHERE `parentSectionId` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i2 = 1;
        int i3 = 1;
        for (int i4 = 0; i4 < iM; i4++) {
            dVarC0.f(i3, _map.g(i4));
            i3++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentSectionId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                long j = dVarC0.getLong(iC);
                if (_map.c(j)) {
                    long j2 = dVarC0.getLong(i);
                    String strL1 = dVarC0.L1(i2);
                    String strL2 = dVarC0.L1(2);
                    String strL3 = dVarC0.isNull(3) ? null : dVarC0.L1(3);
                    Integer numValueOf = dVarC0.isNull(4) ? null : Integer.valueOf((int) dVarC0.getLong(4));
                    _map.h(j, new sj0.d.a(j2, strL1, strL2, strL3, numValueOf != null ? Boolean.valueOf(numValueOf.intValue() != 0) : null, dVarC0.isNull(5) ? null : dVarC0.L1(5), dVarC0.isNull(6) ? null : dVarC0.L1(6), dVarC0.isNull(7) ? null : dVarC0.L1(7), dVarC0.isNull(8) ? null : dVarC0.L1(8), M0(dVarC0.L1(9))));
                    i2 = 1;
                    i = 0;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void L2(final q9.b _connection, androidx.collection.a<String, DatabaseRichLink> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.q1
                public final Object invoke(Object obj) {
                    return j2.M2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `imageId`,`title`,`url`,`assetUrl`,`mimeType`,`description`,`name`,`parentEntryId` FROM `DatabaseRichLink` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseRichLink(dVarC0.L1(0), dVarC0.L1(1), dVarC0.L1(2), dVarC0.L1(3), dVarC0.L1(4), dVarC0.isNull(5) ? null : dVarC0.L1(5), dVarC0.L1(6), dVarC0.L1(7)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Input.InputType M0(String _value) {
        switch (_value.hashCode()) {
            case -1333199058:
                if (_value.equals("DatePickerInput")) {
                    return Input.InputType.DatePickerInput;
                }
                break;
            case -913867769:
                if (_value.equals("OptionPickerInput")) {
                    return Input.InputType.OptionPickerInput;
                }
                break;
            case 945911421:
                if (_value.equals("TextInput")) {
                    return Input.InputType.TextInput;
                }
                break;
            case 1862834190:
                if (_value.equals("SelectInput")) {
                    return Input.InputType.SelectInput;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M1(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.L1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.L2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final InputValue.InputValueType N0(String _value) {
        if (Intrinsics.areEqual(_value, "SingleInputValue")) {
            return InputValue.InputValueType.SingleInputValue;
        }
        if (Intrinsics.areEqual(_value, "SelectedOptionsInputValue")) {
            return InputValue.InputValueType.SelectedOptionsInputValue;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void N1(final q9.b _connection, androidx.collection.a<String, List<DatabaseEntriesWithRelated>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.k1
                public final Object invoke(Object obj) {
                    return j2.O1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `entryId`,`operation`,`displayName`,`supportedModalities`,`unitId` FROM `DatabaseEntries` WHERE `entryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "entryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.b0<DatabaseParticipant> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            androidx.collection.a<String, DatabaseParticipantMenuWithRelated> aVar = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                b0Var.h(dVarC0.getLong(4), (Object) null);
                aVar.put(dVarC0.L1(0), (Object) null);
            }
            dVarC0.reset();
            B2(_connection, b0Var);
            F2(_connection, aVar);
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    mj0.f fVar = new mj0.f(dVarC0.L1(0), S0(dVarC0.L1(1)), dVarC0.L1(2), this.__modalityTypeConverter.a(dVarC0.isNull(3) ? null : dVarC0.L1(3)), dVarC0.getLong(4));
                    DatabaseParticipant databaseParticipant = (DatabaseParticipant) b0Var.d(dVarC0.getLong(4));
                    if (databaseParticipant == null) {
                        throw new IllegalStateException("Relationship item 'participant' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'unitId' and entityColumn named 'subject'.");
                    }
                    list.add(new DatabaseEntriesWithRelated(fVar, databaseParticipant, (DatabaseParticipantMenuWithRelated) aVar.get(dVarC0.L1(0))));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void N2(final q9.b _connection, androidx.collection.a<String, DatabaseRoutingResult> _map) {
        Boolean boolValueOf;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 0;
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.b1
                public final Object invoke(Object obj) {
                    return j2.O2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`recordId`,`failureType`,`routingType`,`failureReason`,`parentEntryId`,`isEWTRequested`,`estimatedWaitTimeInSeconds` FROM `DatabaseRoutingResult` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        int i3 = 1;
        while (it.hasNext()) {
            dVarC0.R0(i3, (String) it.next());
            i3++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    String strL2 = dVarC0.L1(i);
                    String strL3 = dVarC0.L1(i2);
                    RoutingFailureType routingFailureTypeV0 = V0(dVarC0.L1(2));
                    RoutingType routingTypeW0 = W0(dVarC0.L1(3));
                    String strL4 = dVarC0.L1(4);
                    String strL5 = dVarC0.L1(5);
                    Integer numValueOf = null;
                    EstimatedWaitTime estimatedWaitTime = null;
                    if (!dVarC0.isNull(6) || !dVarC0.isNull(7)) {
                        Integer numValueOf2 = dVarC0.isNull(6) ? null : Integer.valueOf((int) dVarC0.getLong(6));
                        if (numValueOf2 != null) {
                            boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0 ? 1 : i);
                        } else {
                            boolValueOf = null;
                        }
                        if (!dVarC0.isNull(7)) {
                            numValueOf = Integer.valueOf((int) dVarC0.getLong(7));
                        }
                        estimatedWaitTime = new EstimatedWaitTime(boolValueOf, numValueOf);
                    }
                    _map.put(strL1, new DatabaseRoutingResult(strL2, strL3, routingFailureTypeV0, routingTypeW0, strL4, estimatedWaitTime, strL5));
                    i2 = 1;
                    i = 0;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final MessageReason O0(String _value) {
        if (Intrinsics.areEqual(_value, "AutomatedResponse")) {
            return MessageReason.AutomatedResponse;
        }
        if (Intrinsics.areEqual(_value, "Consent")) {
            return MessageReason.Consent;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.N1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.N2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String P0(ModalityTransitionType _value) throws NoWhenBranchMatchedException {
        int i = g.a[_value.ordinal()];
        if (i == 1) {
            return "Unknown";
        }
        if (i == 2) {
            return "Standard";
        }
        if (i == 3) {
            return "ModalityNotSupported";
        }
        if (i == 4) {
            return "TransitionFailed";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void P1(final q9.b _connection, androidx.collection.a<String, List<DatabaseErrorDetail>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.v0
                public final Object invoke(Object obj) {
                    return j2.Q1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentErrorMessageId`,`errorMessage`,`id` FROM `DatabaseErrorDetail` WHERE `parentErrorMessageId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentErrorMessageId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    list.add(new DatabaseErrorDetail(dVarC0.L1(0), dVarC0.L1(1), dVarC0.getLong(2)));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void P2(final q9.b _connection, androidx.collection.a<String, DatabaseRoutingWorkResult> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.h1
                public final Object invoke(Object obj) {
                    return j2.Q2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`workType`,`parentEntryId` FROM `DatabaseRoutingWorkResult` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseRoutingWorkResult(dVarC0.L1(0), X0(dVarC0.L1(1)), dVarC0.L1(2)));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ModalityTransitionType Q0(String _value) {
        switch (_value.hashCode()) {
            case 1377272541:
                if (_value.equals("Standard")) {
                    return ModalityTransitionType.Standard;
                }
                break;
            case 1379812394:
                if (_value.equals("Unknown")) {
                    return ModalityTransitionType.Unknown;
                }
                break;
            case 1504839868:
                if (_value.equals("ModalityNotSupported")) {
                    return ModalityTransitionType.ModalityNotSupported;
                }
                break;
            case 1667702290:
                if (_value.equals("TransitionFailed")) {
                    return ModalityTransitionType.TransitionFailed;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.P1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.P2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final Modality R0(String _value) {
        int iHashCode = _value.hashCode();
        if (iHashCode != 82833682) {
            if (iHashCode != 563959524) {
                if (iHashCode == 1379812394 && _value.equals("Unknown")) {
                    return Modality.Unknown;
                }
            } else if (_value.equals("Messaging")) {
                return Modality.Messaging;
            }
        } else if (_value.equals("Voice")) {
            return Modality.Voice;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void R1(final q9.b _connection, androidx.collection.a<String, DatabaseErrorMessageWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.o1
                public final Object invoke(Object obj) {
                    return j2.S1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`title`,`errorCode` FROM `DatabaseErrorMessage` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<String, List<DatabaseErrorDetail>> aVar = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(0);
                if (!aVar.containsKey(strL1)) {
                    aVar.put(strL1, new ArrayList());
                }
            }
            dVarC0.reset();
            P1(_connection, aVar);
            while (dVarC0.A0()) {
                String strL2 = dVarC0.L1(iC);
                if (_map.containsKey(strL2)) {
                    DatabaseErrorMessage databaseErrorMessage = new DatabaseErrorMessage(dVarC0.L1(0), dVarC0.L1(1), dVarC0.L1(2));
                    Object value = MapsKt.getValue(aVar, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    _map.put(strL2, new DatabaseErrorMessageWithRelated(databaseErrorMessage, (List) value));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Number] */
    private final void R2(final q9.b _connection, androidx.collection.b0<sj0.d.DatabaseSelectInput.DatabaseSelectInputWithRelated> _map) {
        Integer numValueOf;
        ?? r1;
        Boolean boolValueOf;
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.a0
                public final Object invoke(Object obj) {
                    return j2.S2(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentSectionId`,`id`,`label`,`hintText`,`required`,`multipleSelection`,`selectedOptionIndex`,`inputType` FROM `DatabaseSelectInput` WHERE `parentSectionId` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentSectionId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            String str = null;
            androidx.collection.b0<List<DatabaseOptionItem>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                long j = dVarC0.getLong(0);
                if (!b0Var.c(j)) {
                    b0Var.h(j, new ArrayList());
                }
            }
            dVarC0.reset();
            t2(_connection, b0Var);
            while (dVarC0.A0()) {
                long j2 = dVarC0.getLong(iC);
                if (_map.c(j2)) {
                    long j3 = dVarC0.getLong(0);
                    String strL1 = dVarC0.L1(1);
                    String strL2 = dVarC0.L1(2);
                    String strL3 = dVarC0.isNull(3) ? str : dVarC0.L1(3);
                    if (dVarC0.isNull(4)) {
                        r1 = str;
                    } else {
                        numValueOf = Integer.valueOf((int) dVarC0.getLong(4));
                    }
                    if (r1 != 0) {
                        r1 = numValueOf;
                        boolValueOf = Boolean.valueOf(r1.intValue() != 0);
                    } else {
                        r1 = numValueOf;
                        boolValueOf = null;
                    }
                    sj0.d.DatabaseSelectInput databaseSelectInput = new sj0.d.DatabaseSelectInput(j3, strL1, strL2, strL3, boolValueOf, ((int) dVarC0.getLong(5)) != 0, dVarC0.isNull(6) ? null : Integer.valueOf((int) dVarC0.getLong(6)), M0(dVarC0.L1(7)));
                    Object objD = b0Var.d(dVarC0.getLong(0));
                    if (objD == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    _map.h(j2, new sj0.d.DatabaseSelectInput.DatabaseSelectInputWithRelated(databaseSelectInput, (List) objD));
                    str = null;
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final ParticipantChangedOperation S0(String _value) {
        int iHashCode = _value.hashCode();
        if (iHashCode != -1850743644) {
            if (iHashCode != 65665) {
                if (iHashCode == 1379812394 && _value.equals("Unknown")) {
                    return ParticipantChangedOperation.Unknown;
                }
            } else if (_value.equals("Add")) {
                return ParticipantChangedOperation.Add;
            }
        } else if (_value.equals("Remove")) {
            return ParticipantChangedOperation.Remove;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.R1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.R2(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final PreChatErrorType T0(String _value) {
        switch (_value.hashCode()) {
            case -1122454893:
                if (_value.equals("EmailFormat")) {
                    return PreChatErrorType.EmailFormat;
                }
                break;
            case 2433880:
                if (_value.equals("None")) {
                    return PreChatErrorType.None;
                }
                break;
            case 240484069:
                if (_value.equals("PhoneFormat")) {
                    return PreChatErrorType.PhoneFormat;
                }
                break;
            case 843036864:
                if (_value.equals("NumberFormat")) {
                    return PreChatErrorType.NumberFormat;
                }
                break;
            case 962925856:
                if (_value.equals("RequiresTermsAccepted")) {
                    return PreChatErrorType.RequiresTermsAccepted;
                }
                break;
            case 1212567882:
                if (_value.equals("MaxLength")) {
                    return PreChatErrorType.MaxLength;
                }
                break;
            case 1835999355:
                if (_value.equals("RequiredField")) {
                    return PreChatErrorType.RequiredField;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void T1(final q9.b _connection, androidx.collection.a<String, DatabaseExperienceType> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.d2
                public final Object invoke(Object obj) {
                    return j2.U1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`message`,`values` FROM `DatabaseExperienceType` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseExperienceType(dVarC0.L1(0), dVarC0.L1(1), bj0.b.b(dVarC0.L1(2))));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void T2(final q9.b _connection, androidx.collection.a<String, DatabaseSessionStatusChanged> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.a1
                public final Object invoke(Object obj) {
                    return j2.U2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`sessionId`,`channelAddressIdentifier`,`conversationId`,`sessionStatus`,`sessionStartTime`,`sessionStatusPrev`,`sessionEndTime`,`sessionEndedByRole`,`parentEntryId` FROM `DatabaseSessionStatusChanged` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseSessionStatusChanged(dVarC0.L1(0), dVarC0.L1(1), dVarC0.L1(2), m9.v.a(dVarC0.getBlob(3)), Z0(dVarC0.L1(4)), dVarC0.getLong(5), dVarC0.isNull(6) ? null : Z0(dVarC0.L1(6)), dVarC0.isNull(7) ? null : Long.valueOf(dVarC0.getLong(7)), dVarC0.isNull(8) ? null : dVarC0.L1(8), dVarC0.L1(9)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final PreChatFieldType U0(String _value) {
        switch (_value.hashCode()) {
            case -1950496919:
                if (_value.equals("Number")) {
                    return PreChatFieldType.Number;
                }
                break;
            case -1766218241:
                if (_value.equals("ChoiceList")) {
                    return PreChatFieldType.ChoiceList;
                }
                break;
            case 2603341:
                if (_value.equals("Text")) {
                    return PreChatFieldType.Text;
                }
                break;
            case 67066748:
                if (_value.equals("Email")) {
                    return PreChatFieldType.Email;
                }
                break;
            case 77090126:
                if (_value.equals("Phone")) {
                    return PreChatFieldType.Phone;
                }
                break;
            case 1601535971:
                if (_value.equals("Checkbox")) {
                    return PreChatFieldType.Checkbox;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.T1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.T2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RoutingFailureType V0(String _value) {
        switch (_value.hashCode()) {
            case -1814410959:
                if (_value.equals("Cancelled")) {
                    return RoutingFailureType.Cancelled;
                }
                break;
            case -1514435076:
                if (_value.equals("SubmissionError")) {
                    return RoutingFailureType.SubmissionError;
                }
                break;
            case -458137342:
                if (_value.equals("RoutingError")) {
                    return RoutingFailureType.RoutingError;
                }
                break;
            case 2433880:
                if (_value.equals("None")) {
                    return RoutingFailureType.None;
                }
                break;
            case 1379812394:
                if (_value.equals("Unknown")) {
                    return RoutingFailureType.Unknown;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void V1(final q9.b _connection, androidx.collection.a<String, DatabaseExperienceTypeChoices> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.l1
                public final Object invoke(Object obj) {
                    return j2.W1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`parentEntryId`,`message`,`targetType`,`targetProperty`,`sourceType`,`sourceProperty`,`optionType` FROM `DatabaseExperienceTypeChoices` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseExperienceTypeChoices(dVarC0.L1(0), dVarC0.L1(1), dVarC0.isNull(2) ? null : dVarC0.L1(2), dVarC0.L1(3), dVarC0.isNull(4) ? null : dVarC0.L1(4), dVarC0.L1(5), dVarC0.isNull(6) ? null : dVarC0.L1(6), dVarC0.isNull(7) ? null : dVarC0.L1(7)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void V2(final q9.b _connection, androidx.collection.a<String, List<DatabaseSingleInputSectionWithRelated>> _map) {
        Boolean boolValueOf;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.c2
                public final Object invoke(Object obj) {
                    return j2.W2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`nextSectionInputId`,`submitForm`,`sectionType`,`id` FROM `DatabaseSingleInputSection` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            dVarC0.R0(i2, (String) it.next());
            i2++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            int i3 = 0;
            androidx.collection.b0<sj0.d.DatabaseSelectInput.DatabaseSelectInputWithRelated> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            androidx.collection.b0<sj0.d.a> b0Var2 = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            androidx.collection.b0<sj0.d.c> b0Var3 = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                b0Var.h(dVarC0.getLong(4), (Object) null);
                b0Var2.h(dVarC0.getLong(4), (Object) null);
                b0Var3.h(dVarC0.getLong(4), (Object) null);
            }
            dVarC0.reset();
            R2(_connection, b0Var);
            L1(_connection, b0Var2);
            Z2(_connection, b0Var3);
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    String strL1 = dVarC0.L1(i3);
                    String strL2 = dVarC0.isNull(i) ? null : dVarC0.L1(i);
                    Integer numValueOf = dVarC0.isNull(2) ? null : Integer.valueOf((int) dVarC0.getLong(2));
                    if (numValueOf != null) {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    } else {
                        boolValueOf = null;
                    }
                    list.add(new DatabaseSingleInputSectionWithRelated(new sj0.i(strL1, strL2, boolValueOf, Y0(dVarC0.L1(3)), dVarC0.getLong(4)), (sj0.d.DatabaseSelectInput.DatabaseSelectInputWithRelated) b0Var.d(dVarC0.getLong(4)), (sj0.d.a) b0Var2.d(dVarC0.getLong(4)), (sj0.d.c) b0Var3.d(dVarC0.getLong(4))));
                    i = 1;
                    i3 = 0;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RoutingType W0(String _value) {
        switch (_value.hashCode()) {
            case -1573838532:
                if (_value.equals("Conference")) {
                    return RoutingType.Conference;
                }
                break;
            case -681971932:
                if (_value.equals("Initial")) {
                    return RoutingType.Initial;
                }
                break;
            case 1345526795:
                if (_value.equals("Transfer")) {
                    return RoutingType.Transfer;
                }
                break;
            case 1379812394:
                if (_value.equals("Unknown")) {
                    return RoutingType.Unknown;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.V1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.V2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RoutingWorkType X0(String _value) {
        switch (_value.hashCode()) {
            case -2081881145:
                if (_value.equals("Accepted")) {
                    return RoutingWorkType.Accepted;
                }
                break;
            case -1814410959:
                if (_value.equals("Cancelled")) {
                    return RoutingWorkType.Cancelled;
                }
                break;
            case -1239051075:
                if (_value.equals("TransferError")) {
                    return RoutingWorkType.TransferError;
                }
                break;
            case -340910938:
                if (_value.equals("Transferred")) {
                    return RoutingWorkType.Transferred;
                }
                break;
            case -305237522:
                if (_value.equals("Assigned")) {
                    return RoutingWorkType.Assigned;
                }
                break;
            case 632840270:
                if (_value.equals("Declined")) {
                    return RoutingWorkType.Declined;
                }
                break;
            case 1379812394:
                if (_value.equals("Unknown")) {
                    return RoutingWorkType.Unknown;
                }
                break;
            case 2021313932:
                if (_value.equals("Closed")) {
                    return RoutingWorkType.Closed;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void X1(final q9.b _connection, androidx.collection.a<String, DatabaseExperienceTypeResponse> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.z1
                public final Object invoke(Object obj) {
                    return j2.Y1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`parentEntryId`,`responseType`,`selectedValues` FROM `DatabaseExperienceTypeResponse` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseExperienceTypeResponse(dVarC0.L1(0), dVarC0.L1(1), J0(dVarC0.L1(2)), bj0.b.b(dVarC0.L1(3))));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void X2(final q9.b _connection, androidx.collection.a<String, List<vj0.a>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.c1
                public final Object invoke(Object obj) {
                    return j2.Y2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `tokenType`,`sequenceNumber`,`timestamp`,`targetMessageIdentifier`,`batchNumber`,`turnId`,`text`,`valid`,`reason` FROM `DatabaseStreamingToken` WHERE `targetMessageIdentifier` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            dVarC0.R0(i2, (String) it.next());
            i2++;
        }
        try {
            int iC = m9.o.c(dVarC0, "targetMessageIdentifier");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    StreamingTokenType streamingTokenTypeA1 = a1(dVarC0.L1(0));
                    int i3 = (int) dVarC0.getLong(i);
                    long j = dVarC0.getLong(2);
                    String strL1 = dVarC0.L1(3);
                    int i4 = (int) dVarC0.getLong(4);
                    String strL2 = dVarC0.L1(5);
                    Object streamingTokenValidationResult = null;
                    String strL3 = dVarC0.isNull(6) ? null : dVarC0.L1(6);
                    if (!dVarC0.isNull(7) || !dVarC0.isNull(8)) {
                        streamingTokenValidationResult = new StreamingTokenValidationResult(((int) dVarC0.getLong(7)) != 0, dVarC0.isNull(8) ? null : dVarC0.L1(8));
                    }
                    list.add(new vj0.a(streamingTokenTypeA1, i3, j, strL1, i4, strL2, strL3, streamingTokenValidationResult));
                    i = 1;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final InputSection.SectionType Y0(String _value) {
        if (Intrinsics.areEqual(_value, "SingleInputSection")) {
            return InputSection.SectionType.SingleInputSection;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.X1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.X2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final SessionStatus Z0(String _value) {
        switch (_value.hashCode()) {
            case -1911454386:
                if (_value.equals("Paused")) {
                    return SessionStatus.Paused;
                }
                break;
            case -1678813190:
                if (_value.equals("Consent")) {
                    return SessionStatus.Consent;
                }
                break;
            case -1514000851:
                if (_value.equals("Waiting")) {
                    return SessionStatus.Waiting;
                }
                break;
            case 78208:
                if (_value.equals("New")) {
                    return SessionStatus.New;
                }
                break;
            case 67099290:
                if (_value.equals("Ended")) {
                    return SessionStatus.Ended;
                }
                break;
            case 67232232:
                if (_value.equals("Error")) {
                    return SessionStatus.Error;
                }
                break;
            case 89309323:
                if (_value.equals("Inactive")) {
                    return SessionStatus.Inactive;
                }
                break;
            case 1955883814:
                if (_value.equals("Active")) {
                    return SessionStatus.Active;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void Z1(final q9.b _connection, androidx.collection.a<String, List<tj0.a>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.g1
                public final Object invoke(Object obj) {
                    return j2.a2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`errorType`,`errorMessage`,`errorCode` FROM `DatabaseFormError` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    list.add(new tj0.a(dVarC0.L1(0), I0(dVarC0.L1(1)), dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void Z2(final q9.b _connection, androidx.collection.b0<sj0.d.c> _map) {
        if (_map.f()) {
            return;
        }
        int i = 0;
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.d0
                public final Object invoke(Object obj) {
                    return j2.a3(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentSectionId`,`id`,`label`,`hintText`,`required`,`textInputType`,`placeholder`,`prefixText`,`maximumCharacterCount`,`textContentType`,`keyboardType`,`inputType` FROM `DatabaseTextInput` WHERE `parentSectionId` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i2 = 1;
        int i3 = 1;
        for (int i4 = 0; i4 < iM; i4++) {
            dVarC0.f(i3, _map.g(i4));
            i3++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentSectionId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                long j = dVarC0.getLong(iC);
                if (_map.c(j)) {
                    long j2 = dVarC0.getLong(i);
                    String strL1 = dVarC0.L1(i2);
                    String strL2 = dVarC0.L1(2);
                    String strL3 = dVarC0.isNull(3) ? null : dVarC0.L1(3);
                    Integer numValueOf = dVarC0.isNull(4) ? null : Integer.valueOf((int) dVarC0.getLong(4));
                    _map.h(j, new sj0.d.c(j2, strL1, strL2, strL3, numValueOf != null ? Boolean.valueOf(numValueOf.intValue() != 0) : null, dVarC0.isNull(5) ? null : c1(dVarC0.L1(5)), dVarC0.isNull(6) ? null : dVarC0.L1(6), dVarC0.isNull(7) ? null : dVarC0.L1(7), dVarC0.isNull(8) ? null : Integer.valueOf((int) dVarC0.getLong(8)), dVarC0.isNull(9) ? null : b1(dVarC0.L1(9)), dVarC0.isNull(10) ? null : d1(dVarC0.L1(10)), M0(dVarC0.L1(11))));
                    i2 = 1;
                    i = 0;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final StreamingTokenType a1(String _value) {
        if (Intrinsics.areEqual(_value, "StreamingTokenValidation")) {
            return StreamingTokenType.StreamingTokenValidation;
        }
        if (Intrinsics.areEqual(_value, "MessageStreamingToken")) {
            return StreamingTokenType.MessageStreamingToken;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.Z1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a3(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.Z2(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Input.TextInput.TextContentType b1(String _value) {
        switch (_value.hashCode()) {
            case -2015193086:
                if (_value.equals("FullStreetAddress")) {
                    return Input.TextInput.TextContentType.FullStreetAddress;
                }
                break;
            case -1993810318:
                if (_value.equals("CreditCardNumber")) {
                    return Input.TextInput.TextContentType.CreditCardNumber;
                }
                break;
            case -1560885061:
                if (_value.equals("JobTitle")) {
                    return Input.TextInput.TextContentType.JobTitle;
                }
                break;
            case -1502948305:
                if (_value.equals("FamilyName")) {
                    return Input.TextInput.TextContentType.FamilyName;
                }
                break;
            case -1425099399:
                if (_value.equals("AddressCityAndState")) {
                    return Input.TextInput.TextContentType.AddressCityAndState;
                }
                break;
            case -906611496:
                if (_value.equals("EmailAddress")) {
                    return Input.TextInput.TextContentType.EmailAddress;
                }
                break;
            case -821952632:
                if (_value.equals("GivenName")) {
                    return Input.TextInput.TextContentType.GivenName;
                }
                break;
            case -290349704:
                if (_value.equals("PostalCode")) {
                    return Input.TextInput.TextContentType.PostalCode;
                }
                break;
            case -249414976:
                if (_value.equals("OneTimeCode")) {
                    return Input.TextInput.TextContentType.OneTimeCode;
                }
                break;
            case -201069322:
                if (_value.equals("Username")) {
                    return Input.TextInput.TextContentType.Username;
                }
                break;
            case -153366469:
                if (_value.equals("NewPassword")) {
                    return Input.TextInput.TextContentType.NewPassword;
                }
                break;
            case -104783795:
                if (_value.equals("TelephoneNumber")) {
                    return Input.TextInput.TextContentType.TelephoneNumber;
                }
                break;
            case 84303:
                if (_value.equals("URL")) {
                    return Input.TextInput.TextContentType.URL;
                }
                break;
            case 2420395:
                if (_value.equals("Name")) {
                    return Input.TextInput.TextContentType.Name;
                }
                break;
            case 135335054:
                if (_value.equals("Nickname")) {
                    return Input.TextInput.TextContentType.Nickname;
                }
                break;
            case 191116065:
                if (_value.equals("CountryName")) {
                    return Input.TextInput.TextContentType.CountryName;
                }
                break;
            case 290076511:
                if (_value.equals("AddressCity")) {
                    return Input.TextInput.TextContentType.AddressCity;
                }
                break;
            case 417522973:
                if (_value.equals("AddressState")) {
                    return Input.TextInput.TextContentType.AddressState;
                }
                break;
            case 523576195:
                if (_value.equals("Sublocality")) {
                    return Input.TextInput.TextContentType.Sublocality;
                }
                break;
            case 1157472541:
                if (_value.equals("NamePrefix")) {
                    return Input.TextInput.TextContentType.NamePrefix;
                }
                break;
            case 1175245280:
                if (_value.equals("MiddleName")) {
                    return Input.TextInput.TextContentType.MiddleName;
                }
                break;
            case 1246160348:
                if (_value.equals("NameSuffix")) {
                    return Input.TextInput.TextContentType.NameSuffix;
                }
                break;
            case 1281629883:
                if (_value.equals("Password")) {
                    return Input.TextInput.TextContentType.Password;
                }
                break;
            case 1623084670:
                if (_value.equals("OrganizationName")) {
                    return Input.TextInput.TextContentType.OrganizationName;
                }
                break;
            case 1965687765:
                if (_value.equals("Location")) {
                    return Input.TextInput.TextContentType.Location;
                }
                break;
            case 1998950124:
                if (_value.equals("StreetAddressLine1")) {
                    return Input.TextInput.TextContentType.StreetAddressLine1;
                }
                break;
            case 1998950125:
                if (_value.equals("StreetAddressLine2")) {
                    return Input.TextInput.TextContentType.StreetAddressLine2;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void b2(final q9.b _connection, androidx.collection.a<String, DatabaseFormInputsWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.b2
                public final Object invoke(Object obj) {
                    return j2.c2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`formTitle`,`message`,`inputs`,`confirmMessage`,`type` FROM `DatabaseFormInputs` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<String, List<DatabaseSingleInputSectionWithRelated>> aVar = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(0);
                if (!aVar.containsKey(strL1)) {
                    aVar.put(strL1, new ArrayList());
                }
            }
            dVarC0.reset();
            V2(_connection, aVar);
            while (dVarC0.A0()) {
                String strL2 = dVarC0.L1(iC);
                if (_map.containsKey(strL2)) {
                    sj0.a aVar2 = new sj0.a(dVarC0.L1(0), dVarC0.L1(1), dVarC0.L1(2), bj0.b.b(dVarC0.isNull(3) ? null : dVarC0.L1(3)), dVarC0.isNull(4) ? null : dVarC0.L1(4), dVarC0.isNull(5) ? null : K0(dVarC0.L1(5)));
                    Object value = MapsKt.getValue(aVar, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    _map.put(strL2, new DatabaseFormInputsWithRelated(aVar2, (List) value));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void b3(final q9.b _connection, androidx.collection.a<String, DatabaseUnknownEntry> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.f1
                public final Object invoke(Object obj) {
                    return j2.c3(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`parentEntryId` FROM `DatabaseUnknownEntry` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseUnknownEntry(dVarC0.L1(0), dVarC0.L1(1)));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final Input.TextInput.TextInputType c1(String _value) {
        if (Intrinsics.areEqual(_value, "Singleline")) {
            return Input.TextInput.TextInputType.Singleline;
        }
        if (Intrinsics.areEqual(_value, "Multiline")) {
            return Input.TextInput.TextInputType.Multiline;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.b2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c3(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.b3(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Input.TextInput.TextKeyboardType d1(String _value) {
        switch (_value.hashCode()) {
            case -1215479707:
                if (_value.equals("PhonePad")) {
                    return Input.TextInput.TextKeyboardType.PhonePad;
                }
                break;
            case -1085510111:
                if (_value.equals("Default")) {
                    return Input.TextInput.TextKeyboardType.Default;
                }
                break;
            case -906611496:
                if (_value.equals("EmailAddress")) {
                    return Input.TextInput.TextKeyboardType.EmailAddress;
                }
                break;
            case -745710643:
                if (_value.equals("NumbersAndPunctuation")) {
                    return Input.TextInput.TextKeyboardType.NumbersAndPunctuation;
                }
                break;
            case -641086358:
                if (_value.equals("NumberPad")) {
                    return Input.TextInput.TextKeyboardType.NumberPad;
                }
                break;
            case -56994800:
                if (_value.equals("NamePhonePad")) {
                    return Input.TextInput.TextKeyboardType.NamePhonePad;
                }
                break;
            case 84303:
                if (_value.equals("URL")) {
                    return Input.TextInput.TextKeyboardType.URL;
                }
                break;
            case 9302946:
                if (_value.equals("DecimalPad")) {
                    return Input.TextInput.TextKeyboardType.DecimalPad;
                }
                break;
            case 748307027:
                if (_value.equals("Twitter")) {
                    return Input.TextInput.TextKeyboardType.Twitter;
                }
                break;
            case 848981500:
                if (_value.equals("WebSearch")) {
                    return Input.TextInput.TextKeyboardType.WebSearch;
                }
                break;
            case 1053453243:
                if (_value.equals("AsciiCapable")) {
                    return Input.TextInput.TextKeyboardType.AsciiCapable;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void d2(final q9.b _connection, androidx.collection.a<String, tj0.e> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.x1
                public final Object invoke(Object obj) {
                    return j2.e2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`resultType`,`formTitle`,`inputValues` FROM `DatabaseFormResponse` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<String, List<sj0.h>> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, List<tj0.f>> aVar2 = new androidx.collection.a<>();
            androidx.collection.a<String, List<tj0.a>> aVar3 = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(0);
                if (!aVar.containsKey(strL1)) {
                    aVar.put(strL1, new ArrayList());
                }
                String strL2 = dVarC0.L1(0);
                if (!aVar2.containsKey(strL2)) {
                    aVar2.put(strL2, new ArrayList());
                }
                String strL3 = dVarC0.L1(0);
                if (!aVar3.containsKey(strL3)) {
                    aVar3.put(strL3, new ArrayList());
                }
            }
            dVarC0.reset();
            f2(_connection, aVar);
            J2(_connection, aVar2);
            Z1(_connection, aVar3);
            while (dVarC0.A0()) {
                String strL4 = dVarC0.L1(iC);
                if (_map.containsKey(strL4)) {
                    String strL5 = dVarC0.L1(0);
                    String strL6 = null;
                    FormResult.FormResultType formResultTypeL0 = dVarC0.isNull(1) ? null : L0(dVarC0.L1(1));
                    String strL7 = dVarC0.isNull(2) ? null : dVarC0.L1(2);
                    if (!dVarC0.isNull(3)) {
                        strL6 = dVarC0.L1(3);
                    }
                    tj0.c cVar = new tj0.c(strL5, formResultTypeL0, strL7, bj0.b.b(strL6));
                    Object value = MapsKt.getValue(aVar, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Object value2 = MapsKt.getValue(aVar2, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    Object value3 = MapsKt.getValue(aVar3, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    _map.put(strL4, new tj0.e(cVar, (List) value, (List) value2, (List) value3));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void d3(final q9.b _connection, androidx.collection.a<String, DatabaseWebView> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.u1
                public final Object invoke(Object obj) {
                    return j2.e3(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`title`,`url`,`queryParams`,`pathParams`,`parentEntryId`,`formattedUrl` FROM `DatabaseWebView` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    String strL2 = dVarC0.L1(0);
                    String strL3 = dVarC0.L1(1);
                    String strL4 = null;
                    Uri uriA = bj0.g.a(dVarC0.isNull(2) ? null : dVarC0.L1(2));
                    Map<String, String> mapB = bj0.d.b(dVarC0.L1(3));
                    Map<String, String> mapB2 = bj0.d.b(dVarC0.L1(4));
                    String strL5 = dVarC0.L1(5);
                    if (!dVarC0.isNull(6)) {
                        strL4 = dVarC0.L1(6);
                    }
                    _map.put(strL1, new DatabaseWebView(strL2, strL3, uriA, mapB, mapB2, strL5, bj0.g.a(strL4)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Value.ValueType e1(String _value) {
        switch (_value.hashCode()) {
            case -1764611466:
                if (_value.equals("DateTimeValue")) {
                    return Value.ValueType.DateTimeValue;
                }
                break;
            case -914403998:
                if (_value.equals("UrlValue")) {
                    return Value.ValueType.UrlValue;
                }
                break;
            case -837514509:
                if (_value.equals("IntegerValue")) {
                    return Value.ValueType.IntegerValue;
                }
                break;
            case 41256960:
                if (_value.equals("DoubleValue")) {
                    return Value.ValueType.DoubleValue;
                }
                break;
            case 248840832:
                if (_value.equals("StructuredValue")) {
                    return Value.ValueType.StructuredValue;
                }
                break;
            case 957526052:
                if (_value.equals("TextValue")) {
                    return Value.ValueType.TextValue;
                }
                break;
            case 1746234947:
                if (_value.equals("DateValue")) {
                    return Value.ValueType.DateValue;
                }
                break;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.d2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e3(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.d3(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void f1(final q9.b _connection, androidx.collection.a<m9.a, List<DatabaseActiveParticipant>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.w0
                public final Object invoke(Object obj) {
                    return j2.g1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `conversationId`,`subject`,`entryId`,`supportedModalities` FROM `DatabaseActiveParticipant` WHERE `conversationId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.g(i, ((m9.a) it.next()).a);
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "conversationId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.get(new m9.a(dVarC0.getBlob(iC)));
                if (list != null) {
                    list.add(new DatabaseActiveParticipant(m9.v.a(dVarC0.getBlob(0)), dVarC0.L1(1), dVarC0.L1(2), this.__modalityTypeConverter.a(dVarC0.isNull(3) ? null : dVarC0.L1(3))));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void f2(final q9.b _connection, androidx.collection.a<String, List<sj0.h>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.k0
                public final Object invoke(Object obj) {
                    return j2.g2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`inputValueType`,`inputValueId`,`inputValueLabel`,`valueType`,`value`,`id` FROM `DatabaseInputValue` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.b0<List<DatabaseOptionItem>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                long j = dVarC0.getLong(6);
                if (!b0Var.c(j)) {
                    b0Var.h(j, new ArrayList());
                }
            }
            dVarC0.reset();
            v2(_connection, b0Var);
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    sj0.f fVar = new sj0.f(dVarC0.L1(0), N0(dVarC0.L1(1)), dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3), dVarC0.isNull(4) ? null : e1(dVarC0.L1(4)), dVarC0.isNull(5) ? null : dVarC0.L1(5), dVarC0.getLong(6));
                    Object objD = b0Var.d(dVarC0.getLong(6));
                    if (objD == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list.add(new sj0.h(fVar, (List) objD));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.f1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.f2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void h1(final q9.b _connection, androidx.collection.a<String, DatabaseAttachment> _map) {
        DatabaseAttachmentUploadResult databaseAttachmentUploadResult;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 0;
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.y1
                public final Object invoke(Object obj) {
                    return j2.i1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`name`,`mimeType`,`url`,`parentEntryId`,`resultType`,`referenceId`,`errorMessage`,`errorType` FROM `DatabaseAttachment` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        int i3 = 1;
        while (it.hasNext()) {
            dVarC0.R0(i3, (String) it.next());
            i3++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    String strL2 = dVarC0.L1(i);
                    String strL3 = dVarC0.L1(i2);
                    String strL4 = dVarC0.L1(2);
                    String strL5 = null;
                    String strL6 = dVarC0.isNull(3) ? null : dVarC0.L1(3);
                    String strL7 = dVarC0.L1(4);
                    if (dVarC0.isNull(5) && dVarC0.isNull(6) && dVarC0.isNull(7) && dVarC0.isNull(8)) {
                        databaseAttachmentUploadResult = null;
                    } else {
                        AttachmentUploadResultType attachmentUploadResultTypeC0 = C0(dVarC0.L1(5));
                        String strL8 = dVarC0.isNull(6) ? null : dVarC0.L1(6);
                        String strL9 = dVarC0.isNull(7) ? null : dVarC0.L1(7);
                        if (!dVarC0.isNull(8)) {
                            strL5 = dVarC0.L1(8);
                        }
                        databaseAttachmentUploadResult = new DatabaseAttachmentUploadResult(attachmentUploadResultTypeC0, strL8, strL9, strL5);
                    }
                    _map.put(strL1, new DatabaseAttachment(strL2, strL3, strL4, strL6, databaseAttachmentUploadResult, strL7));
                    i2 = 1;
                    i = 0;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void h2(final q9.b _connection, androidx.collection.a<String, List<DatabaseItemWithInteractionsWithRelated>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.h2
                public final Object invoke(Object obj) {
                    return j2.i2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`title`,`subTitle`,`imageId`,`itemId` FROM `DatabaseItemWithInteractions` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.b0<List<DatabaseOptionItem>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                long j = dVarC0.getLong(4);
                if (!b0Var.c(j)) {
                    b0Var.h(j, new ArrayList());
                }
            }
            dVarC0.reset();
            r2(_connection, b0Var);
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    DatabaseItemWithInteractions databaseItemWithInteractions = new DatabaseItemWithInteractions(dVarC0.L1(0), dVarC0.L1(1), dVarC0.isNull(2) ? null : dVarC0.L1(2), dVarC0.L1(3), dVarC0.getLong(4));
                    Object objD = b0Var.d(dVarC0.getLong(4));
                    if (objD == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list.add(new DatabaseItemWithInteractionsWithRelated(databaseItemWithInteractions, (List) objD));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.h1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.h2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i3(j2 j2Var, DatabaseConversation databaseConversation, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j2Var.__insertAdapterOfDatabaseConversation.insertAndReturnId(bVar, databaseConversation);
    }

    private final void j1(final q9.b _connection, androidx.collection.a<String, List<DatabaseAttachment>> _map) {
        DatabaseAttachmentUploadResult databaseAttachmentUploadResult;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.r1
                public final Object invoke(Object obj) {
                    return j2.k1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`name`,`mimeType`,`url`,`parentEntryId`,`resultType`,`referenceId`,`errorMessage`,`errorType` FROM `DatabaseAttachment` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            dVarC0.R0(i2, (String) it.next());
            i2++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    String strL1 = dVarC0.L1(0);
                    String strL2 = dVarC0.L1(i);
                    String strL3 = dVarC0.L1(2);
                    String strL4 = null;
                    String strL5 = dVarC0.isNull(3) ? null : dVarC0.L1(3);
                    String strL6 = dVarC0.L1(4);
                    if (dVarC0.isNull(5) && dVarC0.isNull(6) && dVarC0.isNull(7) && dVarC0.isNull(8)) {
                        databaseAttachmentUploadResult = null;
                    } else {
                        AttachmentUploadResultType attachmentUploadResultTypeC0 = C0(dVarC0.L1(5));
                        String strL7 = dVarC0.isNull(6) ? null : dVarC0.L1(6);
                        String strL8 = dVarC0.isNull(7) ? null : dVarC0.L1(7);
                        if (!dVarC0.isNull(8)) {
                            strL4 = dVarC0.L1(8);
                        }
                        databaseAttachmentUploadResult = new DatabaseAttachmentUploadResult(attachmentUploadResultTypeC0, strL7, strL8, strL4);
                    }
                    list.add(new DatabaseAttachment(strL1, strL2, strL3, strL5, databaseAttachmentUploadResult, strL6));
                    i = 1;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void j2(final q9.b _connection, androidx.collection.a<String, DatabaseMessageWithRelated> _map) {
        Boolean boolValueOf;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.j1
                public final Object invoke(Object obj) {
                    return j2.k2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `entryId`,`messageType`,`formatType`,`text`,`inReplyToMessageId`,`messageReason`,`identifier`,`wasRevised` FROM `DatabaseMessage` WHERE `entryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "entryId");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<String, DatabaseAttachment> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseOptionItem>> aVar2 = new androidx.collection.a<>();
            Map aVar3 = new androidx.collection.a();
            androidx.collection.l1 aVar4 = new androidx.collection.a();
            androidx.collection.a<String, DatabaseRichLink> aVar5 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseWebView> aVar6 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseFormInputsWithRelated> aVar7 = new androidx.collection.a<>();
            androidx.collection.a<String, tj0.e> aVar8 = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseCitationWithRelated>> aVar9 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseExperienceType> aVar10 = new androidx.collection.a<>();
            String str = "getValue(...)";
            androidx.collection.a<String, DatabaseExperienceTypeChoices> aVar11 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseErrorMessageWithRelated> aVar12 = new androidx.collection.a<>();
            int i2 = iC;
            androidx.collection.a<String, DatabaseExperienceTypeResponse> aVar13 = new androidx.collection.a<>();
            androidx.collection.a aVar14 = new androidx.collection.a();
            while (dVarC0.A0()) {
                androidx.collection.a aVar15 = aVar14;
                aVar.put(dVarC0.L1(0), (Object) null);
                String strL1 = dVarC0.L1(0);
                if (!aVar2.containsKey(strL1)) {
                    aVar2.put(strL1, new ArrayList());
                }
                String strL2 = dVarC0.L1(0);
                if (!aVar3.containsKey(strL2)) {
                    aVar3.put(strL2, new ArrayList());
                }
                aVar4.put(dVarC0.L1(0), (Object) null);
                androidx.collection.l1 l1Var = aVar4;
                aVar5.put(dVarC0.L1(0), (Object) null);
                aVar6.put(dVarC0.L1(0), (Object) null);
                aVar7.put(dVarC0.L1(0), (Object) null);
                aVar8.put(dVarC0.L1(0), (Object) null);
                String strL3 = dVarC0.L1(0);
                if (!aVar9.containsKey(strL3)) {
                    aVar9.put(strL3, new ArrayList());
                }
                aVar10.put(dVarC0.L1(0), (Object) null);
                aVar11.put(dVarC0.L1(0), (Object) null);
                aVar12.put(dVarC0.L1(0), (Object) null);
                aVar13.put(dVarC0.L1(0), (Object) null);
                aVar15.put(dVarC0.L1(0), (Object) null);
                aVar14 = aVar15;
                aVar4 = l1Var;
            }
            androidx.collection.a aVar16 = aVar14;
            androidx.collection.l1 l1Var2 = aVar4;
            dVarC0.reset();
            this = this;
            this.h1(_connection, aVar);
            this.n2(_connection, aVar2);
            this.p2(_connection, aVar3);
            Map map = aVar3;
            this.n1(_connection, l1Var2);
            this.L2(_connection, aVar5);
            this.d3(_connection, aVar6);
            this.b2(_connection, aVar7);
            this.d2(_connection, aVar8);
            this.r1(_connection, aVar9);
            this.T1(_connection, aVar10);
            this.V1(_connection, aVar11);
            this.R1(_connection, aVar12);
            this.X1(_connection, aVar13);
            this.l1(_connection, aVar16);
            while (dVarC0.A0()) {
                int i3 = i2;
                androidx.collection.a aVar17 = aVar16;
                String strL4 = dVarC0.L1(i3);
                if (_map.containsKey(strL4)) {
                    String strL5 = dVarC0.L1(0);
                    Message.ConversationEntryMessageType conversationEntryMessageTypeF0 = this.F0(dVarC0.L1(1));
                    MessageFormat.FormatType formatTypeA = bj0.c.a(dVarC0.L1(2));
                    String strL6 = dVarC0.isNull(3) ? null : dVarC0.L1(3);
                    String strL7 = dVarC0.isNull(4) ? null : dVarC0.L1(4);
                    MessageReason messageReasonO0 = dVarC0.isNull(5) ? null : this.O0(dVarC0.L1(5));
                    String strL8 = dVarC0.L1(6);
                    Integer numValueOf = dVarC0.isNull(7) ? null : Integer.valueOf((int) dVarC0.getLong(7));
                    if (numValueOf != null) {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    } else {
                        boolValueOf = null;
                    }
                    nj0.c cVar = new nj0.c(strL5, conversationEntryMessageTypeF0, formatTypeA, strL6, strL7, messageReasonO0, strL8, boolValueOf);
                    DatabaseAttachment databaseAttachment = (DatabaseAttachment) aVar.get(dVarC0.L1(0));
                    Object value = MapsKt.getValue(aVar2, dVarC0.L1(0));
                    String str2 = str;
                    Intrinsics.checkNotNullExpressionValue(value, str2);
                    List list = (List) value;
                    Map map2 = map;
                    Object value2 = MapsKt.getValue(map2, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value2, str2);
                    DatabaseCarouselWithRelated databaseCarouselWithRelated = (DatabaseCarouselWithRelated) l1Var2.get(dVarC0.L1(0));
                    DatabaseRichLink databaseRichLink = (DatabaseRichLink) aVar5.get(dVarC0.L1(0));
                    DatabaseWebView databaseWebView = (DatabaseWebView) aVar6.get(dVarC0.L1(0));
                    DatabaseFormInputsWithRelated databaseFormInputsWithRelated = (DatabaseFormInputsWithRelated) aVar7.get(dVarC0.L1(0));
                    tj0.e eVar = (tj0.e) aVar8.get(dVarC0.L1(0));
                    Object value3 = MapsKt.getValue(aVar9, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value3, str2);
                    androidx.collection.a<String, DatabaseErrorMessageWithRelated> aVar18 = aVar12;
                    map = map2;
                    DatabaseMessageWithRelated databaseMessageWithRelated = new DatabaseMessageWithRelated(cVar, databaseAttachment, list, (List) value2, databaseCarouselWithRelated, databaseRichLink, databaseWebView, databaseFormInputsWithRelated, eVar, (List) value3, (DatabaseExperienceType) aVar10.get(dVarC0.L1(0)), (DatabaseExperienceTypeChoices) aVar11.get(dVarC0.L1(0)), (DatabaseErrorMessageWithRelated) aVar18.get(dVarC0.L1(0)), (DatabaseExperienceTypeResponse) aVar13.get(dVarC0.L1(0)), (DatabaseCancelAction) aVar17.get(dVarC0.L1(0)));
                    aVar17 = aVar17;
                    _map.put(strL4, databaseMessageWithRelated);
                    str = str2;
                    aVar12 = aVar18;
                }
                aVar16 = aVar17;
                i2 = i3;
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j3(j2 j2Var, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j2Var.__insertAdapterOfDatabaseConversation.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.j1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.j2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:104:0x02b5 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:3:0x000f, B:4:0x00b4, B:6:0x00ba, B:8:0x00c9, B:11:0x00d5, B:13:0x00e4, B:14:0x00ec, B:19:0x00fa, B:20:0x00fe, B:25:0x010c, B:26:0x0110, B:28:0x011f, B:29:0x0127, B:31:0x0142, B:32:0x014a, B:34:0x0159, B:23:0x0106, B:17:0x00f4, B:36:0x0167, B:38:0x018e, B:43:0x01b4, B:48:0x01ca, B:52:0x01d9, B:56:0x01e8, B:61:0x0204, B:65:0x0210, B:70:0x022e, B:72:0x0234, B:74:0x023c, B:76:0x0244, B:78:0x024e, B:86:0x027b, B:90:0x0287, B:95:0x029a, B:99:0x02a3, B:101:0x02ac, B:105:0x02bb, B:109:0x02c7, B:110:0x02d6, B:115:0x0317, B:117:0x0322, B:122:0x0330, B:124:0x033c, B:120:0x032a, B:113:0x0311, B:104:0x02b5, B:93:0x028f, B:69:0x0223, B:64:0x020c, B:60:0x01f9, B:55:0x01e2, B:51:0x01d3, B:47:0x01bf, B:42:0x01a9), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:112:0x030f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0311 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:3:0x000f, B:4:0x00b4, B:6:0x00ba, B:8:0x00c9, B:11:0x00d5, B:13:0x00e4, B:14:0x00ec, B:19:0x00fa, B:20:0x00fe, B:25:0x010c, B:26:0x0110, B:28:0x011f, B:29:0x0127, B:31:0x0142, B:32:0x014a, B:34:0x0159, B:23:0x0106, B:17:0x00f4, B:36:0x0167, B:38:0x018e, B:43:0x01b4, B:48:0x01ca, B:52:0x01d9, B:56:0x01e8, B:61:0x0204, B:65:0x0210, B:70:0x022e, B:72:0x0234, B:74:0x023c, B:76:0x0244, B:78:0x024e, B:86:0x027b, B:90:0x0287, B:95:0x029a, B:99:0x02a3, B:101:0x02ac, B:105:0x02bb, B:109:0x02c7, B:110:0x02d6, B:115:0x0317, B:117:0x0322, B:122:0x0330, B:124:0x033c, B:120:0x032a, B:113:0x0311, B:104:0x02b5, B:93:0x028f, B:69:0x0223, B:64:0x020c, B:60:0x01f9, B:55:0x01e2, B:51:0x01d3, B:47:0x01bf, B:42:0x01a9), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0317 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:3:0x000f, B:4:0x00b4, B:6:0x00ba, B:8:0x00c9, B:11:0x00d5, B:13:0x00e4, B:14:0x00ec, B:19:0x00fa, B:20:0x00fe, B:25:0x010c, B:26:0x0110, B:28:0x011f, B:29:0x0127, B:31:0x0142, B:32:0x014a, B:34:0x0159, B:23:0x0106, B:17:0x00f4, B:36:0x0167, B:38:0x018e, B:43:0x01b4, B:48:0x01ca, B:52:0x01d9, B:56:0x01e8, B:61:0x0204, B:65:0x0210, B:70:0x022e, B:72:0x0234, B:74:0x023c, B:76:0x0244, B:78:0x024e, B:86:0x027b, B:90:0x0287, B:95:0x029a, B:99:0x02a3, B:101:0x02ac, B:105:0x02bb, B:109:0x02c7, B:110:0x02d6, B:115:0x0317, B:117:0x0322, B:122:0x0330, B:124:0x033c, B:120:0x032a, B:113:0x0311, B:104:0x02b5, B:93:0x028f, B:69:0x0223, B:64:0x020c, B:60:0x01f9, B:55:0x01e2, B:51:0x01d3, B:47:0x01bf, B:42:0x01a9), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0320  */
    /* JADX WARN: Code duplicated, block: B:119:0x0328  */
    /* JADX WARN: Code duplicated, block: B:120:0x032a A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:3:0x000f, B:4:0x00b4, B:6:0x00ba, B:8:0x00c9, B:11:0x00d5, B:13:0x00e4, B:14:0x00ec, B:19:0x00fa, B:20:0x00fe, B:25:0x010c, B:26:0x0110, B:28:0x011f, B:29:0x0127, B:31:0x0142, B:32:0x014a, B:34:0x0159, B:23:0x0106, B:17:0x00f4, B:36:0x0167, B:38:0x018e, B:43:0x01b4, B:48:0x01ca, B:52:0x01d9, B:56:0x01e8, B:61:0x0204, B:65:0x0210, B:70:0x022e, B:72:0x0234, B:74:0x023c, B:76:0x0244, B:78:0x024e, B:86:0x027b, B:90:0x0287, B:95:0x029a, B:99:0x02a3, B:101:0x02ac, B:105:0x02bb, B:109:0x02c7, B:110:0x02d6, B:115:0x0317, B:117:0x0322, B:122:0x0330, B:124:0x033c, B:120:0x032a, B:113:0x0311, B:104:0x02b5, B:93:0x028f, B:69:0x0223, B:64:0x020c, B:60:0x01f9, B:55:0x01e2, B:51:0x01d3, B:47:0x01bf, B:42:0x01a9), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0330 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:3:0x000f, B:4:0x00b4, B:6:0x00ba, B:8:0x00c9, B:11:0x00d5, B:13:0x00e4, B:14:0x00ec, B:19:0x00fa, B:20:0x00fe, B:25:0x010c, B:26:0x0110, B:28:0x011f, B:29:0x0127, B:31:0x0142, B:32:0x014a, B:34:0x0159, B:23:0x0106, B:17:0x00f4, B:36:0x0167, B:38:0x018e, B:43:0x01b4, B:48:0x01ca, B:52:0x01d9, B:56:0x01e8, B:61:0x0204, B:65:0x0210, B:70:0x022e, B:72:0x0234, B:74:0x023c, B:76:0x0244, B:78:0x024e, B:86:0x027b, B:90:0x0287, B:95:0x029a, B:99:0x02a3, B:101:0x02ac, B:105:0x02bb, B:109:0x02c7, B:110:0x02d6, B:115:0x0317, B:117:0x0322, B:122:0x0330, B:124:0x033c, B:120:0x032a, B:113:0x0311, B:104:0x02b5, B:93:0x028f, B:69:0x0223, B:64:0x020c, B:60:0x01f9, B:55:0x01e2, B:51:0x01d3, B:47:0x01bf, B:42:0x01a9), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:123:0x033a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0282  */
    /* JADX WARN: Code duplicated, block: B:89:0x0285  */
    /* JADX WARN: Code duplicated, block: B:92:0x028d  */
    /* JADX WARN: Code duplicated, block: B:93:0x028f A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:3:0x000f, B:4:0x00b4, B:6:0x00ba, B:8:0x00c9, B:11:0x00d5, B:13:0x00e4, B:14:0x00ec, B:19:0x00fa, B:20:0x00fe, B:25:0x010c, B:26:0x0110, B:28:0x011f, B:29:0x0127, B:31:0x0142, B:32:0x014a, B:34:0x0159, B:23:0x0106, B:17:0x00f4, B:36:0x0167, B:38:0x018e, B:43:0x01b4, B:48:0x01ca, B:52:0x01d9, B:56:0x01e8, B:61:0x0204, B:65:0x0210, B:70:0x022e, B:72:0x0234, B:74:0x023c, B:76:0x0244, B:78:0x024e, B:86:0x027b, B:90:0x0287, B:95:0x029a, B:99:0x02a3, B:101:0x02ac, B:105:0x02bb, B:109:0x02c7, B:110:0x02d6, B:115:0x0317, B:117:0x0322, B:122:0x0330, B:124:0x033c, B:120:0x032a, B:113:0x0311, B:104:0x02b5, B:93:0x028f, B:69:0x0223, B:64:0x020c, B:60:0x01f9, B:55:0x01e2, B:51:0x01d3, B:47:0x01bf, B:42:0x01a9), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:95:0x029a A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:3:0x000f, B:4:0x00b4, B:6:0x00ba, B:8:0x00c9, B:11:0x00d5, B:13:0x00e4, B:14:0x00ec, B:19:0x00fa, B:20:0x00fe, B:25:0x010c, B:26:0x0110, B:28:0x011f, B:29:0x0127, B:31:0x0142, B:32:0x014a, B:34:0x0159, B:23:0x0106, B:17:0x00f4, B:36:0x0167, B:38:0x018e, B:43:0x01b4, B:48:0x01ca, B:52:0x01d9, B:56:0x01e8, B:61:0x0204, B:65:0x0210, B:70:0x022e, B:72:0x0234, B:74:0x023c, B:76:0x0244, B:78:0x024e, B:86:0x027b, B:90:0x0287, B:95:0x029a, B:99:0x02a3, B:101:0x02ac, B:105:0x02bb, B:109:0x02c7, B:110:0x02d6, B:115:0x0317, B:117:0x0322, B:122:0x0330, B:124:0x033c, B:120:0x032a, B:113:0x0311, B:104:0x02b5, B:93:0x028f, B:69:0x0223, B:64:0x020c, B:60:0x01f9, B:55:0x01e2, B:51:0x01d3, B:47:0x01bf, B:42:0x01a9), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final DatabaseConversationWithRelated k3(String str, UUID uuid, j2 j2Var, q9.b bVar) {
        DatabaseConversationWithRelated databaseConversationWithRelated;
        int i;
        Map map;
        int i2;
        int i3;
        Map map2;
        int i4;
        DatabaseTermsAndConditions databaseTermsAndConditions;
        String strL1;
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated;
        String strL2;
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated2;
        boolean z;
        Integer numValueOf;
        Boolean boolValueOf;
        String strL3;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.g(1, m9.v.b(uuid));
            int iD = m9.o.d(dVarC0, "identifier");
            int iD2 = m9.o.d(dVarC0, "developerName");
            int iD3 = m9.o.d(dVarC0, "createdAt");
            int iD4 = m9.o.d(dVarC0, "endedAt");
            int iD5 = m9.o.d(dVarC0, "inboundHighWatermarkEntryId");
            int iD6 = m9.o.d(dVarC0, "outboundHighWatermarkEntryId");
            int iD7 = m9.o.d(dVarC0, "lastActivityTimestamp");
            int iD8 = m9.o.d(dVarC0, "preChatSubmissionTimestamp");
            int iD9 = m9.o.d(dVarC0, "activeModalities");
            int iD10 = m9.o.d(dVarC0, "modalityTransitionType");
            int iD11 = m9.o.d(dVarC0, "isTermsAndConditionsEnabled");
            int iD12 = m9.o.d(dVarC0, "isTermsAndConditionsRequired");
            int iD13 = m9.o.d(dVarC0, "label");
            int iD14 = m9.o.d(dVarC0, "isChecked");
            int iD15 = m9.o.d(dVarC0, "errorType");
            androidx.collection.a<m9.a, List<DatabaseParticipantWithRelated>> aVar = new androidx.collection.a<>();
            androidx.collection.a<m9.a, List<DatabasePreChatFieldWithRelated>> aVar2 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseConversationEntryWithRelated> aVar3 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseConversationEntryWithRelated> aVar4 = new androidx.collection.a<>();
            androidx.collection.a<m9.a, List<DatabaseActiveParticipant>> aVar5 = new androidx.collection.a<>();
            Long l = null;
            androidx.collection.b0<DatabaseConversationEntryWithRelated> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            Map aVar6 = new androidx.collection.a();
            Map aVar7 = new androidx.collection.a();
            while (dVarC0.A0()) {
                m9.a aVar8 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar.containsKey(aVar8)) {
                    aVar.put(aVar8, new ArrayList());
                }
                m9.a aVar9 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar2.containsKey(aVar9)) {
                    aVar2.put(aVar9, new ArrayList());
                }
                String strL4 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                if (strL4 != null) {
                    aVar3.put(strL4, (Object) null);
                }
                String strL5 = dVarC0.isNull(iD6) ? null : dVarC0.L1(iD6);
                if (strL5 != null) {
                    aVar4.put(strL5, (Object) null);
                }
                m9.a aVar10 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar5.containsKey(aVar10)) {
                    aVar5.put(aVar10, new ArrayList());
                }
                int i5 = iD5;
                int i6 = iD6;
                b0Var.h(dVarC0.getLong(iD7), (Object) null);
                m9.a aVar11 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar6.containsKey(aVar11)) {
                    aVar6.put(aVar11, new ArrayList());
                }
                m9.a aVar12 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar7.containsKey(aVar12)) {
                    aVar7.put(aVar12, new ArrayList());
                }
                iD6 = i6;
                iD5 = i5;
                l = null;
            }
            Long l2 = l;
            int i7 = iD5;
            int i8 = iD6;
            dVarC0.reset();
            j2Var.z2(bVar, aVar);
            j2Var.H2(bVar, aVar2);
            j2Var.z1(bVar, aVar3);
            j2Var.z1(bVar, aVar4);
            j2Var.f1(bVar, aVar5);
            j2Var.B1(bVar, b0Var);
            j2Var.D1(bVar, aVar6);
            j2Var.F1(bVar, aVar7);
            if (dVarC0.A0()) {
                UUID uuidA = m9.v.a(dVarC0.getBlob(iD));
                String strL6 = dVarC0.L1(iD2);
                Long lValueOf = dVarC0.isNull(iD3) ? l2 : Long.valueOf(dVarC0.getLong(iD3));
                Long lValueOf2 = dVarC0.isNull(iD4) ? l2 : Long.valueOf(dVarC0.getLong(iD4));
                String strL7 = dVarC0.isNull(i7) ? l2 : dVarC0.L1(i7);
                String strL8 = dVarC0.isNull(i8) ? l2 : dVarC0.L1(i8);
                long j = dVarC0.getLong(iD7);
                Long lValueOf3 = dVarC0.isNull(iD8) ? l2 : Long.valueOf(dVarC0.getLong(iD8));
                List listA = j2Var.__modalityTypeConverter.a(dVarC0.isNull(iD9) ? l2 : dVarC0.L1(iD9));
                ModalityTransitionType modalityTransitionTypeQ0 = dVarC0.isNull(iD10) ? null : j2Var.Q0(dVarC0.L1(iD10));
                if (dVarC0.isNull(iD11)) {
                    i3 = iD12;
                    if (dVarC0.isNull(i3)) {
                        i = iD13;
                        if (dVarC0.isNull(i)) {
                            map = aVar7;
                            i2 = iD14;
                            if (dVarC0.isNull(i2)) {
                                map2 = aVar6;
                                i4 = iD15;
                                if (dVarC0.isNull(i4)) {
                                    databaseTermsAndConditions = null;
                                }
                                DatabaseConversation databaseConversation = new DatabaseConversation(uuidA, strL6, lValueOf, lValueOf2, strL7, strL8, j, lValueOf3, databaseTermsAndConditions, listA, modalityTransitionTypeQ0);
                                Object value = MapsKt.getValue(aVar, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                List list = (List) value;
                                Object value2 = MapsKt.getValue(aVar2, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                List list2 = (List) value2;
                                if (dVarC0.isNull(i7)) {
                                    strL1 = null;
                                } else {
                                    strL1 = dVarC0.L1(i7);
                                }
                                if (strL1 != null) {
                                    databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) aVar3.get(strL1);
                                } else {
                                    databaseConversationEntryWithRelated = null;
                                }
                                if (dVarC0.isNull(i8)) {
                                    strL2 = null;
                                } else {
                                    strL2 = dVarC0.L1(i8);
                                }
                                if (strL2 != null) {
                                    databaseConversationEntryWithRelated2 = (DatabaseConversationEntryWithRelated) aVar4.get(strL2);
                                } else {
                                    databaseConversationEntryWithRelated2 = null;
                                }
                                Object value3 = MapsKt.getValue(aVar5, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                List list3 = (List) value3;
                                DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated3 = (DatabaseConversationEntryWithRelated) b0Var.d(dVarC0.getLong(iD7));
                                Object value4 = MapsKt.getValue(map2, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                List list4 = (List) value4;
                                Object value5 = MapsKt.getValue(map, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                databaseConversationWithRelated = new DatabaseConversationWithRelated(databaseConversation, list, list2, databaseConversationEntryWithRelated, databaseConversationEntryWithRelated2, list3, databaseConversationEntryWithRelated3, list4, (List) value5);
                            }
                            if (((int) dVarC0.getLong(iD11)) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (dVarC0.isNull(i3)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) dVarC0.getLong(i3));
                            }
                            if (numValueOf != null) {
                                if (numValueOf.intValue() != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                boolValueOf = Boolean.valueOf(z3);
                            } else {
                                boolValueOf = null;
                            }
                            if (dVarC0.isNull(i)) {
                                strL3 = null;
                            } else {
                                strL3 = dVarC0.L1(i);
                            }
                            if (((int) dVarC0.getLong(i2)) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            databaseTermsAndConditions = new DatabaseTermsAndConditions(z, boolValueOf, strL3, z2, bj0.e.b(dVarC0.L1(i4)));
                            DatabaseConversation databaseConversation2 = new DatabaseConversation(uuidA, strL6, lValueOf, lValueOf2, strL7, strL8, j, lValueOf3, databaseTermsAndConditions, listA, modalityTransitionTypeQ0);
                            Object value6 = MapsKt.getValue(aVar, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                            List list5 = (List) value6;
                            Object value7 = MapsKt.getValue(aVar2, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                            List list6 = (List) value7;
                            if (dVarC0.isNull(i7)) {
                                strL1 = null;
                            } else {
                                strL1 = dVarC0.L1(i7);
                            }
                            if (strL1 != null) {
                                databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) aVar3.get(strL1);
                            } else {
                                databaseConversationEntryWithRelated = null;
                            }
                            if (dVarC0.isNull(i8)) {
                                strL2 = null;
                            } else {
                                strL2 = dVarC0.L1(i8);
                            }
                            if (strL2 != null) {
                                databaseConversationEntryWithRelated2 = (DatabaseConversationEntryWithRelated) aVar4.get(strL2);
                            } else {
                                databaseConversationEntryWithRelated2 = null;
                            }
                            Object value8 = MapsKt.getValue(aVar5, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                            List list7 = (List) value8;
                            DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated4 = (DatabaseConversationEntryWithRelated) b0Var.d(dVarC0.getLong(iD7));
                            Object value9 = MapsKt.getValue(map2, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                            List list8 = (List) value9;
                            Object value10 = MapsKt.getValue(map, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                            databaseConversationWithRelated = new DatabaseConversationWithRelated(databaseConversation2, list5, list6, databaseConversationEntryWithRelated, databaseConversationEntryWithRelated2, list7, databaseConversationEntryWithRelated4, list8, (List) value10);
                        }
                    } else {
                        i = iD13;
                    }
                    map = aVar7;
                    i2 = iD14;
                } else {
                    i = iD13;
                    map = aVar7;
                    i2 = iD14;
                    i3 = iD12;
                }
                map2 = aVar6;
                i4 = iD15;
                if (((int) dVarC0.getLong(iD11)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (dVarC0.isNull(i3)) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) dVarC0.getLong(i3));
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolValueOf = Boolean.valueOf(z3);
                } else {
                    boolValueOf = null;
                }
                if (dVarC0.isNull(i)) {
                    strL3 = null;
                } else {
                    strL3 = dVarC0.L1(i);
                }
                if (((int) dVarC0.getLong(i2)) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                databaseTermsAndConditions = new DatabaseTermsAndConditions(z, boolValueOf, strL3, z2, bj0.e.b(dVarC0.L1(i4)));
                DatabaseConversation databaseConversation3 = new DatabaseConversation(uuidA, strL6, lValueOf, lValueOf2, strL7, strL8, j, lValueOf3, databaseTermsAndConditions, listA, modalityTransitionTypeQ0);
                Object value11 = MapsKt.getValue(aVar, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                List list9 = (List) value11;
                Object value12 = MapsKt.getValue(aVar2, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                List list10 = (List) value12;
                if (dVarC0.isNull(i7)) {
                    strL1 = null;
                } else {
                    strL1 = dVarC0.L1(i7);
                }
                if (strL1 != null) {
                    databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) aVar3.get(strL1);
                } else {
                    databaseConversationEntryWithRelated = null;
                }
                if (dVarC0.isNull(i8)) {
                    strL2 = null;
                } else {
                    strL2 = dVarC0.L1(i8);
                }
                if (strL2 != null) {
                    databaseConversationEntryWithRelated2 = (DatabaseConversationEntryWithRelated) aVar4.get(strL2);
                } else {
                    databaseConversationEntryWithRelated2 = null;
                }
                Object value13 = MapsKt.getValue(aVar5, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                List list11 = (List) value13;
                DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated5 = (DatabaseConversationEntryWithRelated) b0Var.d(dVarC0.getLong(iD7));
                Object value14 = MapsKt.getValue(map2, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                List list12 = (List) value14;
                Object value15 = MapsKt.getValue(map, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                databaseConversationWithRelated = new DatabaseConversationWithRelated(databaseConversation3, list9, list10, databaseConversationEntryWithRelated, databaseConversationEntryWithRelated2, list11, databaseConversationEntryWithRelated5, list12, (List) value15);
            } else {
                databaseConversationWithRelated = null;
            }
            return databaseConversationWithRelated;
        } finally {
            dVarC0.close();
        }
    }

    private final void l1(final q9.b _connection, androidx.collection.a<String, DatabaseCancelAction> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.w1
                public final Object invoke(Object obj) {
                    return j2.m1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `messageId`,`inReplyToMessageId`,`sequenceId`,`timestamp` FROM `DatabaseCancelAction` WHERE `messageId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "messageId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iC);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseCancelAction(dVarC0.L1(0), dVarC0.L1(1), (int) dVarC0.getLong(2), dVarC0.getLong(3)));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void l2(final q9.b _connection, androidx.collection.a<String, DatabaseMessageWithRelated> _map) {
        Boolean boolValueOf;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.i1
                public final Object invoke(Object obj) {
                    return j2.m2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `entryId`,`messageType`,`formatType`,`text`,`inReplyToMessageId`,`messageReason`,`identifier`,`wasRevised` FROM `DatabaseMessage` WHERE `inReplyToMessageId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "inReplyToMessageId");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<String, DatabaseAttachment> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseOptionItem>> aVar2 = new androidx.collection.a<>();
            Map aVar3 = new androidx.collection.a();
            androidx.collection.l1 aVar4 = new androidx.collection.a();
            androidx.collection.a<String, DatabaseRichLink> aVar5 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseWebView> aVar6 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseFormInputsWithRelated> aVar7 = new androidx.collection.a<>();
            androidx.collection.a<String, tj0.e> aVar8 = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseCitationWithRelated>> aVar9 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseExperienceType> aVar10 = new androidx.collection.a<>();
            String str = "getValue(...)";
            androidx.collection.a<String, DatabaseExperienceTypeChoices> aVar11 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseErrorMessageWithRelated> aVar12 = new androidx.collection.a<>();
            int i2 = iC;
            androidx.collection.a<String, DatabaseExperienceTypeResponse> aVar13 = new androidx.collection.a<>();
            androidx.collection.a aVar14 = new androidx.collection.a();
            while (dVarC0.A0()) {
                androidx.collection.a aVar15 = aVar14;
                aVar.put(dVarC0.L1(0), (Object) null);
                String strL1 = dVarC0.L1(0);
                if (!aVar2.containsKey(strL1)) {
                    aVar2.put(strL1, new ArrayList());
                }
                String strL2 = dVarC0.L1(0);
                if (!aVar3.containsKey(strL2)) {
                    aVar3.put(strL2, new ArrayList());
                }
                aVar4.put(dVarC0.L1(0), (Object) null);
                androidx.collection.l1 l1Var = aVar4;
                aVar5.put(dVarC0.L1(0), (Object) null);
                aVar6.put(dVarC0.L1(0), (Object) null);
                aVar7.put(dVarC0.L1(0), (Object) null);
                aVar8.put(dVarC0.L1(0), (Object) null);
                String strL3 = dVarC0.L1(0);
                if (!aVar9.containsKey(strL3)) {
                    aVar9.put(strL3, new ArrayList());
                }
                aVar10.put(dVarC0.L1(0), (Object) null);
                aVar11.put(dVarC0.L1(0), (Object) null);
                aVar12.put(dVarC0.L1(0), (Object) null);
                aVar13.put(dVarC0.L1(0), (Object) null);
                aVar15.put(dVarC0.L1(0), (Object) null);
                aVar14 = aVar15;
                aVar4 = l1Var;
            }
            androidx.collection.a aVar16 = aVar14;
            androidx.collection.l1 l1Var2 = aVar4;
            dVarC0.reset();
            this = this;
            this.h1(_connection, aVar);
            this.n2(_connection, aVar2);
            this.p2(_connection, aVar3);
            Map map = aVar3;
            this.n1(_connection, l1Var2);
            this.L2(_connection, aVar5);
            this.d3(_connection, aVar6);
            this.b2(_connection, aVar7);
            this.d2(_connection, aVar8);
            this.r1(_connection, aVar9);
            this.T1(_connection, aVar10);
            this.V1(_connection, aVar11);
            this.R1(_connection, aVar12);
            this.X1(_connection, aVar13);
            this.l1(_connection, aVar16);
            while (dVarC0.A0()) {
                int i3 = i2;
                String strL4 = dVarC0.isNull(i3) ? null : dVarC0.L1(i3);
                if (strL4 != null) {
                    androidx.collection.a aVar17 = aVar16;
                    if (_map.containsKey(strL4)) {
                        String strL5 = dVarC0.L1(0);
                        String str2 = strL4;
                        Message.ConversationEntryMessageType conversationEntryMessageTypeF0 = this.F0(dVarC0.L1(1));
                        MessageFormat.FormatType formatTypeA = bj0.c.a(dVarC0.L1(2));
                        String strL6 = dVarC0.isNull(3) ? null : dVarC0.L1(3);
                        String strL7 = dVarC0.isNull(4) ? null : dVarC0.L1(4);
                        MessageReason messageReasonO0 = dVarC0.isNull(5) ? null : this.O0(dVarC0.L1(5));
                        String strL8 = dVarC0.L1(6);
                        Integer numValueOf = dVarC0.isNull(7) ? null : Integer.valueOf((int) dVarC0.getLong(7));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        } else {
                            boolValueOf = null;
                        }
                        nj0.c cVar = new nj0.c(strL5, conversationEntryMessageTypeF0, formatTypeA, strL6, strL7, messageReasonO0, strL8, boolValueOf);
                        DatabaseAttachment databaseAttachment = (DatabaseAttachment) aVar.get(dVarC0.L1(0));
                        Object value = MapsKt.getValue(aVar2, dVarC0.L1(0));
                        String str3 = str;
                        Intrinsics.checkNotNullExpressionValue(value, str3);
                        List list = (List) value;
                        Map map2 = map;
                        Object value2 = MapsKt.getValue(map2, dVarC0.L1(0));
                        Intrinsics.checkNotNullExpressionValue(value2, str3);
                        DatabaseCarouselWithRelated databaseCarouselWithRelated = (DatabaseCarouselWithRelated) l1Var2.get(dVarC0.L1(0));
                        DatabaseRichLink databaseRichLink = (DatabaseRichLink) aVar5.get(dVarC0.L1(0));
                        DatabaseWebView databaseWebView = (DatabaseWebView) aVar6.get(dVarC0.L1(0));
                        DatabaseFormInputsWithRelated databaseFormInputsWithRelated = (DatabaseFormInputsWithRelated) aVar7.get(dVarC0.L1(0));
                        tj0.e eVar = (tj0.e) aVar8.get(dVarC0.L1(0));
                        Object value3 = MapsKt.getValue(aVar9, dVarC0.L1(0));
                        Intrinsics.checkNotNullExpressionValue(value3, str3);
                        androidx.collection.a<String, DatabaseErrorMessageWithRelated> aVar18 = aVar12;
                        map = map2;
                        DatabaseMessageWithRelated databaseMessageWithRelated = new DatabaseMessageWithRelated(cVar, databaseAttachment, list, (List) value2, databaseCarouselWithRelated, databaseRichLink, databaseWebView, databaseFormInputsWithRelated, eVar, (List) value3, (DatabaseExperienceType) aVar10.get(dVarC0.L1(0)), (DatabaseExperienceTypeChoices) aVar11.get(dVarC0.L1(0)), (DatabaseErrorMessageWithRelated) aVar18.get(dVarC0.L1(0)), (DatabaseExperienceTypeResponse) aVar13.get(dVarC0.L1(0)), (DatabaseCancelAction) aVar17.get(dVarC0.L1(0)));
                        aVar17 = aVar17;
                        _map.put(str2, databaseMessageWithRelated);
                        str = str3;
                        aVar12 = aVar18;
                    }
                    aVar16 = aVar17;
                } else {
                    this = this;
                }
                i2 = i3;
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x02de  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e0 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02eb A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:110:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:113:0x0303  */
    /* JADX WARN: Code duplicated, block: B:114:0x0306 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0313  */
    /* JADX WARN: Code duplicated, block: B:118:0x0316  */
    /* JADX WARN: Code duplicated, block: B:122:0x0362  */
    /* JADX WARN: Code duplicated, block: B:123:0x0364 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x036a A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0373  */
    /* JADX WARN: Code duplicated, block: B:129:0x037b  */
    /* JADX WARN: Code duplicated, block: B:130:0x037d A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0383 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x038c  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:99:0x02d6  */
    public static final List l3(String str, boolean z, long j, UUID uuid, boolean z2, int i, j2 j2Var, q9.b bVar) {
        int i2;
        androidx.collection.a aVar;
        int i3;
        int i4;
        androidx.collection.a aVar2;
        int i5;
        DatabaseTermsAndConditions databaseTermsAndConditions;
        String strL1;
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated;
        String strL2;
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated2;
        boolean z3;
        Integer numValueOf;
        Boolean boolValueOf;
        String strL3;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, z ? 1L : 0L);
            dVarC0.f(2, j);
            dVarC0.f(3, j);
            if (uuid == null) {
                dVarC0.h(4);
            } else {
                dVarC0.g(4, m9.v.b(uuid));
            }
            if (uuid == null) {
                dVarC0.h(5);
            } else {
                dVarC0.g(5, m9.v.b(uuid));
            }
            dVarC0.f(6, z2 ? 1L : 0L);
            long j2 = i;
            dVarC0.f(7, j2);
            dVarC0.f(8, j2);
            int iD = m9.o.d(dVarC0, "identifier");
            int iD2 = m9.o.d(dVarC0, "developerName");
            int iD3 = m9.o.d(dVarC0, "createdAt");
            int iD4 = m9.o.d(dVarC0, "endedAt");
            int iD5 = m9.o.d(dVarC0, "inboundHighWatermarkEntryId");
            int iD6 = m9.o.d(dVarC0, "outboundHighWatermarkEntryId");
            int iD7 = m9.o.d(dVarC0, "lastActivityTimestamp");
            int iD8 = m9.o.d(dVarC0, "preChatSubmissionTimestamp");
            int iD9 = m9.o.d(dVarC0, "activeModalities");
            int iD10 = m9.o.d(dVarC0, "modalityTransitionType");
            int iD11 = m9.o.d(dVarC0, "isTermsAndConditionsEnabled");
            int iD12 = m9.o.d(dVarC0, "isTermsAndConditionsRequired");
            String str2 = "getValue(...)";
            int iD13 = m9.o.d(dVarC0, "label");
            int iD14 = m9.o.d(dVarC0, "isChecked");
            int iD15 = m9.o.d(dVarC0, "errorType");
            androidx.collection.a<m9.a, List<DatabaseParticipantWithRelated>> aVar3 = new androidx.collection.a<>();
            int i6 = iD12;
            androidx.collection.a<m9.a, List<DatabasePreChatFieldWithRelated>> aVar4 = new androidx.collection.a<>();
            int i7 = iD11;
            androidx.collection.a<String, DatabaseConversationEntryWithRelated> aVar5 = new androidx.collection.a<>();
            int i8 = iD10;
            androidx.collection.a<String, DatabaseConversationEntryWithRelated> aVar6 = new androidx.collection.a<>();
            int i9 = iD9;
            androidx.collection.a<m9.a, List<DatabaseActiveParticipant>> aVar7 = new androidx.collection.a<>();
            int i10 = iD8;
            int i11 = iD4;
            int i12 = iD3;
            Object obj = null;
            int i13 = iD2;
            androidx.collection.b0<DatabaseConversationEntryWithRelated> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            androidx.collection.a aVar8 = new androidx.collection.a();
            androidx.collection.a aVar9 = new androidx.collection.a();
            while (dVarC0.A0()) {
                m9.a aVar10 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar3.containsKey(aVar10)) {
                    aVar3.put(aVar10, new ArrayList());
                }
                m9.a aVar11 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar4.containsKey(aVar11)) {
                    aVar4.put(aVar11, new ArrayList());
                }
                String strL4 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                if (strL4 != null) {
                    aVar5.put(strL4, (Object) null);
                }
                String strL5 = dVarC0.isNull(iD6) ? null : dVarC0.L1(iD6);
                if (strL5 != null) {
                    aVar6.put(strL5, (Object) null);
                }
                m9.a aVar12 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar7.containsKey(aVar12)) {
                    aVar7.put(aVar12, new ArrayList());
                }
                int i14 = iD5;
                int i15 = iD6;
                b0Var.h(dVarC0.getLong(iD7), (Object) null);
                m9.a aVar13 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar8.containsKey(aVar13)) {
                    aVar8.put(aVar13, new ArrayList());
                }
                m9.a aVar14 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar9.containsKey(aVar14)) {
                    aVar9.put(aVar14, new ArrayList());
                }
                iD6 = i15;
                iD5 = i14;
                obj = null;
            }
            int i16 = iD5;
            int i17 = iD6;
            dVarC0.reset();
            j2 j2Var2 = j2Var;
            j2Var2.z2(bVar, aVar3);
            j2Var2.H2(bVar, aVar4);
            j2Var2.z1(bVar, aVar5);
            j2Var2.z1(bVar, aVar6);
            j2Var2.f1(bVar, aVar7);
            j2Var2.B1(bVar, b0Var);
            j2Var2.D1(bVar, aVar8);
            j2Var2.F1(bVar, aVar9);
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                UUID uuidA = m9.v.a(dVarC0.getBlob(iD));
                int i18 = i13;
                String strL6 = dVarC0.L1(i18);
                int i19 = i12;
                Long lValueOf = dVarC0.isNull(i19) ? null : Long.valueOf(dVarC0.getLong(i19));
                i12 = i19;
                int i20 = i11;
                Long lValueOf2 = dVarC0.isNull(i20) ? null : Long.valueOf(dVarC0.getLong(i20));
                i11 = i20;
                int i21 = i16;
                String strL7 = dVarC0.isNull(i21) ? null : dVarC0.L1(i21);
                String strL8 = dVarC0.isNull(i17) ? null : dVarC0.L1(i17);
                long j3 = dVarC0.getLong(iD7);
                i13 = i18;
                int i22 = i10;
                Long lValueOf3 = dVarC0.isNull(i22) ? null : Long.valueOf(dVarC0.getLong(i22));
                i10 = i22;
                int i23 = i9;
                ArrayList arrayList2 = arrayList;
                List<Modality> listA = j2Var2.__modalityTypeConverter.a(dVarC0.isNull(i23) ? null : dVarC0.L1(i23));
                int i24 = i8;
                ModalityTransitionType modalityTransitionTypeQ0 = dVarC0.isNull(i24) ? null : j2Var2.Q0(dVarC0.L1(i24));
                int i25 = i7;
                if (dVarC0.isNull(i25)) {
                    i8 = i24;
                    i4 = i6;
                    if (dVarC0.isNull(i4)) {
                        i2 = iD13;
                        if (dVarC0.isNull(i2)) {
                            aVar = aVar9;
                            i3 = iD14;
                            if (dVarC0.isNull(i3)) {
                                aVar2 = aVar8;
                                i5 = iD15;
                                if (dVarC0.isNull(i5)) {
                                    databaseTermsAndConditions = null;
                                }
                                DatabaseConversation databaseConversation = new DatabaseConversation(uuidA, strL6, lValueOf, lValueOf2, strL7, strL8, j3, lValueOf3, databaseTermsAndConditions, listA, modalityTransitionTypeQ0);
                                Object value = MapsKt.getValue(aVar3, new m9.a(dVarC0.getBlob(iD)));
                                String str3 = str2;
                                Intrinsics.checkNotNullExpressionValue(value, str3);
                                List list = (List) value;
                                int i26 = i5;
                                Object value2 = MapsKt.getValue(aVar4, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value2, str3);
                                List list2 = (List) value2;
                                if (dVarC0.isNull(i21)) {
                                    strL1 = null;
                                } else {
                                    strL1 = dVarC0.L1(i21);
                                }
                                if (strL1 != null) {
                                    databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) aVar5.get(strL1);
                                } else {
                                    databaseConversationEntryWithRelated = null;
                                }
                                if (dVarC0.isNull(i17)) {
                                    strL2 = null;
                                } else {
                                    strL2 = dVarC0.L1(i17);
                                }
                                if (strL2 != null) {
                                    databaseConversationEntryWithRelated2 = (DatabaseConversationEntryWithRelated) aVar6.get(strL2);
                                } else {
                                    databaseConversationEntryWithRelated2 = null;
                                }
                                Object value3 = MapsKt.getValue(aVar7, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value3, str3);
                                List list3 = (List) value3;
                                int i27 = iD7;
                                int i28 = i4;
                                long j4 = dVarC0.getLong(i27);
                                androidx.collection.b0<DatabaseConversationEntryWithRelated> b0Var2 = b0Var;
                                DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated3 = (DatabaseConversationEntryWithRelated) b0Var2.d(j4);
                                androidx.collection.a aVar15 = aVar2;
                                Object value4 = MapsKt.getValue(aVar15, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value4, str3);
                                List list4 = (List) value4;
                                androidx.collection.a aVar16 = aVar;
                                Object value5 = MapsKt.getValue(aVar16, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value5, str3);
                                int i29 = iD;
                                arrayList2.add(new DatabaseConversationWithRelated(databaseConversation, list, list2, databaseConversationEntryWithRelated, databaseConversationEntryWithRelated2, list3, databaseConversationEntryWithRelated3, list4, (List) value5));
                                iD7 = i27;
                                iD15 = i26;
                                str2 = str3;
                                b0Var = b0Var2;
                                i6 = i28;
                                i9 = i23;
                                i16 = i21;
                                iD14 = i3;
                                i7 = i25;
                                aVar9 = aVar16;
                                aVar8 = aVar15;
                                arrayList = arrayList2;
                                iD = i29;
                                iD13 = i2;
                                j2Var2 = j2Var;
                            }
                            if (((int) dVarC0.getLong(i25)) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (dVarC0.isNull(i4)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) dVarC0.getLong(i4));
                            }
                            if (numValueOf != null) {
                                if (numValueOf.intValue() != 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                boolValueOf = Boolean.valueOf(z5);
                            } else {
                                boolValueOf = null;
                            }
                            if (dVarC0.isNull(i2)) {
                                strL3 = null;
                            } else {
                                strL3 = dVarC0.L1(i2);
                            }
                            if (((int) dVarC0.getLong(i3)) != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            databaseTermsAndConditions = new DatabaseTermsAndConditions(z3, boolValueOf, strL3, z4, bj0.e.b(dVarC0.L1(i5)));
                            DatabaseConversation databaseConversation2 = new DatabaseConversation(uuidA, strL6, lValueOf, lValueOf2, strL7, strL8, j3, lValueOf3, databaseTermsAndConditions, listA, modalityTransitionTypeQ0);
                            Object value6 = MapsKt.getValue(aVar3, new m9.a(dVarC0.getBlob(iD)));
                            String str4 = str2;
                            Intrinsics.checkNotNullExpressionValue(value6, str4);
                            List list5 = (List) value6;
                            int i210 = i5;
                            Object value7 = MapsKt.getValue(aVar4, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value7, str4);
                            List list6 = (List) value7;
                            if (dVarC0.isNull(i21)) {
                                strL1 = null;
                            } else {
                                strL1 = dVarC0.L1(i21);
                            }
                            if (strL1 != null) {
                                databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) aVar5.get(strL1);
                            } else {
                                databaseConversationEntryWithRelated = null;
                            }
                            if (dVarC0.isNull(i17)) {
                                strL2 = null;
                            } else {
                                strL2 = dVarC0.L1(i17);
                            }
                            if (strL2 != null) {
                                databaseConversationEntryWithRelated2 = (DatabaseConversationEntryWithRelated) aVar6.get(strL2);
                            } else {
                                databaseConversationEntryWithRelated2 = null;
                            }
                            Object value8 = MapsKt.getValue(aVar7, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value8, str4);
                            List list7 = (List) value8;
                            int i211 = iD7;
                            int i212 = i4;
                            long j5 = dVarC0.getLong(i211);
                            androidx.collection.b0<DatabaseConversationEntryWithRelated> b0Var3 = b0Var;
                            DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated4 = (DatabaseConversationEntryWithRelated) b0Var3.d(j5);
                            androidx.collection.a aVar17 = aVar2;
                            Object value9 = MapsKt.getValue(aVar17, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value9, str4);
                            List list8 = (List) value9;
                            androidx.collection.a aVar18 = aVar;
                            Object value10 = MapsKt.getValue(aVar18, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value10, str4);
                            int i213 = iD;
                            arrayList2.add(new DatabaseConversationWithRelated(databaseConversation2, list5, list6, databaseConversationEntryWithRelated, databaseConversationEntryWithRelated2, list7, databaseConversationEntryWithRelated4, list8, (List) value10));
                            iD7 = i211;
                            iD15 = i210;
                            str2 = str4;
                            b0Var = b0Var3;
                            i6 = i212;
                            i9 = i23;
                            i16 = i21;
                            iD14 = i3;
                            i7 = i25;
                            aVar9 = aVar18;
                            aVar8 = aVar17;
                            arrayList = arrayList2;
                            iD = i213;
                            iD13 = i2;
                            j2Var2 = j2Var;
                        }
                    } else {
                        i2 = iD13;
                    }
                    aVar = aVar9;
                    i3 = iD14;
                } else {
                    i2 = iD13;
                    i8 = i24;
                    aVar = aVar9;
                    i3 = iD14;
                    i4 = i6;
                }
                aVar2 = aVar8;
                i5 = iD15;
                if (((int) dVarC0.getLong(i25)) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (dVarC0.isNull(i4)) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) dVarC0.getLong(i4));
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolValueOf = Boolean.valueOf(z5);
                } else {
                    boolValueOf = null;
                }
                if (dVarC0.isNull(i2)) {
                    strL3 = null;
                } else {
                    strL3 = dVarC0.L1(i2);
                }
                if (((int) dVarC0.getLong(i3)) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                databaseTermsAndConditions = new DatabaseTermsAndConditions(z3, boolValueOf, strL3, z4, bj0.e.b(dVarC0.L1(i5)));
                DatabaseConversation databaseConversation3 = new DatabaseConversation(uuidA, strL6, lValueOf, lValueOf2, strL7, strL8, j3, lValueOf3, databaseTermsAndConditions, listA, modalityTransitionTypeQ0);
                Object value11 = MapsKt.getValue(aVar3, new m9.a(dVarC0.getBlob(iD)));
                String str5 = str2;
                Intrinsics.checkNotNullExpressionValue(value11, str5);
                List list9 = (List) value11;
                int i214 = i5;
                Object value12 = MapsKt.getValue(aVar4, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value12, str5);
                List list10 = (List) value12;
                if (dVarC0.isNull(i21)) {
                    strL1 = null;
                } else {
                    strL1 = dVarC0.L1(i21);
                }
                if (strL1 != null) {
                    databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) aVar5.get(strL1);
                } else {
                    databaseConversationEntryWithRelated = null;
                }
                if (dVarC0.isNull(i17)) {
                    strL2 = null;
                } else {
                    strL2 = dVarC0.L1(i17);
                }
                if (strL2 != null) {
                    databaseConversationEntryWithRelated2 = (DatabaseConversationEntryWithRelated) aVar6.get(strL2);
                } else {
                    databaseConversationEntryWithRelated2 = null;
                }
                Object value13 = MapsKt.getValue(aVar7, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value13, str5);
                List list11 = (List) value13;
                int i215 = iD7;
                int i216 = i4;
                long j6 = dVarC0.getLong(i215);
                androidx.collection.b0<DatabaseConversationEntryWithRelated> b0Var4 = b0Var;
                DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated5 = (DatabaseConversationEntryWithRelated) b0Var4.d(j6);
                androidx.collection.a aVar19 = aVar2;
                Object value14 = MapsKt.getValue(aVar19, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value14, str5);
                List list12 = (List) value14;
                androidx.collection.a aVar110 = aVar;
                Object value15 = MapsKt.getValue(aVar110, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value15, str5);
                int i217 = iD;
                arrayList2.add(new DatabaseConversationWithRelated(databaseConversation3, list9, list10, databaseConversationEntryWithRelated, databaseConversationEntryWithRelated2, list11, databaseConversationEntryWithRelated5, list12, (List) value15));
                iD7 = i215;
                iD15 = i214;
                str2 = str5;
                b0Var = b0Var4;
                i6 = i216;
                i9 = i23;
                i16 = i21;
                iD14 = i3;
                i7 = i25;
                aVar9 = aVar110;
                aVar8 = aVar19;
                arrayList = arrayList2;
                iD = i217;
                iD13 = i2;
                j2Var2 = j2Var;
            }
            return arrayList;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.l1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.l2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x02de  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e0 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02eb A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:110:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:113:0x0303  */
    /* JADX WARN: Code duplicated, block: B:114:0x0306 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0313  */
    /* JADX WARN: Code duplicated, block: B:118:0x0316  */
    /* JADX WARN: Code duplicated, block: B:122:0x0362  */
    /* JADX WARN: Code duplicated, block: B:123:0x0364 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x036a A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0373  */
    /* JADX WARN: Code duplicated, block: B:129:0x037b  */
    /* JADX WARN: Code duplicated, block: B:130:0x037d A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0383 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0015, B:5:0x0023, B:11:0x0034, B:13:0x003f, B:14:0x00ef, B:16:0x00f5, B:18:0x0104, B:19:0x010c, B:21:0x011b, B:22:0x0123, B:27:0x0131, B:28:0x0135, B:33:0x0143, B:34:0x0147, B:36:0x0156, B:37:0x015e, B:39:0x0179, B:40:0x0181, B:42:0x0190, B:31:0x013d, B:25:0x012b, B:44:0x019e, B:45:0x01c4, B:47:0x01ca, B:52:0x01f2, B:57:0x020a, B:61:0x0219, B:65:0x0228, B:70:0x0248, B:75:0x025d, B:80:0x027b, B:82:0x0281, B:84:0x028b, B:86:0x0293, B:88:0x029d, B:96:0x02cc, B:100:0x02d8, B:105:0x02eb, B:109:0x02f4, B:111:0x02fd, B:115:0x030c, B:119:0x0318, B:120:0x0327, B:125:0x036a, B:127:0x0375, B:132:0x0383, B:134:0x038e, B:130:0x037d, B:123:0x0364, B:114:0x0306, B:103:0x02e0, B:79:0x0270, B:74:0x0254, B:69:0x023d, B:64:0x0222, B:60:0x0213, B:56:0x01ff, B:51:0x01e7, B:12:0x0038, B:8:0x002a), top: B:140:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x038c  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:99:0x02d6  */
    public static final List m3(String str, boolean z, long j, UUID uuid, boolean z2, int i, j2 j2Var, q9.b bVar) {
        int i2;
        androidx.collection.a aVar;
        int i3;
        int i4;
        androidx.collection.a aVar2;
        int i5;
        DatabaseTermsAndConditions databaseTermsAndConditions;
        String strL1;
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated;
        String strL2;
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated2;
        boolean z3;
        Integer numValueOf;
        Boolean boolValueOf;
        String strL3;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, z ? 1L : 0L);
            dVarC0.f(2, j);
            dVarC0.f(3, j);
            if (uuid == null) {
                dVarC0.h(4);
            } else {
                dVarC0.g(4, m9.v.b(uuid));
            }
            if (uuid == null) {
                dVarC0.h(5);
            } else {
                dVarC0.g(5, m9.v.b(uuid));
            }
            dVarC0.f(6, z2 ? 1L : 0L);
            long j2 = i;
            dVarC0.f(7, j2);
            dVarC0.f(8, j2);
            int iD = m9.o.d(dVarC0, "identifier");
            int iD2 = m9.o.d(dVarC0, "developerName");
            int iD3 = m9.o.d(dVarC0, "createdAt");
            int iD4 = m9.o.d(dVarC0, "endedAt");
            int iD5 = m9.o.d(dVarC0, "inboundHighWatermarkEntryId");
            int iD6 = m9.o.d(dVarC0, "outboundHighWatermarkEntryId");
            int iD7 = m9.o.d(dVarC0, "lastActivityTimestamp");
            int iD8 = m9.o.d(dVarC0, "preChatSubmissionTimestamp");
            int iD9 = m9.o.d(dVarC0, "activeModalities");
            int iD10 = m9.o.d(dVarC0, "modalityTransitionType");
            int iD11 = m9.o.d(dVarC0, "isTermsAndConditionsEnabled");
            int iD12 = m9.o.d(dVarC0, "isTermsAndConditionsRequired");
            String str2 = "getValue(...)";
            int iD13 = m9.o.d(dVarC0, "label");
            int iD14 = m9.o.d(dVarC0, "isChecked");
            int iD15 = m9.o.d(dVarC0, "errorType");
            androidx.collection.a<m9.a, List<DatabaseParticipantWithRelated>> aVar3 = new androidx.collection.a<>();
            int i6 = iD12;
            androidx.collection.a<m9.a, List<DatabasePreChatFieldWithRelated>> aVar4 = new androidx.collection.a<>();
            int i7 = iD11;
            androidx.collection.a<String, DatabaseConversationEntryWithRelated> aVar5 = new androidx.collection.a<>();
            int i8 = iD10;
            androidx.collection.a<String, DatabaseConversationEntryWithRelated> aVar6 = new androidx.collection.a<>();
            int i9 = iD9;
            androidx.collection.a<m9.a, List<DatabaseActiveParticipant>> aVar7 = new androidx.collection.a<>();
            int i10 = iD8;
            int i11 = iD4;
            int i12 = iD3;
            Object obj = null;
            int i13 = iD2;
            androidx.collection.b0<DatabaseConversationEntryWithRelated> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            androidx.collection.a aVar8 = new androidx.collection.a();
            androidx.collection.a aVar9 = new androidx.collection.a();
            while (dVarC0.A0()) {
                m9.a aVar10 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar3.containsKey(aVar10)) {
                    aVar3.put(aVar10, new ArrayList());
                }
                m9.a aVar11 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar4.containsKey(aVar11)) {
                    aVar4.put(aVar11, new ArrayList());
                }
                String strL4 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                if (strL4 != null) {
                    aVar5.put(strL4, (Object) null);
                }
                String strL5 = dVarC0.isNull(iD6) ? null : dVarC0.L1(iD6);
                if (strL5 != null) {
                    aVar6.put(strL5, (Object) null);
                }
                m9.a aVar12 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar7.containsKey(aVar12)) {
                    aVar7.put(aVar12, new ArrayList());
                }
                int i14 = iD5;
                int i15 = iD6;
                b0Var.h(dVarC0.getLong(iD7), (Object) null);
                m9.a aVar13 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar8.containsKey(aVar13)) {
                    aVar8.put(aVar13, new ArrayList());
                }
                m9.a aVar14 = new m9.a(dVarC0.getBlob(iD));
                if (!aVar9.containsKey(aVar14)) {
                    aVar9.put(aVar14, new ArrayList());
                }
                iD6 = i15;
                iD5 = i14;
                obj = null;
            }
            int i16 = iD5;
            int i17 = iD6;
            dVarC0.reset();
            j2 j2Var2 = j2Var;
            j2Var2.z2(bVar, aVar3);
            j2Var2.H2(bVar, aVar4);
            j2Var2.z1(bVar, aVar5);
            j2Var2.z1(bVar, aVar6);
            j2Var2.f1(bVar, aVar7);
            j2Var2.B1(bVar, b0Var);
            j2Var2.D1(bVar, aVar8);
            j2Var2.F1(bVar, aVar9);
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                UUID uuidA = m9.v.a(dVarC0.getBlob(iD));
                int i18 = i13;
                String strL6 = dVarC0.L1(i18);
                int i19 = i12;
                Long lValueOf = dVarC0.isNull(i19) ? null : Long.valueOf(dVarC0.getLong(i19));
                i12 = i19;
                int i20 = i11;
                Long lValueOf2 = dVarC0.isNull(i20) ? null : Long.valueOf(dVarC0.getLong(i20));
                i11 = i20;
                int i21 = i16;
                String strL7 = dVarC0.isNull(i21) ? null : dVarC0.L1(i21);
                String strL8 = dVarC0.isNull(i17) ? null : dVarC0.L1(i17);
                long j3 = dVarC0.getLong(iD7);
                i13 = i18;
                int i22 = i10;
                Long lValueOf3 = dVarC0.isNull(i22) ? null : Long.valueOf(dVarC0.getLong(i22));
                i10 = i22;
                int i23 = i9;
                ArrayList arrayList2 = arrayList;
                List<Modality> listA = j2Var2.__modalityTypeConverter.a(dVarC0.isNull(i23) ? null : dVarC0.L1(i23));
                int i24 = i8;
                ModalityTransitionType modalityTransitionTypeQ0 = dVarC0.isNull(i24) ? null : j2Var2.Q0(dVarC0.L1(i24));
                int i25 = i7;
                if (dVarC0.isNull(i25)) {
                    i8 = i24;
                    i4 = i6;
                    if (dVarC0.isNull(i4)) {
                        i2 = iD13;
                        if (dVarC0.isNull(i2)) {
                            aVar = aVar9;
                            i3 = iD14;
                            if (dVarC0.isNull(i3)) {
                                aVar2 = aVar8;
                                i5 = iD15;
                                if (dVarC0.isNull(i5)) {
                                    databaseTermsAndConditions = null;
                                }
                                DatabaseConversation databaseConversation = new DatabaseConversation(uuidA, strL6, lValueOf, lValueOf2, strL7, strL8, j3, lValueOf3, databaseTermsAndConditions, listA, modalityTransitionTypeQ0);
                                Object value = MapsKt.getValue(aVar3, new m9.a(dVarC0.getBlob(iD)));
                                String str3 = str2;
                                Intrinsics.checkNotNullExpressionValue(value, str3);
                                List list = (List) value;
                                int i26 = i5;
                                Object value2 = MapsKt.getValue(aVar4, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value2, str3);
                                List list2 = (List) value2;
                                if (dVarC0.isNull(i21)) {
                                    strL1 = null;
                                } else {
                                    strL1 = dVarC0.L1(i21);
                                }
                                if (strL1 != null) {
                                    databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) aVar5.get(strL1);
                                } else {
                                    databaseConversationEntryWithRelated = null;
                                }
                                if (dVarC0.isNull(i17)) {
                                    strL2 = null;
                                } else {
                                    strL2 = dVarC0.L1(i17);
                                }
                                if (strL2 != null) {
                                    databaseConversationEntryWithRelated2 = (DatabaseConversationEntryWithRelated) aVar6.get(strL2);
                                } else {
                                    databaseConversationEntryWithRelated2 = null;
                                }
                                Object value3 = MapsKt.getValue(aVar7, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value3, str3);
                                List list3 = (List) value3;
                                int i27 = iD7;
                                int i28 = i4;
                                long j4 = dVarC0.getLong(i27);
                                androidx.collection.b0<DatabaseConversationEntryWithRelated> b0Var2 = b0Var;
                                DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated3 = (DatabaseConversationEntryWithRelated) b0Var2.d(j4);
                                androidx.collection.a aVar15 = aVar2;
                                Object value4 = MapsKt.getValue(aVar15, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value4, str3);
                                List list4 = (List) value4;
                                androidx.collection.a aVar16 = aVar;
                                Object value5 = MapsKt.getValue(aVar16, new m9.a(dVarC0.getBlob(iD)));
                                Intrinsics.checkNotNullExpressionValue(value5, str3);
                                int i29 = iD;
                                arrayList2.add(new DatabaseConversationWithRelated(databaseConversation, list, list2, databaseConversationEntryWithRelated, databaseConversationEntryWithRelated2, list3, databaseConversationEntryWithRelated3, list4, (List) value5));
                                iD7 = i27;
                                iD15 = i26;
                                str2 = str3;
                                b0Var = b0Var2;
                                i6 = i28;
                                i9 = i23;
                                i16 = i21;
                                iD14 = i3;
                                i7 = i25;
                                aVar9 = aVar16;
                                aVar8 = aVar15;
                                arrayList = arrayList2;
                                iD = i29;
                                iD13 = i2;
                                j2Var2 = j2Var;
                            }
                            if (((int) dVarC0.getLong(i25)) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (dVarC0.isNull(i4)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) dVarC0.getLong(i4));
                            }
                            if (numValueOf != null) {
                                if (numValueOf.intValue() != 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                boolValueOf = Boolean.valueOf(z5);
                            } else {
                                boolValueOf = null;
                            }
                            if (dVarC0.isNull(i2)) {
                                strL3 = null;
                            } else {
                                strL3 = dVarC0.L1(i2);
                            }
                            if (((int) dVarC0.getLong(i3)) != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            databaseTermsAndConditions = new DatabaseTermsAndConditions(z3, boolValueOf, strL3, z4, bj0.e.b(dVarC0.L1(i5)));
                            DatabaseConversation databaseConversation2 = new DatabaseConversation(uuidA, strL6, lValueOf, lValueOf2, strL7, strL8, j3, lValueOf3, databaseTermsAndConditions, listA, modalityTransitionTypeQ0);
                            Object value6 = MapsKt.getValue(aVar3, new m9.a(dVarC0.getBlob(iD)));
                            String str4 = str2;
                            Intrinsics.checkNotNullExpressionValue(value6, str4);
                            List list5 = (List) value6;
                            int i210 = i5;
                            Object value7 = MapsKt.getValue(aVar4, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value7, str4);
                            List list6 = (List) value7;
                            if (dVarC0.isNull(i21)) {
                                strL1 = null;
                            } else {
                                strL1 = dVarC0.L1(i21);
                            }
                            if (strL1 != null) {
                                databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) aVar5.get(strL1);
                            } else {
                                databaseConversationEntryWithRelated = null;
                            }
                            if (dVarC0.isNull(i17)) {
                                strL2 = null;
                            } else {
                                strL2 = dVarC0.L1(i17);
                            }
                            if (strL2 != null) {
                                databaseConversationEntryWithRelated2 = (DatabaseConversationEntryWithRelated) aVar6.get(strL2);
                            } else {
                                databaseConversationEntryWithRelated2 = null;
                            }
                            Object value8 = MapsKt.getValue(aVar7, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value8, str4);
                            List list7 = (List) value8;
                            int i211 = iD7;
                            int i212 = i4;
                            long j5 = dVarC0.getLong(i211);
                            androidx.collection.b0<DatabaseConversationEntryWithRelated> b0Var3 = b0Var;
                            DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated4 = (DatabaseConversationEntryWithRelated) b0Var3.d(j5);
                            androidx.collection.a aVar17 = aVar2;
                            Object value9 = MapsKt.getValue(aVar17, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value9, str4);
                            List list8 = (List) value9;
                            androidx.collection.a aVar18 = aVar;
                            Object value10 = MapsKt.getValue(aVar18, new m9.a(dVarC0.getBlob(iD)));
                            Intrinsics.checkNotNullExpressionValue(value10, str4);
                            int i213 = iD;
                            arrayList2.add(new DatabaseConversationWithRelated(databaseConversation2, list5, list6, databaseConversationEntryWithRelated, databaseConversationEntryWithRelated2, list7, databaseConversationEntryWithRelated4, list8, (List) value10));
                            iD7 = i211;
                            iD15 = i210;
                            str2 = str4;
                            b0Var = b0Var3;
                            i6 = i212;
                            i9 = i23;
                            i16 = i21;
                            iD14 = i3;
                            i7 = i25;
                            aVar9 = aVar18;
                            aVar8 = aVar17;
                            arrayList = arrayList2;
                            iD = i213;
                            iD13 = i2;
                            j2Var2 = j2Var;
                        }
                    } else {
                        i2 = iD13;
                    }
                    aVar = aVar9;
                    i3 = iD14;
                } else {
                    i2 = iD13;
                    i8 = i24;
                    aVar = aVar9;
                    i3 = iD14;
                    i4 = i6;
                }
                aVar2 = aVar8;
                i5 = iD15;
                if (((int) dVarC0.getLong(i25)) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (dVarC0.isNull(i4)) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) dVarC0.getLong(i4));
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolValueOf = Boolean.valueOf(z5);
                } else {
                    boolValueOf = null;
                }
                if (dVarC0.isNull(i2)) {
                    strL3 = null;
                } else {
                    strL3 = dVarC0.L1(i2);
                }
                if (((int) dVarC0.getLong(i3)) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                databaseTermsAndConditions = new DatabaseTermsAndConditions(z3, boolValueOf, strL3, z4, bj0.e.b(dVarC0.L1(i5)));
                DatabaseConversation databaseConversation3 = new DatabaseConversation(uuidA, strL6, lValueOf, lValueOf2, strL7, strL8, j3, lValueOf3, databaseTermsAndConditions, listA, modalityTransitionTypeQ0);
                Object value11 = MapsKt.getValue(aVar3, new m9.a(dVarC0.getBlob(iD)));
                String str5 = str2;
                Intrinsics.checkNotNullExpressionValue(value11, str5);
                List list9 = (List) value11;
                int i214 = i5;
                Object value12 = MapsKt.getValue(aVar4, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value12, str5);
                List list10 = (List) value12;
                if (dVarC0.isNull(i21)) {
                    strL1 = null;
                } else {
                    strL1 = dVarC0.L1(i21);
                }
                if (strL1 != null) {
                    databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) aVar5.get(strL1);
                } else {
                    databaseConversationEntryWithRelated = null;
                }
                if (dVarC0.isNull(i17)) {
                    strL2 = null;
                } else {
                    strL2 = dVarC0.L1(i17);
                }
                if (strL2 != null) {
                    databaseConversationEntryWithRelated2 = (DatabaseConversationEntryWithRelated) aVar6.get(strL2);
                } else {
                    databaseConversationEntryWithRelated2 = null;
                }
                Object value13 = MapsKt.getValue(aVar7, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value13, str5);
                List list11 = (List) value13;
                int i215 = iD7;
                int i216 = i4;
                long j6 = dVarC0.getLong(i215);
                androidx.collection.b0<DatabaseConversationEntryWithRelated> b0Var4 = b0Var;
                DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated5 = (DatabaseConversationEntryWithRelated) b0Var4.d(j6);
                androidx.collection.a aVar19 = aVar2;
                Object value14 = MapsKt.getValue(aVar19, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value14, str5);
                List list12 = (List) value14;
                androidx.collection.a aVar110 = aVar;
                Object value15 = MapsKt.getValue(aVar110, new m9.a(dVarC0.getBlob(iD)));
                Intrinsics.checkNotNullExpressionValue(value15, str5);
                int i217 = iD;
                arrayList2.add(new DatabaseConversationWithRelated(databaseConversation3, list9, list10, databaseConversationEntryWithRelated, databaseConversationEntryWithRelated2, list11, databaseConversationEntryWithRelated5, list12, (List) value15));
                iD7 = i215;
                iD15 = i214;
                str2 = str5;
                b0Var = b0Var4;
                i6 = i216;
                i9 = i23;
                i16 = i21;
                iD14 = i3;
                i7 = i25;
                aVar9 = aVar110;
                aVar8 = aVar19;
                arrayList = arrayList2;
                iD = i217;
                iD13 = i2;
                j2Var2 = j2Var;
            }
            return arrayList;
        } finally {
            dVarC0.close();
        }
    }

    private final void n1(final q9.b _connection, androidx.collection.a<String, DatabaseCarouselWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.e2
                public final Object invoke(Object obj) {
                    return j2.o1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId` FROM `DatabaseCarousel` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<String, List<DatabaseItemWithInteractionsWithRelated>> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseAttachment>> aVar2 = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(0);
                if (!aVar.containsKey(strL1)) {
                    aVar.put(strL1, new ArrayList());
                }
                String strL2 = dVarC0.L1(0);
                if (!aVar2.containsKey(strL2)) {
                    aVar2.put(strL2, new ArrayList());
                }
            }
            dVarC0.reset();
            h2(_connection, aVar);
            j1(_connection, aVar2);
            while (dVarC0.A0()) {
                String strL3 = dVarC0.L1(iC);
                if (_map.containsKey(strL3)) {
                    oj0.c cVar = new oj0.c(dVarC0.L1(0));
                    Object value = MapsKt.getValue(aVar, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Object value2 = MapsKt.getValue(aVar2, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    _map.put(strL3, new DatabaseCarouselWithRelated(cVar, (List) value, (List) value2));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void n2(final q9.b _connection, androidx.collection.a<String, List<DatabaseOptionItem>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.n1
                public final Object invoke(Object obj) {
                    return j2.o2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `optionId`,`title`,`type`,`sortId`,`optionValue`,`experienceTypeValue`,`parentId` FROM `DatabaseOptionItem` WHERE `parentId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    String strL1 = dVarC0.L1(0);
                    String strL2 = null;
                    String strL3 = dVarC0.isNull(1) ? null : dVarC0.L1(1);
                    MessageFormat.FormatType formatTypeA = bj0.c.a(dVarC0.L1(2));
                    int i2 = (int) dVarC0.getLong(3);
                    String strL4 = dVarC0.isNull(4) ? null : dVarC0.L1(4);
                    if (!dVarC0.isNull(5)) {
                        strL2 = dVarC0.L1(5);
                    }
                    list.add(new DatabaseOptionItem(strL1, strL3, formatTypeA, i2, strL4, bj0.b.b(strL2), dVarC0.L1(6)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.n1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.n2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o3(j2 j2Var, DatabaseConversation databaseConversation, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j2Var.__updateAdapterOfDatabaseConversation.handle(bVar, databaseConversation);
    }

    private final void p1(final q9.b _connection, androidx.collection.a<m9.a, List<DatabaseChoiceListValue>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.e1
                public final Object invoke(Object obj) {
                    return j2.q1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseChoiceListValue`.`order` AS `order`,`DatabaseChoiceListValue`.`choiceListValueName` AS `choiceListValueName`,`DatabaseChoiceListValue`.`choiceListValueId` AS `choiceListValueId`,`DatabaseChoiceListValue`.`isDefaultValue` AS `isDefaultValue`,`DatabaseChoiceListValue`.`label` AS `label`,`DatabaseChoiceListValue`.`choiceListId` AS `choiceListId`,`DatabaseChoiceListValue`.`conversationId` AS `conversationId`,_junction.`conversationId` FROM `DatabaseChoiceListCrossRef` AS _junction INNER JOIN `DatabaseChoiceListValue` ON (_junction.`choiceListId` = `DatabaseChoiceListValue`.`choiceListId`) WHERE _junction.`conversationId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.g(i, ((m9.a) it.next()).a);
            i++;
        }
        while (dVarC0.A0()) {
            try {
                List list = (List) _map.get(new m9.a(dVarC0.getBlob(7)));
                if (list != null) {
                    list.add(new DatabaseChoiceListValue((int) dVarC0.getLong(0), dVarC0.L1(1), dVarC0.L1(2), ((int) dVarC0.getLong(3)) != 0, dVarC0.L1(4), dVarC0.L1(5), m9.v.a(dVarC0.getBlob(6))));
                }
            } catch (Throwable th) {
                dVarC0.close();
                throw th;
            }
        }
        dVarC0.close();
    }

    private final void p2(final q9.b _connection, androidx.collection.a<String, List<DatabaseOptionItem>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.s1
                public final Object invoke(Object obj) {
                    return j2.q2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseOptionItem`.`optionId` AS `optionId`,`DatabaseOptionItem`.`title` AS `title`,`DatabaseOptionItem`.`type` AS `type`,`DatabaseOptionItem`.`sortId` AS `sortId`,`DatabaseOptionItem`.`optionValue` AS `optionValue`,`DatabaseOptionItem`.`experienceTypeValue` AS `experienceTypeValue`,`DatabaseOptionItem`.`parentId` AS `parentId`,_junction.`entryId` FROM `DatabaseChoicesResponse` AS _junction INNER JOIN `DatabaseOptionItem` ON (_junction.`optionId` = `DatabaseOptionItem`.`optionId`) WHERE _junction.`entryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        while (dVarC0.A0()) {
            try {
                List list = (List) _map.get(dVarC0.L1(7));
                if (list != null) {
                    String strL1 = dVarC0.L1(0);
                    String strL2 = null;
                    String strL3 = dVarC0.isNull(1) ? null : dVarC0.L1(1);
                    MessageFormat.FormatType formatTypeA = bj0.c.a(dVarC0.L1(2));
                    int i2 = (int) dVarC0.getLong(3);
                    String strL4 = dVarC0.isNull(4) ? null : dVarC0.L1(4);
                    if (!dVarC0.isNull(5)) {
                        strL2 = dVarC0.L1(5);
                    }
                    list.add(new DatabaseOptionItem(strL1, strL3, formatTypeA, i2, strL4, bj0.b.b(strL2), dVarC0.L1(6)));
                }
            } catch (Throwable th) {
                dVarC0.close();
                throw th;
            }
        }
        dVarC0.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p3(String str, long j, UUID uuid, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, j);
            dVarC0.g(2, m9.v.b(uuid));
            dVarC0.A0();
            return m9.n.b(bVar);
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.p1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.p2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q3(String str, long j, UUID uuid, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, j);
            dVarC0.g(2, m9.v.b(uuid));
            dVarC0.f(3, j);
            dVarC0.A0();
            return m9.n.b(bVar);
        } finally {
            dVarC0.close();
        }
    }

    private final void r1(final q9.b _connection, androidx.collection.a<String, List<DatabaseCitationWithRelated>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.t1
                public final Object invoke(Object obj) {
                    return j2.s1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentEntryId`,`id` FROM `DatabaseCitation` WHERE `parentEntryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentEntryId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.b0<DatabaseCitedReference> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            androidx.collection.b0<DatabaseCitedDetailsWithRelated> b0Var2 = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                b0Var.h(dVarC0.getLong(1), (Object) null);
                b0Var2.h(dVarC0.getLong(1), (Object) null);
            }
            dVarC0.reset();
            x1(_connection, b0Var);
            t1(_connection, b0Var2);
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    DatabaseCitation databaseCitation = new DatabaseCitation(dVarC0.L1(0), dVarC0.getLong(1));
                    DatabaseCitedReference databaseCitedReference = (DatabaseCitedReference) b0Var.d(dVarC0.getLong(1));
                    if (databaseCitedReference == null) {
                        throw new IllegalStateException("Relationship item 'citedReference' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'id' and entityColumn named 'parentId'.");
                    }
                    list.add(new DatabaseCitationWithRelated(databaseCitation, databaseCitedReference, (DatabaseCitedDetailsWithRelated) b0Var2.d(dVarC0.getLong(1))));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void r2(final q9.b _connection, androidx.collection.b0<List<DatabaseOptionItem>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: cj0.b0
                public final Object invoke(Object obj) {
                    return j2.s2(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseOptionItem`.`optionId` AS `optionId`,`DatabaseOptionItem`.`title` AS `title`,`DatabaseOptionItem`.`type` AS `type`,`DatabaseOptionItem`.`sortId` AS `sortId`,`DatabaseOptionItem`.`optionValue` AS `optionValue`,`DatabaseOptionItem`.`experienceTypeValue` AS `experienceTypeValue`,`DatabaseOptionItem`.`parentId` AS `parentId`,_junction.`itemId` FROM `DatabaseItemWithInteractionsCrossRef` AS _junction INNER JOIN `DatabaseOptionItem` ON (_junction.`parentId` = `DatabaseOptionItem`.`parentId`) WHERE _junction.`itemId` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        while (dVarC0.A0()) {
            try {
                List list = (List) _map.d(dVarC0.getLong(7));
                if (list != null) {
                    String strL1 = dVarC0.L1(0);
                    String strL2 = null;
                    String strL3 = dVarC0.isNull(1) ? null : dVarC0.L1(1);
                    MessageFormat.FormatType formatTypeA = bj0.c.a(dVarC0.L1(2));
                    int i3 = (int) dVarC0.getLong(3);
                    String strL4 = dVarC0.isNull(4) ? null : dVarC0.L1(4);
                    if (!dVarC0.isNull(5)) {
                        strL2 = dVarC0.L1(5);
                    }
                    list.add(new DatabaseOptionItem(strL1, strL3, formatTypeA, i3, strL4, bj0.b.b(strL2), dVarC0.L1(6)));
                }
            } catch (Throwable th) {
                dVarC0.close();
                throw th;
            }
        }
        dVarC0.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r3(j2 j2Var, ConversationInboundHighWatermarkUpdate conversationInboundHighWatermarkUpdate, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j2Var.__updateAdapterOfConversationInboundHighWatermarkUpdateAsDatabaseConversation.handle(bVar, conversationInboundHighWatermarkUpdate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s1(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.r1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s2(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.r2(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s3(j2 j2Var, ConversationOutboundHighWatermarkUpdate conversationOutboundHighWatermarkUpdate, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j2Var.__updateAdapterOfConversationOutboundHighWatermarkUpdateAsDatabaseConversation.handle(bVar, conversationOutboundHighWatermarkUpdate);
    }

    private final void t1(final q9.b _connection, androidx.collection.b0<DatabaseCitedDetailsWithRelated> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.g2
                public final Object invoke(Object obj) {
                    return j2.u1(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentId`,`citedDetailsType` FROM `DatabaseCitedDetails` WHERE `parentId` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.b0<List<DatabaseCitedInlineMetadata>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                long j = dVarC0.getLong(0);
                if (!b0Var.c(j)) {
                    b0Var.h(j, new ArrayList());
                }
            }
            dVarC0.reset();
            v1(_connection, b0Var);
            while (dVarC0.A0()) {
                long j2 = dVarC0.getLong(iC);
                if (_map.c(j2)) {
                    DatabaseCitedDetails databaseCitedDetails = new DatabaseCitedDetails(dVarC0.getLong(0), D0(dVarC0.L1(1)));
                    Object objD = b0Var.d(dVarC0.getLong(0));
                    if (objD == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    _map.h(j2, new DatabaseCitedDetailsWithRelated(databaseCitedDetails, (List) objD));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void t2(final q9.b _connection, androidx.collection.b0<List<DatabaseOptionItem>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: cj0.f0
                public final Object invoke(Object obj) {
                    return j2.u2(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseOptionItem`.`optionId` AS `optionId`,`DatabaseOptionItem`.`title` AS `title`,`DatabaseOptionItem`.`type` AS `type`,`DatabaseOptionItem`.`sortId` AS `sortId`,`DatabaseOptionItem`.`optionValue` AS `optionValue`,`DatabaseOptionItem`.`experienceTypeValue` AS `experienceTypeValue`,`DatabaseOptionItem`.`parentId` AS `parentId`,_junction.`parentSectionId` FROM `DatabaseFormOptionItemCrossRef` AS _junction INNER JOIN `DatabaseOptionItem` ON (_junction.`parentId` = `DatabaseOptionItem`.`parentId`) WHERE _junction.`parentSectionId` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        while (dVarC0.A0()) {
            try {
                List list = (List) _map.d(dVarC0.getLong(7));
                if (list != null) {
                    String strL1 = dVarC0.L1(0);
                    String strL2 = null;
                    String strL3 = dVarC0.isNull(1) ? null : dVarC0.L1(1);
                    MessageFormat.FormatType formatTypeA = bj0.c.a(dVarC0.L1(2));
                    int i3 = (int) dVarC0.getLong(3);
                    String strL4 = dVarC0.isNull(4) ? null : dVarC0.L1(4);
                    if (!dVarC0.isNull(5)) {
                        strL2 = dVarC0.L1(5);
                    }
                    list.add(new DatabaseOptionItem(strL1, strL3, formatTypeA, i3, strL4, bj0.b.b(strL2), dVarC0.L1(6)));
                }
            } catch (Throwable th) {
                dVarC0.close();
                throw th;
            }
        }
        dVarC0.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u1(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.t1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u2(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.t2(bVar, b0Var);
        return Unit.INSTANCE;
    }

    private final void v1(final q9.b _connection, androidx.collection.b0<List<DatabaseCitedInlineMetadata>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: cj0.e0
                public final Object invoke(Object obj) {
                    return j2.w1(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentId`,`citedLocationOffset`,`id`,`claimStartOffset`,`claimEndOffset` FROM `DatabaseCitedInlineMetadata` WHERE `parentId` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.d(dVarC0.getLong(iC));
                if (list != null) {
                    list.add(new DatabaseCitedInlineMetadata(dVarC0.getLong(0), (dVarC0.isNull(3) && dVarC0.isNull(4)) ? null : new CitationClaim((int) dVarC0.getLong(3), (int) dVarC0.getLong(4)), (int) dVarC0.getLong(1), dVarC0.getLong(2)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void v2(final q9.b _connection, androidx.collection.b0<List<DatabaseOptionItem>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: cj0.i2
                public final Object invoke(Object obj) {
                    return j2.w2(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseOptionItem`.`optionId` AS `optionId`,`DatabaseOptionItem`.`title` AS `title`,`DatabaseOptionItem`.`type` AS `type`,`DatabaseOptionItem`.`sortId` AS `sortId`,`DatabaseOptionItem`.`optionValue` AS `optionValue`,`DatabaseOptionItem`.`experienceTypeValue` AS `experienceTypeValue`,`DatabaseOptionItem`.`parentId` AS `parentId`,_junction.`id` FROM `DatabaseFormOptionItemSelectionCrossRef` AS _junction INNER JOIN `DatabaseOptionItem` ON (_junction.`optionId` = `DatabaseOptionItem`.`optionId`) WHERE _junction.`id` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        while (dVarC0.A0()) {
            try {
                List list = (List) _map.d(dVarC0.getLong(7));
                if (list != null) {
                    String strL1 = dVarC0.L1(0);
                    String strL2 = null;
                    String strL3 = dVarC0.isNull(1) ? null : dVarC0.L1(1);
                    MessageFormat.FormatType formatTypeA = bj0.c.a(dVarC0.L1(2));
                    int i3 = (int) dVarC0.getLong(3);
                    String strL4 = dVarC0.isNull(4) ? null : dVarC0.L1(4);
                    if (!dVarC0.isNull(5)) {
                        strL2 = dVarC0.L1(5);
                    }
                    list.add(new DatabaseOptionItem(strL1, strL3, formatTypeA, i3, strL4, bj0.b.b(strL2), dVarC0.L1(6)));
                }
            } catch (Throwable th) {
                dVarC0.close();
                throw th;
            }
        }
        dVarC0.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w1(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.v1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w2(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.v2(bVar, b0Var);
        return Unit.INSTANCE;
    }

    private final void x1(final q9.b _connection, androidx.collection.b0<DatabaseCitedReference> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.z
                public final Object invoke(Object obj) {
                    return j2.y1(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `parentId`,`citedReferenceType`,`url`,`recordId`,`label` FROM `DatabaseCitedReference` WHERE `parentId` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "parentId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                long j = dVarC0.getLong(iC);
                if (_map.c(j)) {
                    _map.h(j, new DatabaseCitedReference(dVarC0.getLong(0), E0(dVarC0.L1(1)), dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3), dVarC0.isNull(4) ? null : dVarC0.L1(4)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void x2(final q9.b _connection, androidx.collection.a<String, DatabaseParticipant> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.d1
                public final Object invoke(Object obj) {
                    return j2.y2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseParticipant`.`subject` AS `subject`,`DatabaseParticipant`.`isLocal` AS `isLocal`,`DatabaseParticipant`.`app` AS `app`,`DatabaseParticipant`.`role` AS `role`,`DatabaseParticipant`.`context` AS `context`,`DatabaseParticipant`.`displayName` AS `displayName`,_junction.`entryId` FROM `DatabaseConversationEntryParticipantCrossRef` AS _junction INNER JOIN `DatabaseParticipant` ON (_junction.`subject` = `DatabaseParticipant`.`subject`) WHERE _junction.`entryId` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        while (dVarC0.A0()) {
            try {
                String strL1 = dVarC0.L1(6);
                if (_map.containsKey(strL1)) {
                    _map.put(strL1, new DatabaseParticipant(dVarC0.L1(0), ((int) dVarC0.getLong(1)) != 0, dVarC0.isNull(2) ? null : dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3), dVarC0.isNull(4) ? null : dVarC0.L1(4), dVarC0.L1(5)));
                }
            } catch (Throwable th) {
                dVarC0.close();
                throw th;
            }
        }
        dVarC0.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y1(j2 j2Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j2Var.x1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y2(j2 j2Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j2Var.x2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void z1(final q9.b _connection, androidx.collection.a<String, DatabaseConversationEntryWithRelated> _map) {
        DatabaseNetworkError databaseNetworkError;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.x0
                public final Object invoke(Object obj) {
                    return j2.A1(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`modality`,`entryId`,`isDirty`,`errorMessage`,`errorCode` FROM `DatabaseConversationEntry` WHERE `identifier` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "identifier");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.a<String, DatabaseParticipant> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar2 = new androidx.collection.a<>();
            androidx.collection.a<String, List<DatabaseEntriesWithRelated>> aVar3 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar4 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseMessageWithRelated> aVar5 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseRoutingResult> aVar6 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseRoutingWorkResult> aVar7 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseSessionStatusChanged> aVar8 = new androidx.collection.a<>();
            androidx.collection.a<String, DatabaseConversationUpdatedWithRelated> aVar9 = new androidx.collection.a<>();
            androidx.collection.a<String, List<vj0.a>> aVar10 = new androidx.collection.a<>();
            String str = "getValue(...)";
            androidx.collection.a<String, DatabaseUnknownEntry> aVar11 = new androidx.collection.a<>();
            while (dVarC0.A0()) {
                int i2 = iC;
                aVar.put(dVarC0.L1(8), (Object) null);
                aVar2.put(dVarC0.L1(8), (Object) null);
                String strL1 = dVarC0.L1(8);
                if (!aVar3.containsKey(strL1)) {
                    aVar3.put(strL1, new ArrayList());
                }
                aVar4.put(dVarC0.L1(8), (Object) null);
                aVar5.put(dVarC0.L1(2), (Object) null);
                aVar6.put(dVarC0.L1(8), (Object) null);
                aVar7.put(dVarC0.L1(8), (Object) null);
                aVar8.put(dVarC0.L1(8), (Object) null);
                aVar9.put(dVarC0.L1(8), (Object) null);
                String strL2 = dVarC0.L1(2);
                if (!aVar10.containsKey(strL2)) {
                    aVar10.put(strL2, new ArrayList());
                }
                aVar11.put(dVarC0.L1(8), (Object) null);
                iC = i2;
            }
            int i3 = iC;
            dVarC0.reset();
            this = this;
            this.x2(_connection, aVar);
            this.j2(_connection, aVar2);
            this.N1(_connection, aVar3);
            this.l2(_connection, aVar4);
            this.l2(_connection, aVar5);
            this.N2(_connection, aVar6);
            this.P2(_connection, aVar7);
            this.T2(_connection, aVar8);
            this.J1(_connection, aVar9);
            this.X2(_connection, aVar10);
            this.b3(_connection, aVar11);
            while (dVarC0.A0()) {
                i3 = i3;
                String strL3 = dVarC0.L1(i3);
                if (_map.containsKey(strL3)) {
                    String strL4 = dVarC0.L1(0);
                    UUID uuidA = m9.v.a(dVarC0.getBlob(1));
                    String strL5 = dVarC0.L1(2);
                    ConversationEntryType conversationEntryTypeG0 = this.G0(dVarC0.L1(3));
                    Long lValueOf = dVarC0.isNull(4) ? null : Long.valueOf(dVarC0.getLong(4));
                    long j = dVarC0.getLong(5);
                    ConversationEntryStatus conversationEntryStatusA = bj0.a.a((int) dVarC0.getLong(6));
                    Modality modalityR0 = dVarC0.isNull(7) ? null : this.R0(dVarC0.L1(7));
                    String strL6 = dVarC0.L1(8);
                    boolean z = ((int) dVarC0.getLong(9)) != 0;
                    if (dVarC0.isNull(10) && dVarC0.isNull(11)) {
                        databaseNetworkError = null;
                    } else {
                        databaseNetworkError = new DatabaseNetworkError(dVarC0.isNull(10) ? null : dVarC0.L1(10), dVarC0.isNull(11) ? null : Integer.valueOf((int) dVarC0.getLong(11)));
                    }
                    DatabaseConversationEntry databaseConversationEntry = new DatabaseConversationEntry(strL4, uuidA, strL5, conversationEntryTypeG0, lValueOf, j, conversationEntryStatusA, modalityR0, databaseNetworkError, strL6, z);
                    DatabaseParticipant databaseParticipant = (DatabaseParticipant) aVar.get(dVarC0.L1(8));
                    if (databaseParticipant == null) {
                        throw new IllegalStateException("Relationship item 'sender' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'entryId' and entityColumn named 'subject'.");
                    }
                    DatabaseMessageWithRelated databaseMessageWithRelated = (DatabaseMessageWithRelated) aVar2.get(dVarC0.L1(8));
                    Object value = MapsKt.getValue(aVar3, dVarC0.L1(8));
                    String str2 = str;
                    Intrinsics.checkNotNullExpressionValue(value, str2);
                    DatabaseMessageWithRelated databaseMessageWithRelated2 = (DatabaseMessageWithRelated) aVar4.get(dVarC0.L1(8));
                    DatabaseMessageWithRelated databaseMessageWithRelated3 = (DatabaseMessageWithRelated) aVar5.get(dVarC0.L1(2));
                    DatabaseRoutingResult databaseRoutingResult = (DatabaseRoutingResult) aVar6.get(dVarC0.L1(8));
                    DatabaseRoutingWorkResult databaseRoutingWorkResult = (DatabaseRoutingWorkResult) aVar7.get(dVarC0.L1(8));
                    DatabaseSessionStatusChanged databaseSessionStatusChanged = (DatabaseSessionStatusChanged) aVar8.get(dVarC0.L1(8));
                    DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated = (DatabaseConversationUpdatedWithRelated) aVar9.get(dVarC0.L1(8));
                    Object value2 = MapsKt.getValue(aVar10, dVarC0.L1(2));
                    Intrinsics.checkNotNullExpressionValue(value2, str2);
                    _map.put(strL3, new DatabaseConversationEntryWithRelated(databaseConversationEntry, databaseParticipant, databaseMessageWithRelated, (List) value, databaseMessageWithRelated2, databaseMessageWithRelated3, databaseRoutingResult, databaseRoutingWorkResult, databaseSessionStatusChanged, databaseConversationUpdatedWithRelated, (List) value2, (DatabaseUnknownEntry) aVar11.get(dVarC0.L1(8))));
                    str = str2;
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void z2(final q9.b _connection, androidx.collection.a<m9.a, List<DatabaseParticipantWithRelated>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.y0
                public final Object invoke(Object obj) {
                    return j2.A2(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `DatabaseParticipant`.`subject` AS `subject`,`DatabaseParticipant`.`isLocal` AS `isLocal`,`DatabaseParticipant`.`app` AS `app`,`DatabaseParticipant`.`role` AS `role`,`DatabaseParticipant`.`context` AS `context`,`DatabaseParticipant`.`displayName` AS `displayName`,_junction.`identifier` FROM `DatabaseConversationParticipantCrossRef` AS _junction INNER JOIN `DatabaseParticipant` ON (_junction.`subject` = `DatabaseParticipant`.`subject`) WHERE _junction.`identifier` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.g(i, ((m9.a) it.next()).a);
            i++;
        }
        while (dVarC0.A0()) {
            try {
                List list = (List) _map.get(new m9.a(dVarC0.getBlob(6)));
                if (list != null) {
                    list.add(new DatabaseParticipantWithRelated(new DatabaseParticipant(dVarC0.L1(0), ((int) dVarC0.getLong(1)) != 0, dVarC0.isNull(2) ? null : dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3), dVarC0.isNull(4) ? null : dVarC0.L1(4), dVarC0.L1(5))));
                }
            } catch (Throwable th) {
                dVarC0.close();
                throw th;
            }
        }
        dVarC0.close();
    }

    @Override // cj0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseConversation> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.n0
            public final Object invoke(Object obj) {
                return j2.j3(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // cj0.k
    @Nullable
    /* JADX INFO: renamed from: h3, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseConversation databaseConversation, @NotNull Continuation<? super Long> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.h0
            public final Object invoke(Object obj) {
                return Long.valueOf(j2.i3(this.a, databaseConversation, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // cj0.y
    @Nullable
    public Object j(@NotNull final UUID uuid, @NotNull Continuation<? super DatabaseConversationWithRelated> continuation) {
        final String str = "SELECT * FROM DatabaseConversation WHERE identifier = ? LIMIT 1";
        return m9.c.h(this.__db, true, true, new Function1() { // from class: cj0.j0
            public final Object invoke(Object obj) {
                return j2.k3(str, uuid, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // cj0.y
    @Nullable
    public Object k(final int i, @Nullable final UUID uuid, final long j, final boolean z, final boolean z2, @NotNull Continuation<? super List<DatabaseConversationWithRelated>> continuation) {
        final String str = "\n            \n            SELECT * FROM DatabaseConversation\n            WHERE\n                CASE WHEN ? THEN IFNULL(createdAt, 0) < ?\n                    ELSE IFNULL(createdAt, 0) > ? END\n                AND CASE WHEN ? IS NOT NULL THEN identifier = ?\n                    ELSE identifier = identifier END\n            ORDER BY\n                CASE WHEN ? THEN lastActivityTimestamp END DESC,\n                createdAt DESC\n        \n            LIMIT CASE WHEN ? = 0 THEN -1\n                ELSE ? END\n        ";
        return m9.c.h(this.__db, true, true, new Function1() { // from class: cj0.p0
            public final Object invoke(Object obj) {
                return j2.l3(str, z2, j, uuid, z, i, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // cj0.y
    @NotNull
    public po0.i<List<DatabaseConversationWithRelated>> m(final int limit, @Nullable final UUID conversationId, final long timestamp, final boolean orderByActivityDescending, final boolean isOlderThanTimestamp) {
        final String str = "\n            \n            SELECT * FROM DatabaseConversation\n            WHERE\n                CASE WHEN ? THEN IFNULL(createdAt, 0) < ?\n                    ELSE IFNULL(createdAt, 0) > ? END\n                AND CASE WHEN ? IS NOT NULL THEN identifier = ?\n                    ELSE identifier = identifier END\n            ORDER BY\n                CASE WHEN ? THEN lastActivityTimestamp END DESC,\n                createdAt DESC\n        \n            LIMIT CASE WHEN ? = 0 THEN -1\n                ELSE ? END\n        ";
        return h9.k.a(this.__db, true, new String[]{"DatabaseConversationParticipantCrossRef", "DatabaseParticipant", "DatabaseChoiceListCrossRef", "DatabaseChoiceListValue", "DatabasePreChatField", "DatabaseConversationEntryParticipantCrossRef", "DatabaseAttachment", "DatabaseOptionItem", "DatabaseChoicesResponse", "DatabaseItemWithInteractionsCrossRef", "DatabaseItemWithInteractions", "DatabaseCarousel", "DatabaseRichLink", "DatabaseWebView", "DatabaseFormOptionItemCrossRef", "DatabaseSelectInput", "DatabaseDatePickerInput", "DatabaseTextInput", "DatabaseSingleInputSection", "DatabaseFormInputs", "DatabaseFormOptionItemSelectionCrossRef", "DatabaseInputValue", "DatabaseRecordResult", "DatabaseFormError", "DatabaseFormResponse", "DatabaseCitedReference", "DatabaseCitedInlineMetadata", "DatabaseCitedDetails", "DatabaseCitation", "DatabaseExperienceType", "DatabaseExperienceTypeChoices", "DatabaseErrorDetail", "DatabaseErrorMessage", "DatabaseExperienceTypeResponse", "DatabaseCancelAction", "DatabaseMessage", "DatabaseEntriesParticipantCrossRef", "DatabaseParticipantMenu", "DatabaseEntries", "DatabaseRoutingResult", "DatabaseRoutingWorkResult", "DatabaseSessionStatusChanged", "DatabaseConversationUpdateOperation", "DatabaseConversationUpdated", "DatabaseStreamingToken", "DatabaseUnknownEntry", "DatabaseConversationEntry", "DatabaseActiveParticipant", "DatabaseUnreadMessageConversationEntries", "DatabaseConversation"}, new Function1() { // from class: cj0.m0
            public final Object invoke(Object obj) {
                return j2.m3(str, isOlderThanTimestamp, timestamp, conversationId, orderByActivityDescending, limit, this, (q9.b) obj);
            }
        });
    }

    @Override // cj0.k
    @Nullable
    /* JADX INFO: renamed from: n3, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseConversation databaseConversation, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.g0
            public final Object invoke(Object obj) {
                return Integer.valueOf(j2.o3(this.a, databaseConversation, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // cj0.y
    @Nullable
    public Object o(@NotNull final UUID uuid, final long j, @NotNull Continuation<? super Integer> continuation) {
        final String str = "UPDATE DatabaseConversation SET endedAt = ? WHERE identifier = ?";
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.i0
            public final Object invoke(Object obj) {
                return Integer.valueOf(j2.p3(str, j, uuid, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // cj0.y
    @Nullable
    public Object p(@NotNull final UUID uuid, final long j, @NotNull Continuation<? super Integer> continuation) {
        final String str = "\n        UPDATE DatabaseConversation SET lastActivityTimestamp = ?\n        WHERE identifier = ? AND lastActivityTimestamp < ?\n    ";
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.q0
            public final Object invoke(Object obj) {
                return Integer.valueOf(j2.q3(str, j, uuid, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // cj0.y
    @Nullable
    public Object q(@NotNull final ConversationInboundHighWatermarkUpdate conversationInboundHighWatermarkUpdate, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.l0
            public final Object invoke(Object obj) {
                return Integer.valueOf(j2.r3(this.a, conversationInboundHighWatermarkUpdate, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // cj0.y
    @Nullable
    public Object r(@NotNull final ConversationOutboundHighWatermarkUpdate conversationOutboundHighWatermarkUpdate, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.o0
            public final Object invoke(Object obj) {
                return Integer.valueOf(j2.s3(this.a, conversationOutboundHighWatermarkUpdate, (q9.b) obj));
            }
        }, continuation);
    }
}
