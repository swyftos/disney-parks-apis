package p000hi0;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansEECDetailScreenFragment;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.database.room.CoreDatabase;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.RecordResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingToken;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenMessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.webview.TemplatedWebView;
import d9.g0;
import d9.h0;
import d9.i0;
import d9.l0;
import d9.o0;
import gh0.b;
import ii0.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import jh0.g5;
import jh0.k2;
import jh0.l4;
import jh0.q4;
import jh0.u5;
import jh0.u6;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import oh0.e0;
import oh0.u;
import oh0.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseConversationEntry;
import rh0.DatabaseConversationEntryWithRelated;
import rh0.DatabaseParticipant;
import sh0.DatabaseConversationEntryParticipantCrossRef;
import sh0.DatabaseFormOptionItemCrossRef;
import th0.DatabaseConversationUpdateOperation;
import th0.DatabaseConversationUpdated;
import th0.q;
import th0.s;
import vh0.DatabaseOptionItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 c2\u00020\u0001:\u0001kB=\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b\u001f\u0010 J \u0010#\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020!H\u0082@¢\u0006\u0004\b#\u0010$J \u0010&\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020%H\u0082@¢\u0006\u0004\b&\u0010'J \u0010)\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020(H\u0082@¢\u0006\u0004\b)\u0010*J \u0010-\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020+H\u0082@¢\u0006\u0004\b-\u0010.J \u00100\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020/H\u0082@¢\u0006\u0004\b0\u00101J\u0018\u00104\u001a\u00020\"2\u0006\u00103\u001a\u000202H\u0082@¢\u0006\u0004\b4\u00105J \u00108\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00107\u001a\u000206H\u0082@¢\u0006\u0004\b8\u00109J \u0010>\u001a\u00020\"2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0082@¢\u0006\u0004\b>\u0010?J \u0010B\u001a\u00020:2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010A\u001a\u00020@H\u0082@¢\u0006\u0004\bB\u0010CJ&\u0010F\u001a\b\u0012\u0004\u0012\u00020:0\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020DH\u0082@¢\u0006\u0004\bF\u0010GJ \u0010J\u001a\u00020:2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020HH\u0082@¢\u0006\u0004\bJ\u0010KJ$\u0010N\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010M\u001a\u0004\u0018\u00010LH\u0082@¢\u0006\u0004\bN\u0010OJ>\u0010R\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u001c\u0010Q\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0PH\u0096@¢\u0006\u0004\bR\u0010SJ±\u0001\u0010c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0b0_0a2\u0006\u0010U\u001a\u00020T2\u0006\u0010W\u001a\u00020V2~\u0010`\u001az\b\u0001\u0012\u0013\u0012\u00110V¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b(W\u0012\u0013\u0012\u00110T¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b([\u0012\u0015\u0012\u0013\u0018\u00010:¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b(\\\u0012\u0013\u0012\u00110]¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b(^\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150_0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0XH\u0016¢\u0006\u0004\bc\u0010dJ,\u0010g\u001a\u00020T2\u0006\u0010e\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010\u001b2\b\u0010f\u001a\u0004\u0018\u00010TH\u0096@¢\u0006\u0004\bg\u0010hJ \u0010k\u001a\u00020T2\u0006\u0010e\u001a\u00020\u001b2\u0006\u0010j\u001a\u00020iH\u0096@¢\u0006\u0004\bk\u0010lJ>\u0010m\u001a\u00020T2\u0006\u0010e\u001a\u00020\u001b2\u0006\u0010j\u001a\u00020i2\u001c\u0010Q\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0PH\u0096@¢\u0006\u0004\bm\u0010nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010oR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010pR>\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bg\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u0017\u0010z\u001a\u00020v8\u0006¢\u0006\f\n\u0004\bR\u0010w\u001a\u0004\bx\u0010yR\u0011\u0010~\u001a\u00020{8F¢\u0006\u0006\u001a\u0004\b|\u0010}¨\u0006\u007f"}, d2 = {"Lhi0/c;", "Lgh0/b;", "Landroid/content/Context;", "context", "Lgh0/d;", "conversationStore", "Lkotlin/Function2;", "Lcom/salesforce/android/smi/network/data/domain/webview/TemplatedWebView;", "Lkotlin/coroutines/Continuation;", "", "onSaveTemplatedWebView", "<init>", "(Landroid/content/Context;Lgh0/d;Lkotlin/jvm/functions/Function2;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "result", "", "isDirty", "Lrh0/d;", "t", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "conversationEntry", "", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "q", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Ljava/util/List;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "p", "", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "entryPayload", "E", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingResultPayload;", "", "A", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingResultPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingWorkResultPayload;", "B", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingWorkResultPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$UnknownEntryPayload;", "D", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$UnknownEntryPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessageUpdatedPayload;", "message", "y", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessageUpdatedPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;", "x", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload;", "payload", "v", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "content", "G", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sectionId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "input", "u", "(JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionStatusChangedPayload;", "sessionStatusChangedPayload", "C", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionStatusChangedPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ParticipantChangedPayload;", "participantChanged", "z", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ParticipantChangedPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ConversationUpdatedPayload;", "conversationUpdated", "w", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ConversationUpdatedPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "citationContent", "F", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "transactionBlock", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageSize", "Ljava/util/UUID;", "conversationId", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "limit", "timestamp", "Lii0/a;", "comparison", "Lcom/salesforce/android/smi/common/api/Result;", "getConversationEntries", "Lzm0/i;", "Ld9/i0;", "e", "(ILjava/util/UUID;Lkotlin/jvm/functions/Function5;)Lzm0/i;", "id", "code", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "a", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lgh0/d;", "Lkotlin/jvm/functions/Function2;", "s", "()Lkotlin/jvm/functions/Function2;", "setOnSaveTemplatedWebView", "(Lkotlin/jvm/functions/Function2;)V", "Ljava/util/logging/Logger;", "Ljava/util/logging/Logger;", "getLogger", "()Ljava/util/logging/Logger;", "logger", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "r", "()Lcom/salesforce/android/smi/database/room/CoreDatabase;", "coreDatabase", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,602:1\n1563#2:603\n1634#2,3:604\n1563#2:607\n1634#2,3:608\n1563#2:616\n1634#2,2:617\n1563#2:619\n1634#2,3:620\n1636#2:623\n1563#2:624\n1634#2,3:625\n1563#2:628\n1634#2,3:629\n1563#2:632\n1634#2,2:633\n1563#2:635\n1634#2,3:636\n1636#2:639\n49#3:611\n51#3:615\n46#4:612\n51#4:614\n105#5:613\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore\n*L\n153#1:603\n153#1:604,3\n187#1:607\n187#1:608,3\n377#1:616\n377#1:617,2\n380#1:619\n380#1:620,3\n377#1:623\n405#1:624\n405#1:625,3\n432#1:628\n432#1:629,3\n446#1:632\n446#1:633,2\n452#1:635\n452#1:636,3\n446#1:639\n197#1:611\n197#1:615\n197#1:612\n197#1:614\n197#1:613\n*E\n"})
public final class c implements b {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final gh0.d conversationStore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private Function2<? super TemplatedWebView, ? super Continuation<? super TemplatedWebView>, ? extends Object> onSaveTemplatedWebView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Logger logger;

    /* JADX INFO: renamed from: hi0.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062$\b\u0002\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhi0/c$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lgh0/d;", "conversationStore", "Lkotlin/Function2;", "Lcom/salesforce/android/smi/network/data/domain/webview/TemplatedWebView;", "Lkotlin/coroutines/Continuation;", "onSaveTemplatedWebView", "Lhi0/c;", "a", "(Landroid/content/Context;Lgh0/d;Lkotlin/jvm/functions/Function2;)Lhi0/c;", "", "TAG", "Ljava/lang/String;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: hi0.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/network/data/domain/webview/TemplatedWebView;", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$Companion$create$1", f = "InternalConversationEntryStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0045a extends SuspendLambda implements Function2<TemplatedWebView, Continuation<? super TemplatedWebView>, Object> {
            int o;
            /* synthetic */ Object p;

