package p001yi0;

import ai0.f5;
import ai0.j2;
import ai0.k4;
import ai0.p4;
import ai0.s5;
import ai0.s6;
import android.content.Context;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.database.room.CoreDatabase;
import com.salesforce.android.smi.network.api.rest.QueryDirection;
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
import fi0.a;
import fi0.e0;
import fi0.u;
import fi0.z;
import ii0.DatabaseConversationEntry;
import ii0.DatabaseConversationEntryWithRelated;
import ii0.DatabaseParticipant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import ji0.DatabaseConversationEntryParticipantCrossRef;
import ji0.DatabaseFormOptionItemCrossRef;
import ki0.DatabaseConversationUpdateOperation;
import ki0.DatabaseConversationUpdated;
import ki0.q;
import ki0.s;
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
import mi0.DatabaseOptionItem;
import w8.g0;
import w8.h0;
import w8.i0;
import w8.l0;
import w8.o0;
import xh0.b;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 c2\u00020\u0001:\u0001kB=\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b\u001f\u0010 J \u0010#\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020!H\u0082@¢\u0006\u0004\b#\u0010$J \u0010&\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020%H\u0082@¢\u0006\u0004\b&\u0010'J \u0010)\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020(H\u0082@¢\u0006\u0004\b)\u0010*J \u0010-\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020+H\u0082@¢\u0006\u0004\b-\u0010.J \u00100\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020/H\u0082@¢\u0006\u0004\b0\u00101J\u0018\u00104\u001a\u00020\"2\u0006\u00103\u001a\u000202H\u0082@¢\u0006\u0004\b4\u00105J \u00108\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00107\u001a\u000206H\u0082@¢\u0006\u0004\b8\u00109J \u0010>\u001a\u00020\"2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0082@¢\u0006\u0004\b>\u0010?J \u0010B\u001a\u00020:2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010A\u001a\u00020@H\u0082@¢\u0006\u0004\bB\u0010CJ&\u0010F\u001a\b\u0012\u0004\u0012\u00020:0\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020DH\u0082@¢\u0006\u0004\bF\u0010GJ \u0010J\u001a\u00020:2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020HH\u0082@¢\u0006\u0004\bJ\u0010KJ$\u0010N\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010M\u001a\u0004\u0018\u00010LH\u0082@¢\u0006\u0004\bN\u0010OJ>\u0010R\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u001c\u0010Q\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0PH\u0096@¢\u0006\u0004\bR\u0010SJ±\u0001\u0010c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0b0_0a2\u0006\u0010U\u001a\u00020T2\u0006\u0010W\u001a\u00020V2~\u0010`\u001az\b\u0001\u0012\u0013\u0012\u00110V¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b(W\u0012\u0013\u0012\u00110T¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b([\u0012\u0015\u0012\u0013\u0018\u00010:¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b(\\\u0012\u0013\u0012\u00110]¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b(^\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150_0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0XH\u0016¢\u0006\u0004\bc\u0010dJ,\u0010g\u001a\u00020T2\u0006\u0010e\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010\u001b2\b\u0010f\u001a\u0004\u0018\u00010TH\u0096@¢\u0006\u0004\bg\u0010hJ \u0010k\u001a\u00020T2\u0006\u0010e\u001a\u00020\u001b2\u0006\u0010j\u001a\u00020iH\u0096@¢\u0006\u0004\bk\u0010lJ>\u0010m\u001a\u00020T2\u0006\u0010e\u001a\u00020\u001b2\u0006\u0010j\u001a\u00020i2\u001c\u0010Q\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0PH\u0096@¢\u0006\u0004\bm\u0010nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010oR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010pR>\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bg\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u0017\u0010z\u001a\u00020v8\u0006¢\u0006\f\n\u0004\bR\u0010w\u001a\u0004\bx\u0010yR\u0011\u0010~\u001a\u00020{8F¢\u0006\u0006\u001a\u0004\b|\u0010}¨\u0006\u007f"}, d2 = {"Lyi0/c;", "Lxh0/b;", "Landroid/content/Context;", "context", "Lxh0/d;", "conversationStore", "Lkotlin/Function2;", "Lcom/salesforce/android/smi/network/data/domain/webview/TemplatedWebView;", "Lkotlin/coroutines/Continuation;", "", "onSaveTemplatedWebView", "<init>", "(Landroid/content/Context;Lxh0/d;Lkotlin/jvm/functions/Function2;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "result", "", "isDirty", "Lii0/d;", "t", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "conversationEntry", "", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "q", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Ljava/util/List;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "p", "", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "entryPayload", "E", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingResultPayload;", "", "A", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingResultPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingWorkResultPayload;", "B", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingWorkResultPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$UnknownEntryPayload;", "D", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$UnknownEntryPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessageUpdatedPayload;", "message", "y", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessageUpdatedPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;", "x", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload;", "payload", "v", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "content", "G", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sectionId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "input", "u", "(JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionStatusChangedPayload;", "sessionStatusChangedPayload", "C", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionStatusChangedPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ParticipantChangedPayload;", "participantChanged", "z", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ParticipantChangedPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ConversationUpdatedPayload;", "conversationUpdated", "w", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ConversationUpdatedPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "citationContent", "F", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "transactionBlock", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageSize", "Ljava/util/UUID;", "conversationId", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "limit", "timestamp", "Lcom/salesforce/android/smi/network/api/rest/QueryDirection;", "comparison", "Lcom/salesforce/android/smi/common/api/Result;", "getConversationEntries", "Lln0/i;", "Lw8/i0;", "e", "(ILjava/util/UUID;Lkotlin/jvm/functions/Function5;)Lln0/i;", "id", "code", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "a", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lxh0/d;", "Lkotlin/jvm/functions/Function2;", "s", "()Lkotlin/jvm/functions/Function2;", "setOnSaveTemplatedWebView", "(Lkotlin/jvm/functions/Function2;)V", "Ljava/util/logging/Logger;", "Ljava/util/logging/Logger;", "getLogger", "()Ljava/util/logging/Logger;", "logger", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "r", "()Lcom/salesforce/android/smi/database/room/CoreDatabase;", "coreDatabase", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,602:1\n1563#2:603\n1634#2,3:604\n1563#2:607\n1634#2,3:608\n1563#2:616\n1634#2,2:617\n1563#2:619\n1634#2,3:620\n1636#2:623\n1563#2:624\n1634#2,3:625\n1563#2:628\n1634#2,3:629\n1563#2:632\n1634#2,2:633\n1563#2:635\n1634#2,3:636\n1636#2:639\n49#3:611\n51#3:615\n46#4:612\n51#4:614\n105#5:613\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore\n*L\n153#1:603\n153#1:604,3\n187#1:607\n187#1:608,3\n377#1:616\n377#1:617,2\n380#1:619\n380#1:620,3\n377#1:623\n405#1:624\n405#1:625,3\n432#1:628\n432#1:629,3\n446#1:632\n446#1:633,2\n452#1:635\n452#1:636,3\n446#1:639\n197#1:611\n197#1:615\n197#1:612\n197#1:614\n197#1:613\n*E\n"})
public final class c implements b {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final xh0.d conversationStore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Function2<? super TemplatedWebView, ? super Continuation<? super TemplatedWebView>, ? extends Object> onSaveTemplatedWebView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: yi0.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062$\b\u0002\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lyi0/c$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lxh0/d;", "conversationStore", "Lkotlin/Function2;", "Lcom/salesforce/android/smi/network/data/domain/webview/TemplatedWebView;", "Lkotlin/coroutines/Continuation;", "onSaveTemplatedWebView", "Lyi0/c;", "a", "(Landroid/content/Context;Lxh0/d;Lkotlin/jvm/functions/Function2;)Lyi0/c;", "", "TAG", "Ljava/lang/String;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: yi0.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/network/data/domain/webview/TemplatedWebView;", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$Companion$create$1", f = "InternalConversationEntryStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0052a extends SuspendLambda implements Function2<TemplatedWebView, Continuation<? super TemplatedWebView>, Object> {
            int j;
            /* synthetic */ Object k;

