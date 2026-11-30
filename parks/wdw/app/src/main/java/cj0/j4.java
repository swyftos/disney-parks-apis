package cj0;

import android.net.Uri;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kj0.DatabaseConversationEntry;
import kj0.DatabaseConversationEntryWithRelated;
import kj0.DatabaseNetworkError;
import kj0.DatabaseParticipant;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¸\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 Ë\u00012\u00020\u0001:\u0002Ã\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J1\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J1\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0015J+\u0010 \u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001fH\u0002¢\u0006\u0004\b \u0010!J1\u0010#\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001b0\u0010H\u0002¢\u0006\u0004\b#\u0010\u0015J1\u0010$\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001b0\u0010H\u0002¢\u0006\u0004\b$\u0010\u0015J-\u0010&\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0\u0010H\u0002¢\u0006\u0004\b&\u0010\u0015J-\u0010(\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010'0\u0010H\u0002¢\u0006\u0004\b(\u0010\u0015J-\u0010*\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010)0\u0010H\u0002¢\u0006\u0004\b*\u0010\u0015J+\u0010+\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001fH\u0002¢\u0006\u0004\b+\u0010!J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010.J'\u00100\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u001fH\u0002¢\u0006\u0004\b0\u0010!J'\u00102\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\u001fH\u0002¢\u0006\u0004\b2\u0010!J\u0017\u00104\u001a\u0002032\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u0010;J'\u0010=\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u001fH\u0002¢\u0006\u0004\b=\u0010!J\u0017\u0010?\u001a\u00020>2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010@J1\u0010B\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u001b0\u0010H\u0002¢\u0006\u0004\bB\u0010\u0015J\u0017\u0010D\u001a\u00020C2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bD\u0010EJ-\u0010G\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010F0\u0010H\u0002¢\u0006\u0004\bG\u0010\u0015J+\u0010H\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001fH\u0002¢\u0006\u0004\bH\u0010!J\u0017\u0010J\u001a\u00020I2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020L2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bM\u0010NJ1\u0010P\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0\u001b0\u0010H\u0002¢\u0006\u0004\bP\u0010\u0015J1\u0010R\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\u001b0\u0010H\u0002¢\u0006\u0004\bR\u0010\u0015J\u0017\u0010T\u001a\u00020S2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010UJ1\u0010W\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0\u001b0\u0010H\u0002¢\u0006\u0004\bW\u0010\u0015J\u0017\u0010Y\u001a\u00020X2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bY\u0010ZJ-\u0010\\\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010[0\u0010H\u0002¢\u0006\u0004\b\\\u0010\u0015J\u0017\u0010^\u001a\u00020]2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b^\u0010_J'\u0010a\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010`0\u001fH\u0002¢\u0006\u0004\ba\u0010!J+\u0010c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0\u001b0\u001fH\u0002¢\u0006\u0004\bc\u0010!J\u0017\u0010e\u001a\u00020d2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\be\u0010fJ'\u0010h\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0\u001fH\u0002¢\u0006\u0004\bh\u0010!J1\u0010j\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0\u001b0\u0010H\u0002¢\u0006\u0004\bj\u0010\u0015J-\u0010l\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010k0\u0010H\u0002¢\u0006\u0004\bl\u0010\u0015J-\u0010n\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010m0\u0010H\u0002¢\u0006\u0004\bn\u0010\u0015J1\u0010p\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020o0\u001b0\u0010H\u0002¢\u0006\u0004\bp\u0010\u0015J-\u0010r\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010q0\u0010H\u0002¢\u0006\u0004\br\u0010\u0015J\u0017\u0010t\u001a\u00020s2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\bt\u0010uJ-\u0010w\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010v0\u0010H\u0002¢\u0006\u0004\bw\u0010\u0015J-\u0010y\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010x0\u0010H\u0002¢\u0006\u0004\by\u0010\u0015J\u0017\u0010{\u001a\u00020z2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b{\u0010|J\u0017\u0010~\u001a\u00020}2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b~\u0010\u007fJ0\u0010\u0081\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0015\u0010\u0012\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010\u0010H\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u0015J)\u0010\u0082\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001fH\u0002¢\u0006\u0005\b\u0082\u0001\u0010!J0\u0010\u0084\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0015\u0010\u0012\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0010H\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0015J\u001b\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J4\u0010\u0089\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0019\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0088\u00010\u001b0\u0010H\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0015J0\u0010\u008a\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0015\u0010\u0012\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010\u0010H\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0015J\u001b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J0\u0010\u0092\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0015\u0010\u0012\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u0091\u00010\u0010H\u0002¢\u0006\u0005\b\u0092\u0001\u0010\u0015J\u001b\u0010\u0094\u0001\u001a\u00030\u0093\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J0\u0010\u0097\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0015\u0010\u0012\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u0096\u00010\u0010H\u0002¢\u0006\u0005\b\u0097\u0001\u0010\u0015J\u001b\u0010\u0099\u0001\u001a\u00030\u0098\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J0\u0010\u009c\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0015\u0010\u0012\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u009b\u00010\u0010H\u0002¢\u0006\u0005\b\u009c\u0001\u0010\u0015J/\u0010\u009d\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0002¢\u0006\u0005\b\u009d\u0001\u0010\u0015J\u001b\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001b\u0010¢\u0001\u001a\u00030¡\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J4\u0010¥\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0019\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¤\u00010\u001b0\u0010H\u0002¢\u0006\u0005\b¥\u0001\u0010\u0015J0\u0010§\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0015\u0010\u0012\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010¦\u00010\u0010H\u0002¢\u0006\u0005\b§\u0001\u0010\u0015J\u001b\u0010©\u0001\u001a\u00030¨\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J4\u0010¬\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0019\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030«\u00010\u001b0\u0010H\u0002¢\u0006\u0005\b¬\u0001\u0010\u0015J0\u0010®\u0001\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0015\u0010\u0012\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0007\u0012\u0005\u0018\u00010\u00ad\u00010\u0010H\u0002¢\u0006\u0005\b®\u0001\u0010\u0015J\u001a\u0010¯\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001a\u0010±\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001e\u0010¶\u0001\u001a\u00030µ\u00012\b\u0010´\u0001\u001a\u00030³\u0001H\u0096@¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001d\u0010¹\u0001\u001a\u00030µ\u00012\b\u0010¸\u0001\u001a\u00030³\u0001H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J?\u0010Ã\u0001\u001a\u0011\u0012\u0005\u0012\u00030Á\u0001\u0012\u0005\u0012\u00030Â\u00010À\u00012\b\u0010¼\u0001\u001a\u00030»\u00012\b\u0010½\u0001\u001a\u00030µ\u00012\b\u0010¿\u0001\u001a\u00030¾\u0001H\u0016¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001f\u0010Æ\u0001\u001a\u0005\u0018\u00010Â\u00012\u0007\u0010Å\u0001\u001a\u00020\bH\u0096@¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J4\u0010Ë\u0001\u001a\u00030Á\u00012\u0007\u0010È\u0001\u001a\u00020\b2\t\u0010É\u0001\u001a\u0004\u0018\u00010\b2\n\u0010Ê\u0001\u001a\u0005\u0018\u00010Á\u0001H\u0096@¢\u0006\u0006\bË\u0001\u0010Ì\u0001J'\u0010Ï\u0001\u001a\u00030Á\u00012\u0007\u0010È\u0001\u001a\u00020\b2\b\u0010Î\u0001\u001a\u00030Í\u0001H\u0096@¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001f\u0010Ö\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001f\u0010×\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Õ\u0001R\u001f\u0010Ú\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010Ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ù\u0001R\u001f\u0010Ü\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010Ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ù\u0001R\u0018\u0010ß\u0001\u001a\u00030Ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010Þ\u0001¨\u0006à\u0001"}, d2 = {"Lcj0/j4;", "Lcj0/k2;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "_value", "", "l0", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;)Ljava/lang/String;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "w0", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;)Ljava/lang/String;", "Lq9/b;", "_connection", "Landroidx/collection/a;", "Lkj0/o;", "_map", "", "P1", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "h0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "Loj0/a;", "J0", "", "Loj0/i;", "F1", "H1", "Landroidx/collection/b0;", "J1", "(Lq9/b;Landroidx/collection/b0;)V", "Loj0/h;", "z1", "L0", "Loj0/e;", "P0", "Loj0/k;", "Z1", "Loj0/m;", "r2", "L1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "s0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "Lsj0/d$b$a;", "f2", "Lsj0/d$a;", "d1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "G0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "F0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "H0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "Lsj0/d$c;", "n2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;", "C0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;", "Lsj0/k;", "j2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "q0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "Lsj0/c;", "t1", "N1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "t0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "I0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "Lsj0/h;", "x1", "Ltj0/f;", "X1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormError$ErrorType;", "o0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormError$ErrorType;", "Ltj0/a;", "r1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "r0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "Ltj0/e;", "v1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReferenceType;", "j0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReferenceType;", "Lpj0/i;", "X0", "Lpj0/g;", "V0", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetailsType;", "i0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetailsType;", "Lpj0/f;", "T0", "Lpj0/c;", "R0", "Lrj0/a;", "l1", "Lrj0/b;", "n1", "Lqj0/a;", "h1", "Lqj0/e;", "j1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "p0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "Lrj0/e;", "p1", "Lnj0/a;", "N0", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "k0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "u0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "Lnj0/e;", "B1", "R1", "Lmj0/k;", "V1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "y0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "Lmj0/h;", "f1", "D1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "z0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "A0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "Lmj0/l;", "b2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingWorkType;", "B0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingWorkType;", "Lmj0/n;", "d2", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "D0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "Lmj0/p;", "h2", "T1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "v0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "n0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "Lmj0/a;", "Z0", "Lmj0/e;", "b1", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenType;", "E0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenType;", "Lvj0/a;", "l2", "Lmj0/r;", "p2", "m0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "x0", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "Lkj0/d;", "obj", "", "I2", "(Lkj0/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "g", "(Lkj0/d;)J", "Ljava/util/UUID;", "conversationId", "timestamp", "", "isOlderThanTimestamp", "Ld9/o0;", "", "Lkj0/f;", "e", "(Ljava/util/UUID;JZ)Ld9/o0;", "identifier", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entryId", "errorMessage", "errorCode", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "i", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Landroidx/room/f0;", "Landroidx/room/j;", "c", "Landroidx/room/j;", "__insertAdapterOfDatabaseConversationEntry", "__insertAdapterOfDatabaseConversationEntry_1", "Landroidx/room/h;", "Landroidx/room/h;", "__deleteAdapterOfDatabaseConversationEntry", "f", "__updateAdapterOfDatabaseConversationEntry", "Lbj0/f$a$a;", "Lbj0/f$a$a;", "__modalityTypeConverter", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationEntryDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/ConversationEntryDao_Impl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5841:1\n1#2:5842\n*E\n"})
public final class j4 extends k2 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseConversationEntry> __insertAdapterOfDatabaseConversationEntry;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseConversationEntry> __insertAdapterOfDatabaseConversationEntry_1;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseConversationEntry> __deleteAdapterOfDatabaseConversationEntry;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseConversationEntry> __updateAdapterOfDatabaseConversationEntry;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final bj0.f.Companion.C0011a __modalityTypeConverter;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"cj0/j4$a", "Landroidx/room/j;", "Lkj0/d;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lkj0/d;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseConversationEntry> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseConversationEntry entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.R0(1, entity.getSenderDisplayName());
            statement.g(2, m9.v.b(entity.getConversationId()));
            statement.R0(3, entity.getIdentifier());
            statement.R0(4, j4.this.l0(entity.getEntryType()));
            Long transcriptedTimestamp = entity.getTranscriptedTimestamp();
            if (transcriptedTimestamp == null) {
                statement.h(5);
            } else {
                statement.f(5, transcriptedTimestamp.longValue());
            }
            statement.f(6, entity.getTimestamp());
            statement.f(7, bj0.a.b(entity.getStatus()));
            Modality modality = entity.getModality();
            if (modality == null) {
                statement.h(8);
            } else {
                statement.R0(8, j4.this.w0(modality));
            }
            statement.R0(9, entity.getEntryId());
            statement.f(10, entity.getIsDirty() ? 1L : 0L);
            DatabaseNetworkError error = entity.getError();
            if (error == null) {
                statement.h(11);
                statement.h(12);
                return;
            }
            String errorMessage = error.getErrorMessage();
            if (errorMessage == null) {
                statement.h(11);
            } else {
                statement.R0(11, errorMessage);
            }
            Integer errorCode = error.getErrorCode();
            if (errorCode == null) {
                statement.h(12);
            } else {
                statement.f(12, errorCode.intValue());
            }
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseConversationEntry` (`senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`modality`,`entryId`,`isDirty`,`errorMessage`,`errorCode`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"cj0/j4$b", "Landroidx/room/j;", "Lkj0/d;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lkj0/d;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.j<DatabaseConversationEntry> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseConversationEntry entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.R0(1, entity.getSenderDisplayName());
            statement.g(2, m9.v.b(entity.getConversationId()));
            statement.R0(3, entity.getIdentifier());
            statement.R0(4, j4.this.l0(entity.getEntryType()));
            Long transcriptedTimestamp = entity.getTranscriptedTimestamp();
            if (transcriptedTimestamp == null) {
                statement.h(5);
            } else {
                statement.f(5, transcriptedTimestamp.longValue());
            }
            statement.f(6, entity.getTimestamp());
            statement.f(7, bj0.a.b(entity.getStatus()));
            Modality modality = entity.getModality();
            if (modality == null) {
                statement.h(8);
            } else {
                statement.R0(8, j4.this.w0(modality));
            }
            statement.R0(9, entity.getEntryId());
            statement.f(10, entity.getIsDirty() ? 1L : 0L);
            DatabaseNetworkError error = entity.getError();
            if (error == null) {
                statement.h(11);
                statement.h(12);
                return;
            }
            String errorMessage = error.getErrorMessage();
            if (errorMessage == null) {
                statement.h(11);
            } else {
                statement.R0(11, errorMessage);
            }
            Integer errorCode = error.getErrorCode();
            if (errorCode == null) {
                statement.h(12);
            } else {
                statement.f(12, errorCode.intValue());
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `DatabaseConversationEntry` (`senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`modality`,`entryId`,`isDirty`,`errorMessage`,`errorCode`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"cj0/j4$c", "Landroidx/room/h;", "Lkj0/d;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lkj0/d;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseConversationEntry> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseConversationEntry entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.R0(1, entity.getEntryId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseConversationEntry` WHERE `entryId` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"cj0/j4$d", "Landroidx/room/h;", "Lkj0/d;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lkj0/d;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends androidx.room.h<DatabaseConversationEntry> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseConversationEntry entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.R0(1, entity.getSenderDisplayName());
            statement.g(2, m9.v.b(entity.getConversationId()));
            statement.R0(3, entity.getIdentifier());
            statement.R0(4, j4.this.l0(entity.getEntryType()));
            Long transcriptedTimestamp = entity.getTranscriptedTimestamp();
            if (transcriptedTimestamp == null) {
                statement.h(5);
            } else {
                statement.f(5, transcriptedTimestamp.longValue());
            }
            statement.f(6, entity.getTimestamp());
            statement.f(7, bj0.a.b(entity.getStatus()));
            Modality modality = entity.getModality();
            if (modality == null) {
                statement.h(8);
            } else {
                statement.R0(8, j4.this.w0(modality));
            }
            statement.R0(9, entity.getEntryId());
            statement.f(10, entity.getIsDirty() ? 1L : 0L);
            DatabaseNetworkError error = entity.getError();
            if (error != null) {
                String errorMessage = error.getErrorMessage();
                if (errorMessage == null) {
                    statement.h(11);
                } else {
                    statement.R0(11, errorMessage);
                }
                Integer errorCode = error.getErrorCode();
                if (errorCode == null) {
                    statement.h(12);
                } else {
                    statement.f(12, errorCode.intValue());
                }
            } else {
                statement.h(11);
                statement.h(12);
            }
            statement.R0(13, entity.getEntryId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseConversationEntry` SET `senderDisplayName` = ?,`conversationId` = ?,`identifier` = ?,`entryType` = ?,`transcriptedTimestamp` = ?,`timestamp` = ?,`status` = ?,`modality` = ?,`entryId` = ?,`isDirty` = ?,`errorMessage` = ?,`errorCode` = ? WHERE `entryId` = ?";
        }
    }

    /* JADX INFO: renamed from: cj0.j4$e, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcj0/j4$e;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
    public static final /* synthetic */ class f {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[ConversationEntryType.values().length];
            try {
                iArr[ConversationEntryType.Message.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConversationEntryType.ParticipantChanged.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConversationEntryType.TypingIndicator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConversationEntryType.TypingStartedIndicator.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConversationEntryType.TypingStoppedIndicator.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ConversationEntryType.ProgressIndicator.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ConversationEntryType.DeliveryAcknowledgement.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ConversationEntryType.ReadAcknowledgement.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ConversationEntryType.RoutingResult.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ConversationEntryType.RoutingWorkResult.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ConversationEntryType.StreamingToken.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ConversationEntryType.MessageUpdated.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ConversationEntryType.CloseConversation.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ConversationEntryType.QueuePosition.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ConversationEntryType.SessionStatusChanged.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ConversationEntryType.SessionContext.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ConversationEntryType.ConversationUpdated.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ConversationEntryType.ModalityConnection.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ConversationEntryType.UnknownEntry.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            a = iArr;
            int[] iArr2 = new int[Modality.values().length];
            try {
                iArr2[Modality.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[Modality.Messaging.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[Modality.Voice.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            b = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0094@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"cj0/j4$g", "Lj9/d;", "Lkj0/f;", "Landroidx/room/q0;", "limitOffsetQuery", "", "itemCount", "", "j", "(Landroidx/room/q0;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class g extends j9.d<DatabaseConversationEntryWithRelated> {
        final /* synthetic */ j4 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(androidx.room.q0 q0Var, j4 j4Var, androidx.room.f0 f0Var, String[] strArr) {
            super(q0Var, f0Var, strArr);
            this.e = j4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:49:0x023d A[Catch: all -> 0x00d5, LOOP:1: B:16:0x014e->B:49:0x023d, LOOP_END, TryCatch #0 {all -> 0x00d5, blocks: (B:3:0x0018, B:4:0x00ad, B:6:0x00b4, B:8:0x00cc, B:11:0x00d8, B:13:0x010d, B:14:0x0115, B:15:0x0120, B:16:0x014e, B:18:0x0154, B:22:0x0199, B:26:0x01c3, B:31:0x01da, B:33:0x01e0, B:38:0x01f4, B:42:0x0206, B:46:0x021f, B:47:0x0226, B:49:0x023d, B:50:0x02eb, B:51:0x02f2, B:45:0x0212, B:41:0x01fe, B:25:0x01b9, B:21:0x0189), top: B:56:0x0018 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x02eb A[SYNTHETIC] */
        public static final List s(androidx.room.q0 q0Var, j4 j4Var, q9.b bVar) {
            int i;
            Long lValueOf;
            int i2;
            DatabaseNetworkError databaseNetworkError;
            DatabaseConversationEntry databaseConversationEntry;
            DatabaseParticipant databaseParticipant;
            Intrinsics.checkNotNullParameter(bVar, "_connection");
            q9.d dVarC0 = bVar.C0(q0Var.d());
            q0Var.c().invoke(dVarC0);
            try {
                int iD = m9.o.d(dVarC0, "senderDisplayName");
                int iD2 = m9.o.d(dVarC0, "conversationId");
                int iD3 = m9.o.d(dVarC0, "identifier");
                int iD4 = m9.o.d(dVarC0, "entryType");
                int iD5 = m9.o.d(dVarC0, "transcriptedTimestamp");
                int iD6 = m9.o.d(dVarC0, "timestamp");
                int iD7 = m9.o.d(dVarC0, "status");
                int iD8 = m9.o.d(dVarC0, "modality");
                int iD9 = m9.o.d(dVarC0, "entryId");
                int iD10 = m9.o.d(dVarC0, "isDirty");
                int iD11 = m9.o.d(dVarC0, "errorMessage");
                int iD12 = m9.o.d(dVarC0, "errorCode");
                String str = "getValue(...)";
                androidx.collection.a aVar = new androidx.collection.a();
                int i3 = iD12;
                androidx.collection.a aVar2 = new androidx.collection.a();
                int i4 = iD11;
                androidx.collection.a aVar3 = new androidx.collection.a();
                int i5 = iD10;
                androidx.collection.a aVar4 = new androidx.collection.a();
                int i6 = iD8;
                androidx.collection.a aVar5 = new androidx.collection.a();
                int i7 = iD7;
                androidx.collection.a aVar6 = new androidx.collection.a();
                int i8 = iD6;
                androidx.collection.a aVar7 = new androidx.collection.a();
                int i9 = iD5;
                androidx.collection.a aVar8 = new androidx.collection.a();
                int i10 = iD4;
                androidx.collection.a aVar9 = new androidx.collection.a();
                int i11 = iD2;
                Map aVar10 = new androidx.collection.a();
                androidx.collection.a aVar11 = new androidx.collection.a();
                while (dVarC0.A0()) {
                    aVar.put(dVarC0.L1(iD9), (Object) null);
                    aVar2.put(dVarC0.L1(iD9), (Object) null);
                    String strL1 = dVarC0.L1(iD9);
                    if (!aVar3.containsKey(strL1)) {
                        aVar3.put(strL1, new ArrayList());
                    }
                    aVar4.put(dVarC0.L1(iD9), (Object) null);
                    aVar5.put(dVarC0.L1(iD3), (Object) null);
                    aVar6.put(dVarC0.L1(iD9), (Object) null);
                    aVar7.put(dVarC0.L1(iD9), (Object) null);
                    aVar8.put(dVarC0.L1(iD9), (Object) null);
                    aVar9.put(dVarC0.L1(iD9), (Object) null);
                    String strL2 = dVarC0.L1(iD3);
                    if (!aVar10.containsKey(strL2)) {
                        aVar10.put(strL2, new ArrayList());
                    }
                    aVar11.put(dVarC0.L1(iD9), (Object) null);
                }
                dVarC0.reset();
                j4 j4Var2 = j4Var;
                j4Var2.P1(bVar, aVar);
                j4Var2.B1(bVar, aVar2);
                j4Var2.f1(bVar, aVar3);
                j4Var2.D1(bVar, aVar4);
                j4Var2.D1(bVar, aVar5);
                j4Var2.b2(bVar, aVar6);
                j4Var2.d2(bVar, aVar7);
                j4Var2.h2(bVar, aVar8);
                j4Var2.b1(bVar, aVar9);
                j4Var2.l2(bVar, aVar10);
                j4Var2.p2(bVar, aVar11);
                ArrayList arrayList = new ArrayList();
                while (dVarC0.A0()) {
                    ArrayList arrayList2 = arrayList;
                    String strL3 = dVarC0.L1(iD);
                    int i12 = i11;
                    UUID uuidA = m9.v.a(dVarC0.getBlob(i12));
                    String strL4 = dVarC0.L1(iD3);
                    i11 = i12;
                    int i13 = i10;
                    androidx.collection.a aVar12 = aVar11;
                    ConversationEntryType conversationEntryTypeM0 = j4Var2.m0(dVarC0.L1(i13));
                    int i14 = i9;
                    if (dVarC0.isNull(i14)) {
                        i = i8;
                        lValueOf = null;
                    } else {
                        i = i8;
                        lValueOf = Long.valueOf(dVarC0.getLong(i14));
                    }
                    long j = dVarC0.getLong(i);
                    int i15 = i;
                    int i16 = i7;
                    Map map = aVar10;
                    ConversationEntryStatus conversationEntryStatusA = bj0.a.a((int) dVarC0.getLong(i16));
                    int i17 = i6;
                    Modality modalityX0 = dVarC0.isNull(i17) ? null : j4Var2.x0(dVarC0.L1(i17));
                    String strL5 = dVarC0.L1(iD9);
                    int i18 = i5;
                    boolean z = ((int) dVarC0.getLong(i18)) != 0;
                    int i19 = i4;
                    if (dVarC0.isNull(i19)) {
                        i2 = i3;
                        if (dVarC0.isNull(i2)) {
                            i19 = i19;
                            i17 = i17;
                            i18 = i18;
                            databaseNetworkError = null;
                        }
                        databaseConversationEntry = new DatabaseConversationEntry(strL3, uuidA, strL4, conversationEntryTypeM0, lValueOf, j, conversationEntryStatusA, modalityX0, databaseNetworkError, strL5, z);
                        databaseParticipant = (DatabaseParticipant) aVar.get(dVarC0.L1(iD9));
                        if (databaseParticipant != null) {
                            throw new IllegalStateException("Relationship item 'sender' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'entryId' and entityColumn named 'subject'.");
                        }
                        DatabaseMessageWithRelated databaseMessageWithRelated = (DatabaseMessageWithRelated) aVar2.get(dVarC0.L1(iD9));
                        Object value = MapsKt.getValue(aVar3, dVarC0.L1(iD9));
                        String str2 = str;
                        Intrinsics.checkNotNullExpressionValue(value, str2);
                        List list = (List) value;
                        DatabaseMessageWithRelated databaseMessageWithRelated2 = (DatabaseMessageWithRelated) aVar4.get(dVarC0.L1(iD9));
                        DatabaseMessageWithRelated databaseMessageWithRelated3 = (DatabaseMessageWithRelated) aVar5.get(dVarC0.L1(iD3));
                        DatabaseRoutingResult databaseRoutingResult = (DatabaseRoutingResult) aVar6.get(dVarC0.L1(iD9));
                        DatabaseRoutingWorkResult databaseRoutingWorkResult = (DatabaseRoutingWorkResult) aVar7.get(dVarC0.L1(iD9));
                        DatabaseSessionStatusChanged databaseSessionStatusChanged = (DatabaseSessionStatusChanged) aVar8.get(dVarC0.L1(iD9));
                        DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated = (DatabaseConversationUpdatedWithRelated) aVar9.get(dVarC0.L1(iD9));
                        aVar10 = map;
                        Object value2 = MapsKt.getValue(aVar10, dVarC0.L1(iD3));
                        Intrinsics.checkNotNullExpressionValue(value2, str2);
                        int i20 = i2;
                        arrayList = arrayList2;
                        arrayList.add(new DatabaseConversationEntryWithRelated(databaseConversationEntry, databaseParticipant, databaseMessageWithRelated, list, databaseMessageWithRelated2, databaseMessageWithRelated3, databaseRoutingResult, databaseRoutingWorkResult, databaseSessionStatusChanged, databaseConversationUpdatedWithRelated, (List) value2, (DatabaseUnknownEntry) aVar12.get(dVarC0.L1(iD9))));
                        int i21 = i19;
                        i6 = i17;
                        i4 = i21;
                        j4Var2 = j4Var;
                        i7 = i16;
                        i5 = i18;
                        i3 = i20;
                        str = str2;
                        aVar11 = aVar12;
                        i10 = i13;
                        i8 = i15;
                        i9 = i14;
                    } else {
                        i2 = i3;
                    }
                    databaseNetworkError = new DatabaseNetworkError(dVarC0.isNull(i19) ? null : dVarC0.L1(i19), dVarC0.isNull(i2) ? null : Integer.valueOf((int) dVarC0.getLong(i2)));
                    databaseConversationEntry = new DatabaseConversationEntry(strL3, uuidA, strL4, conversationEntryTypeM0, lValueOf, j, conversationEntryStatusA, modalityX0, databaseNetworkError, strL5, z);
                    databaseParticipant = (DatabaseParticipant) aVar.get(dVarC0.L1(iD9));
                    if (databaseParticipant != null) {
                        throw new IllegalStateException("Relationship item 'sender' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'entryId' and entityColumn named 'subject'.");
                    }
                    DatabaseMessageWithRelated databaseMessageWithRelated4 = (DatabaseMessageWithRelated) aVar2.get(dVarC0.L1(iD9));
                    Object value3 = MapsKt.getValue(aVar3, dVarC0.L1(iD9));
                    String str3 = str;
                    Intrinsics.checkNotNullExpressionValue(value3, str3);
                    List list2 = (List) value3;
                    DatabaseMessageWithRelated databaseMessageWithRelated5 = (DatabaseMessageWithRelated) aVar4.get(dVarC0.L1(iD9));
                    DatabaseMessageWithRelated databaseMessageWithRelated6 = (DatabaseMessageWithRelated) aVar5.get(dVarC0.L1(iD3));
                    DatabaseRoutingResult databaseRoutingResult2 = (DatabaseRoutingResult) aVar6.get(dVarC0.L1(iD9));
                    DatabaseRoutingWorkResult databaseRoutingWorkResult2 = (DatabaseRoutingWorkResult) aVar7.get(dVarC0.L1(iD9));
                    DatabaseSessionStatusChanged databaseSessionStatusChanged2 = (DatabaseSessionStatusChanged) aVar8.get(dVarC0.L1(iD9));
                    DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated2 = (DatabaseConversationUpdatedWithRelated) aVar9.get(dVarC0.L1(iD9));
                    aVar10 = map;
                    Object value4 = MapsKt.getValue(aVar10, dVarC0.L1(iD3));
                    Intrinsics.checkNotNullExpressionValue(value4, str3);
                    int i22 = i2;
                    arrayList = arrayList2;
                    arrayList.add(new DatabaseConversationEntryWithRelated(databaseConversationEntry, databaseParticipant, databaseMessageWithRelated4, list2, databaseMessageWithRelated5, databaseMessageWithRelated6, databaseRoutingResult2, databaseRoutingWorkResult2, databaseSessionStatusChanged2, databaseConversationUpdatedWithRelated2, (List) value4, (DatabaseUnknownEntry) aVar12.get(dVarC0.L1(iD9))));
                    int i23 = i19;
                    i6 = i17;
                    i4 = i23;
                    j4Var2 = j4Var;
                    i7 = i16;
                    i5 = i18;
                    i3 = i22;
                    str = str3;
                    aVar11 = aVar12;
                    i10 = i13;
                    i8 = i15;
                    i9 = i14;
                }
                dVarC0.close();
                return arrayList;
            } catch (Throwable th) {
                dVarC0.close();
                throw th;
            }
        }

        protected Object j(final androidx.room.q0 q0Var, int i, Continuation<? super List<DatabaseConversationEntryWithRelated>> continuation) {
            androidx.room.f0 f0Var = this.e.__db;
            final j4 j4Var = this.e;
            return m9.c.h(f0Var, true, false, new Function1() { // from class: cj0.k4
                public final Object invoke(Object obj) {
                    return j4.g.s(q0Var, j4Var, (q9.b) obj);
                }
            }, continuation);
        }
    }

    public j4(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__modalityTypeConverter = new bj0.f.Companion.C0011a();
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseConversationEntry = new a();
        this.__insertAdapterOfDatabaseConversationEntry_1 = new b();
        this.__deleteAdapterOfDatabaseConversationEntry = new c();
        this.__updateAdapterOfDatabaseConversationEntry = new d();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RoutingType A0(String _value) {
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
    public static final Unit A1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.z1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RoutingWorkType B0(String _value) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void B1(final q9.b _connection, androidx.collection.a<String, DatabaseMessageWithRelated> _map) {
        Boolean boolValueOf;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.f3
                public final Object invoke(Object obj) {
                    return j4.C1(this.a, _connection, (androidx.collection.a) obj);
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
            this.J0(_connection, aVar);
            this.F1(_connection, aVar2);
            this.H1(_connection, aVar3);
            Map map = aVar3;
            this.P0(_connection, l1Var2);
            this.Z1(_connection, aVar5);
            this.r2(_connection, aVar6);
            this.t1(_connection, aVar7);
            this.v1(_connection, aVar8);
            this.R0(_connection, aVar9);
            this.l1(_connection, aVar10);
            this.n1(_connection, aVar11);
            this.j1(_connection, aVar12);
            this.p1(_connection, aVar13);
            this.N0(_connection, aVar16);
            while (dVarC0.A0()) {
                int i3 = i2;
                androidx.collection.a aVar17 = aVar16;
                String strL4 = dVarC0.L1(i3);
                if (_map.containsKey(strL4)) {
                    String strL5 = dVarC0.L1(0);
                    Message.ConversationEntryMessageType conversationEntryMessageTypeK0 = this.k0(dVarC0.L1(1));
                    MessageFormat.FormatType formatTypeA = bj0.c.a(dVarC0.L1(2));
                    String strL6 = dVarC0.isNull(3) ? null : dVarC0.L1(3);
                    String strL7 = dVarC0.isNull(4) ? null : dVarC0.L1(4);
                    MessageReason messageReasonU0 = dVarC0.isNull(5) ? null : this.u0(dVarC0.L1(5));
                    String strL8 = dVarC0.L1(6);
                    Integer numValueOf = dVarC0.isNull(7) ? null : Integer.valueOf((int) dVarC0.getLong(7));
                    if (numValueOf != null) {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    } else {
                        boolValueOf = null;
                    }
                    nj0.c cVar = new nj0.c(strL5, conversationEntryMessageTypeK0, formatTypeA, strL6, strL7, messageReasonU0, strL8, boolValueOf);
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

    private final InputSection.SectionType C0(String _value) {
        if (Intrinsics.areEqual(_value, "SingleInputSection")) {
            return InputSection.SectionType.SingleInputSection;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.B1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final SessionStatus D0(String _value) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void D1(final q9.b _connection, androidx.collection.a<String, DatabaseMessageWithRelated> _map) {
        Boolean boolValueOf;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.j3
                public final Object invoke(Object obj) {
                    return j4.E1(this.a, _connection, (androidx.collection.a) obj);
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
            this.J0(_connection, aVar);
            this.F1(_connection, aVar2);
            this.H1(_connection, aVar3);
            Map map = aVar3;
            this.P0(_connection, l1Var2);
            this.Z1(_connection, aVar5);
            this.r2(_connection, aVar6);
            this.t1(_connection, aVar7);
            this.v1(_connection, aVar8);
            this.R0(_connection, aVar9);
            this.l1(_connection, aVar10);
            this.n1(_connection, aVar11);
            this.j1(_connection, aVar12);
            this.p1(_connection, aVar13);
            this.N0(_connection, aVar16);
            while (dVarC0.A0()) {
                int i3 = i2;
                String strL4 = dVarC0.isNull(i3) ? null : dVarC0.L1(i3);
                if (strL4 != null) {
                    androidx.collection.a aVar17 = aVar16;
                    if (_map.containsKey(strL4)) {
                        String strL5 = dVarC0.L1(0);
                        String str2 = strL4;
                        Message.ConversationEntryMessageType conversationEntryMessageTypeK0 = this.k0(dVarC0.L1(1));
                        MessageFormat.FormatType formatTypeA = bj0.c.a(dVarC0.L1(2));
                        String strL6 = dVarC0.isNull(3) ? null : dVarC0.L1(3);
                        String strL7 = dVarC0.isNull(4) ? null : dVarC0.L1(4);
                        MessageReason messageReasonU0 = dVarC0.isNull(5) ? null : this.u0(dVarC0.L1(5));
                        String strL8 = dVarC0.L1(6);
                        Integer numValueOf = dVarC0.isNull(7) ? null : Integer.valueOf((int) dVarC0.getLong(7));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        } else {
                            boolValueOf = null;
                        }
                        nj0.c cVar = new nj0.c(strL5, conversationEntryMessageTypeK0, formatTypeA, strL6, strL7, messageReasonU0, strL8, boolValueOf);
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

    private final StreamingTokenType E0(String _value) {
        if (Intrinsics.areEqual(_value, "StreamingTokenValidation")) {
            return StreamingTokenType.StreamingTokenValidation;
        }
        if (Intrinsics.areEqual(_value, "MessageStreamingToken")) {
            return StreamingTokenType.MessageStreamingToken;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.D1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Input.TextInput.TextContentType F0(String _value) {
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

    private final void F1(final q9.b _connection, androidx.collection.a<String, List<DatabaseOptionItem>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.n3
                public final Object invoke(Object obj) {
                    return j4.G1(this.a, _connection, (androidx.collection.a) obj);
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

    private final Input.TextInput.TextInputType G0(String _value) {
        if (Intrinsics.areEqual(_value, "Singleline")) {
            return Input.TextInput.TextInputType.Singleline;
        }
        if (Intrinsics.areEqual(_value, "Multiline")) {
            return Input.TextInput.TextInputType.Multiline;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.F1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Input.TextInput.TextKeyboardType H0(String _value) {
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

    private final void H1(final q9.b _connection, androidx.collection.a<String, List<DatabaseOptionItem>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.l3
                public final Object invoke(Object obj) {
                    return j4.I1(this.a, _connection, (androidx.collection.a) obj);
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Value.ValueType I0(String _value) {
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
    public static final Unit I1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.H1(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void J0(final q9.b _connection, androidx.collection.a<String, DatabaseAttachment> _map) {
        DatabaseAttachmentUploadResult databaseAttachmentUploadResult;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 0;
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.q3
                public final Object invoke(Object obj) {
                    return j4.K0(this.a, _connection, (androidx.collection.a) obj);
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
                        AttachmentUploadResultType attachmentUploadResultTypeH0 = h0(dVarC0.L1(5));
                        String strL8 = dVarC0.isNull(6) ? null : dVarC0.L1(6);
                        String strL9 = dVarC0.isNull(7) ? null : dVarC0.L1(7);
                        if (!dVarC0.isNull(8)) {
                            strL5 = dVarC0.L1(8);
                        }
                        databaseAttachmentUploadResult = new DatabaseAttachmentUploadResult(attachmentUploadResultTypeH0, strL8, strL9, strL5);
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

    private final void J1(final q9.b _connection, androidx.collection.b0<List<DatabaseOptionItem>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: cj0.q2
                public final Object invoke(Object obj) {
                    return j4.K1(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final long J2(j4 j4Var, DatabaseConversationEntry databaseConversationEntry, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j4Var.__insertAdapterOfDatabaseConversationEntry.insertAndReturnId(bVar, databaseConversationEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K0(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.J0(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K1(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.J1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x020f A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:3:0x0012, B:4:0x00aa, B:6:0x00b1, B:8:0x00c9, B:11:0x00d5, B:13:0x010a, B:14:0x0112, B:15:0x011d, B:17:0x014c, B:22:0x0182, B:26:0x01aa, B:31:0x01c0, B:33:0x01c6, B:38:0x01d4, B:42:0x01e0, B:46:0x01f1, B:47:0x01f8, B:49:0x020f, B:50:0x029b, B:51:0x02a2, B:45:0x01e8, B:41:0x01dc, B:25:0x01a0, B:21:0x0177), top: B:57:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x029b A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:3:0x0012, B:4:0x00aa, B:6:0x00b1, B:8:0x00c9, B:11:0x00d5, B:13:0x010a, B:14:0x0112, B:15:0x011d, B:17:0x014c, B:22:0x0182, B:26:0x01aa, B:31:0x01c0, B:33:0x01c6, B:38:0x01d4, B:42:0x01e0, B:46:0x01f1, B:47:0x01f8, B:49:0x020f, B:50:0x029b, B:51:0x02a2, B:45:0x01e8, B:41:0x01dc, B:25:0x01a0, B:21:0x0177), top: B:57:0x0012 }] */
    public static final DatabaseConversationEntryWithRelated K2(String str, String str2, j4 j4Var, q9.b bVar) {
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated;
        int i;
        DatabaseNetworkError databaseNetworkError;
        DatabaseConversationEntry databaseConversationEntry;
        DatabaseParticipant databaseParticipant;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, str2);
            int iD = m9.o.d(dVarC0, "senderDisplayName");
            int iD2 = m9.o.d(dVarC0, "conversationId");
            int iD3 = m9.o.d(dVarC0, "identifier");
            int iD4 = m9.o.d(dVarC0, "entryType");
            int iD5 = m9.o.d(dVarC0, "transcriptedTimestamp");
            int iD6 = m9.o.d(dVarC0, "timestamp");
            int iD7 = m9.o.d(dVarC0, "status");
            int iD8 = m9.o.d(dVarC0, "modality");
            int iD9 = m9.o.d(dVarC0, "entryId");
            int iD10 = m9.o.d(dVarC0, "isDirty");
            int iD11 = m9.o.d(dVarC0, "errorMessage");
            int iD12 = m9.o.d(dVarC0, "errorCode");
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
            while (dVarC0.A0()) {
                aVar.put(dVarC0.L1(iD9), (Object) null);
                aVar2.put(dVarC0.L1(iD9), (Object) null);
                String strL1 = dVarC0.L1(iD9);
                if (!aVar3.containsKey(strL1)) {
                    aVar3.put(strL1, new ArrayList());
                }
                aVar4.put(dVarC0.L1(iD9), (Object) null);
                aVar5.put(dVarC0.L1(iD3), (Object) null);
                aVar6.put(dVarC0.L1(iD9), (Object) null);
                aVar7.put(dVarC0.L1(iD9), (Object) null);
                aVar8.put(dVarC0.L1(iD9), (Object) null);
                aVar9.put(dVarC0.L1(iD9), (Object) null);
                String strL2 = dVarC0.L1(iD3);
                if (!aVar10.containsKey(strL2)) {
                    aVar10.put(strL2, new ArrayList());
                }
                aVar11.put(dVarC0.L1(iD9), (Object) null);
            }
            dVarC0.reset();
            j4Var.P1(bVar, aVar);
            j4Var.B1(bVar, aVar2);
            j4Var.f1(bVar, aVar3);
            j4Var.D1(bVar, aVar4);
            j4Var.D1(bVar, aVar5);
            j4Var.b2(bVar, aVar6);
            j4Var.d2(bVar, aVar7);
            j4Var.h2(bVar, aVar8);
            j4Var.b1(bVar, aVar9);
            j4Var.l2(bVar, aVar10);
            j4Var.p2(bVar, aVar11);
            if (dVarC0.A0()) {
                String strL3 = dVarC0.L1(iD);
                UUID uuidA = m9.v.a(dVarC0.getBlob(iD2));
                String strL4 = dVarC0.L1(iD3);
                ConversationEntryType conversationEntryTypeM0 = j4Var.m0(dVarC0.L1(iD4));
                Long lValueOf = dVarC0.isNull(iD5) ? null : Long.valueOf(dVarC0.getLong(iD5));
                long j = dVarC0.getLong(iD6);
                ConversationEntryStatus conversationEntryStatusA = bj0.a.a((int) dVarC0.getLong(iD7));
                Modality modalityX0 = dVarC0.isNull(iD8) ? null : j4Var.x0(dVarC0.L1(iD8));
                String strL5 = dVarC0.L1(iD9);
                boolean z = ((int) dVarC0.getLong(iD10)) != 0;
                if (dVarC0.isNull(iD11)) {
                    i = iD12;
                    if (dVarC0.isNull(i)) {
                        databaseNetworkError = null;
                    }
                    databaseConversationEntry = new DatabaseConversationEntry(strL3, uuidA, strL4, conversationEntryTypeM0, lValueOf, j, conversationEntryStatusA, modalityX0, databaseNetworkError, strL5, z);
                    databaseParticipant = (DatabaseParticipant) aVar.get(dVarC0.L1(iD9));
                    if (databaseParticipant != null) {
                        throw new IllegalStateException("Relationship item 'sender' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'entryId' and entityColumn named 'subject'.");
                    }
                    DatabaseMessageWithRelated databaseMessageWithRelated = (DatabaseMessageWithRelated) aVar2.get(dVarC0.L1(iD9));
                    Object value = MapsKt.getValue(aVar3, dVarC0.L1(iD9));
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    List list = (List) value;
                    DatabaseMessageWithRelated databaseMessageWithRelated2 = (DatabaseMessageWithRelated) aVar4.get(dVarC0.L1(iD9));
                    DatabaseMessageWithRelated databaseMessageWithRelated3 = (DatabaseMessageWithRelated) aVar5.get(dVarC0.L1(iD3));
                    DatabaseRoutingResult databaseRoutingResult = (DatabaseRoutingResult) aVar6.get(dVarC0.L1(iD9));
                    DatabaseRoutingWorkResult databaseRoutingWorkResult = (DatabaseRoutingWorkResult) aVar7.get(dVarC0.L1(iD9));
                    DatabaseSessionStatusChanged databaseSessionStatusChanged = (DatabaseSessionStatusChanged) aVar8.get(dVarC0.L1(iD9));
                    DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated = (DatabaseConversationUpdatedWithRelated) aVar9.get(dVarC0.L1(iD9));
                    Object value2 = MapsKt.getValue(aVar10, dVarC0.L1(iD3));
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    databaseConversationEntryWithRelated = new DatabaseConversationEntryWithRelated(databaseConversationEntry, databaseParticipant, databaseMessageWithRelated, list, databaseMessageWithRelated2, databaseMessageWithRelated3, databaseRoutingResult, databaseRoutingWorkResult, databaseSessionStatusChanged, databaseConversationUpdatedWithRelated, (List) value2, (DatabaseUnknownEntry) aVar11.get(dVarC0.L1(iD9)));
                } else {
                    i = iD12;
                }
                databaseNetworkError = new DatabaseNetworkError(dVarC0.isNull(iD11) ? null : dVarC0.L1(iD11), dVarC0.isNull(i) ? null : Integer.valueOf((int) dVarC0.getLong(i)));
                databaseConversationEntry = new DatabaseConversationEntry(strL3, uuidA, strL4, conversationEntryTypeM0, lValueOf, j, conversationEntryStatusA, modalityX0, databaseNetworkError, strL5, z);
                databaseParticipant = (DatabaseParticipant) aVar.get(dVarC0.L1(iD9));
                if (databaseParticipant != null) {
                    throw new IllegalStateException("Relationship item 'sender' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'entryId' and entityColumn named 'subject'.");
                }
                DatabaseMessageWithRelated databaseMessageWithRelated4 = (DatabaseMessageWithRelated) aVar2.get(dVarC0.L1(iD9));
                Object value3 = MapsKt.getValue(aVar3, dVarC0.L1(iD9));
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                List list2 = (List) value3;
                DatabaseMessageWithRelated databaseMessageWithRelated5 = (DatabaseMessageWithRelated) aVar4.get(dVarC0.L1(iD9));
                DatabaseMessageWithRelated databaseMessageWithRelated6 = (DatabaseMessageWithRelated) aVar5.get(dVarC0.L1(iD3));
                DatabaseRoutingResult databaseRoutingResult2 = (DatabaseRoutingResult) aVar6.get(dVarC0.L1(iD9));
                DatabaseRoutingWorkResult databaseRoutingWorkResult2 = (DatabaseRoutingWorkResult) aVar7.get(dVarC0.L1(iD9));
                DatabaseSessionStatusChanged databaseSessionStatusChanged2 = (DatabaseSessionStatusChanged) aVar8.get(dVarC0.L1(iD9));
                DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated2 = (DatabaseConversationUpdatedWithRelated) aVar9.get(dVarC0.L1(iD9));
                Object value4 = MapsKt.getValue(aVar10, dVarC0.L1(iD3));
                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                databaseConversationEntryWithRelated = new DatabaseConversationEntryWithRelated(databaseConversationEntry, databaseParticipant, databaseMessageWithRelated4, list2, databaseMessageWithRelated5, databaseMessageWithRelated6, databaseRoutingResult2, databaseRoutingWorkResult2, databaseSessionStatusChanged2, databaseConversationUpdatedWithRelated2, (List) value4, (DatabaseUnknownEntry) aVar11.get(dVarC0.L1(iD9)));
            } else {
                databaseConversationEntryWithRelated = null;
            }
            dVarC0.close();
            return databaseConversationEntryWithRelated;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void L0(final q9.b _connection, androidx.collection.a<String, List<DatabaseAttachment>> _map) {
        DatabaseAttachmentUploadResult databaseAttachmentUploadResult;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.h4
                public final Object invoke(Object obj) {
                    return j4.M0(this.a, _connection, (androidx.collection.a) obj);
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
                        AttachmentUploadResultType attachmentUploadResultTypeH0 = h0(dVarC0.L1(5));
                        String strL7 = dVarC0.isNull(6) ? null : dVarC0.L1(6);
                        String strL8 = dVarC0.isNull(7) ? null : dVarC0.L1(7);
                        if (!dVarC0.isNull(8)) {
                            strL4 = dVarC0.L1(8);
                        }
                        databaseAttachmentUploadResult = new DatabaseAttachmentUploadResult(attachmentUploadResultTypeH0, strL7, strL8, strL4);
                    }
                    list.add(new DatabaseAttachment(strL1, strL2, strL3, strL5, databaseAttachmentUploadResult, strL6));
                    i = 1;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void L1(final q9.b _connection, androidx.collection.b0<List<DatabaseOptionItem>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: cj0.t2
                public final Object invoke(Object obj) {
                    return j4.M1(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final Unit L2(UUID uuid, boolean z, long j, q9.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "_stmt");
        dVar.g(1, m9.v.b(uuid));
        dVar.f(2, z ? 1L : 0L);
        dVar.f(3, j);
        dVar.f(4, j);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M0(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.L0(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M1(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.L1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long M2(j4 j4Var, DatabaseConversationEntry databaseConversationEntry, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j4Var.__insertAdapterOfDatabaseConversationEntry_1.insertAndReturnId(bVar, databaseConversationEntry);
    }

    private final void N0(final q9.b _connection, androidx.collection.a<String, DatabaseCancelAction> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.k3
                public final Object invoke(Object obj) {
                    return j4.O0(this.a, _connection, (androidx.collection.a) obj);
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

    private final void N1(final q9.b _connection, androidx.collection.b0<List<DatabaseOptionItem>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: cj0.o2
                public final Object invoke(Object obj) {
                    return j4.O1(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final int N2(String str, String str2, Integer num, String str3, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            if (str2 == null) {
                dVarC0.h(1);
            } else {
                dVarC0.R0(1, str2);
            }
            if (num == null) {
                dVarC0.h(2);
            } else {
                dVarC0.f(2, num.intValue());
            }
            dVarC0.R0(3, str3);
            dVarC0.R0(4, str3);
            dVarC0.A0();
            int iB = m9.n.b(bVar);
            dVarC0.close();
            return iB;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O0(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.N0(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O1(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.N1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int O2(String str, ConversationEntryStatus conversationEntryStatus, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, bj0.a.b(conversationEntryStatus));
            dVarC0.R0(2, str2);
            dVarC0.R0(3, str2);
            dVarC0.f(4, bj0.a.b(conversationEntryStatus));
            dVarC0.A0();
            return m9.n.b(bVar);
        } finally {
            dVarC0.close();
        }
    }

    private final void P0(final q9.b _connection, androidx.collection.a<String, DatabaseCarouselWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.u3
                public final Object invoke(Object obj) {
                    return j4.Q0(this.a, _connection, (androidx.collection.a) obj);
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
            z1(_connection, aVar);
            L0(_connection, aVar2);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void P1(final q9.b _connection, androidx.collection.a<String, DatabaseParticipant> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.c3
                public final Object invoke(Object obj) {
                    return j4.Q1(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit Q0(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.P0(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.P1(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void R0(final q9.b _connection, androidx.collection.a<String, List<DatabaseCitationWithRelated>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.w3
                public final Object invoke(Object obj) {
                    return j4.S0(this.a, _connection, (androidx.collection.a) obj);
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
            X0(_connection, b0Var);
            T0(_connection, b0Var2);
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

    private final void R1(final q9.b _connection, androidx.collection.b0<DatabaseParticipant> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.x3
                public final Object invoke(Object obj) {
                    return j4.S1(this.a, _connection, (androidx.collection.b0) obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S0(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.R0(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S1(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.R1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    private final void T0(final q9.b _connection, androidx.collection.b0<DatabaseCitedDetailsWithRelated> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.l2
                public final Object invoke(Object obj) {
                    return j4.U0(this.a, _connection, (androidx.collection.b0) obj);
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
            V0(_connection, b0Var);
            while (dVarC0.A0()) {
                long j2 = dVarC0.getLong(iC);
                if (_map.c(j2)) {
                    DatabaseCitedDetails databaseCitedDetails = new DatabaseCitedDetails(dVarC0.getLong(0), i0(dVarC0.L1(1)));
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

    private final void T1(final q9.b _connection, androidx.collection.a<String, DatabaseParticipant> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.c4
                public final Object invoke(Object obj) {
                    return j4.U1(this.a, _connection, (androidx.collection.a) obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U0(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.T0(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.T1(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void V0(final q9.b _connection, androidx.collection.b0<List<DatabaseCitedInlineMetadata>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: cj0.s2
                public final Object invoke(Object obj) {
                    return j4.W0(this.a, _connection, (androidx.collection.b0) obj);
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

    private final void V1(final q9.b _connection, androidx.collection.a<String, DatabaseParticipantMenuWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.r3
                public final Object invoke(Object obj) {
                    return j4.W1(this.a, _connection, (androidx.collection.a) obj);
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
            F1(_connection, aVar);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W0(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.V0(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.V1(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void X0(final q9.b _connection, androidx.collection.b0<DatabaseCitedReference> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.f4
                public final Object invoke(Object obj) {
                    return j4.Y0(this.a, _connection, (androidx.collection.b0) obj);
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
                    _map.h(j, new DatabaseCitedReference(dVarC0.getLong(0), j0(dVarC0.L1(1)), dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3), dVarC0.isNull(4) ? null : dVarC0.L1(4)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void X1(final q9.b _connection, androidx.collection.a<String, List<tj0.f>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.s3
                public final Object invoke(Object obj) {
                    return j4.Y1(this.a, _connection, (androidx.collection.a) obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y0(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.X0(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.X1(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void Z0(final q9.b _connection, androidx.collection.a<String, List<DatabaseConversationUpdateOperation>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.a4
                public final Object invoke(Object obj) {
                    return j4.a1(this.a, _connection, (androidx.collection.a) obj);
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
                    list.add(new DatabaseConversationUpdateOperation(listA, v0(dVarC0.L1(1)), n0(dVarC0.L1(2)), dVarC0.L1(3), dVarC0.getLong(4)));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    private final void Z1(final q9.b _connection, androidx.collection.a<String, DatabaseRichLink> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.p3
                public final Object invoke(Object obj) {
                    return j4.a2(this.a, _connection, (androidx.collection.a) obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.Z0(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a2(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.Z1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b1(final q9.b _connection, androidx.collection.a<String, DatabaseConversationUpdatedWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.d3
                public final Object invoke(Object obj) {
                    return j4.c1(this.a, _connection, (androidx.collection.a) obj);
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
            T1(_connection, aVar);
            Z0(_connection, aVar2);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b2(final q9.b _connection, androidx.collection.a<String, DatabaseRoutingResult> _map) {
        Boolean boolValueOf;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 0;
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.b3
                public final Object invoke(Object obj) {
                    return j4.c2(this.a, _connection, (androidx.collection.a) obj);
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
                    RoutingFailureType routingFailureTypeZ0 = z0(dVarC0.L1(2));
                    RoutingType routingTypeA0 = A0(dVarC0.L1(3));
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
                    _map.put(strL1, new DatabaseRoutingResult(strL2, strL3, routingFailureTypeZ0, routingTypeA0, strL4, estimatedWaitTime, strL5));
                    i2 = 1;
                    i = 0;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.b1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c2(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.b2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void d1(final q9.b _connection, androidx.collection.b0<sj0.d.a> _map) {
        if (_map.f()) {
            return;
        }
        int i = 0;
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.p2
                public final Object invoke(Object obj) {
                    return j4.e1(this.a, _connection, (androidx.collection.b0) obj);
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
                    _map.h(j, new sj0.d.a(j2, strL1, strL2, strL3, numValueOf != null ? Boolean.valueOf(numValueOf.intValue() != 0) : null, dVarC0.isNull(5) ? null : dVarC0.L1(5), dVarC0.isNull(6) ? null : dVarC0.L1(6), dVarC0.isNull(7) ? null : dVarC0.L1(7), dVarC0.isNull(8) ? null : dVarC0.L1(8), s0(dVarC0.L1(9))));
                    i2 = 1;
                    i = 0;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d2(final q9.b _connection, androidx.collection.a<String, DatabaseRoutingWorkResult> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.z2
                public final Object invoke(Object obj) {
                    return j4.e2(this.a, _connection, (androidx.collection.a) obj);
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
                    _map.put(strL1, new DatabaseRoutingWorkResult(dVarC0.L1(0), B0(dVarC0.L1(1)), dVarC0.L1(2)));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e1(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.d1(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e2(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.d2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f1(final q9.b _connection, androidx.collection.a<String, List<DatabaseEntriesWithRelated>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.a3
                public final Object invoke(Object obj) {
                    return j4.g1(this.a, _connection, (androidx.collection.a) obj);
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
            R1(_connection, b0Var);
            V1(_connection, aVar);
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    mj0.f fVar = new mj0.f(dVarC0.L1(0), y0(dVarC0.L1(1)), dVarC0.L1(2), this.__modalityTypeConverter.a(dVarC0.isNull(3) ? null : dVarC0.L1(3)), dVarC0.getLong(4));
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
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Number] */
    private final void f2(final q9.b _connection, androidx.collection.b0<sj0.d.DatabaseSelectInput.DatabaseSelectInputWithRelated> _map) {
        Integer numValueOf;
        ?? r1;
        Boolean boolValueOf;
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.r2
                public final Object invoke(Object obj) {
                    return j4.g2(this.a, _connection, (androidx.collection.b0) obj);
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
            L1(_connection, b0Var);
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
                    sj0.d.DatabaseSelectInput databaseSelectInput = new sj0.d.DatabaseSelectInput(j3, strL1, strL2, strL3, boolValueOf, ((int) dVarC0.getLong(5)) != 0, dVarC0.isNull(6) ? null : Integer.valueOf((int) dVarC0.getLong(6)), s0(dVarC0.L1(7)));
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.f1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g2(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.f2(bVar, b0Var);
        return Unit.INSTANCE;
    }

    private final AttachmentUploadResultType h0(String _value) {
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

    private final void h1(final q9.b _connection, androidx.collection.a<String, List<DatabaseErrorDetail>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.m2
                public final Object invoke(Object obj) {
                    return j4.i1(this.a, _connection, (androidx.collection.a) obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void h2(final q9.b _connection, androidx.collection.a<String, DatabaseSessionStatusChanged> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.e3
                public final Object invoke(Object obj) {
                    return j4.i2(this.a, _connection, (androidx.collection.a) obj);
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
                    _map.put(strL1, new DatabaseSessionStatusChanged(dVarC0.L1(0), dVarC0.L1(1), dVarC0.L1(2), m9.v.a(dVarC0.getBlob(3)), D0(dVarC0.L1(4)), dVarC0.getLong(5), dVarC0.isNull(6) ? null : D0(dVarC0.L1(6)), dVarC0.isNull(7) ? null : Long.valueOf(dVarC0.getLong(7)), dVarC0.isNull(8) ? null : dVarC0.L1(8), dVarC0.L1(9)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final CitedDetailsType i0(String _value) {
        if (Intrinsics.areEqual(_value, "InlineMetadata")) {
            return CitedDetailsType.InlineMetadata;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.h1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i2(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.h2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final CitedReferenceType j0(String _value) {
        if (Intrinsics.areEqual(_value, "Link")) {
            return CitedReferenceType.Link;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void j1(final q9.b _connection, androidx.collection.a<String, DatabaseErrorMessageWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.z3
                public final Object invoke(Object obj) {
                    return j4.k1(this.a, _connection, (androidx.collection.a) obj);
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
            h1(_connection, aVar);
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

    private final void j2(final q9.b _connection, androidx.collection.a<String, List<DatabaseSingleInputSectionWithRelated>> _map) {
        Boolean boolValueOf;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.h3
                public final Object invoke(Object obj) {
                    return j4.k2(this.a, _connection, (androidx.collection.a) obj);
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
            f2(_connection, b0Var);
            d1(_connection, b0Var2);
            n2(_connection, b0Var3);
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
                    list.add(new DatabaseSingleInputSectionWithRelated(new sj0.i(strL1, strL2, boolValueOf, C0(dVarC0.L1(3)), dVarC0.getLong(4)), (sj0.d.DatabaseSelectInput.DatabaseSelectInputWithRelated) b0Var.d(dVarC0.getLong(4)), (sj0.d.a) b0Var2.d(dVarC0.getLong(4)), (sj0.d.c) b0Var3.d(dVarC0.getLong(4))));
                    i = 1;
                    i3 = 0;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Message.ConversationEntryMessageType k0(String _value) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.j1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k2(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.j2(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String l0(ConversationEntryType _value) throws NoWhenBranchMatchedException {
        switch (f.a[_value.ordinal()]) {
            case 1:
                return LSEventsConstantsKt.MESSAGE;
            case 2:
                return "ParticipantChanged";
            case 3:
                return "TypingIndicator";
            case 4:
                return "TypingStartedIndicator";
            case 5:
                return "TypingStoppedIndicator";
            case 6:
                return "ProgressIndicator";
            case 7:
                return "DeliveryAcknowledgement";
            case 8:
                return "ReadAcknowledgement";
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                return "RoutingResult";
            case OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE /* 10 */:
                return "RoutingWorkResult";
            case OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED /* 11 */:
                return "StreamingToken";
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                return "MessageUpdated";
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED /* 13 */:
                return "CloseConversation";
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                return "QueuePosition";
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAME_FAILED /* 15 */:
                return "SessionStatusChanged";
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY /* 16 */:
                return "SessionContext";
            case OTResponseCode.FETCH_API_FAILED /* 17 */:
                return "ConversationUpdated";
            case OTResponseCode.UCP_NETWORK_CALL_FAILURE /* 18 */:
                return "ModalityConnection";
            case 19:
                return "UnknownEntry";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void l1(final q9.b _connection, androidx.collection.a<String, DatabaseExperienceType> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.y3
                public final Object invoke(Object obj) {
                    return j4.m1(this.a, _connection, (androidx.collection.a) obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l2(final q9.b _connection, androidx.collection.a<String, List<vj0.a>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.g3
                public final Object invoke(Object obj) {
                    return j4.m2(this.a, _connection, (androidx.collection.a) obj);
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
                    StreamingTokenType streamingTokenTypeE0 = E0(dVarC0.L1(0));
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
                    list.add(new vj0.a(streamingTokenTypeE0, i3, j, strL1, i4, strL2, strL3, streamingTokenValidationResult));
                    i = 1;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ConversationEntryType m0(String _value) {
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
    public static final Unit m1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.l1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m2(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.l2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final ConversationUpdateType n0(String _value) {
        if (Intrinsics.areEqual(_value, "ModalityUpdate")) {
            return ConversationUpdateType.ModalityUpdate;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void n1(final q9.b _connection, androidx.collection.a<String, DatabaseExperienceTypeChoices> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.t3
                public final Object invoke(Object obj) {
                    return j4.o1(this.a, _connection, (androidx.collection.a) obj);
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

    private final void n2(final q9.b _connection, androidx.collection.b0<sj0.d.c> _map) {
        if (_map.f()) {
            return;
        }
        int i = 0;
        if (_map.m() > 999) {
            m9.k.c(_map, false, new Function1() { // from class: cj0.n2
                public final Object invoke(Object obj) {
                    return j4.o2(this.a, _connection, (androidx.collection.b0) obj);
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
                    _map.h(j, new sj0.d.c(j2, strL1, strL2, strL3, numValueOf != null ? Boolean.valueOf(numValueOf.intValue() != 0) : null, dVarC0.isNull(5) ? null : G0(dVarC0.L1(5)), dVarC0.isNull(6) ? null : dVarC0.L1(6), dVarC0.isNull(7) ? null : dVarC0.L1(7), dVarC0.isNull(8) ? null : Integer.valueOf((int) dVarC0.getLong(8)), dVarC0.isNull(9) ? null : F0(dVarC0.L1(9)), dVarC0.isNull(10) ? null : H0(dVarC0.L1(10)), s0(dVarC0.L1(11))));
                    i2 = 1;
                    i = 0;
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final FormError.ErrorType o0(String _value) {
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
    public static final Unit o1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.n1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o2(j4 j4Var, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        j4Var.n2(bVar, b0Var);
        return Unit.INSTANCE;
    }

    private final ExperienceTypeChoicesResponse.ExperienceTypeResponseType p0(String _value) {
        if (Intrinsics.areEqual(_value, "ExperienceTypeChoicesResponseSelection")) {
            return ExperienceTypeChoicesResponse.ExperienceTypeResponseType.ExperienceTypeChoicesResponseSelection;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void p1(final q9.b _connection, androidx.collection.a<String, DatabaseExperienceTypeResponse> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.b4
                public final Object invoke(Object obj) {
                    return j4.q1(this.a, _connection, (androidx.collection.a) obj);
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
                    _map.put(strL1, new DatabaseExperienceTypeResponse(dVarC0.L1(0), dVarC0.L1(1), p0(dVarC0.L1(2)), bj0.b.b(dVarC0.L1(3))));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p2(final q9.b _connection, androidx.collection.a<String, DatabaseUnknownEntry> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.i3
                public final Object invoke(Object obj) {
                    return j4.q2(this.a, _connection, (androidx.collection.a) obj);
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

    private final FormFormat.FormFormatType q0(String _value) {
        if (Intrinsics.areEqual(_value, "Inputs")) {
            return FormFormat.FormFormatType.Inputs;
        }
        if (Intrinsics.areEqual(_value, "ExperienceType")) {
            return FormFormat.FormFormatType.ExperienceType;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.p1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q2(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.p2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final FormResult.FormResultType r0(String _value) {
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

    private final void r1(final q9.b _connection, androidx.collection.a<String, List<tj0.a>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.i4
                public final Object invoke(Object obj) {
                    return j4.s1(this.a, _connection, (androidx.collection.a) obj);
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
                    list.add(new tj0.a(dVarC0.L1(0), o0(dVarC0.L1(1)), dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final void r2(final q9.b _connection, androidx.collection.a<String, DatabaseWebView> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.m3
                public final Object invoke(Object obj) {
                    return j4.s2(this.a, _connection, (androidx.collection.a) obj);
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
    private final Input.InputType s0(String _value) {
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
    public static final Unit s1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.r1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s2(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.r2(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final InputValue.InputValueType t0(String _value) {
        if (Intrinsics.areEqual(_value, "SingleInputValue")) {
            return InputValue.InputValueType.SingleInputValue;
        }
        if (Intrinsics.areEqual(_value, "SelectedOptionsInputValue")) {
            return InputValue.InputValueType.SelectedOptionsInputValue;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    private final void t1(final q9.b _connection, androidx.collection.a<String, DatabaseFormInputsWithRelated> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.v3
                public final Object invoke(Object obj) {
                    return j4.u1(this.a, _connection, (androidx.collection.a) obj);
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
            j2(_connection, aVar);
            while (dVarC0.A0()) {
                String strL2 = dVarC0.L1(iC);
                if (_map.containsKey(strL2)) {
                    sj0.a aVar2 = new sj0.a(dVarC0.L1(0), dVarC0.L1(1), dVarC0.L1(2), bj0.b.b(dVarC0.isNull(3) ? null : dVarC0.L1(3)), dVarC0.isNull(4) ? null : dVarC0.L1(4), dVarC0.isNull(5) ? null : q0(dVarC0.L1(5)));
                    Object value = MapsKt.getValue(aVar, dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    _map.put(strL2, new DatabaseFormInputsWithRelated(aVar2, (List) value));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    private final MessageReason u0(String _value) {
        if (Intrinsics.areEqual(_value, "AutomatedResponse")) {
            return MessageReason.AutomatedResponse;
        }
        if (Intrinsics.areEqual(_value, "Consent")) {
            return MessageReason.Consent;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.t1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ModalityTransitionType v0(String _value) {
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

    private final void v1(final q9.b _connection, androidx.collection.a<String, tj0.e> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, false, new Function1() { // from class: cj0.o3
                public final Object invoke(Object obj) {
                    return j4.w1(this.a, _connection, (androidx.collection.a) obj);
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
            x1(_connection, aVar);
            X1(_connection, aVar2);
            r1(_connection, aVar3);
            while (dVarC0.A0()) {
                String strL4 = dVarC0.L1(iC);
                if (_map.containsKey(strL4)) {
                    String strL5 = dVarC0.L1(0);
                    String strL6 = null;
                    FormResult.FormResultType formResultTypeR0 = dVarC0.isNull(1) ? null : r0(dVarC0.L1(1));
                    String strL7 = dVarC0.isNull(2) ? null : dVarC0.L1(2);
                    if (!dVarC0.isNull(3)) {
                        strL6 = dVarC0.L1(3);
                    }
                    tj0.c cVar = new tj0.c(strL5, formResultTypeR0, strL7, bj0.b.b(strL6));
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String w0(Modality _value) throws NoWhenBranchMatchedException {
        int i = f.b[_value.ordinal()];
        if (i == 1) {
            return "Unknown";
        }
        if (i == 2) {
            return "Messaging";
        }
        if (i == 3) {
            return "Voice";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.v1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Modality x0(String _value) {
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

    private final void x1(final q9.b _connection, androidx.collection.a<String, List<sj0.h>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.d4
                public final Object invoke(Object obj) {
                    return j4.y1(this.a, _connection, (androidx.collection.a) obj);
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
            N1(_connection, b0Var);
            while (dVarC0.A0()) {
                List list = (List) _map.get(dVarC0.L1(iC));
                if (list != null) {
                    sj0.f fVar = new sj0.f(dVarC0.L1(0), t0(dVarC0.L1(1)), dVarC0.L1(2), dVarC0.isNull(3) ? null : dVarC0.L1(3), dVarC0.isNull(4) ? null : I0(dVarC0.L1(4)), dVarC0.isNull(5) ? null : dVarC0.L1(5), dVarC0.getLong(6));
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

    private final ParticipantChangedOperation y0(String _value) {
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
    public static final Unit y1(j4 j4Var, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        j4Var.x1(bVar, aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RoutingFailureType z0(String _value) {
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

    private final void z1(final q9.b _connection, androidx.collection.a<String, List<DatabaseItemWithInteractionsWithRelated>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: cj0.e4
                public final Object invoke(Object obj) {
                    return j4.A1(this.a, _connection, (androidx.collection.a) obj);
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
            J1(_connection, b0Var);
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

    @Override // cj0.k
    @Nullable
    /* JADX INFO: renamed from: I2, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseConversationEntry databaseConversationEntry, @NotNull Continuation<? super Long> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.x2
            public final Object invoke(Object obj) {
                return Long.valueOf(j4.J2(this.a, databaseConversationEntry, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // cj0.k2
    @Nullable
    public Object d(@NotNull final String str, @NotNull Continuation<? super DatabaseConversationEntryWithRelated> continuation) {
        final String str2 = "SELECT * FROM DatabaseConversationEntry WHERE identifier = ? LIMIT 1";
        return m9.c.h(this.__db, true, true, new Function1() { // from class: cj0.y2
            public final Object invoke(Object obj) {
                return j4.K2(str2, str, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // cj0.k2
    @NotNull
    public d9.o0<Integer, DatabaseConversationEntryWithRelated> e(@NotNull final UUID conversationId, final long timestamp, final boolean isOlderThanTimestamp) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new g(new androidx.room.q0("\n            SELECT * FROM DatabaseConversationEntry\n            WHERE conversationId = ?\n                AND CASE WHEN ? THEN timestamp < ?\n                    ELSE timestamp > ? END\n            ORDER BY timestamp DESC\n        ", new Function1() { // from class: cj0.g4
            public final Object invoke(Object obj) {
                return j4.L2(conversationId, isOlderThanTimestamp, timestamp, (q9.d) obj);
            }
        }), this, this.__db, new String[]{"DatabaseConversationEntryParticipantCrossRef", "DatabaseParticipant", "DatabaseAttachment", "DatabaseOptionItem", "DatabaseChoicesResponse", "DatabaseItemWithInteractionsCrossRef", "DatabaseItemWithInteractions", "DatabaseCarousel", "DatabaseRichLink", "DatabaseWebView", "DatabaseFormOptionItemCrossRef", "DatabaseSelectInput", "DatabaseDatePickerInput", "DatabaseTextInput", "DatabaseSingleInputSection", "DatabaseFormInputs", "DatabaseFormOptionItemSelectionCrossRef", "DatabaseInputValue", "DatabaseRecordResult", "DatabaseFormError", "DatabaseFormResponse", "DatabaseCitedReference", "DatabaseCitedInlineMetadata", "DatabaseCitedDetails", "DatabaseCitation", "DatabaseExperienceType", "DatabaseExperienceTypeChoices", "DatabaseErrorDetail", "DatabaseErrorMessage", "DatabaseExperienceTypeResponse", "DatabaseCancelAction", "DatabaseMessage", "DatabaseEntriesParticipantCrossRef", "DatabaseParticipantMenu", "DatabaseEntries", "DatabaseRoutingResult", "DatabaseRoutingWorkResult", "DatabaseSessionStatusChanged", "DatabaseConversationUpdateOperation", "DatabaseConversationUpdated", "DatabaseStreamingToken", "DatabaseUnknownEntry", "DatabaseConversationEntry"});
    }

    @Override // cj0.k2
    public long g(@NotNull final DatabaseConversationEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return ((Number) m9.c.f(this.__db, false, true, new Function1() { // from class: cj0.v2
            public final Object invoke(Object obj) {
                return Long.valueOf(j4.M2(this.a, entry, (q9.b) obj));
            }
        })).longValue();
    }

    @Override // cj0.k2
    @Nullable
    public Object h(@NotNull final String str, @Nullable final String str2, @Nullable final Integer num, @NotNull Continuation<? super Integer> continuation) {
        final String str3 = "\n        UPDATE DatabaseConversationEntry SET errorMessage = ?, errorCode = ? WHERE (entryId = ? OR identifier = ?)\n        ";
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.w2
            public final Object invoke(Object obj) {
                return Integer.valueOf(j4.N2(str3, str2, num, str, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // cj0.k2
    @Nullable
    public Object i(@NotNull final String str, @NotNull final ConversationEntryStatus conversationEntryStatus, @NotNull Continuation<? super Integer> continuation) {
        final String str2 = "\n        UPDATE DatabaseConversationEntry SET status = ? WHERE (entryId = ? OR identifier = ?)\n        AND (status = 1 OR status <= ?)\n        ";
        return m9.c.h(this.__db, false, true, new Function1() { // from class: cj0.u2
            public final Object invoke(Object obj) {
                return Integer.valueOf(j4.O2(str2, conversationEntryStatus, str, (q9.b) obj));
            }
        }, continuation);
    }
}
