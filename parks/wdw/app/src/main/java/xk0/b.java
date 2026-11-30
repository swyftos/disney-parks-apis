package xk0;

import com.salesforce.android.smi.network.data.domain.conversation.CoreConversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.MessageReason;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantClientMenu;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.Citation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationClaim;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationLink;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedInlineMetadata;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedReference;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityTransitionType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.EstimatedWaitTime;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatLabels;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceList;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListField;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListValue;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import d9.d1;
import d9.i0;
import d9.l0;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import po0.i;
import po0.j;
import po0.k;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010 \u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010)\u001a\u0004\b3\u0010+R#\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00078\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010=\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b \u0010;\u001a\u0004\b.\u0010<R\u0017\u0010@\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010<R\u0017\u0010C\u001a\u00020:8\u0006¢\u0006\f\n\u0004\bA\u0010;\u001a\u0004\bB\u0010<R\u0017\u0010H\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010K\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010GR\u0017\u0010P\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010S\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bQ\u0010M\u001a\u0004\bR\u0010OR\u0017\u0010Y\u001a\u00020T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010_\u001a\u00020Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010e\u001a\u00020`8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0017\u0010k\u001a\u00020f8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010q\u001a\u00020l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p¨\u0006r"}, d2 = {"Lxk0/b;", "", "<init>", "()V", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "entries", "Lpo0/i;", "Ld9/i0;", "Lnk0/a;", "c", "(Ljava/util/List;)Lpo0/i;", "", "size", "a", "(I)Ljava/util/List;", "", TextBundle.TEXT_ENTRY, "", "timestamp", "", "isLocal", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "abstractMessage", "e", "(Ljava/lang/String;JZLcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "payload", "Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "sender", "g", "(JZLcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;Lcom/salesforce/android/smi/network/data/domain/participant/Participant;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "Lxk0/a$a;", "b", "Lxk0/a$a;", "getMarkdown", "()Lxk0/a$a;", "markdown", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "Ljava/util/List;", "getParticipants", "()Ljava/util/List;", "participants", "Lcom/salesforce/android/smi/network/data/domain/conversation/CoreConversation;", "d", "Lcom/salesforce/android/smi/network/data/domain/conversation/CoreConversation;", "getConversation", "()Lcom/salesforce/android/smi/network/data/domain/conversation/CoreConversation;", "conversation", "getEntryList", "entryList", "f", "Lpo0/i;", "getEntriesPagingDataFlow", "()Lpo0/i;", "entriesPagingDataFlow", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entry", "h", "getFormEntry", "formEntry", "i", "getCarouselEntry", "carouselEntry", "j", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "getRoutingResultEntry", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "routingResultEntry", "k", "getRoutingResultTransferEntry", "routingResultTransferEntry", "l", "Ljava/lang/String;", "getLongText", "()Ljava/lang/String;", "longText", "m", "getAutolinkText", "autolinkText", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;", "n", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;", "getInput", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;", "input", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListField;", "o", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListField;", "getChoiceListField", "()Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListField;", "choiceListField", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "p", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "getPreChatField", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatField", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "q", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "getTermsAndConditionsField", "()Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "termsAndConditionsField", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "r", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "getCitationContent", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "citationContent", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreviewTestData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewTestData.kt\ncom/salesforce/android/smi/ui/internal/common/preview/PreviewTestData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 5 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 6 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,478:1\n1563#2:479\n1634#2,3:480\n1#3:483\n49#4:484\n51#4:488\n46#5:485\n51#5:487\n105#6:486\n*S KotlinDebug\n*F\n+ 1 PreviewTestData.kt\ncom/salesforce/android/smi/ui/internal/common/preview/PreviewTestData\n*L\n90#1:479\n90#1:480,3\n92#1:484\n92#1:488\n92#1:485\n92#1:487\n92#1:486\n*E\n"})
public final class b {

    @NotNull
    public static final b a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final xk0.a.Companion markdown;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final List<CoreParticipant> participants;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final CoreConversation conversation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private static final List<CoreConversationEntry> entryList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private static final i<i0<nk0.a>> entriesPagingDataFlow;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private static final ConversationEntry entry;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private static final ConversationEntry formEntry;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private static final ConversationEntry carouselEntry;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private static final CoreConversationEntry routingResultEntry;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private static final CoreConversationEntry routingResultTransferEntry;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private static final String longText;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private static final String autolinkText;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private static final Input.TextInput input;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private static final ChoiceListField choiceListField;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private static final PreChatField preChatField;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private static final TermsAndConditions termsAndConditionsField;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private static final CitationContent citationContent;
    public static final int s;