            C0052a(Continuation<? super C0052a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(TemplatedWebView templatedWebView, Continuation<? super TemplatedWebView> continuation) {
                return create(templatedWebView, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0052a c0052a = new C0052a(continuation);
                c0052a.k = obj;
                return c0052a;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (TemplatedWebView) this.k;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c b(Companion companion, Context context, xh0.d dVar, Function2 function2, int i, Object obj) {
            if ((i & 4) != 0) {
                function2 = new C0052a(null);
            }
            return companion.a(context, dVar, function2);
        }

        public final c a(Context context, xh0.d conversationStore, Function2<? super TemplatedWebView, ? super Continuation<? super TemplatedWebView>, ? extends Object> onSaveTemplatedWebView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conversationStore, "conversationStore");
            Intrinsics.checkNotNullParameter(onSaveTemplatedWebView, "onSaveTemplatedWebView");
            return new c(context, conversationStore, onSaveTemplatedWebView, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: yi0.c$b, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lln0/j;", "Lcom/salesforce/android/smi/common/api/Result;", "Lw8/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1", f = "InternalConversationEntryStore.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$readRemotePagedList$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 PagerFactory.kt\ncom/salesforce/android/smi/database/util/PagerFactoryKt\n*L\n1#1,602:1\n375#2:603\n19#3,2:604\n16#3,3:606\n15#3,16:609\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$readRemotePagedList$1\n*L\n240#1:603\n246#1:604,2\n246#1:606,3\n246#1:609,16\n*E\n"})
    static final class j extends SuspendLambda implements Function2<ln0.j<? super Result<? extends w8.i0<ConversationEntry>>>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ UUID l;
        final /* synthetic */ Function5<UUID, Integer, Long, QueryDirection, Continuation<? super Result<? extends List<? extends ConversationEntry>>>, Object> m;
        final /* synthetic */ int n;
        final /* synthetic */ c o;

        /* JADX INFO: renamed from: yi0.c$b$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00000\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lw8/i0;", "Lii0/f;", "pagingData", "", "outboundWaterMark", "inboundWaterMark", "Lcom/salesforce/android/smi/common/api/Result$Success;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "<anonymous>", "(Lw8/i0;JJ)Lcom/salesforce/android/smi/common/api/Result$Success;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1$combinedFlow$1", f = "InternalConversationEntryStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class i0 extends SuspendLambda implements Function4<w8.i0<DatabaseConversationEntryWithRelated>, Long, Long, Continuation<? super Result.Success<? extends w8.i0<ConversationEntry>>>, Object> {
            int j;
            /* synthetic */ Object k;
            /* synthetic */ Object l;
            /* synthetic */ Object m;

            /* JADX INFO: renamed from: yi0.c$b$a$a */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lii0/f;", "dbEntry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "<anonymous>", "(Lii0/f;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1$combinedFlow$1$1", f = "InternalConversationEntryStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class a extends SuspendLambda implements Function2<DatabaseConversationEntryWithRelated, Continuation<? super ConversationEntry>, Object> {
                int j;
                /* synthetic */ Object k;
                final /* synthetic */ Long l;
                final /* synthetic */ Long m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(Long l, Long l2, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.l = l;
                    this.m = l2;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated, Continuation<? super ConversationEntry> continuation) {
                    return create(databaseConversationEntryWithRelated, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    a aVar = new a(this.l, this.m, continuation);
                    aVar.k = obj;
                    return aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.j != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return ii0.g.d((DatabaseConversationEntryWithRelated) this.k, this.l, this.m);
                }
            }

            i0(Continuation<? super i0> continuation) {
                super(4, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w8.i0<DatabaseConversationEntryWithRelated> i0Var, Long l, Long l2, Continuation<? super Result.Success<w8.i0<ConversationEntry>>> continuation) {
                i0 i0Var2 = new i0(continuation);
                i0Var2.k = i0Var;
                i0Var2.l = l;
                i0Var2.m = l2;
                return i0Var2.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Result.Success(l0.c((w8.i0) this.k, new a((Long) this.l, (Long) this.m, null)));
            }
        }

        /* JADX INFO: renamed from: yi0.c$b$b, reason: from Kotlin metadata and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lln0/j;", "Lcom/salesforce/android/smi/common/api/Result$Success;", "Lw8/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "", "throwable", "", "<anonymous>", "(Lln0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1$combinedFlow$2", f = "InternalConversationEntryStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0053b extends SuspendLambda implements Function3<ln0.j<? super Result.Success<? extends w8.i0<ConversationEntry>>>, Throwable, Continuation<? super Unit>, Object> {
            int j;
            /* synthetic */ Object k;

            C0053b(Continuation<? super C0053b> continuation) {
                super(3, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ln0.j<? super Result.Success<w8.i0<ConversationEntry>>> jVar, Throwable th, Continuation<? super Unit> continuation) {
                C0053b c0053b = new C0053b(continuation);
                c0053b.k = th;
                return c0053b.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.k;
                new Result.Error(new Exception(th.getMessage(), th));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: yi0.c$b$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "entries", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$readRemotePagedList$1$remoteMediator$1", f = "InternalConversationEntryStore.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$readRemotePagedList$1$remoteMediator$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,602:1\n1869#2,2:603\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$readRemotePagedList$1$remoteMediator$1\n*L\n243#1:603,2\n*E\n"})
        static final class C0054c extends SuspendLambda implements Function2<List<? extends ConversationEntry>, Continuation<? super Unit>, Object> {
            Object j;
            int k;
            /* synthetic */ Object l;
            final /* synthetic */ c m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0054c(c cVar, Continuation<? super C0054c> continuation) {
                super(2, continuation);
                this.m = cVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0054c c0054c = new C0054c(this.m, continuation);
                c0054c.l = obj;
                return c0054c;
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
                    int r1 = r10.k
                    r2 = 1
                    if (r1 == 0) goto L20
                    if (r1 != r2) goto L18
                    java.lang.Object r1 = r10.j
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r3 = r10.l
                    yi0.c r3 = (p001yi0.c) r3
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
                    java.lang.Object r11 = r10.l
                    java.util.List r11 = (java.util.List) r11
                    java.lang.Iterable r11 = (java.lang.Iterable) r11
                    yi0.c r1 = r10.m
                    java.util.Iterator r11 = r11.iterator()
                    r3 = r1
                    r1 = r11
                L31:
                    boolean r11 = r1.hasNext()
                    if (r11 == 0) goto L52
                    java.lang.Object r11 = r1.next()
                    r4 = r11
                    com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry r4 = (com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry) r4
                    r10.l = r3
                    r10.j = r1
                    r10.k = r2
                    r5 = 0
                    r6 = 0
                    r8 = 4
                    r9 = 0
                    r7 = r10
                    java.lang.Object r10 = xh0.b.a.a(r3, r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L50
                    return r0
                L50:
                    r10 = r7
                    goto L31
                L52:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: p001yi0.c.j.C0054c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(List<? extends ConversationEntry> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(UUID uuid, Function5<? super UUID, ? super Integer, ? super Long, ? super QueryDirection, ? super Continuation<? super Result<? extends List<? extends ConversationEntry>>>, ? extends Object> function5, int i, c cVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.l = uuid;
            this.m = function5;
            this.n = i;
            this.o = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o0 c(c cVar, UUID uuid) {
            return j2.f(cVar.r().p(), uuid, 0L, false, 6, null);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.l, this.m, this.n, this.o, continuation);
            jVar.k = obj;
            return jVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.j jVar = (ln0.j) this.k;
                p0 p0VarA = q0.a(getContext());
                a aVar = new a(this.l, this.m, new C0054c(this.o, null));
                int i2 = this.n;
                final c cVar = this.o;
                final UUID uuid = this.l;
                ln0.i iVarH = ln0.k.h(ln0.k.n(w8.e.a(new g0(new h0(i2, i2 * 2, true, i2 * 3, 0, 0, 48, (DefaultConstructorMarker) null), (Object) null, aVar, new Function0() { // from class: yi0.d
                    public final Object invoke() {
                        return c.j.c(cVar, uuid);
                    }
                }, 2, (DefaultConstructorMarker) null).a(), p0VarA), this.o.conversationStore.e(this.l), this.o.conversationStore.j(this.l), new i0(null)), new C0053b(null));
                this.j = 1;
                if (ln0.k.x(jVar, iVarH, this) == coroutine_suspended) {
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

        public final Object invoke(ln0.j<? super Result<w8.i0<ConversationEntry>>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: yi0.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0}, l = {89}, m = "save", n = {"result"}, s = {"L$0"}, v = 1)
    static final class C0055c extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        C0055c(Continuation<? super C0055c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return c.this.d(null, false, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$save$2", f = "InternalConversationEntryStore.kt", i = {3, 4}, l = {91, 97, 99, 100, 102}, m = "invokeSuspend", n = {"databaseEntry", "databaseEntry"}, s = {"L$0", "L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        Object j;
        int k;
        final /* synthetic */ ConversationEntry m;
        final /* synthetic */ boolean n;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ConversationEntry conversationEntry, boolean z, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(1, continuation);
            this.m = conversationEntry;
            this.n = z;
            this.o = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new d(this.m, this.n, this.o, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[PHI: r0
  0x00b6: PHI (r0v14 java.lang.Object) = (r0v10 java.lang.Object), (r0v20 java.lang.Object) binds: [B:30:0x00b3, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:35:0x00cf A[PHI: r0
  0x00cf: PHI (r0v16 ii0.d) = (r0v15 ii0.d), (r0v22 ii0.d) binds: [B:33:0x00cc, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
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
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                xh0.d dVar = c.this.conversationStore;
                UUID conversationId = this.m.getConversationId();
                List listP = c.this.p(this.m);
                List listQ = c.this.q(this.m);
                this.k = 1;
                if (xh0.d.a.c(dVar, conversationId, listP, listQ, null, null, this, 24, null) != coroutine_suspended) {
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
                    ConversationEntry conversationEntry = this.m;
                    boolean z = this.n;
                    this.k = 3;
                    objT = cVar2.t(conversationEntry, z, this);
                    if (objT != coroutine_suspended) {
                        databaseConversationEntry = (DatabaseConversationEntry) objT;
                        cVar = c.this;
                        entryId = databaseConversationEntry.getEntryId();
                        payload = this.m.getPayload();
                        this.j = databaseConversationEntry;
                        this.k = 4;
                        if (cVar.E(entryId, payload, this) != coroutine_suspended) {
                            Function1<Continuation<? super Unit>, Object> function1 = this.o;
                            this.j = databaseConversationEntry;
                            this.k = 5;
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
                    payload = this.m.getPayload();
                    this.j = databaseConversationEntry;
                    this.k = 4;
                    if (cVar.E(entryId, payload, this) != coroutine_suspended) {
                        Function1<Continuation<? super Unit>, Object> function2 = this.o;
                        this.j = databaseConversationEntry;
                        this.k = 5;
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    databaseConversationEntry = (DatabaseConversationEntry) this.j;
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super Unit>, Object> function3 = this.o;
                    this.j = databaseConversationEntry;
                    this.k = 5;
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    databaseConversationEntry = (DatabaseConversationEntry) this.j;
                    ResultKt.throwOnFailure(obj);
                }
            }
            return databaseConversationEntry.getEntryId();
            ConversationEntry conversationEntry2 = this.m;
            CoreConversationEntry coreConversationEntry = conversationEntry2 instanceof CoreConversationEntry ? (CoreConversationEntry) conversationEntry2 : null;
            if (coreConversationEntry != null) {
                xh0.d dVar2 = c.this.conversationStore;
                UUID conversationId2 = ((CoreConversationEntry) conversationEntry2).getConversationId();
                this.k = 2;
                objE = xh0.d.a.e(dVar2, conversationId2, coreConversationEntry, null, this, 4, null);
            } else {
                c cVar3 = c.this;
                ConversationEntry conversationEntry3 = this.m;
                boolean z2 = this.n;
                this.k = 3;
                objT = cVar3.t(conversationEntry3, z2, this);
                if (objT != coroutine_suspended) {
                    databaseConversationEntry = (DatabaseConversationEntry) objT;
                    cVar = c.this;
                    entryId = databaseConversationEntry.getEntryId();
                    payload = this.m.getPayload();
                    this.j = databaseConversationEntry;
                    this.k = 4;
                    if (cVar.E(entryId, payload, this) != coroutine_suspended) {
                        Function1<Continuation<? super Unit>, Object> function4 = this.o;
                        this.j = databaseConversationEntry;
                        this.k = 5;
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
        Object j;
        Object k;
        boolean l;
        /* synthetic */ Object m;
        int o;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return c.this.t(null, false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 5, 5, 9, 12, 12, 15, 15, 16, 16, 16, 17, 17, 19, 19, 20, 20, 20, 21, 21, 26, 26, 27}, l = {374, 375, 378, 389, 390, 396, 397, 400, 404, 412, 416, 418, 421, 423, 427, 431, 433, 435, 441, 445, 447, 451, 461, 487, 488, 490, 493, 494}, m = "saveRelated", n = {"entryId", "content", "items", "entryId", "items", "entryId", "destination$iv$iv", "itemWithInteractions", "entryId", "destination$iv$iv", "crossRef", "entryId", "destination$iv$iv", "entryId", "content", "experienceTypeResponse", "entryId", "content", "entryId", "content", "entryId", "destination$iv$iv", "it", "entryId", "destination$iv$iv", "entryId", "content", "entryId", "destination$iv$iv", "it", "entryId", "destination$iv$iv", "entryId", "content", "content"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1", "L$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        /* synthetic */ Object o;
        int q;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return c.this.G(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$saveRelated$17", f = "InternalConversationEntryStore.kt", i = {}, l = {462, 471, 478}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$17\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,602:1\n1563#2:603\n1634#2,3:604\n1563#2:607\n1634#2,3:608\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$17\n*L\n472#1:603\n472#1:604,3\n479#1:607\n479#1:608,3\n*E\n"})
    static final class g extends SuspendLambda implements Function1<Continuation<? super List<? extends Long>>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ MessageFormat m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, MessageFormat messageFormat, Continuation<? super g> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = messageFormat;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new g(this.l, this.m, continuation);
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
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z zVarJ = c.this.r().J();
                ri0.c cVar = new ri0.c(this.l, ((FormResponseFormat.ResultFormResponseFormat) this.m).getResult().getResultType(), null, null, 8, null);
                this.j = 1;
                if (zVarJ.e(cVar, this) != coroutine_suspended) {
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
            FormResult result = ((FormResponseFormat.ResultFormResponseFormat) this.m).getResult();
            if (result instanceof FormResult.FormErrorResult) {
                fi0.f fVarD = c.this.r().D();
                List<FormError> errors = ((FormResult.FormErrorResult) result).getErrors();
                String str = this.l;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(errors, 10));
                Iterator<T> it = errors.iterator();
                while (it.hasNext()) {
                    arrayList.add(ri0.b.b((FormError) it.next(), str));
                }
                this.j = 2;
                obj = fVarD.f(arrayList, this);
            } else {
                if (!(result instanceof FormResult.FormRecordsResult)) {
                    throw new NoWhenBranchMatchedException();
                }
                u uVarI = c.this.r().I();
                List<RecordResult> records = ((FormResult.FormRecordsResult) result).getRecords();
                String str2 = this.l;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(records, 10));
                Iterator<T> it2 = records.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(ri0.g.b((RecordResult) it2.next(), str2));
                }
                this.j = 3;
                obj = uVarI.f(arrayList2, this);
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
        long j;
        Object k;
        /* synthetic */ Object l;
        int n;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return c.this.u(0L, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {}, l = {295, 296, 297, 298, 299, 300, 301, 302, 303}, m = "saveRelated", n = {}, s = {}, v = 1)
    static final class i extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return c.this.E(null, null, this);
        }
    }

    /* JADX INFO: renamed from: yi0.c$j, reason: case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010!\n\u0002\u0010\t\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$saveRelated$22", f = "InternalConversationEntryStore.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4}, l = {534, 536, 537, 541, 544}, m = "invokeSuspend", n = {"unitIdList", "it", "unitIdList", "it", "unitId", "unitIdList", "it", "unitId", "unitIdList", "clientMenu", "unitId", "unitIdList", "unitId"}, s = {"L$0", "L$4", "L$0", "L$4", "J$0", "L$0", "L$4", "J$0", "L$0", "L$4", "J$0", "L$0", "J$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$22\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,602:1\n1869#2,2:603\n*S KotlinDebug\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$saveRelated$22\n*L\n533#1:603,2\n*E\n"})
    static final class C0064j extends SuspendLambda implements Function1<Continuation<? super List<Long>>, Object> {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        long o;
        int p;
        final /* synthetic */ EntryPayload.ParticipantChangedPayload q;
        final /* synthetic */ c r;
        final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0064j(EntryPayload.ParticipantChangedPayload participantChangedPayload, c cVar, String str, Continuation<? super C0064j> continuation) {
            super(1, continuation);
            this.q = participantChangedPayload;
            this.r = cVar;
            this.s = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0064j(this.q, this.r, this.s, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:22:0x00f1 A[PHI: r2 r8 r9 r10 r11 r12
  0x00f1: PHI (r2v9 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry) = 
  (r2v12 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry)
  (r2v17 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry)
 binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r8v7 java.util.Iterator) = (r8v9 java.util.Iterator), (r8v14 java.util.Iterator) binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r9v2 java.lang.String) = (r9v3 java.lang.String), (r9v6 java.lang.String) binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r10v5 yi0.c) = (r10v7 yi0.c), (r10v12 yi0.c) binds: [B:20:0x00ed, B:15:0x008f] A[DONT_GENERATE, DONT_INLINE]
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
  0x0156: PHI (r12v1 yi0.c) = (r12v2 yi0.c), (r12v16 yi0.c) binds: [B:27:0x0153, B:13:0x0059] A[DONT_GENERATE, DONT_INLINE]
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
  0x017d: PHI (r12v0 yi0.c) = (r12v1 yi0.c), (r12v18 yi0.c) binds: [B:32:0x017a, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r13v0 java.util.List) = (r13v1 java.util.List), (r13v12 java.util.List) binds: [B:32:0x017a, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:38:0x01a7 A[PHI: r8 r10 r11 r12 r13
  0x01a7: PHI (r8v10 long) = (r8v5 long), (r8v12 long) binds: [B:30:0x015a, B:37:0x01a5] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r10v8 java.util.Iterator) = (r10v3 java.util.Iterator), (r10v10 java.util.Iterator) binds: [B:30:0x015a, B:37:0x01a5] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r11v8 java.lang.String) = (r11v3 java.lang.String), (r11v10 java.lang.String) binds: [B:30:0x015a, B:37:0x01a5] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r12v10 yi0.c) = (r12v1 yi0.c), (r12v11 yi0.c) binds: [B:30:0x015a, B:37:0x01a5] A[DONT_GENERATE, DONT_INLINE]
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
            throw new UnsupportedOperationException("Method not decompiled: p001yi0.c.C0064j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super List<Long>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$saveRelated$24", f = "InternalConversationEntryStore.kt", i = {}, l = {558}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
        int j;
        final /* synthetic */ EntryPayload.ConversationUpdatedPayload l;
        final /* synthetic */ String m;

        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$saveRelated$24$1", f = "InternalConversationEntryStore.kt", i = {}, l = {560, 561, 562}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
            Object j;
            int k;
            final /* synthetic */ c l;
            final /* synthetic */ EntryPayload.ConversationUpdatedPayload m;
            final /* synthetic */ String n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, EntryPayload.ConversationUpdatedPayload conversationUpdatedPayload, String str, Continuation<? super a> continuation) {
                super(1, continuation);
                this.l = cVar;
                this.m = conversationUpdatedPayload;
                this.n = str;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.l, this.m, this.n, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x008a A[RETURN] */
            public final Object invokeSuspend(Object obj) {
                p4 p4VarT;
                List<DatabaseConversationUpdateOperation> listA;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.k;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    s5 s5VarQ = this.l.r().Q();
                    DatabaseParticipant databaseParticipantC = ii0.p.c(this.m.getUpdatedBy(), null, 1, null);
                    this.k = 1;
                    if (s5VarQ.b(databaseParticipantC, this) != coroutine_suspended) {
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
                        Object obj2 = this.j;
                        ResultKt.throwOnFailure(obj);
                        return obj2;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                c cVar = this.l;
                EntryPayload.ConversationUpdatedPayload conversationUpdatedPayload = this.m;
                String str = this.n;
                ((Number) obj).longValue();
                p4VarT = cVar.r().t();
                listA = ki0.b.a(conversationUpdatedPayload.getUpdates(), str);
                this.j = obj;
                this.k = 3;
                if (p4VarT.f(listA, this) != coroutine_suspended) {
                    return coroutine_suspended;
                }
                return obj;
                k4 k4VarS = this.l.r().s();
                DatabaseConversationUpdated databaseConversationUpdatedA = ki0.d.a(this.m, this.n);
                this.k = 2;
                obj = k4VarS.e(databaseConversationUpdatedA, this);
                if (obj != coroutine_suspended) {
                    c cVar2 = this.l;
                    EntryPayload.ConversationUpdatedPayload conversationUpdatedPayload2 = this.m;
                    String str2 = this.n;
                    ((Number) obj).longValue();
                    p4VarT = cVar2.r().t();
                    listA = ki0.b.a(conversationUpdatedPayload2.getUpdates(), str2);
                    this.j = obj;
                    this.k = 3;
                    if (p4VarT.f(listA, this) != coroutine_suspended) {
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
            this.l = conversationUpdatedPayload;
            this.m = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new k(this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CoreDatabase coreDatabaseR = c.this.r();
            a aVar = new a(c.this, this.l, this.m, null);
            this.j = 1;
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
        Object j;
        Object k;
        Object l;
        Object m;
        long n;
        int o;
        final /* synthetic */ CitationContent p;
        final /* synthetic */ c q;
        final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(CitationContent citationContent, c cVar, String str, Continuation<? super l> continuation) {
            super(1, continuation);
            this.p = citationContent;
            this.q = cVar;
            this.r = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new l(this.p, this.q, this.r, continuation);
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
  0x00de: PHI (r10v1 yi0.c) = (r10v2 yi0.c), (r10v6 yi0.c) binds: [B:22:0x00db, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:29:0x0103 A[PHI: r1 r6 r8 r9 r10
  0x0103: PHI (r1v2 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails) = 
  (r1v8 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails)
  (r1v20 com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails)
 binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r6v1 long) = (r6v4 long), (r6v12 long) binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r8v0 java.util.Iterator) = (r8v1 java.util.Iterator), (r8v13 java.util.Iterator) binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r9v0 java.lang.String) = (r9v1 java.lang.String), (r9v10 java.lang.String) binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r10v0 yi0.c) = (r10v1 yi0.c), (r10v8 yi0.c) binds: [B:27:0x0100, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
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
            throw new UnsupportedOperationException("Method not decompiled: yi0.c.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 0}, l = {332, 334}, m = "saveRelated", n = {"entryId", "message"}, s = {"L$0", "L$1"}, v = 1)
    static final class m extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int n;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return c.this.y(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 0}, l = {342, 344}, m = "saveRelated", n = {"entryId", "message"}, s = {"L$0", "L$1"}, v = 1)
    static final class n extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int n;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return c.this.x(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore", f = "InternalConversationEntryStore.kt", i = {0, 1}, l = {354, 361}, m = "saveRelated", n = {"it", "it"}, s = {"L$0", "L$0"}, v = 1)
    static final class o extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return c.this.v(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalConversationEntryStore$updateStatus$3", f = "InternalConversationEntryStore.kt", i = {}, l = {287, 288}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalConversationEntryStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationEntryStore.kt\ncom/salesforce/android/smi/database/storage/InternalConversationEntryStore$updateStatus$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,602:1\n1#2:603\n*E\n"})
    static final class p extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        Object j;
        int k;
        final /* synthetic */ String m;
        final /* synthetic */ ConversationEntryStatus n;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(String str, ConversationEntryStatus conversationEntryStatus, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super p> continuation) {
            super(1, continuation);
            this.m = str;
            this.n = conversationEntryStatus;
            this.o = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new p(this.m, this.n, this.o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j2 j2VarP = c.this.r().p();
                String str = this.m;
                ConversationEntryStatus conversationEntryStatus = this.n;
                this.k = 1;
                obj = j2VarP.i(str, conversationEntryStatus, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.j;
                ResultKt.throwOnFailure(obj);
                return obj2;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super Unit>, Object> function1 = this.o;
            ((Number) obj).intValue();
            this.j = obj;
            this.k = 2;
            return function1.invoke(this) == coroutine_suspended ? coroutine_suspended : obj;
        }

        public final Object invoke(Continuation<? super Integer> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ c(Context context, xh0.d dVar, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, dVar, function2);
    }

    private final Object A(String str, EntryPayload.RoutingResultPayload routingResultPayload, Continuation<? super Unit> continuation) {
        Object objE = r().T().e(ki0.m.a(routingResultPayload, str), continuation);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    private final Object B(String str, EntryPayload.RoutingWorkResultPayload routingWorkResultPayload, Continuation<? super Unit> continuation) {
        Object objE = r().U().e(ki0.o.a(routingWorkResultPayload, str), continuation);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    private final Object C(String str, EntryPayload.SessionStatusChangedPayload sessionStatusChangedPayload, Continuation<? super Long> continuation) {
        return r().W().e(q.a(sessionStatusChangedPayload, str), continuation);
    }

    private final Object D(String str, EntryPayload.UnknownEntryPayload unknownEntryPayload, Continuation<? super Unit> continuation) {
        Object objE = r().a0().e(s.a(unknownEntryPayload, str), continuation);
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
            int i2 = iVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.l = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objW = iVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (iVar.l) {
            case 0:
                ResultKt.throwOnFailure(objW);
                if (!(entryPayload instanceof EntryPayload.SessionStatusChangedPayload)) {
                    if (entryPayload instanceof EntryPayload.MessageUpdatedPayload) {
                        iVar.l = 2;
                    } else if (entryPayload instanceof EntryPayload.MessagePayload) {
                        iVar.l = 3;
                    } else if (entryPayload instanceof EntryPayload.RoutingResultPayload) {
                        iVar.l = 4;
                    } else if (entryPayload instanceof EntryPayload.RoutingWorkResultPayload) {
                        iVar.l = 5;
                    } else if (entryPayload instanceof EntryPayload.ParticipantChangedPayload) {
                        iVar.l = 6;
                        objW = z(str, (EntryPayload.ParticipantChangedPayload) entryPayload, iVar);
                    } else if (entryPayload instanceof EntryPayload.UnknownEntryPayload) {
                        iVar.l = 7;
                    } else if (entryPayload instanceof EntryPayload.StreamingTokenPayload) {
                        iVar.l = 8;
                    } else {
                        if (!(entryPayload instanceof EntryPayload.ConversationUpdatedPayload)) {
                            return CollectionsKt.emptyList();
                        }
                        iVar.l = 9;
                        objW = w(str, (EntryPayload.ConversationUpdatedPayload) entryPayload, iVar);
                    }
                    break;
                } else {
                    iVar.l = 1;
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
        throw new UnsupportedOperationException("Method not decompiled: p001yi0.c.G(java.lang.String, com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat, kotlin.coroutines.Continuation):java.lang.Object");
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
        gi0.f fVarQ;
        DatabaseConversationEntryParticipantCrossRef databaseConversationEntryParticipantCrossRef;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.o = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objD = eVar.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.o;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            EntryPayload payload = conversationEntry.getPayload();
            if (payload instanceof EntryPayload.MessageUpdatedPayload) {
                j2 j2VarP = r().p();
                String id = ((EntryPayload.MessageUpdatedPayload) payload).getUpdatedMessage().getId();
                eVar.j = conversationEntry;
                eVar.l = z;
                eVar.o = 1;
                objD = j2VarP.d(id, eVar);
            } else if ((payload instanceof EntryPayload.StreamingTokenPayload) && ((EntryPayload.StreamingTokenPayload) payload).getStreamingToken().getTokenType() == StreamingTokenType.MessageStreamingToken) {
                DatabaseConversationEntry databaseConversationEntryC2 = ii0.e.c(conversationEntry, z);
                this.logger.log(Level.INFO, "Inserting base entry: " + databaseConversationEntryC2.getEntryType());
                j2 j2VarP2 = r().p();
                eVar.j = conversationEntry;
                eVar.k = databaseConversationEntryC2;
                eVar.o = 2;
                if (j2VarP2.b(databaseConversationEntryC2, eVar) != coroutine_suspended) {
                    conversationEntry2 = conversationEntry;
                    databaseConversationEntry = databaseConversationEntryC2;
                    databaseConversationEntryC = databaseConversationEntry;
                    conversationEntry = conversationEntry2;
                    fVarQ = r().q();
                    databaseConversationEntryParticipantCrossRef = new DatabaseConversationEntryParticipantCrossRef(databaseConversationEntryC.getEntryId(), conversationEntry.getSender().getSubject());
                    eVar.j = databaseConversationEntryC;
                    eVar.k = null;
                    eVar.o = 3;
                    if (fVarQ.e(databaseConversationEntryParticipantCrossRef, eVar) == coroutine_suspended) {
                        return databaseConversationEntryC;
                    }
                }
            } else {
                databaseConversationEntryC = ii0.e.c(conversationEntry, z);
                this.logger.log(Level.INFO, "Saving base entry: " + databaseConversationEntryC.getEntryType());
                r().p().g(databaseConversationEntryC);
                fVarQ = r().q();
                databaseConversationEntryParticipantCrossRef = new DatabaseConversationEntryParticipantCrossRef(databaseConversationEntryC.getEntryId(), conversationEntry.getSender().getSubject());
                eVar.j = databaseConversationEntryC;
                eVar.k = null;
                eVar.o = 3;
                if (fVarQ.e(databaseConversationEntryParticipantCrossRef, eVar) == coroutine_suspended) {
                    return databaseConversationEntryC;
                }
            }
        } else if (i3 == 1) {
            z = eVar.l;
            conversationEntry = (ConversationEntry) eVar.j;
            ResultKt.throwOnFailure(objD);
            DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) objD;
            if (databaseConversationEntryWithRelated == null || (databaseConversationEntryC = databaseConversationEntryWithRelated.getConversationEntry()) == null) {
                databaseConversationEntryC = ii0.e.c(conversationEntry, z);
            }
            this.logger.log(Level.INFO, "Updating message payload: " + databaseConversationEntryC.getEntryType());
            fVarQ = r().q();
            databaseConversationEntryParticipantCrossRef = new DatabaseConversationEntryParticipantCrossRef(databaseConversationEntryC.getEntryId(), conversationEntry.getSender().getSubject());
            eVar.j = databaseConversationEntryC;
            eVar.k = null;
            eVar.o = 3;
            if (fVarQ.e(databaseConversationEntryParticipantCrossRef, eVar) == coroutine_suspended) {
                return databaseConversationEntryC;
            }
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                DatabaseConversationEntry databaseConversationEntry2 = (DatabaseConversationEntry) eVar.j;
                ResultKt.throwOnFailure(objD);
                return databaseConversationEntry2;
            }
            databaseConversationEntry = (DatabaseConversationEntry) eVar.k;
            conversationEntry2 = (ConversationEntry) eVar.j;
            ResultKt.throwOnFailure(objD);
            databaseConversationEntryC = databaseConversationEntry;
            conversationEntry = conversationEntry2;
            fVarQ = r().q();
            databaseConversationEntryParticipantCrossRef = new DatabaseConversationEntryParticipantCrossRef(databaseConversationEntryC.getEntryId(), conversationEntry.getSender().getSubject());
            eVar.j = databaseConversationEntryC;
            eVar.k = null;
            eVar.o = 3;
            if (fVarQ.e(databaseConversationEntryParticipantCrossRef, eVar) == coroutine_suspended) {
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
            int i2 = hVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.n = i2 - Integer.MIN_VALUE;
                cVar = this;
            } else {
                cVar = this;
                hVar = cVar.new h(continuation);
            }
        } else {
            cVar = this;
            hVar = cVar.new h(continuation);
        }
        Object objE = hVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.n;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            qi0.d dVarA = qi0.e.a(input2, j3);
            if (dVarA instanceof qi0.d.DatabaseSelectInput) {
                e0 e0VarV = cVar.r().V();
                hVar.k = input2;
                hVar.j = j3;
                hVar.n = 1;
                objE = e0VarV.e(dVarA, hVar);
            } else if (dVarA instanceof qi0.d.a) {
                a aVarU = cVar.r().u();
                hVar.k = input2;
                hVar.j = j3;
                hVar.n = 2;
                objE = aVarU.e(dVarA, hVar);
            } else {
                if (!(dVarA instanceof qi0.d.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                fi0.o0 o0VarZ = cVar.r().Z();
                hVar.k = input2;
                hVar.j = j3;
                hVar.n = 3;
                objE = o0VarZ.e(dVarA, hVar);
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            j3 = hVar.j;
            input2 = (Input) hVar.k;
            ResultKt.throwOnFailure(objE);
            ((Number) objE).longValue();
        } else if (i3 == 2) {
            j3 = hVar.j;
            input2 = (Input) hVar.k;
            ResultKt.throwOnFailure(objE);
            ((Number) objE).longValue();
        } else if (i3 == 3) {
            j3 = hVar.j;
            input2 = (Input) hVar.k;
            ResultKt.throwOnFailure(objE);
            ((Number) objE).longValue();
        } else if (i3 == 4) {
            databaseFormOptionItemCrossRef = (DatabaseFormOptionItemCrossRef) hVar.k;
            ResultKt.throwOnFailure(objE);
            gi0.u uVarG = cVar.r().G();
            hVar.k = null;
            hVar.n = 5;
            objE = uVarG.e(databaseFormOptionItemCrossRef, hVar);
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
            bi0.p pVarP = cVar.r().P();
            List<DatabaseOptionItem> listA = mi0.j.a(optionItems, databaseFormOptionItemCrossRef2.getParentId(), FormFormat.FormFormatType.Inputs);
            hVar.k = databaseFormOptionItemCrossRef2;
            hVar.n = 4;
            if (pVarP.f(listA, hVar) != coroutine_suspended) {
                databaseFormOptionItemCrossRef = databaseFormOptionItemCrossRef2;
                gi0.u uVarG2 = cVar.r().G();
                hVar.k = null;
                hVar.n = 5;
                objE = uVarG2.e(databaseFormOptionItemCrossRef, hVar);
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
        ti0.a aVarA;
        ti0.a aVarA2;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i2 = oVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.m = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        } else {
            oVar = new o(continuation);
        }
        Object objE = oVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            StreamingToken streamingToken = streamingTokenPayload.getStreamingToken();
            if (streamingToken instanceof StreamingToken.MessageStreamingToken) {
                if (!(((StreamingToken.MessageStreamingToken) streamingToken).getToken() instanceof StreamingTokenMessageFormat.StreamingTextFormat)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVarA2 = ti0.b.a(streamingToken);
                s6 s6VarY = r().Y();
                oVar.j = aVarA2;
                oVar.m = 1;
                objE = s6VarY.e(aVarA2, oVar);
            } else {
                if (!(streamingToken instanceof StreamingToken.StreamingTokenValidation)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVarA = ti0.b.a(streamingToken);
                s6 s6VarY2 = r().Y();
                oVar.j = aVarA;
                oVar.m = 2;
                objE = s6VarY2.e(aVarA, oVar);
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            aVarA2 = (ti0.a) oVar.j;
            ResultKt.throwOnFailure(objE);
            long jLongValue = ((Number) objE).longValue();
            this.logger.log(Level.INFO, "Saved streaming token [" + jLongValue + "]: " + aVarA2);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVarA = (ti0.a) oVar.j;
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
            int i2 = nVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nVar.n = i2 - Integer.MIN_VALUE;
            } else {
                nVar = new n(continuation);
            }
        } else {
            nVar = new n(continuation);
        }
        Object objE = nVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = nVar.n;
        if (i3 != 0) {
            if (i3 == 1) {
                messagePayload = (EntryPayload.MessagePayload) nVar.k;
                str = (String) nVar.j;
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
        f5 f5VarM = r().M();
        li0.c cVarA = li0.d.a(messagePayload, str);
        nVar.j = str;
        nVar.k = messagePayload;
        nVar.n = 1;
        objE = f5VarM.e(cVarA, nVar);
        if (objE != coroutine_suspended) {
        }
        return coroutine_suspended;
        long jLongValue = ((Number) objE).longValue();
        this.logger.log(Level.INFO, "Saved message (" + str + "): " + jLongValue);
        MessageFormat content = messagePayload.getContent();
        nVar.j = objE;
        nVar.k = null;
        nVar.n = 2;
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
            int i2 = mVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mVar.n = i2 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        } else {
            mVar = new m(continuation);
        }
        Object objE = mVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = mVar.n;
        if (i3 != 0) {
            if (i3 == 1) {
                messageUpdatedPayload = (EntryPayload.MessageUpdatedPayload) mVar.k;
                str = (String) mVar.j;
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
        f5 f5VarM = r().M();
        li0.c cVarB = li0.d.b(messageUpdatedPayload, str);
        mVar.j = str;
        mVar.k = messageUpdatedPayload;
        mVar.n = 1;
        objE = f5VarM.e(cVarB, mVar);
        if (objE != coroutine_suspended) {
        }
        return coroutine_suspended;
        long jLongValue = ((Number) objE).longValue();
        this.logger.log(Level.INFO, "Saved message (" + str + "): " + jLongValue);
        MessageFormat content = messageUpdatedPayload.getUpdatedMessage().getContent();
        mVar.j = objE;
        mVar.k = null;
        mVar.n = 2;
    }

    private final Object z(String str, EntryPayload.ParticipantChangedPayload participantChangedPayload, Continuation<? super List<Long>> continuation) {
        return androidx.room.g0.e(r(), new C0064j(participantChangedPayload, this, str, null), continuation);
    }

    @Override // xh0.b
    public Object a(String str, ConversationEntryStatus conversationEntryStatus, Continuation<? super Integer> continuation) {
        return r().p().i(str, conversationEntryStatus, continuation);
    }

    @Override // xh0.b
    public Object b(String str, ConversationEntryStatus conversationEntryStatus, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Integer> continuation) {
        return androidx.room.g0.e(r(), new p(str, conversationEntryStatus, function1, null), continuation);
    }

    @Override // xh0.b
    public Object c(String str, String str2, Integer num, Continuation<? super Integer> continuation) {
        return r().p().h(str, str2, num, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // xh0.b
    public Object d(ConversationEntry conversationEntry, boolean z, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super String> continuation) {
        C0055c c0055c;
        c cVar;
        Exception exc;
        if (continuation instanceof C0055c) {
            c0055c = (C0055c) continuation;
            int i2 = c0055c.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0055c.m = i2 - Integer.MIN_VALUE;
            } else {
                c0055c = new C0055c(continuation);
            }
        } else {
            c0055c = new C0055c(continuation);
        }
        Object objE = c0055c.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0055c.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            try {
                CoreDatabase coreDatabaseR = r();
                cVar = this;
                try {
                    d dVar = cVar.new d(conversationEntry, z, function1, null);
                    c0055c.j = conversationEntry;
                    c0055c.m = 1;
                    objE = androidx.room.g0.e(coreDatabaseR, dVar, c0055c);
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
            conversationEntry = (ConversationEntry) c0055c.j;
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

    @Override // xh0.b
    public ln0.i<Result<i0<ConversationEntry>>> e(int pageSize, UUID conversationId, Function5<? super UUID, ? super Integer, ? super Long, ? super QueryDirection, ? super Continuation<? super Result<? extends List<? extends ConversationEntry>>>, ? extends Object> getConversationEntries) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(getConversationEntries, "getConversationEntries");
        return ln0.k.J(new j(conversationId, getConversationEntries, pageSize, this, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CoreDatabase r() {
        return (CoreDatabase) CoreDatabase.INSTANCE.h(this.context);
    }

    public Function2<TemplatedWebView, Continuation<? super TemplatedWebView>, Object> s() {
        return this.onSaveTemplatedWebView;
    }

    private c(Context context, xh0.d dVar, Function2<? super TemplatedWebView, ? super Continuation<? super TemplatedWebView>, ? extends Object> function2) {
        this.context = context;
        this.conversationStore = dVar;
        this.onSaveTemplatedWebView = function2;
        Logger logger = Logger.getLogger("CERepositoryDao");
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
        this.logger = logger;
    }
}