            C0045a(Continuation<? super C0045a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(TemplatedWebView templatedWebView, Continuation<? super TemplatedWebView> continuation) {
                return create(templatedWebView, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0045a c0045a = new C0045a(continuation);
                c0045a.p = obj;
                return c0045a;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (TemplatedWebView) this.p;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c b(Companion companion, Context context, gh0.d dVar, Function2 function2, int i, Object obj) {
            if ((i & 4) != 0) {
                function2 = new C0045a(null);
            }
            return companion.a(context, dVar, function2);
        }

        @NotNull
        public final c a(@NotNull Context context, @NotNull gh0.d conversationStore, @NotNull Function2<? super TemplatedWebView, ? super Continuation<? super TemplatedWebView>, ? extends Object> onSaveTemplatedWebView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conversationStore, "conversationStore");
            Intrinsics.checkNotNullParameter(onSaveTemplatedWebView, "onSaveTemplatedWebView");
            return new c(context, conversationStore, onSaveTemplatedWebView, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: hi0.c$b, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "Lcom/salesforce/android/smi/common/api/Result;", "Ld9/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1", f = "InternalConversationEntryStore.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$readRemotePagedList$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 PagerFactory.kt\ncom/salesforce/android/smi/database/util/PagerFactoryKt\n*L\n1#1,602:1\n375#2:603\n19#3,2:604\n16#3,3:606\n15#3,16:609\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$readRemotePagedList$1\n*L\n240#1:603\n246#1:604,2\n246#1:606,3\n246#1:609,16\n*E\n"})
    static final class j extends SuspendLambda implements Function2<zm0.j<? super Result<? extends d9.i0<ConversationEntry>>>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ UUID q;
        final /* synthetic */ Function5<UUID, Integer, Long, a, Continuation<? super Result<? extends List<? extends ConversationEntry>>>, Object> r;
        final /* synthetic */ int s;
        final /* synthetic */ c t;

        /* JADX INFO: renamed from: hi0.c$b$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00000\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Ld9/i0;", "Lrh0/f;", "pagingData", "", "outboundWaterMark", "inboundWaterMark", "Lcom/salesforce/android/smi/common/api/Result$Success;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "<anonymous>", "(Ld9/i0;JJ)Lcom/salesforce/android/smi/common/api/Result$Success;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1$combinedFlow$1", f = "InternalConversationEntryStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class i0 extends SuspendLambda implements Function4<d9.i0<DatabaseConversationEntryWithRelated>, Long, Long, Continuation<? super Result.Success<? extends d9.i0<ConversationEntry>>>, Object> {
            int o;
            /* synthetic */ Object p;
            /* synthetic */ Object q;
            /* synthetic */ Object r;

            /* JADX INFO: renamed from: hi0.c$b$a$a */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lrh0/f;", "dbEntry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "<anonymous>", "(Lrh0/f;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1$combinedFlow$1$1", f = "InternalConversationEntryStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class a extends SuspendLambda implements Function2<DatabaseConversationEntryWithRelated, Continuation<? super ConversationEntry>, Object> {
                int o;
                /* synthetic */ Object p;
                final /* synthetic */ Long q;
                final /* synthetic */ Long r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(Long l, Long l2, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.q = l;
                    this.r = l2;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated, Continuation<? super ConversationEntry> continuation) {
                    return create(databaseConversationEntryWithRelated, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    a aVar = new a(this.q, this.r, continuation);
                    aVar.p = obj;
                    return aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return rh0.g.c((DatabaseConversationEntryWithRelated) this.p, this.q, this.r);
                }
            }

            i0(Continuation<? super i0> continuation) {
                super(4, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(d9.i0<DatabaseConversationEntryWithRelated> i0Var, Long l, Long l2, Continuation<? super Result.Success<d9.i0<ConversationEntry>>> continuation) {
                i0 i0Var2 = new i0(continuation);
                i0Var2.p = i0Var;
                i0Var2.q = l;
                i0Var2.r = l2;
                return i0Var2.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Result.Success(l0.c((d9.i0) this.p, new a((Long) this.q, (Long) this.r, null)));
            }
        }

        /* JADX INFO: renamed from: hi0.c$b$b, reason: from Kotlin metadata and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lzm0/j;", "Lcom/salesforce/android/smi/common/api/Result$Success;", "Ld9/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "", "throwable", "", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1$combinedFlow$2", f = "InternalConversationEntryStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0046b extends SuspendLambda implements Function3<zm0.j<? super Result.Success<? extends d9.i0<ConversationEntry>>>, Throwable, Continuation<? super Unit>, Object> {
            int o;
            /* synthetic */ Object p;

            C0046b(Continuation<? super C0046b> continuation) {
                super(3, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(zm0.j<? super Result.Success<d9.i0<ConversationEntry>>> jVar, Throwable th, Continuation<? super Unit> continuation) {
                C0046b c0046b = new C0046b(continuation);
                c0046b.p = th;
                return c0046b.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.p;
                new Result.Error(new Exception(th.getMessage(), th));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: hi0.c$b$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "entries", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1$remoteMediator$1", f = "InternalConversationEntryStore.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$readRemotePagedList$1$remoteMediator$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,602:1\n1869#2,2:603\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$readRemotePagedList$1$remoteMediator$1\n*L\n243#1:603,2\n*E\n"})
        static final class C0047c extends SuspendLambda implements Function2<List<? extends ConversationEntry>, Continuation<? super Unit>, Object> {
            Object o;
            int p;
            /* synthetic */ Object q;
            final /* synthetic */ c r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0047c(c cVar, Continuation<? super C0047c> continuation) {
                super(2, continuation);
                this.r = cVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0047c c0047c = new C0047c(this.r, continuation);
                c0047c.q = obj;
                return c0047c;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0037  */
            /* JADX WARN: Code duplicated, block: B:13:0x004f A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004d -> B:14:0x0050). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.p
                    r2 = 1
                    if (r1 == 0) goto L20
                    if (r1 != r2) goto L18
                    java.lang.Object r1 = r10.o
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r3 = r10.q
                    hi0.c r3 = (p000hi0.c) r3
                    kotlin.ResultKt.throwOnFailure(r11)
                    r7 = r10
                    goto L50
                L18:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L20:
                    kotlin.ResultKt.throwOnFailure(r11)
                    java.lang.Object r11 = r10.q
                    java.util.List r11 = (java.util.List) r11
                    java.lang.Iterable r11 = (java.lang.Iterable) r11
                    hi0.c r1 = r10.r
                    java.util.Iterator r11 = r11.iterator()
                    r3 = r1
                    r1 = r11
                L31:
                    boolean r11 = r1.hasNext()
                    if (r11 == 0) goto L52
                    java.lang.Object r11 = r1.next()
                    r4 = r11
                    com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry r4 = (com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry) r4
                    r10.q = r3
                    r10.o = r1
                    r10.p = r2
                    r5 = 0
                    r6 = 0
                    r8 = 4
                    r9 = 0
                    r7 = r10
                    java.lang.Object r10 = gh0.b.a.a(r3, r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L50
                    return r0
                L50:
                    r10 = r7
                    goto L31
                L52:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: p000hi0.c.j.C0047c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(List<? extends ConversationEntry> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(UUID uuid, Function5<? super UUID, ? super Integer, ? super Long, ? super a, ? super Continuation<? super Result<? extends List<? extends ConversationEntry>>>, ? extends Object> function5, int i, c cVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.q = uuid;
            this.r = function5;
            this.s = i;
            this.t = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o0 c(c cVar, UUID uuid) {
            return k2.f(cVar.r().q(), uuid, 0L, false, 6, null);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.q, this.r, this.s, this.t, continuation);
            jVar.p = obj;
            return jVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.j jVar = (zm0.j) this.p;
                p0 p0VarA = q0.a(getContext());
                a aVar = new a(this.q, this.r, new C0047c(this.t, null));
                int i2 = this.s;
                final c cVar = this.t;
                final UUID uuid = this.q;
                zm0.i iVarH = zm0.k.h(zm0.k.n(d9.e.a(new g0(new h0(i2, i2 * 2, true, i2 * 3, 0, 0, 48, (DefaultConstructorMarker) null), (Object) null, aVar, new Function0() { // from class: hi0.d
                    public final Object invoke() {
                        return c.j.c(cVar, uuid);
                    }
                }, 2, (DefaultConstructorMarker) null).a(), p0VarA), this.t.conversationStore.e(this.q), this.t.conversationStore.j(this.q), new i0(null)), new C0046b(null));
                this.o = 1;
                if (zm0.k.x(jVar, iVarH, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(zm0.j<? super Result<d9.i0<ConversationEntry>>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: hi0.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0}, l = {89}, m = "save", n = {"result"}, s = {"L$0"}, v = 1)
    static final class C0048c extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        C0048c(Continuation<? super C0048c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return c.this.d(null, false, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$save$2", f = "InternalConversationEntryStore.kt", i = {3, 4}, l = {91, 97, 99, MyPlansEECDetailScreenFragment.MY_PLANS_ACTIVITY_DETAIL_REQUEST_CODE, 102}, m = "invokeSuspend", n = {"databaseEntry", "databaseEntry"}, s = {"L$0", "L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        Object o;
        int p;
        final /* synthetic */ ConversationEntry r;
        final /* synthetic */ boolean s;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ConversationEntry conversationEntry, boolean z, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(1, continuation);
            this.r = conversationEntry;
            this.s = z;
            this.t = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new d(this.r, this.s, this.t, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[PHI: r0
  0x00b6: PHI (r0v14 java.lang.Object) = (r0v10 java.lang.Object), (r0v20 java.lang.Object) binds: [B:30:0x00b3, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:35:0x00cf A[PHI: r0
  0x00cf: PHI (r0v16 rh0.d) = (r0v15 rh0.d), (r0v22 rh0.d) binds: [B:33:0x00cc, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x009b, code lost:
        
            if (r0 == r9) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00d9, code lost:
        
            if (r1.invoke(r14) == r9) goto L37;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objE;
            Object objT;
            DatabaseConversationEntry databaseConversationEntry;
            c cVar;
            String entryId;
            EntryPayload payload;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                gh0.d dVar = c.this.conversationStore;
                UUID conversationId = this.r.getConversationId();
                List listP = c.this.p(this.r);
                List listQ = c.this.q(this.r);
                this.p = 1;
                if (gh0.d.a.c(dVar, conversationId, listP, listQ, null, null, this, 24, null) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    objE = obj;
                    Boxing.boxInt(((Number) objE).intValue());
                    c cVar2 = c.this;
                    ConversationEntry conversationEntry = this.r;
                    boolean z = this.s;
                    this.p = 3;
                    objT = cVar2.t(conversationEntry, z, this);
                    if (objT != coroutine_suspended) {
                        databaseConversationEntry = (DatabaseConversationEntry) objT;
                        cVar = c.this;
                        entryId = databaseConversationEntry.getEntryId();
                        payload = this.r.getPayload();
                        this.o = databaseConversationEntry;
                        this.p = 4;
                        if (cVar.E(entryId, payload, this) != coroutine_suspended) {
                            Function1<Continuation<? super Unit>, Object> function1 = this.t;
                            this.o = databaseConversationEntry;
                            this.p = 5;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    objT = obj;
                    databaseConversationEntry = (DatabaseConversationEntry) objT;
                    cVar = c.this;
                    entryId = databaseConversationEntry.getEntryId();
                    payload = this.r.getPayload();
                    this.o = databaseConversationEntry;
                    this.p = 4;
                    if (cVar.E(entryId, payload, this) != coroutine_suspended) {
                        Function1<Continuation<? super Unit>, Object> function2 = this.t;
                        this.o = databaseConversationEntry;
                        this.p = 5;
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    databaseConversationEntry = (DatabaseConversationEntry) this.o;
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super Unit>, Object> function3 = this.t;
                    this.o = databaseConversationEntry;
                    this.p = 5;
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    databaseConversationEntry = (DatabaseConversationEntry) this.o;
                    ResultKt.throwOnFailure(obj);
                }
            }
            return databaseConversationEntry.getEntryId();
            ConversationEntry conversationEntry2 = this.r;
            CoreConversationEntry coreConversationEntry = conversationEntry2 instanceof CoreConversationEntry ? (CoreConversationEntry) conversationEntry2 : null;
            if (coreConversationEntry != null) {
                gh0.d dVar2 = c.this.conversationStore;
                UUID conversationId2 = ((CoreConversationEntry) conversationEntry2).getConversationId();
                this.p = 2;
                objE = gh0.d.a.e(dVar2, conversationId2, coreConversationEntry, null, this, 4, null);
            } else {
                c cVar3 = c.this;
                ConversationEntry conversationEntry3 = this.r;
                boolean z2 = this.s;
                this.p = 3;
                objT = cVar3.t(conversationEntry3, z2, this);
                if (objT != coroutine_suspended) {
                    databaseConversationEntry = (DatabaseConversationEntry) objT;
                    cVar = c.this;
                    entryId = databaseConversationEntry.getEntryId();
                    payload = this.r.getPayload();
                    this.o = databaseConversationEntry;
                    this.p = 4;
                    if (cVar.E(entryId, payload, this) != coroutine_suspended) {
                        Function1<Continuation<? super Unit>, Object> function4 = this.t;
                        this.o = databaseConversationEntry;
                        this.p = 5;
                    }
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(Continuation<? super String> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 0, 1}, l = {120, 132, 144}, m = "saveConversationEntry", n = {"result", "isDirty", "result"}, s = {"L$0", "Z$0", "L$0"}, v = 1)
    static final class e extends ContinuationImpl {
        Object o;
        Object p;
        boolean q;
        /* synthetic */ Object r;
        int t;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return c.this.t(null, false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 5, 5, 9, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_PROFILE_RENAME_FAILED, OTResponseCode.MULTI_PROFILE_PROFILE_RENAME_FAILED, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY, OTResponseCode.FETCH_API_FAILED, OTResponseCode.FETCH_API_FAILED, 19, 19, 20, 20, 20, 21, 21, 26, 26, 27}, l = {374, 375, 378, 389, 390, 396, 397, 400, 404, 412, 416, 418, 421, 423, 427, 431, 433, 435, 441, 445, 447, 451, 461, 487, 488, 490, 493, 494}, m = "saveRelated", n = {"entryId", "content", "items", "entryId", "items", "entryId", "destination$iv$iv", "itemWithInteractions", "entryId", "destination$iv$iv", "crossRef", "entryId", "destination$iv$iv", "entryId", "content", "experienceTypeResponse", "entryId", "content", "entryId", "content", "entryId", "destination$iv$iv", "it", "entryId", "destination$iv$iv", "entryId", "content", "entryId", "destination$iv$iv", "it", "entryId", "destination$iv$iv", "entryId", "content", "content"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1", "L$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        /* synthetic */ Object t;
        int v;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return c.this.G(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$saveRelated$17", f = "InternalConversationEntryStore.kt", i = {}, l = {462, 471, 478}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$17\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,602:1\n1563#2:603\n1634#2,3:604\n1563#2:607\n1634#2,3:608\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$17\n*L\n472#1:603\n472#1:604,3\n479#1:607\n479#1:608,3\n*E\n"})
    static final class g extends SuspendLambda implements Function1<Continuation<? super List<? extends Long>>, Object> {
        int o;
        final /* synthetic */ String q;
        final /* synthetic */ MessageFormat r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, MessageFormat messageFormat, Continuation<? super g> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = messageFormat;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new g(this.q, this.r, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x009f, code lost:
        
            if (r13 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00e4, code lost:
        
            if (r13 == r0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z zVarK = c.this.r().K();
                ai0.c cVar = new ai0.c(this.q, ((FormResponseFormat.ResultFormResponseFormat) this.r).getResult().getResultType(), null, null, 8, null);
                this.o = 1;
                if (zVarK.e(cVar, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return (List) obj;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (List) obj;
            }
            ResultKt.throwOnFailure(obj);
            FormResult result = ((FormResponseFormat.ResultFormResponseFormat) this.r).getResult();
            if (result instanceof FormResult.FormErrorResult) {
                oh0.f fVarE = c.this.r().E();
                List<FormError> errors = ((FormResult.FormErrorResult) result).getErrors();
                String str = this.q;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(errors, 10));
                Iterator<T> it = errors.iterator();
                while (it.hasNext()) {
                    arrayList.add(ai0.b.b((FormError) it.next(), str));
                }
                this.o = 2;
                obj = fVarE.f(arrayList, this);
            } else {
                if (!(result instanceof FormResult.FormRecordsResult)) {
                    throw new NoWhenBranchMatchedException();
                }
                u uVarJ = c.this.r().J();
                List<RecordResult> records = ((FormResult.FormRecordsResult) result).getRecords();
                String str2 = this.q;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(records, 10));
                Iterator<T> it2 = records.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(ai0.g.b((RecordResult) it2.next(), str2));
                }
                this.o = 3;
                obj = uVarJ.f(arrayList2, this);
            }
            return coroutine_suspended;
        }

        public final Object invoke(Continuation<? super List<Long>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 0, 1, 1, 2, 2, 3}, l = {506, 507, 508, 517, 518}, m = "saveRelated", n = {"input", "sectionId", "input", "sectionId", "input", "sectionId", "crossRef"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0", "L$0"}, v = 1)
    static final class h extends ContinuationImpl {
        long o;
        Object p;
        /* synthetic */ Object q;
        int s;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return c.this.u(0L, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {}, l = {295, 296, 297, 298, 299, 300, 301, 302, 303}, m = "saveRelated", n = {}, s = {}, v = 1)
    static final class i extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return c.this.E(null, null, this);
        }
    }

    /* JADX INFO: renamed from: hi0.c$j, reason: case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010!\n\u0002\u0010\t\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$saveRelated$22", f = "InternalConversationEntryStore.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4}, l = {534, 536, 537, 541, 544}, m = "invokeSuspend", n = {"unitIdList", "it", "unitIdList", "it", "unitId", "unitIdList", "it", "unitId", "unitIdList", "clientMenu", "unitId", "unitIdList", "unitId"}, s = {"L$0", "L$4", "L$0", "L$4", "J$0", "L$0", "L$4", "J$0", "L$0", "L$4", "J$0", "L$0", "J$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$22\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,602:1\n1869#2,2:603\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$22\n*L\n533#1:603,2\n*E\n"})
    static final class C0112j extends SuspendLambda implements Function1<Continuation<? super List<Long>>, Object> {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        long t;
        int u;
        final /* synthetic */ EntryPayload.ParticipantChangedPayload v;
        final /* synthetic */ c w;
        final /* synthetic */ String x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0112j(EntryPayload.ParticipantChangedPayload participantChangedPayload, c cVar, String str, Continuation<? super C0112j> continuation) {
            super(1, continuation);
            this.v = participantChangedPayload;
            this.w = cVar;
            this.x = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0112j(this.v, this.w, this.x, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:22:0x00f1 A[PHI: r2 r8 r9 r10 r11 r12
  0x00f1: PHI (r2v9 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry) = 
  (r2v12 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry)
  (r2v17 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry)
 binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r8v7 java.util.Iterator) = (r8v9 java.util.Iterator), (r8v14 java.util.Iterator) binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r9v2 java.lang.String) = (r9v3 java.lang.String), (r9v6 java.lang.String) binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r10v5 hi0.c) = (r10v7 hi0.c), (r10v12 hi0.c) binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r11v5 java.util.List) = (r11v7 java.util.List), (r11v12 java.util.List) binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r12v3 java.lang.Object) = (r12v9 java.lang.Object), (r12v12 java.lang.Object) binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:25:0x0121  */
        /* JADX WARN: Code duplicated, block: B:29:0x0156 A[PHI: r2 r8 r10 r11 r12 r13
  0x0156: PHI (r2v6 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry) = 
  (r2v8 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry)
  (r2v21 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry)
 binds: [B:27:0x0153, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0156: PHI (r8v5 long) = (r8v6 long), (r8v16 long) binds: [B:27:0x0153, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0156: PHI (r10v3 java.util.Iterator) = (r10v4 java.util.Iterator), (r10v16 java.util.Iterator) binds: [B:27:0x0153, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0156: PHI (r11v3 java.lang.String) = (r11v4 java.lang.String), (r11v16 java.lang.String) binds: [B:27:0x0153, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0156: PHI (r12v1 hi0.c) = (r12v2 hi0.c), (r12v16 hi0.c) binds: [B:27:0x0153, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0156: PHI (r13v1 java.util.List) = (r13v2 java.util.List), (r13v10 java.util.List) binds: [B:27:0x0153, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x015c  */
        /* JADX WARN: Code duplicated, block: B:34:0x017d A[PHI: r2 r8 r10 r11 r12 r13
  0x017d: PHI (r2v2 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantClientMenu) = 
  (r2v7 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantClientMenu)
  (r2v23 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantClientMenu)
 binds: [B:32:0x017a, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r8v4 long) = (r8v5 long), (r8v17 long) binds: [B:32:0x017a, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r10v2 java.util.Iterator) = (r10v3 java.util.Iterator), (r10v18 java.util.Iterator) binds: [B:32:0x017a, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r11v2 java.lang.String) = (r11v3 java.lang.String), (r11v18 java.lang.String) binds: [B:32:0x017a, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r12v0 hi0.c) = (r12v1 hi0.c), (r12v18 hi0.c) binds: [B:32:0x017a, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r13v0 java.util.List) = (r13v1 java.util.List), (r13v12 java.util.List) binds: [B:32:0x017a, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:38:0x01a7 A[PHI: r8 r10 r11 r12 r13
  0x01a7: PHI (r8v10 long) = (r8v5 long), (r8v12 long) binds: [B:30:0x015a, B:37:0x01a5] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r10v8 java.util.Iterator) = (r10v3 java.util.Iterator), (r10v10 java.util.Iterator) binds: [B:30:0x015a, B:37:0x01a5] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r11v8 java.lang.String) = (r11v3 java.lang.String), (r11v10 java.lang.String) binds: [B:30:0x015a, B:37:0x01a5] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r12v10 hi0.c) = (r12v1 hi0.c), (r12v11 hi0.c) binds: [B:30:0x015a, B:37:0x01a5] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r13v5 java.util.List) = (r13v1 java.util.List), (r13v6 java.util.List) binds: [B:30:0x015a, B:37:0x01a5] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x015a -> B:38:0x01a7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x01a2 -> B:37:0x01a5). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 438
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p000hi0.c.C0112j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super List<Long>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$saveRelated$24", f = "InternalConversationEntryStore.kt", i = {}, l = {558}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
        int o;
        final /* synthetic */ EntryPayload.ConversationUpdatedPayload q;
        final /* synthetic */ String r;

        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$saveRelated$24$1", f = "InternalConversationEntryStore.kt", i = {}, l = {560, 561, 562}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
            Object o;
            int p;
            final /* synthetic */ c q;
            final /* synthetic */ EntryPayload.ConversationUpdatedPayload r;
            final /* synthetic */ String s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, EntryPayload.ConversationUpdatedPayload conversationUpdatedPayload, String str, Continuation<? super a> continuation) {
                super(1, continuation);
                this.q = cVar;
                this.r = conversationUpdatedPayload;
                this.s = str;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.q, this.r, this.s, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x008a A[RETURN] */
            public final Object invokeSuspend(Object obj) {
                q4 q4VarU;
                List<DatabaseConversationUpdateOperation> listA;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.p;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    u5 u5VarR = this.q.r().R();
                    DatabaseParticipant databaseParticipantC = rh0.p.c(this.r.getUpdatedBy(), null, 1, null);
                    this.p = 1;
                    if (u5VarR.b(databaseParticipantC, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj2 = this.o;
                        ResultKt.throwOnFailure(obj);
                        return obj2;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                c cVar = this.q;
                EntryPayload.ConversationUpdatedPayload conversationUpdatedPayload = this.r;
                String str = this.s;
                ((Number) obj).longValue();
                q4VarU = cVar.r().u();
                listA = th0.b.a(conversationUpdatedPayload.getUpdates(), str);
                this.o = obj;
                this.p = 3;
                if (q4VarU.f(listA, this) != coroutine_suspended) {
                    return coroutine_suspended;
                }
                return obj;
                l4 l4VarT = this.q.r().t();
                DatabaseConversationUpdated databaseConversationUpdatedA = th0.d.a(this.r, this.s);
                this.p = 2;
                obj = l4VarT.e(databaseConversationUpdatedA, this);
                if (obj != coroutine_suspended) {
                    c cVar2 = this.q;
                    EntryPayload.ConversationUpdatedPayload conversationUpdatedPayload2 = this.r;
                    String str2 = this.s;
                    ((Number) obj).longValue();
                    q4VarU = cVar2.r().u();
                    listA = th0.b.a(conversationUpdatedPayload2.getUpdates(), str2);
                    this.o = obj;
                    this.p = 3;
                    if (q4VarU.f(listA, this) != coroutine_suspended) {
                        return obj;
                    }
                }
                return coroutine_suspended;
            }

            public final Object invoke(Continuation<? super Long> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(EntryPayload.ConversationUpdatedPayload conversationUpdatedPayload, String str, Continuation<? super k> continuation) {
            super(1, continuation);
            this.q = conversationUpdatedPayload;
            this.r = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new k(this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CoreDatabase coreDatabaseR = c.this.r();
            a aVar = new a(c.this, this.q, this.r, null);
            this.o = 1;
            Object objE = androidx.room.g0.e(coreDatabaseR, aVar, this);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        }

        public final Object invoke(Continuation<? super Long> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$saveRelated$26$1", f = "InternalConversationEntryStore.kt", i = {0, 1, 1, 2, 2}, l = {573, 574, 576, 579}, m = "invokeSuspend", n = {"citation", "citation", "id", "citedDetails", "id"}, s = {"L$3", "L$3", "J$0", "L$3", "J$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$26$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,602:1\n1869#2,2:603\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$26$1\n*L\n572#1:603,2\n*E\n"})
    static final class l extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object o;
        Object p;
        Object q;
        Object r;
        long s;
        int t;
        final /* synthetic */ CitationContent u;
        final /* synthetic */ c v;
        final /* synthetic */ String w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(CitationContent citationContent, c cVar, String str, Continuation<? super l> continuation) {
            super(1, continuation);
            this.u = citationContent;
            this.v = cVar;
            this.w = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new l(this.u, this.v, this.w, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x008b  */
        /* JADX WARN: Code duplicated, block: B:20:0x00af  */
        /* JADX WARN: Code duplicated, block: B:24:0x00de A[PHI: r1 r6 r8 r9 r10
  0x00de: PHI (r1v7 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.Citation) = 
  (r1v10 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.Citation)
  (r1v18 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.Citation)
 binds: [B:22:0x00db, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r6v4 long) = (r6v6 long), (r6v11 long) binds: [B:22:0x00db, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r8v1 java.util.Iterator) = (r8v2 java.util.Iterator), (r8v11 java.util.Iterator) binds: [B:22:0x00db, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r9v1 java.lang.String) = (r9v2 java.lang.String), (r9v8 java.lang.String) binds: [B:22:0x00db, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r10v1 hi0.c) = (r10v2 hi0.c), (r10v6 hi0.c) binds: [B:22:0x00db, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:29:0x0103 A[PHI: r1 r6 r8 r9 r10
  0x0103: PHI (r1v2 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails) = 
  (r1v8 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails)
  (r1v20 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails)
 binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r6v1 long) = (r6v4 long), (r6v12 long) binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r8v0 java.util.Iterator) = (r8v1 java.util.Iterator), (r8v13 java.util.Iterator) binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r9v0 java.lang.String) = (r9v1 java.lang.String), (r9v10 java.lang.String) binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r10v0 hi0.c) = (r10v1 hi0.c), (r10v8 hi0.c) binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x0107  */
        /* JADX WARN: Code duplicated, block: B:34:0x012b  */
        /* JADX WARN: Code duplicated, block: B:36:0x0134  */
        /* JADX WARN: Code duplicated, block: B:38:0x013a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x012b -> B:35:0x012e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x013a -> B:15:0x0085). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 322
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: hi0.c.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 0}, l = {332, 334}, m = "saveRelated", n = {"entryId", "message"}, s = {"L$0", "L$1"}, v = 1)
    static final class m extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return c.this.y(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 0}, l = {342, 344}, m = "saveRelated", n = {"entryId", "message"}, s = {"L$0", "L$1"}, v = 1)
    static final class n extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return c.this.x(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 1}, l = {354, 361}, m = "saveRelated", n = {"it", "it"}, s = {"L$0", "L$0"}, v = 1)
    static final class o extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return c.this.v(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$updateStatus$3", f = "InternalConversationEntryStore.kt", i = {}, l = {287, 288}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$updateStatus$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,602:1\n1#2:603\n*E\n"})
    static final class p extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        Object o;
        int p;
        final /* synthetic */ String r;
        final /* synthetic */ ConversationEntryStatus s;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(String str, ConversationEntryStatus conversationEntryStatus, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super p> continuation) {
            super(1, continuation);
            this.r = str;
            this.s = conversationEntryStatus;
            this.t = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new p(this.r, this.s, this.t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                k2 k2VarQ = c.this.r().q();
                String str = this.r;
                ConversationEntryStatus conversationEntryStatus = this.s;
                this.p = 1;
                obj = k2VarQ.i(str, conversationEntryStatus, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.o;
                ResultKt.throwOnFailure(obj);
                return obj2;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super Unit>, Object> function1 = this.t;
            ((Number) obj).intValue();
            this.o = obj;
            this.p = 2;
            return function1.invoke(this) == coroutine_suspended ? coroutine_suspended : obj;
        }

        public final Object invoke(Continuation<? super Integer> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ c(Context context, gh0.d dVar, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, dVar, function2);
    }

    private final Object A(String str, EntryPayload.RoutingResultPayload routingResultPayload, Continuation<? super Unit> continuation) {
        Object objE = r().U().e(th0.m.a(routingResultPayload, str), continuation);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    private final Object B(String str, EntryPayload.RoutingWorkResultPayload routingWorkResultPayload, Continuation<? super Unit> continuation) {
        Object objE = r().V().e(th0.o.a(routingWorkResultPayload, str), continuation);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    private final Object C(String str, EntryPayload.SessionStatusChangedPayload sessionStatusChangedPayload, Continuation<? super Long> continuation) {
        return r().X().e(q.a(sessionStatusChangedPayload, str), continuation);
    }

    private final Object D(String str, EntryPayload.UnknownEntryPayload unknownEntryPayload, Continuation<? super Unit> continuation) {
        Object objE = r().b0().e(s.a(unknownEntryPayload, str), continuation);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r7 == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (y(r5, (com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload.MessageUpdatedPayload) r6, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        if (x(r5, (com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload.MessagePayload) r6, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00aa, code lost:
    
        if (A(r5, (com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload.RoutingResultPayload) r6, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c2, code lost:
    
        if (B(r5, (com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload.RoutingWorkResultPayload) r6, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d9, code lost:
    
        if (r7 == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ec, code lost:
    
        if (D(r5, (com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload.UnknownEntryPayload) r6, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0104, code lost:
    
        if (v((com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload.StreamingTokenPayload) r6, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011c, code lost:
    
        if (r7 == r1) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(String str, EntryPayload entryPayload, Continuation<? super List<? extends Object>> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.q = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objW = iVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (iVar.q) {
            case 0:
                ResultKt.throwOnFailure(objW);
                if (!(entryPayload instanceof EntryPayload.SessionStatusChangedPayload)) {
                    if (entryPayload instanceof EntryPayload.MessageUpdatedPayload) {
                        iVar.q = 2;
                    } else if (entryPayload instanceof EntryPayload.MessagePayload) {
                        iVar.q = 3;
                    } else if (entryPayload instanceof EntryPayload.RoutingResultPayload) {
                        iVar.q = 4;
                    } else if (entryPayload instanceof EntryPayload.RoutingWorkResultPayload) {
                        iVar.q = 5;
                    } else if (entryPayload instanceof EntryPayload.ParticipantChangedPayload) {
                        iVar.q = 6;
                        objW = z(str, (EntryPayload.ParticipantChangedPayload) entryPayload, iVar);
                    } else if (entryPayload instanceof EntryPayload.UnknownEntryPayload) {
                        iVar.q = 7;
                    } else if (entryPayload instanceof EntryPayload.StreamingTokenPayload) {
                        iVar.q = 8;
                    } else {
                        if (!(entryPayload instanceof EntryPayload.ConversationUpdatedPayload)) {
                            return CollectionsKt.emptyList();
                        }
                        iVar.q = 9;
                        objW = w(str, (EntryPayload.ConversationUpdatedPayload) entryPayload, iVar);
                    }
                    break;
                } else {
                    iVar.q = 1;
                    objW = C(str, (EntryPayload.SessionStatusChangedPayload) entryPayload, iVar);
                    break;
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(objW);
                return CollectionsKt.listOf(objW);
            case 2:
                ResultKt.throwOnFailure(objW);
                return CollectionsKt.listOf(Unit.INSTANCE);
            case 3:
                ResultKt.throwOnFailure(objW);
                return CollectionsKt.listOf(Unit.INSTANCE);
            case 4:
                ResultKt.throwOnFailure(objW);
                return CollectionsKt.listOf(Unit.INSTANCE);
            case 5:
                ResultKt.throwOnFailure(objW);
                return CollectionsKt.listOf(Unit.INSTANCE);
            case 6:
                ResultKt.throwOnFailure(objW);
                return (List) objW;
            case 7:
                ResultKt.throwOnFailure(objW);
                return CollectionsKt.listOf(Unit.INSTANCE);
            case 8:
                ResultKt.throwOnFailure(objW);
                return CollectionsKt.listOf(Unit.INSTANCE);
            case 9:
                ResultKt.throwOnFailure(objW);
                return CollectionsKt.listOf(objW);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final Object F(String str, CitationContent citationContent, Continuation<? super Unit> continuation) {
        if (citationContent == null) {
            return null;
        }
        Object objE = androidx.room.g0.e(r(), new l(citationContent, this, str, null), continuation);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x020c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0233  */
    /* JADX WARN: Code duplicated, block: B:60:0x025c A[LOOP:1: B:58:0x0256->B:60:0x025c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:68:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x052c -> B:160:0x052f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:192:0x0629 -> B:193:0x062c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:194:0x062e -> B:195:0x0633). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x02c4 -> B:69:0x02c6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object G(java.lang.String r19, com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 1902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000hi0.c.G(java.lang.String, com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<Modality> p(ConversationEntry conversationEntry) throws NoWhenBranchMatchedException {
        EntryPayload payload = conversationEntry.getPayload();
        List<Modality> activeModalities = null;
        if (payload instanceof EntryPayload.ConversationUpdatedPayload) {
            ConversationUpdateOperation conversationUpdateOperation = (ConversationUpdateOperation) CollectionsKt.lastOrNull(((EntryPayload.ConversationUpdatedPayload) payload).getUpdates());
            if (conversationUpdateOperation != null) {
                if (!(conversationUpdateOperation instanceof ConversationUpdateOperation.ModalityUpdate)) {
                    throw new NoWhenBranchMatchedException();
                }
                activeModalities = ((ConversationUpdateOperation.ModalityUpdate) conversationUpdateOperation).getActiveModalities();
            }
        } else if (payload instanceof EntryPayload.ParticipantChangedPayload) {
            activeModalities = ((EntryPayload.ParticipantChangedPayload) payload).getActiveModalities();
        }
        return activeModalities == null ? CollectionsKt.emptyList() : activeModalities;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CoreParticipant> q(ConversationEntry conversationEntry) {
        Collection collectionEmptyList;
        List<ParticipantChangedEntry> entries;
        Participant sender = conversationEntry.getSender();
        Intrinsics.checkNotNull(sender, "null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.participant.CoreParticipant");
        CoreParticipant coreParticipantCopy$default = CoreParticipant.copy$default((CoreParticipant) sender, null, false, null, null, null, conversationEntry.getSenderDisplayName(), null, 95, null);
        EntryPayload payload = conversationEntry.getPayload();
        EntryPayload.ParticipantChangedPayload participantChangedPayload = payload instanceof EntryPayload.ParticipantChangedPayload ? (EntryPayload.ParticipantChangedPayload) payload : null;
        if (participantChangedPayload == null || (entries = participantChangedPayload.getEntries()) == null) {
            collectionEmptyList = CollectionsKt.emptyList();
        } else {
            List<ParticipantChangedEntry> list = entries;
            collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ParticipantChangedEntry participantChangedEntry : list) {
                collectionEmptyList.add(CoreParticipant.copy$default(participantChangedEntry.getParticipant(), null, false, null, null, null, participantChangedEntry.getDisplayName(), null, 95, null));
            }
        }
        return CollectionsKt.plus(CollectionsKt.listOf(coreParticipantCopy$default), collectionEmptyList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        if (r12 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(ConversationEntry conversationEntry, boolean z, Continuation<? super DatabaseConversationEntry> continuation) {
        e eVar;
        DatabaseConversationEntry databaseConversationEntryC;
        ConversationEntry conversationEntry2;
        DatabaseConversationEntry databaseConversationEntry;
        ph0.f fVarR;
        DatabaseConversationEntryParticipantCrossRef databaseConversationEntryParticipantCrossRef;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.t = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objD = eVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.t;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            EntryPayload payload = conversationEntry.getPayload();
            if (payload instanceof EntryPayload.MessageUpdatedPayload) {
                k2 k2VarQ = r().q();
                String id = ((EntryPayload.MessageUpdatedPayload) payload).getUpdatedMessage().getId();
                eVar.o = conversationEntry;
                eVar.q = z;
                eVar.t = 1;
                objD = k2VarQ.d(id, eVar);
            } else if ((payload instanceof EntryPayload.StreamingTokenPayload) && ((EntryPayload.StreamingTokenPayload) payload).getStreamingToken().getTokenType() == StreamingTokenType.MessageStreamingToken) {
                DatabaseConversationEntry databaseConversationEntryC2 = rh0.e.c(conversationEntry, z);
                this.logger.log(Level.INFO, "Inserting base entry: " + databaseConversationEntryC2.getEntryType());
                k2 k2VarQ2 = r().q();
                eVar.o = conversationEntry;
                eVar.p = databaseConversationEntryC2;
                eVar.t = 2;
                if (k2VarQ2.b(databaseConversationEntryC2, eVar) != coroutine_suspended) {
                    conversationEntry2 = conversationEntry;
                    databaseConversationEntry = databaseConversationEntryC2;
                    databaseConversationEntryC = databaseConversationEntry;
                    conversationEntry = conversationEntry2;
                    fVarR = r().r();
                    databaseConversationEntryParticipantCrossRef = new DatabaseConversationEntryParticipantCrossRef(databaseConversationEntryC.getEntryId(), conversationEntry.getSender().getSubject());
                    eVar.o = databaseConversationEntryC;
                    eVar.p = null;
                    eVar.t = 3;
                    if (fVarR.e(databaseConversationEntryParticipantCrossRef, eVar) == coroutine_suspended) {
                        return databaseConversationEntryC;
                    }
                }
            } else {
                databaseConversationEntryC = rh0.e.c(conversationEntry, z);
                this.logger.log(Level.INFO, "Saving base entry: " + databaseConversationEntryC.getEntryType());
                r().q().g(databaseConversationEntryC);
                fVarR = r().r();
                databaseConversationEntryParticipantCrossRef = new DatabaseConversationEntryParticipantCrossRef(databaseConversationEntryC.getEntryId(), conversationEntry.getSender().getSubject());
                eVar.o = databaseConversationEntryC;
                eVar.p = null;
                eVar.t = 3;
                if (fVarR.e(databaseConversationEntryParticipantCrossRef, eVar) == coroutine_suspended) {
                    return databaseConversationEntryC;
                }
            }
        } else if (i3 == 1) {
            z = eVar.q;
            conversationEntry = (ConversationEntry) eVar.o;
            ResultKt.throwOnFailure(objD);
            DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) objD;
            if (databaseConversationEntryWithRelated == null || (databaseConversationEntryC = databaseConversationEntryWithRelated.getConversationEntry()) == null) {
                databaseConversationEntryC = rh0.e.c(conversationEntry, z);
            }
            this.logger.log(Level.INFO, "Updating message payload: " + databaseConversationEntryC.getEntryType());
            fVarR = r().r();
            databaseConversationEntryParticipantCrossRef = new DatabaseConversationEntryParticipantCrossRef(databaseConversationEntryC.getEntryId(), conversationEntry.getSender().getSubject());
            eVar.o = databaseConversationEntryC;
            eVar.p = null;
            eVar.t = 3;
            if (fVarR.e(databaseConversationEntryParticipantCrossRef, eVar) == coroutine_suspended) {
                return databaseConversationEntryC;
            }
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                DatabaseConversationEntry databaseConversationEntry2 = (DatabaseConversationEntry) eVar.o;
                ResultKt.throwOnFailure(objD);
                return databaseConversationEntry2;
            }
            databaseConversationEntry = (DatabaseConversationEntry) eVar.p;
            conversationEntry2 = (ConversationEntry) eVar.o;
            ResultKt.throwOnFailure(objD);
            databaseConversationEntryC = databaseConversationEntry;
            conversationEntry = conversationEntry2;
            fVarR = r().r();
            databaseConversationEntryParticipantCrossRef = new DatabaseConversationEntryParticipantCrossRef(databaseConversationEntryC.getEntryId(), conversationEntry.getSender().getSubject());
            eVar.o = databaseConversationEntryC;
            eVar.p = null;
            eVar.t = 3;
            if (fVarR.e(databaseConversationEntryParticipantCrossRef, eVar) == coroutine_suspended) {
                return databaseConversationEntryC;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        if (r3 == r6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00af, code lost:
    
        if (r3 == r6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cf, code lost:
    
        if (r3 == r6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0128, code lost:
    
        if (r3 == r6) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(long j2, Input input, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        h hVar;
        c cVar;
        List<OptionItem.TypedOptionItem.TitleOptionItem> optionItems;
        DatabaseFormOptionItemCrossRef databaseFormOptionItemCrossRef;
        long j3 = j2;
        Input input2 = input;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.s = i2 - Integer.MIN_VALUE;
                cVar = this;
            } else {
                cVar = this;
                hVar = cVar.new h(continuation);
            }
        } else {
            cVar = this;
            hVar = cVar.new h(continuation);
        }
        Object objE = hVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.s;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            zh0.d dVarA = zh0.e.a(input2, j3);
            if (dVarA instanceof zh0.d.DatabaseSelectInput) {
                e0 e0VarW = cVar.r().W();
                hVar.p = input2;
                hVar.o = j3;
                hVar.s = 1;
                objE = e0VarW.e(dVarA, hVar);
            } else if (dVarA instanceof zh0.d.a) {
                oh0.a aVarV = cVar.r().v();
                hVar.p = input2;
                hVar.o = j3;
                hVar.s = 2;
                objE = aVarV.e(dVarA, hVar);
            } else {
                if (!(dVarA instanceof zh0.d.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                oh0.o0 o0VarA0 = cVar.r().a0();
                hVar.p = input2;
                hVar.o = j3;
                hVar.s = 3;
                objE = o0VarA0.e(dVarA, hVar);
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            j3 = hVar.o;
            input2 = (Input) hVar.p;
            ResultKt.throwOnFailure(objE);
            ((Number) objE).longValue();
        } else if (i3 == 2) {
            j3 = hVar.o;
            input2 = (Input) hVar.p;
            ResultKt.throwOnFailure(objE);
            ((Number) objE).longValue();
        } else if (i3 == 3) {
            j3 = hVar.o;
            input2 = (Input) hVar.p;
            ResultKt.throwOnFailure(objE);
            ((Number) objE).longValue();
        } else if (i3 == 4) {
            databaseFormOptionItemCrossRef = (DatabaseFormOptionItemCrossRef) hVar.p;
            ResultKt.throwOnFailure(objE);
            ph0.u uVarH = cVar.r().H();
            hVar.p = null;
            hVar.s = 5;
            objE = uVarH.e(databaseFormOptionItemCrossRef, hVar);
        } else {
            if (i3 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objE);
        }
        Boxing.boxLong(((Number) objE).longValue());
        return Unit.INSTANCE;
        long j4 = j3;
        if (input2 instanceof Input.SelectInput) {
            optionItems = ((Input.SelectInput) input2).getOptionItems();
        } else {
            optionItems = input2 instanceof Input.OptionPickerInput ? ((Input.OptionPickerInput) input2).getOptionItems() : null;
        }
        if (optionItems != null) {
            DatabaseFormOptionItemCrossRef databaseFormOptionItemCrossRef2 = new DatabaseFormOptionItemCrossRef(j4, null, 2, null);
            kh0.p pVarQ = cVar.r().Q();
            List<DatabaseOptionItem> listA = vh0.j.a(optionItems, databaseFormOptionItemCrossRef2.getParentId(), FormFormat.FormFormatType.Inputs);
            hVar.p = databaseFormOptionItemCrossRef2;
            hVar.s = 4;
            if (pVarQ.f(listA, hVar) != coroutine_suspended) {
                databaseFormOptionItemCrossRef = databaseFormOptionItemCrossRef2;
                ph0.u uVarH2 = cVar.r().H();
                hVar.p = null;
                hVar.s = 5;
                objE = uVarH2.e(databaseFormOptionItemCrossRef, hVar);
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r9 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b3, code lost:
    
        if (r9 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(EntryPayload.StreamingTokenPayload streamingTokenPayload, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        o oVar;
        ci0.a aVarA;
        ci0.a aVarA2;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i2 = oVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.r = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        } else {
            oVar = new o(continuation);
        }
        Object objE = oVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            StreamingToken streamingToken = streamingTokenPayload.getStreamingToken();
            if (streamingToken instanceof StreamingToken.MessageStreamingToken) {
                if (!(((StreamingToken.MessageStreamingToken) streamingToken).getToken() instanceof StreamingTokenMessageFormat.StreamingTextFormat)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVarA2 = ci0.b.a(streamingToken);
                u6 u6VarZ = r().Z();
                oVar.o = aVarA2;
                oVar.r = 1;
                objE = u6VarZ.e(aVarA2, oVar);
            } else {
                if (!(streamingToken instanceof StreamingToken.StreamingTokenValidation)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVarA = ci0.b.a(streamingToken);
                u6 u6VarZ2 = r().Z();
                oVar.o = aVarA;
                oVar.r = 2;
                objE = u6VarZ2.e(aVarA, oVar);
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            aVarA2 = (ci0.a) oVar.o;
            ResultKt.throwOnFailure(objE);
            long jLongValue = ((Number) objE).longValue();
            this.logger.log(Level.INFO, "Saved streaming token [" + jLongValue + "]: " + aVarA2);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVarA = (ci0.a) oVar.o;
            ResultKt.throwOnFailure(objE);
            long jLongValue2 = ((Number) objE).longValue();
            this.logger.log(Level.INFO, "Saved streaming token [" + jLongValue2 + "]: " + aVarA);
        }
        return Unit.INSTANCE;
    }

    private final Object w(String str, EntryPayload.ConversationUpdatedPayload conversationUpdatedPayload, Continuation<? super Long> continuation) {
        return androidx.room.g0.e(r(), new k(conversationUpdatedPayload, str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
    
        if (G(r10, r11, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(String str, EntryPayload.MessagePayload messagePayload, Continuation<? super Unit> continuation) {
        n nVar;
        if (continuation instanceof n) {
            nVar = (n) continuation;
            int i2 = nVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nVar.s = i2 - Integer.MIN_VALUE;
            } else {
                nVar = new n(continuation);
            }
        } else {
            nVar = new n(continuation);
        }
        Object objE = nVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = nVar.s;
        if (i3 != 0) {
            if (i3 == 1) {
                messagePayload = (EntryPayload.MessagePayload) nVar.p;
                str = (String) nVar.o;
                ResultKt.throwOnFailure(objE);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objE);
        g5 g5VarN = r().N();
        uh0.c cVarA = uh0.d.a(messagePayload, str);
        nVar.o = str;
        nVar.p = messagePayload;
        nVar.s = 1;
        objE = g5VarN.e(cVarA, nVar);
        if (objE != coroutine_suspended) {
        }
        return coroutine_suspended;
        long jLongValue = ((Number) objE).longValue();
        this.logger.log(Level.INFO, "Saved message (" + str + "): " + jLongValue);
        MessageFormat content = messagePayload.getContent();
        nVar.o = objE;
        nVar.p = null;
        nVar.s = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
    
        if (G(r10, r11, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(String str, EntryPayload.MessageUpdatedPayload messageUpdatedPayload, Continuation<? super Unit> continuation) {
        m mVar;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i2 = mVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mVar.s = i2 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        } else {
            mVar = new m(continuation);
        }
        Object objE = mVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = mVar.s;
        if (i3 != 0) {
            if (i3 == 1) {
                messageUpdatedPayload = (EntryPayload.MessageUpdatedPayload) mVar.p;
                str = (String) mVar.o;
                ResultKt.throwOnFailure(objE);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objE);
        g5 g5VarN = r().N();
        uh0.c cVarB = uh0.d.b(messageUpdatedPayload, str);
        mVar.o = str;
        mVar.p = messageUpdatedPayload;
        mVar.s = 1;
        objE = g5VarN.e(cVarB, mVar);
        if (objE != coroutine_suspended) {
        }
        return coroutine_suspended;
        long jLongValue = ((Number) objE).longValue();
        this.logger.log(Level.INFO, "Saved message (" + str + "): " + jLongValue);
        MessageFormat content = messageUpdatedPayload.getUpdatedMessage().getContent();
        mVar.o = objE;
        mVar.p = null;
        mVar.s = 2;
    }

    private final Object z(String str, EntryPayload.ParticipantChangedPayload participantChangedPayload, Continuation<? super List<Long>> continuation) {
        return androidx.room.g0.e(r(), new C0112j(participantChangedPayload, this, str, null), continuation);
    }

    @Override // gh0.b
    @Nullable
    public Object a(@NotNull String str, @NotNull ConversationEntryStatus conversationEntryStatus, @NotNull Continuation<? super Integer> continuation) {
        return r().q().i(str, conversationEntryStatus, continuation);
    }

    @Override // gh0.b
    @Nullable
    public Object b(@NotNull String str, @NotNull ConversationEntryStatus conversationEntryStatus, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation) {
        return androidx.room.g0.e(r(), new p(str, conversationEntryStatus, function1, null), continuation);
    }

    @Override // gh0.b
    @Nullable
    public Object c(@NotNull String str, @Nullable String str2, @Nullable Integer num, @NotNull Continuation<? super Integer> continuation) {
        return r().q().h(str, str2, num, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gh0.b
    @Nullable
    public Object d(@NotNull ConversationEntry conversationEntry, boolean z, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super String> continuation) {
        C0048c c0048c;
        c cVar;
        Exception exc;
        if (continuation instanceof C0048c) {
            c0048c = (C0048c) continuation;
            int i2 = c0048c.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0048c.r = i2 - Integer.MIN_VALUE;
            } else {
                c0048c = new C0048c(continuation);
            }
        } else {
            c0048c = new C0048c(continuation);
        }
        Object objE = c0048c.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0048c.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            try {
                CoreDatabase coreDatabaseR = r();
                cVar = this;
                try {
                    d dVar = cVar.new d(conversationEntry, z, function1, null);
                    c0048c.o = conversationEntry;
                    c0048c.r = 1;
                    objE = androidx.room.g0.e(coreDatabaseR, dVar, c0048c);
                    if (objE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    conversationEntry = conversationEntry;
                    return (String) objE;
                } catch (Exception e2) {
                    exc = e2;
                    conversationEntry = conversationEntry;
                }
            } catch (Exception e3) {
                e = e3;
                cVar = this;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationEntry = (ConversationEntry) c0048c.o;
            try {
                ResultKt.throwOnFailure(objE);
                cVar = this;
                try {
                    return (String) objE;
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Exception e5) {
                exc = e5;
                cVar = this;
            }
        }
        exc = e;
        cVar.logger.log(Level.WARNING, "Failed to save entry", (Throwable) exc);
        return conversationEntry.getEntryId();
    }

    @Override // gh0.b
    @NotNull
    public zm0.i<Result<i0<ConversationEntry>>> e(int pageSize, @NotNull UUID conversationId, @NotNull Function5<? super UUID, ? super Integer, ? super Long, ? super a, ? super Continuation<? super Result<? extends List<? extends ConversationEntry>>>, ? extends Object> getConversationEntries) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(getConversationEntries, "getConversationEntries");
        return zm0.k.K(new j(conversationId, getConversationEntries, pageSize, this, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final CoreDatabase r() {
        return (CoreDatabase) CoreDatabase.INSTANCE.j(this.context);
    }

    @NotNull
    public Function2<TemplatedWebView, Continuation<? super TemplatedWebView>, Object> s() {
        return this.onSaveTemplatedWebView;
    }

    private c(Context context, gh0.d dVar, Function2<? super TemplatedWebView, ? super Continuation<? super TemplatedWebView>, ? extends Object> function2) {
        this.context = context;
        this.conversationStore = dVar;
        this.onSaveTemplatedWebView = function2;
        Logger logger = Logger.getLogger("CERepositoryDao");
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
        this.logger = logger;
    }
}