    @Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0017\u0010\fR\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010*\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010.\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0004R\u001a\u00101\u001a\u00020\u00198\u0016X\u0096D¢\u0006\f\n\u0004\b/\u0010\u001b\u001a\u0004\b0\u0010\u001dR\"\u00106\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010\n\u001a\u0004\b3\u0010\f\"\u0004\b4\u00105R\"\u0010<\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010\u0007\"\u0004\b:\u0010;R\"\u0010>\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b=\u0010,\u001a\u0004\b>\u0010\u0004\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010,\u001a\u0004\bB\u0010\u0004\"\u0004\bC\u0010@¨\u0006D"}, d2 = {"xk0/b$a", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListField;", "", "isValid", "()Z", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validate", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "", "a", "Ljava/lang/String;", "getChoiceListId", "()Ljava/lang/String;", "choiceListId", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;", "b", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;", "getChoiceList", "()Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;", "setChoiceList", "(Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;)V", "choiceList", "c", "getName", "name", "", "d", "I", "getOrder", "()I", "order", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "e", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "getLabels", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "labels", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "f", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "getType", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "type", "g", "Z", "getRequired", "required", "h", "getMaxLength", "maxLength", "i", "getUserInput", "setUserInput", "(Ljava/lang/String;)V", "userInput", "j", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "getErrorType", "setErrorType", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;)V", "errorType", "k", "isHidden", "setHidden", "(Z)V", "l", "isEditable", "setEditable", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements ChoiceListField {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String choiceListId = "Example Choice ID";

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private ChoiceList choiceList;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int order;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final PreChatLabels labels;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final PreChatFieldType type;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final boolean required;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final int maxLength;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private String userInput;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private PreChatErrorType errorType;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private boolean isHidden;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private boolean isEditable;

        a() {
            String str;
            boolean z;
            String choiceListId = getChoiceListId();
            ArrayList arrayList = new ArrayList(3);
            int i = 0;
            while (i < 3) {
                int i2 = i + 1;
                String str2 = MimeTypesReaderMetKeys.MATCH_VALUE_ATTR + i2;
                String str3 = MimeTypesReaderMetKeys.MATCH_VALUE_ATTR + i2;
                if (i == 0) {
                    z = true;
                    str = str3;
                } else {
                    str = str3;
                    z = false;
                }
                arrayList.add(new ChoiceListValue(i, str2, str, z, "Choice " + i2));
                i = i2;
            }
            this.choiceList = new ChoiceList(choiceListId, arrayList);
            this.name = "Example Name";
            this.order = 1;
            this.labels = new PreChatLabels("Example Label");
            this.type = PreChatFieldType.ChoiceList;
            this.required = true;
            this.maxLength = 25;
            this.userInput = OfficeOpenXMLExtended.SECURITY_NONE;
            this.errorType = PreChatErrorType.None;
            this.isEditable = true;
        }

        public ChoiceList getChoiceList() {
            return this.choiceList;
        }

        public String getChoiceListId() {
            return this.choiceListId;
        }

        public PreChatErrorType getErrorType() {
            return this.errorType;
        }

        public PreChatLabels getLabels() {
            return this.labels;
        }

        public int getMaxLength() {
            return this.maxLength;
        }

        public String getName() {
            return this.name;
        }

        public int getOrder() {
            return this.order;
        }

        public boolean getRequired() {
            return this.required;
        }

        public PreChatFieldType getType() {
            return this.type;
        }

        public String getUserInput() {
            return this.userInput;
        }

        /* JADX INFO: renamed from: isEditable, reason: from getter */
        public boolean getIsEditable() {
            return this.isEditable;
        }

        /* JADX INFO: renamed from: isHidden, reason: from getter */
        public boolean getIsHidden() {
            return this.isHidden;
        }

        public boolean isValid() {
            return validate() == PreChatErrorType.None;
        }

        public void setChoiceList(ChoiceList choiceList) {
            Intrinsics.checkNotNullParameter(choiceList, "<set-?>");
            this.choiceList = choiceList;
        }

        public void setEditable(boolean z) {
            this.isEditable = z;
        }

        public void setErrorType(PreChatErrorType preChatErrorType) {
            Intrinsics.checkNotNullParameter(preChatErrorType, "<set-?>");
            this.errorType = preChatErrorType;
        }

        public void setHidden(boolean z) {
            this.isHidden = z;
        }

        public void setUserInput(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.userInput = str;
        }

        public PreChatErrorType validate() {
            return (getRequired() && getUserInput().length() == 0) ? PreChatErrorType.RequiredField : PreChatErrorType.None;
        }
    }

    /* JADX INFO: renamed from: xk0.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class C0061b implements i<i0<nk0.a>> {
        final /* synthetic */ i a;

        /* JADX INFO: renamed from: xk0.b$b$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PreviewTestData.kt\ncom/salesforce/android/smi/ui/internal/common/preview/PreviewTestData\n*L\n1#1,49:1\n50#2:50\n93#3,4:51\n*E\n"})
        public static final class a<T> implements j {
            final /* synthetic */ j a;

            /* JADX INFO: renamed from: xk0.b$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.preview.PreviewTestData$entriesPagingDataFlow$$inlined$map$1$2", f = "PreviewTestData.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0062a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0062a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0062a c0062a;
                if (continuation instanceof C0062a) {
                    c0062a = (C0062a) continuation;
                    int i = c0062a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0062a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0062a = new C0062a(continuation);
                    }
                } else {
                    c0062a = new C0062a(continuation);
                }
                Object obj2 = c0062a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0062a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    j jVar = this.a;
                    i0 i0VarB = l0.b((i0) obj, (d1) null, new c(null), 1, (Object) null);
                    c0062a.p = 1;
                    if (jVar.emit(i0VarB, c0062a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public C0061b(i iVar) {
            this.a = iVar;
        }

        public Object collect(j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lok0/a$b;", "after", "before", "Lnk0/a;", "<anonymous>", "(Lok0/a$b;Lok0/a$b;)Lnk0/a;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.preview.PreviewTestData$entriesPagingDataFlow$3$1", f = "PreviewTestData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function3<ok0.a.b, ok0.a.b, Continuation<? super nk0.a>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;

        c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ok0.a.b bVar, ok0.a.b bVar2, Continuation<? super nk0.a> continuation) {
            c cVar = new c(continuation);
            cVar.p = bVar;
            cVar.q = bVar2;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ok0.a.b bVar = (ok0.a.b) this.p;
            ok0.a.b bVar2 = (ok0.a.b) this.q;
            if (bVar2 != null) {
                bVar2.d(!Intrinsics.areEqual(bVar2.getContentType(), bVar != null ? bVar.getContentType() : null));
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0004R\u001a\u0010&\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b$\u0010\u0010\u001a\u0004\b%\u0010\u0012R\"\u0010+\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010\n\u001a\u0004\b(\u0010\f\"\u0004\b)\u0010*R\"\u00101\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u00100R\"\u00103\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010!\u001a\u0004\b3\u0010\u0004\"\u0004\b4\u00105R\"\u00107\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010!\u001a\u0004\b7\u0010\u0004\"\u0004\b8\u00105¨\u00069"}, d2 = {"xk0/b$d", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "", "isValid", "()Z", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validate", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "", "b", "I", "getOrder", "()I", "order", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "c", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "getLabels", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "labels", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "d", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "getType", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "type", "e", "Z", "getRequired", "required", "f", "getMaxLength", "maxLength", "g", "getUserInput", "setUserInput", "(Ljava/lang/String;)V", "userInput", "h", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "getErrorType", "setErrorType", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;)V", "errorType", "i", "isHidden", "setHidden", "(Z)V", "j", "isEditable", "setEditable", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements PreChatField {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private boolean isHidden;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String name = "Name";

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int order = 1;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final PreChatLabels labels = new PreChatLabels("Display");

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final PreChatFieldType type = PreChatFieldType.Text;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final boolean required = true;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int maxLength = 25;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private String userInput = "";

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private PreChatErrorType errorType = PreChatErrorType.None;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private boolean isEditable = true;

        d() {
        }

        public PreChatErrorType getErrorType() {
            return this.errorType;
        }

        public PreChatLabels getLabels() {
            return this.labels;
        }

        public int getMaxLength() {
            return this.maxLength;
        }

        public String getName() {
            return this.name;
        }

        public int getOrder() {
            return this.order;
        }

        public boolean getRequired() {
            return this.required;
        }

        public PreChatFieldType getType() {
            return this.type;
        }

        public String getUserInput() {
            return this.userInput;
        }

        /* JADX INFO: renamed from: isEditable, reason: from getter */
        public boolean getIsEditable() {
            return this.isEditable;
        }

        /* JADX INFO: renamed from: isHidden, reason: from getter */
        public boolean getIsHidden() {
            return this.isHidden;
        }

        public boolean isValid() {
            return validate() == PreChatErrorType.None;
        }

        public void setEditable(boolean z) {
            this.isEditable = z;
        }

        public void setErrorType(PreChatErrorType preChatErrorType) {
            Intrinsics.checkNotNullParameter(preChatErrorType, "<set-?>");
            this.errorType = preChatErrorType;
        }

        public void setHidden(boolean z) {
            this.isHidden = z;
        }

        public void setUserInput(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.userInput = str;
        }

        public PreChatErrorType validate() {
            return (getRequired() && getUserInput().length() == 0) ? PreChatErrorType.RequiredField : PreChatErrorType.None;
        }
    }

    static {
        b bVar = new b();
        a = bVar;
        markdown = xk0.a.INSTANCE;
        ParticipantRoleType participantRoleType = ParticipantRoleType.Agent;
        List<CoreParticipant> listListOf = CollectionsKt.listOf(new CoreParticipant[]{new CoreParticipant("sub1", false, (String) null, participantRoleType, (String) null, "Bob One", (ParticipantClientMenu) null, 84, (DefaultConstructorMarker) null), new CoreParticipant("sub1", false, (String) null, ParticipantRoleType.Chatbot, (String) null, "Chatbot Two", (ParticipantClientMenu) null, 84, (DefaultConstructorMarker) null), new CoreParticipant("sub1", false, (String) null, participantRoleType, (String) null, "Alice Three", (ParticipantClientMenu) null, 84, (DefaultConstructorMarker) null), new CoreParticipant("sub1", false, (String) null, participantRoleType, (String) null, "Jane Four", (ParticipantClientMenu) null, 84, (DefaultConstructorMarker) null), new CoreParticipant("sub1", false, (String) null, participantRoleType, (String) null, "Joe Five", (ParticipantClientMenu) null, 84, (DefaultConstructorMarker) null), new CoreParticipant("sub1", true, (String) null, ParticipantRoleType.EndUser, (String) null, "John Doe", (ParticipantClientMenu) null, 84, (DefaultConstructorMarker) null)});
        participants = listListOf;
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        conversation = new CoreConversation(uuidRandomUUID, "devName", listListOf, (Long) null, (Long) null, (ConversationEntry) null, (ConversationEntry) null, (List) null, (List) null, (ConversationEntry) null, (Long) null, (TermsAndConditions) null, 0, (List) null, (ModalityTransitionType) null, (List) null, 65528, (DefaultConstructorMarker) null);
        List<CoreConversationEntry> listB = b(bVar, 0, 1, null);
        entryList = listB;
        entriesPagingDataFlow = bVar.c(listB);
        entry = f(bVar, null, 0L, false, null, null, 31, null);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        TitleItem.DefaultTitleItem defaultTitleItem = new TitleItem.DefaultTitleItem("Test Title", (String) null, 2, (DefaultConstructorMarker) null);
        TitleItem.DefaultTitleItem defaultTitleItem2 = new TitleItem.DefaultTitleItem("Test Message", (String) null, 2, (DefaultConstructorMarker) null);
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            arrayList.add(new InputSection.SingleInputSection(new Input.TextInput(String.valueOf(i), new TitleItem.DefaultTitleItem(MessageBundle.TITLE_ENTRY, (String) null, 2, (DefaultConstructorMarker) null), (String) null, (Boolean) null, Input.TextInput.TextInputType.Multiline, (String) null, (String) null, (Integer) null, (Input.TextInput.TextContentType) null, (Input.TextInput.TextKeyboardType) null, 1004, (DefaultConstructorMarker) null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null));
        }
        formEntry = f(bVar, null, 0L, false, null, new Message.FormMessage(string, (String) null, new FormFormat.InputsFormat(defaultTitleItem, defaultTitleItem2, arrayList), (Message) null, (String) null, (Map) null, (String) null, (List) null, 250, (DefaultConstructorMarker) null), 15, null);
        b bVar2 = a;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        List listEmptyList = CollectionsKt.emptyList();
        ArrayList arrayList2 = new ArrayList(3);
        for (int i2 = 0; i2 < 3; i2++) {
            TitleItem.TitleImageItem titleImageItem = new TitleItem.TitleImageItem("test this long title to see how it fits", "Test this long line to see if the layout wraps correctly or is out of bounds", "Test this long long long long long long long longline to see if the layout wraps correctly or is out of bounds");
            ArrayList arrayList3 = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                arrayList3.add(new OptionItem.TypedOptionItem.TitleOptionItem("optionId" + i3, (String) null, new TitleItem.DefaultTitleItem("Test this long selection option to test how it fits", (String) null, 2, (DefaultConstructorMarker) null), (TitleItem) null, 8, (DefaultConstructorMarker) null));
            }
            arrayList2.add(new TitleItem.TitleItemWithInteractions(titleImageItem, arrayList3));
        }
        carouselEntry = f(bVar2, null, 0L, false, null, new Message.ChoicesMessage(string2, (String) null, new ChoicesFormat.CarouselFormat(arrayList2, listEmptyList), (Message) null, (String) null, (Map) null, (String) null, (List) null, 250, (DefaultConstructorMarker) null), 15, null);
        b bVar3 = a;
        RoutingFailureType routingFailureType = RoutingFailureType.None;
        RoutingType routingType = RoutingType.Initial;
        Boolean bool = Boolean.TRUE;
        routingResultEntry = h(bVar3, 0L, false, null, new EntryPayload.RoutingResultPayload("id", "recordId", routingFailureType, routingType, "", new EstimatedWaitTime(bool, 999)), null, 23, null);
        routingResultTransferEntry = h(bVar3, 0L, false, null, new EntryPayload.RoutingResultPayload("id", "recordId", routingFailureType, RoutingType.Transfer, "", new EstimatedWaitTime(bool, 999)), null, 23, null);
        longText = StringsKt.replace$default("Research indicates that incorporating diverse perspectives into educational\ncurricula can significantly enhance student learning outcomes.\nThis is particularly true when students are given opportunities\nto engage with content that reflects their own cultural backgrounds\nand experiences. For instance, studies have shown that incorporating\nculturally relevant examples and activities into mathematics lessons\ncan improve student engagement and understanding of complex concepts.\nFurther, incorporating diverse voices and perspectives can promote\ncritical thinking skills and prepare students to become informed and\nengaged citizens in a complex global society. The findings underscore\nthe importance of intentionally designing curricula that promote\ninclusivity and equity. Additionally, research shows that when teachers\ncreate a learning environment that is inclusive and accepting of all students,\nit can lead to improved school climate and academic achievement for all students.", "\n", StringUtils.SPACE, false, 4, (Object) null);
        autolinkText = StringsKt.replace$default("This is my phone number +1 (123) 456-7890 or +1 098-765-4321 and email someone@salesforce.com for autolink https://salesforce.com\nreference.", "\n", StringUtils.SPACE, false, 4, (Object) null);
        Input.TextInput textInput = new Input.TextInput("id1", new TitleItem.DefaultTitleItem("fake title", (String) null, 2, (DefaultConstructorMarker) null), (String) null, Boolean.FALSE, (Input.TextInput.TextInputType) null, "fake placeholder", "fake prefix", 10, Input.TextInput.TextContentType.EmailAddress, (Input.TextInput.TextKeyboardType) null, 532, (DefaultConstructorMarker) null);
        textInput.setValue("");
        input = textInput;
        choiceListField = new a();
        preChatField = new d();
        termsAndConditionsField = new TermsAndConditions(true, bool, "You agree to the [Privacy Policy](https://www.salesforce.com) and [Terms of Use](https://www.google.com)");
        citationContent = new CitationContent(CollectionsKt.listOf(new Citation[]{new Citation(new CitedReference.LinkCitedReference(new CitationLink("https://www.apa.org/news/apa/2024/diversity-learning"), (String) null, (String) null, 6, (DefaultConstructorMarker) null), new CitedDetails.InlineMetadataCitedDetails(CollectionsKt.listOf(new CitedInlineMetadata(new CitationClaim(1, 138), 137)))), new Citation(new CitedReference.LinkCitedReference(new CitationLink("https://www.example.com/math_diversity"), (String) null, (String) null, 6, (DefaultConstructorMarker) null), new CitedDetails.InlineMetadataCitedDetails(CollectionsKt.listOf(new CitedInlineMetadata(new CitationClaim(140, 478), 477)))), new Citation(new CitedReference.LinkCitedReference(new CitationLink("https://www.example.org/global_citizenship"), (String) null, (String) null, 6, (DefaultConstructorMarker) null), new CitedDetails.InlineMetadataCitedDetails(CollectionsKt.listOf(new CitedInlineMetadata(new CitationClaim(480, 660), 659)))), new Citation(new CitedReference.LinkCitedReference(new CitationLink("https://www.example.edu/equity_curriculum"), (String) null, (String) null, 6, (DefaultConstructorMarker) null), new CitedDetails.InlineMetadataCitedDetails(CollectionsKt.listOf(new CitedInlineMetadata(new CitationClaim(662, 773), 772)))), new Citation(new CitedReference.LinkCitedReference(new CitationLink("https://www.example.com/inclusive_teaching"), (String) null, (String) null, 6, (DefaultConstructorMarker) null), new CitedDetails.InlineMetadataCitedDetails(CollectionsKt.listOf(new CitedInlineMetadata[]{new CitedInlineMetadata(new CitationClaim(775, 982), 889), new CitedInlineMetadata(new CitationClaim(775, 982), 981)})))}));
        s = 8;
    }

    private b() {
    }

    public static /* synthetic */ List b(b bVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 20;
        }
        return bVar.a(i);
    }

    public static /* synthetic */ CoreConversationEntry f(b bVar, String str, long j, boolean z, ConversationEntryStatus conversationEntryStatus, Message message, int i, Object obj) {
        Message staticContentMessage;
        String str2 = (i & 1) != 0 ? "Hello world! Hello New Line!" : str;
        long time = (i & 2) != 0 ? new Date().getTime() : j;
        boolean z2 = (i & 4) != 0 ? false : z;
        ConversationEntryStatus conversationEntryStatus2 = (i & 8) != 0 ? ConversationEntryStatus.Sent : conversationEntryStatus;
        if ((i & 16) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            staticContentMessage = new Message.StaticContentMessage(string, (String) null, new StaticContentFormat.TextFormat(str2, (CitationContent) null, 2, (DefaultConstructorMarker) null), (Message) null, (String) null, (Map) null, (String) null, (List) null, 250, (DefaultConstructorMarker) null);
        } else {
            staticContentMessage = message;
        }
        return bVar.e(str2, time, z2, conversationEntryStatus2, staticContentMessage);
    }

    public static /* synthetic */ CoreConversationEntry h(b bVar, long j, boolean z, ConversationEntryStatus conversationEntryStatus, EntryPayload entryPayload, Participant participant, int i, Object obj) {
        long time = (i & 1) != 0 ? new Date().getTime() : j;
        boolean z2 = (i & 2) != 0 ? false : z;
        return bVar.g(time, z2, (i & 4) != 0 ? ConversationEntryStatus.Sent : conversationEntryStatus, entryPayload, (i & 16) != 0 ? new CoreParticipant("sub", z2, (String) null, ParticipantRoleType.Agent, (String) null, "John Doe", (ParticipantClientMenu) null, 84, (DefaultConstructorMarker) null) : participant);
    }

    @NotNull
    public final List<CoreConversationEntry> a(int size) {
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(f(a, null, new Date().getTime() + ((long) i), Random.Default.nextBoolean(), null, null, 25, null));
        }
        return arrayList;
    }

    @NotNull
    public final i<i0<nk0.a>> c(@NotNull List<CoreConversationEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        List<CoreConversationEntry> list = entries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ok0.a.b((CoreConversationEntry) it.next()));
        }
        return new C0061b(k.M(i0.e.a(arrayList)));
    }

    @NotNull
    public final ConversationEntry d() {
        return entry;
    }

    @NotNull
    public final CoreConversationEntry e(@NotNull String text, long timestamp, boolean isLocal, @NotNull ConversationEntryStatus status, @NotNull Message abstractMessage) {
        Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(abstractMessage, "abstractMessage");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return h(this, timestamp, isLocal, status, new EntryPayload.MessagePayload(string, abstractMessage, (MessageReason) null, (String) null, (Boolean) null, 28, (DefaultConstructorMarker) null), null, 16, null);
    }

    @NotNull
    public final CoreConversationEntry g(long timestamp, boolean isLocal, @NotNull ConversationEntryStatus status, @NotNull EntryPayload payload, @NotNull Participant sender) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(sender, "sender");
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        ConversationEntryType conversationEntryType = ConversationEntryType.Message;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new CoreConversationEntry("John Doe", uuidRandomUUID, sender, payload, conversationEntryType, string, (Long) null, timestamp, status, (NetworkError) null, (Modality) null, 1600, (DefaultConstructorMarker) null);
    }
}
