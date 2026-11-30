package com.salesforce.android.smi.ui.internal.screens.chatfeed;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.FallbackMessageConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import i2.C0103f;
import i2.C0106i;
import i2.c0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.n0;
import ln0.s0;
import oj0.ChatFeedPagingState;
import p003zj0.Attachment;
import w8.i0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 ²\u00012\u00020\u00012\u00020\u0002:\u0001UB7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0011¢\u0006\u0004\b%\u0010\u0015J\r\u0010&\u001a\u00020\u0011¢\u0006\u0004\b&\u0010\u0015J\u0015\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\u001b¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020(¢\u0006\u0004\b+\u0010,J/\u00102\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u001b¢\u0006\u0004\b4\u00105J\u001b\u00108\u001a\u00020\u00112\f\u00107\u001a\b\u0012\u0004\u0012\u0002060/¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00020(2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020\"¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00112\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\u00112\u0006\u0010!\u001a\u00020C¢\u0006\u0004\bD\u0010EJ\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00110FH\u0096@¢\u0006\u0004\bG\u0010HJ\u0018\u0010K\u001a\u00020\u00112\u0006\u0010J\u001a\u00020IH\u0087@¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020(H\u0002¢\u0006\u0004\bM\u0010,J\u000f\u0010N\u001a\u00020\u0011H\u0002¢\u0006\u0004\bN\u0010\u0015J\u001f\u0010P\u001a\u0004\u0018\u00010\u00112\f\u0010O\u001a\b\u0012\u0004\u0012\u00020C0FH\u0002¢\u0006\u0004\bP\u0010QJ'\u0010S\u001a\u0004\u0018\u00010\u00112\u0014\u0010R\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0F\u0018\u00010/H\u0002¢\u0006\u0004\bS\u0010TR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010WR\u001c\u0010\\\u001a\n Y*\u0004\u0018\u00010X0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010]R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR \u0010g\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0F0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0017\u0010m\u001a\u00020h8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001b0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020\u001b0r8\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR \u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060/0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010pR#\u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060/0r8\u0006¢\u0006\f\n\u0004\bz\u0010t\u001a\u0004\b{\u0010vR%\u0010\u0080\u0001\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060}j\u0002`~0F0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010pR,\u0010\u0082\u0001\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060}j\u0002`~0F0r8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b#\u0010t\u001a\u0005\b\u0081\u0001\u0010vR\u001c\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010pR#\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0r8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010t\u001a\u0005\b\u0086\u0001\u0010vR\u001e\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010pR\"\u0010\u008c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0r8\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010t\u001a\u0005\b\u008b\u0001\u0010vR(\u0010\u008e\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0F0r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u008d\u0001\u0010t\u001a\u0004\bU\u0010vR\u001c\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010pR\"\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0091\u0001\u0010t\u001a\u0004\b\u007f\u0010vR!\u0010\u0096\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010r8\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010t\u001a\u0005\b\u0095\u0001\u0010vR \u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\"0r8\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010t\u001a\u0005\b\u0098\u0001\u0010vR#\u0010\u009d\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009a\u00010r8\u0006¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010t\u001a\u0005\b\u009c\u0001\u0010vR\"\u0010\u009f\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009a\u00010r8\u0006¢\u0006\r\n\u0005\b\u009e\u0001\u0010t\u001a\u0004\b]\u0010vR(\u0010¤\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020 0 \u00010c8\u0006¢\u0006\u000f\n\u0005\b¡\u0001\u0010f\u001a\u0006\b¢\u0001\u0010£\u0001R \u0010§\u0001\u001a\t\u0012\u0005\u0012\u00030¥\u00010r8\u0006¢\u0006\r\n\u0004\b\u0012\u0010t\u001a\u0005\b¦\u0001\u0010vR*\u00107\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¨\u00010/0c8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b©\u0001\u0010f\u001a\u0006\b©\u0001\u0010£\u0001R \u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020I0r8\u0006¢\u0006\u000e\n\u0005\bª\u0001\u0010t\u001a\u0005\b«\u0001\u0010vR\u001e\u0010®\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010pR\"\u0010±\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0r8\u0006¢\u0006\u000e\n\u0005\b¯\u0001\u0010t\u001a\u0005\b°\u0001\u0010v¨\u0006³\u0001"}, d2 = {"Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/z;", "", "Landroidx/lifecycle/r1;", "Llj0/l;", "globalState", "Lrh0/e;", "coreClient", "Lrh0/d;", "conversationClient", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y;", "chatFeedStateManager", "Loj0/f;", "progressIndicatorManager", "<init>", "(Llj0/l;Lrh0/e;Lrh0/d;Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y;Loj0/f;)V", "Lkk0/i$a;", "status", "", "z", "(Lkk0/i$a;)V", "N", "()V", "d0", "Loj0/b;", "pagingItems", "q0", "(Loj0/b;)V", "", "entryId", "Lkj0/a$a;", "S", "(Ljava/lang/String;)Lkj0/a$a;", "Lkj0/a;", "entry", "", "m", "(Lkj0/a;)Z", "k0", "l0", "message", "Lkotlinx/coroutines/f2;", "i0", "(Ljava/lang/String;)Lkotlinx/coroutines/f2;", "j0", "()Lkotlinx/coroutines/f2;", "Landroid/content/Context;", "context", "", "Landroid/net/Uri;", "attachmentList", "g0", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;)V", "n0", "(Ljava/lang/String;)V", "Lzj0/i;", "attachments", "m0", "(Ljava/util/List;)V", "includeRemoteConfiguration", "f0", "(Lkj0/a;Z)Lkotlinx/coroutines/f2;", "e0", "(Lkj0/a$a;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "optionItem", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "h0", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "Lcom/salesforce/android/smi/common/api/Result;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "state", "O", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r0", "M", "result", "o0", "(Lcom/salesforce/android/smi/common/api/Result;)Lkotlin/Unit;", "entryList", "p0", "(Ljava/util/List;)Lkotlin/Unit;", "a", "Lrh0/e;", "Lrh0/d;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "c", "Ljava/util/logging/Logger;", "logger", "Z", "createConversationOnSubmit", "Lsk0/e;", "e", "Lsk0/e;", "navigation", "Lln0/i;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "f", "Lln0/i;", "_conversation", "", "g", "J", "X", "()J", "openedTimestamp", "Lln0/d0;", "h", "Lln0/d0;", "_draftMessage", "Lkotlinx/coroutines/flow/StateFlow;", "i", "Lkotlinx/coroutines/flow/StateFlow;", "R", "()Lkotlinx/coroutines/flow/StateFlow;", "draftMessage", "j", "_draftAttachments", "k", "Q", "draftAttachments", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "l", "_remoteConfiguration", "getRemoteConfiguration", "remoteConfiguration", "n", "_preChatSubmissionStatus", "o", "Y", "preChatSubmissionStatus", "p", "_fallbackMessage", "q", "T", "fallbackMessage", "r", "conversation", "s", "_pagedItems", "t", "pagedItems", "Loj0/e$a;", "u", "W", "networkIndicatorState", "v", "c0", "isWithinBusinessHours", "Lkj0/a$d;", "w", "a0", "queuePosition", "x", "progressIndicator", "Lw8/i0;", "y", "P", "()Lln0/i;", "conversationEntriesPagingData", "", "b0", "unreadMessageCount", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "A", "B", "V", "loadingStateResult", "C", "_lastOutboundEntry", "D", "U", "lastOutboundEntry", "E", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 GeneralUtilsExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/GeneralUtilsExtKt\n*L\n1#1,367:1\n32#2:368\n17#2:369\n19#2:373\n49#2:374\n51#2:378\n17#2:379\n19#2:383\n49#2:384\n51#2:388\n49#2:389\n51#2:393\n49#2:394\n51#2:398\n46#3:370\n51#3:372\n46#3:375\n51#3:377\n46#3:380\n51#3:382\n46#3:385\n51#3:387\n46#3:390\n51#3:392\n46#3:395\n51#3:397\n105#4:371\n105#4:376\n105#4:381\n105#4:386\n105#4:391\n105#4:396\n1#5:399\n1#5:429\n808#6,11:400\n1999#6,14:411\n28#7,4:425\n32#7:430\n*S KotlinDebug\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n93#1:368\n93#1:369\n93#1:373\n94#1:374\n94#1:378\n95#1:379\n95#1:383\n96#1:384\n96#1:388\n161#1:389\n161#1:393\n180#1:394\n180#1:398\n93#1:370\n93#1:372\n94#1:375\n94#1:377\n95#1:380\n95#1:382\n96#1:385\n96#1:387\n161#1:390\n161#1:392\n180#1:395\n180#1:397\n93#1:371\n94#1:376\n95#1:381\n96#1:386\n161#1:391\n180#1:396\n346#1:429\n323#1:400,11\n324#1:411,14\n346#1:425,4\n346#1:430\n*E\n"})
public final class z extends r1 implements kk0.i, ln0.l, p002wj0.a, ik0.a {
    public static final int F = 8;
    private static final String G = z.class.getName();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final ln0.i<List<FileAsset>> attachments;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final StateFlow<y.a> loadingStateResult;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final d0<kj0.a> _lastOutboundEntry;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final StateFlow<kj0.a> lastOutboundEntry;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final rh0.e coreClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final rh0.d conversationClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean createConversationOnSubmit;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final p000sk0.e navigation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ln0.i<Result<Conversation>> _conversation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long openedTimestamp;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final d0<String> _draftMessage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final StateFlow<String> draftMessage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final d0<List<Attachment>> _draftAttachments;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final StateFlow<List<Attachment>> draftAttachments;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final d0<Result<RemoteConfiguration>> _remoteConfiguration;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final StateFlow<Result<RemoteConfiguration>> remoteConfiguration;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final d0<kk0.i.a> _preChatSubmissionStatus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final StateFlow<kk0.i.a> preChatSubmissionStatus;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final d0<String> _fallbackMessage;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final StateFlow<String> fallbackMessage;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final StateFlow<Result<Conversation>> conversation;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final d0<ChatFeedPagingState> _pagedItems;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final StateFlow<ChatFeedPagingState> pagedItems;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final StateFlow<oj0.e.a> networkIndicatorState;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final StateFlow<Boolean> isWithinBusinessHours;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final StateFlow<kj0.a.d> queuePosition;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final StateFlow<kj0.a.d> progressIndicator;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final ln0.i<i0<kj0.a>> conversationEntriesPagingData;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final StateFlow<Integer> unreadMessageCount;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y.a.values().length];
            try {
                iArr[y.a.PreChat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.a.PreChatSubmitted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y.a.MidSessionPreChatSubmitted.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[y.a.MidSessionPreChatRequired.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[y.a.ChatFeed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n1#1,328:1\n183#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((lj0.a.b) t2).getTimestamp()), Long.valueOf(((lj0.a.b) t).getTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel", f = "ChatFeedViewModel.kt", i = {0, 1}, l = {338, 346}, m = "executeLoadingAction", n = {"state", "state"}, s = {"L$0", "L$0"}, v = 1)
    static final class d extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return z.this.O(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function2<y.a, Continuation<? super Unit>, Object>, SuspendFunction {
        e(Object obj) {
            super(2, obj, z.class, "executeLoadingAction", "executeLoadingAction(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedStateManager$ChatState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(y.a aVar, Continuation<? super Unit> continuation) {
            return ((z) ((CallableReference) this).receiver).O(aVar, continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkj0/a$d;", "progress", "Loj0/b;", "paging", "<anonymous>", "(Lkj0/a$d;Loj0/b;)Lkj0/a$d;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$progressIndicator$1", f = "ChatFeedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nChatFeedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel$progressIndicator$1\n+ 2 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,367:1\n148#2,8:368\n1#3:376\n*S KotlinDebug\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel$progressIndicator$1\n*L\n138#1:368,8\n138#1:376\n*E\n"})
    static final class f extends SuspendLambda implements Function3<kj0.a.d, ChatFeedPagingState, Continuation<? super kj0.a.d>, Object> {
        int j;
        /* synthetic */ Object k;
        /* synthetic */ Object l;

        f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kj0.a.d dVar, ChatFeedPagingState chatFeedPagingState, Continuation<? super kj0.a.d> continuation) {
            f fVar = z.this.new f(continuation);
            fVar.k = dVar;
            fVar.l = chatFeedPagingState;
            return fVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            kj0.a aVar;
            kj0.a.d dVarF;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kj0.a.d dVar = (kj0.a.d) this.k;
            w8.t<kj0.a> tVarB = ((ChatFeedPagingState) this.l).b();
            if (tVarB != null && (aVar = (kj0.a) CollectionsKt.firstOrNull(tVarB)) != null) {
                lj0.a.b bVar = aVar instanceof lj0.a.b ? (lj0.a.b) aVar : null;
                if (bVar == null || bVar.b() || bVar.getTimestamp() <= dVar.getTimestamp()) {
                    aVar = null;
                }
                if (aVar != null && (dVarF = i2.b.f(dVar)) != null) {
                    return dVarF;
                }
            }
            return dVar;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$readEntry$1", f = "ChatFeedViewModel.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ kj0.a.a l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(kj0.a.a aVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.l = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new g(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                rh0.d dVar = z.this.conversationClient;
                kj0.a.a aVar = this.l;
                this.j = 1;
                if (dVar.h(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$retryEntry$1", f = "ChatFeedViewModel.kt", i = {}, l = {274, 277}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nChatFeedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel$retryEntry$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,367:1\n1#2:368\n*E\n"})
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        final /* synthetic */ kj0.a l;
        final /* synthetic */ boolean m;
        final /* synthetic */ z n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(kj0.a aVar, boolean z, z zVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.l = aVar;
            this.m = z;
            this.n = zVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.l, this.m, this.n, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:38:0x0095  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result result;
            h hVar;
            z zVar;
            z zVar2;
            RemoteConfiguration remoteConfiguration;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationEntry conversationEntry = this.l;
                result = null;
                ConversationEntry conversationEntry2 = conversationEntry instanceof lj0.a.b ? (lj0.a.b) conversationEntry : null;
                if (conversationEntry2 != null) {
                    boolean z = this.m;
                    zVar = this.n;
                    if (z) {
                        Object value = zVar.getRemoteConfiguration().getValue();
                        Result.Success success = value instanceof Result.Success ? (Result.Success) value : null;
                        if (success == null || (remoteConfiguration = (RemoteConfiguration) success.getData()) == null) {
                            hVar = this;
                        } else {
                            c0 c0VarE = C0103f.e(zVar.conversationClient);
                            this.j = zVar;
                            this.k = 1;
                            obj = c0VarE.d(conversationEntry2, remoteConfiguration, this);
                            if (obj != coroutine_suspended) {
                                zVar2 = zVar;
                                result = (Result) obj;
                                hVar = this;
                                zVar = zVar2;
                            }
                        }
                        if (result != null) {
                            zVar.o0(result);
                        }
                    } else {
                        if (z) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c0 c0VarE2 = C0103f.e(zVar.conversationClient);
                        this.j = zVar;
                        this.k = 2;
                        hVar = this;
                        obj = c0.e(c0VarE2, conversationEntry2, null, hVar, 2, null);
                        if (obj != coroutine_suspended) {
                            zVar2 = zVar;
                            result = (Result) obj;
                            zVar = zVar2;
                            if (result != null) {
                                zVar.o0(result);
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                hVar = this;
            } else if (i == 1) {
                zVar2 = (z) this.j;
                ResultKt.throwOnFailure(obj);
                result = (Result) obj;
                hVar = this;
                zVar = zVar2;
                if (result != null) {
                    zVar.o0(result);
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar2 = (z) this.j;
                ResultKt.throwOnFailure(obj);
                hVar = this;
                result = (Result) obj;
                zVar = zVar2;
                if (result != null) {
                    zVar.o0(result);
                }
            }
            z zVar3 = hVar.n;
            kj0.a aVar = hVar.l;
            zVar3.logger.log(Level.INFO, "Retry Entry: " + aVar);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$sendAttachments$1", f = "ChatFeedViewModel.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nChatFeedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel$sendAttachments$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,367:1\n1#2:368\n*E\n"})
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Context l;
        final /* synthetic */ List<Uri> m;
        final /* synthetic */ String n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(Context context, List<? extends Uri> list, String str, Continuation<? super i> continuation) {
            super(2, continuation);
            this.l = context;
            this.m = list;
            this.n = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new i(this.l, this.m, this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0VarE = C0103f.e(z.this.conversationClient);
                Context context = this.l;
                List<Uri> list = this.m;
                String str = this.n;
                this.j = 1;
                obj = c0VarE.g(context, list, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            z.this.p0((List) com.salesforce.android.smi.common.api.ResultKt.getData((Result) obj));
            z.this.M();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$sendCancel$1", f = "ChatFeedViewModel.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ ConversationEntry l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ConversationEntry conversationEntry, Continuation<? super j> continuation) {
            super(2, continuation);
            this.l = conversationEntry;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new j(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0VarE = C0103f.e(z.this.conversationClient);
                ConversationEntry conversationEntry = this.l;
                this.j = 1;
                if (c0VarE.h(conversationEntry, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$sendMessage$1", f = "ChatFeedViewModel.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ z l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, z zVar, Continuation<? super k> continuation) {
            super(2, continuation);
            this.k = str;
            this.l = zVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!StringsKt.isBlank(this.k)) {
                    c0 c0VarE = C0103f.e(this.l.conversationClient);
                    String str = this.k;
                    this.j = 1;
                    obj = c0VarE.j(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            z zVar = this.l;
            zVar.o0((Result) obj);
            zVar.M();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$sendReply$1", f = "ChatFeedViewModel.kt", i = {}, l = {298}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nChatFeedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel$sendReply$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,367:1\n1#2:368\n*E\n"})
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ OptionItem l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(OptionItem optionItem, Continuation<? super l> continuation) {
            super(2, continuation);
            this.l = optionItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new l(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0VarE = C0103f.e(z.this.conversationClient);
                OptionItem optionItem = this.l;
                this.j = 1;
                obj = c0VarE.k(optionItem, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            z.this.o0((Result) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$sendTypingEvent$1", f = "ChatFeedViewModel.kt", i = {}, l = {225}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new m(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                rh0.d dVar = z.this.conversationClient;
                this.j = 1;
                if (dVar.c(this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class n implements ln0.i<FallbackMessageConfiguration> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n1#1,49:1\n18#2:50\n19#2:52\n95#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$n$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$filter$1$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0001a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0001a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0001a c0001a;
                if (continuation instanceof C0001a) {
                    c0001a = (C0001a) continuation;
                    int i = c0001a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0001a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0001a = new C0001a(continuation);
                    }
                } else {
                    c0001a = new C0001a(continuation);
                }
                Object obj2 = c0001a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0001a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    FallbackMessageConfiguration fallbackMessageConfiguration = (FallbackMessageConfiguration) obj;
                    if (fallbackMessageConfiguration.isEnabled() && fallbackMessageConfiguration.getContent() != null) {
                        c0001a.k = 1;
                        if (jVar.emit(obj, c0001a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        public n(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class o implements ln0.i<Object> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$o$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$filterIsInstance$1$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0002a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0002a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0002a c0002a;
                if (continuation instanceof C0002a) {
                    c0002a = (C0002a) continuation;
                    int i = c0002a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0002a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0002a = new C0002a(continuation);
                    }
                } else {
                    c0002a = new C0002a(continuation);
                }
                Object obj2 = c0002a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0002a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    if (obj instanceof Result.Success) {
                        c0002a.k = 1;
                        if (jVar.emit(obj, c0002a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        public o(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class p implements ln0.i<FallbackMessageConfiguration> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n1#1,49:1\n50#2:50\n94#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$p$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$map$1$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0003a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0003a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0003a c0003a;
                if (continuation instanceof C0003a) {
                    c0003a = (C0003a) continuation;
                    int i = c0003a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0003a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0003a = new C0003a(continuation);
                    }
                } else {
                    c0003a = new C0003a(continuation);
                }
                Object obj2 = c0003a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0003a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    FallbackMessageConfiguration fallbackMessage = ((RemoteConfiguration) ((Result.Success) obj).getData()).getFallbackMessage();
                    c0003a.k = 1;
                    if (jVar.emit(fallbackMessage, c0003a) == coroutine_suspended) {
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

        public p(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class q implements ln0.i<String> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n1#1,49:1\n50#2:50\n96#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$q$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$map$2$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0004a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0004a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0004a c0004a;
                if (continuation instanceof C0004a) {
                    c0004a = (C0004a) continuation;
                    int i = c0004a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0004a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0004a = new C0004a(continuation);
                    }
                } else {
                    c0004a = new C0004a(continuation);
                }
                Object obj2 = c0004a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0004a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    String content = ((FallbackMessageConfiguration) obj).getContent();
                    c0004a.k = 1;
                    if (jVar.emit(content, c0004a) == coroutine_suspended) {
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

        public q(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class r implements ln0.i<Integer> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n1#1,49:1\n50#2:50\n161#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$r$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$map$3$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0005a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0005a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0005a c0005a;
                if (continuation instanceof C0005a) {
                    c0005a = (C0005a) continuation;
                    int i = c0005a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0005a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0005a = new C0005a(continuation);
                    }
                } else {
                    c0005a = new C0005a(continuation);
                }
                Object obj2 = c0005a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0005a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    Conversation conversation = (Conversation) com.salesforce.android.smi.common.api.ResultKt.getData((Result) obj);
                    Integer numBoxInt = Boxing.boxInt(conversation != null ? conversation.getUnreadMessageCount() : 0);
                    c0005a.k = 1;
                    if (jVar.emit(numBoxInt, c0005a) == coroutine_suspended) {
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

        public r(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class s implements ln0.i<List<? extends FileAsset>> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n50#2:50\n181#3,7:51\n808#4,11:58\n1068#4:69\n1617#4,9:70\n1869#4:79\n1870#4:81\n1626#4:82\n1#5:80\n*S KotlinDebug\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n182#1:58,11\n183#1:69\n184#1:70,9\n184#1:79\n184#1:81\n184#1:82\n184#1:80\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$s$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$map$4$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0006a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0006a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0006a c0006a;
                List listEmptyList;
                List listD;
                if (continuation instanceof C0006a) {
                    c0006a = (C0006a) continuation;
                    int i = c0006a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0006a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0006a = new C0006a(continuation);
                    }
                } else {
                    c0006a = new C0006a(continuation);
                }
                Object obj2 = c0006a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0006a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    w8.t<kj0.a> tVarB = ((ChatFeedPagingState) obj).b();
                    if (tVarB == null || (listD = tVarB.d()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (T t : listD) {
                            if (t instanceof lj0.a.b) {
                                arrayList.add(t);
                            }
                        }
                        List listSortedWith = CollectionsKt.sortedWith(arrayList, new c());
                        if (listSortedWith != null) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it = listSortedWith.iterator();
                            while (it.hasNext()) {
                                StaticContentFormat.AttachmentsFormat attachmentsFormatF = i2.g.f((lj0.a.b) it.next());
                                StaticContentFormat.AttachmentsFormat attachmentsFormat = attachmentsFormatF instanceof StaticContentFormat.AttachmentsFormat ? attachmentsFormatF : null;
                                List attachments = attachmentsFormat != null ? attachmentsFormat.getAttachments() : null;
                                if (attachments != null) {
                                    arrayList2.add(attachments);
                                }
                            }
                            listEmptyList = CollectionsKt.flatten(arrayList2);
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    }
                    c0006a.k = 1;
                    if (jVar.emit(listEmptyList, c0006a) == coroutine_suspended) {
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

        public s(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$submitForm$1$1", f = "ChatFeedViewModel.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class t extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Message.FormMessage l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(Message.FormMessage formMessage, Continuation<? super t> continuation) {
            super(2, continuation);
            this.l = formMessage;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new t(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0VarE = C0103f.e(z.this.conversationClient);
                Message.FormMessage formMessage = this.l;
                this.j = 1;
                if (c0VarE.i(formMessage, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            sk0.e.a.a(z.this.navigation, null, 1, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$updateRemoteConfiguration$1", f = "ChatFeedViewModel.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class u extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object j;
        int k;

        u(Continuation<? super u> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new u(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            d0 d0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var2 = z.this._remoteConfiguration;
                rh0.e eVar = z.this.coreClient;
                this.j = d0Var2;
                this.k = 1;
                Object objA = eVar.a(this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objA;
                d0Var = d0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0Var = (d0) this.j;
                ResultKt.throwOnFailure(obj);
            }
            d0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public z(lj0.l lVar, rh0.e eVar, rh0.d dVar, y yVar, oj0.f fVar) {
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(eVar, "coreClient");
        Intrinsics.checkNotNullParameter(dVar, "conversationClient");
        Intrinsics.checkNotNullParameter(yVar, "chatFeedStateManager");
        Intrinsics.checkNotNullParameter(fVar, "progressIndicatorManager");
        this.coreClient = eVar;
        this.conversationClient = dVar;
        this.logger = Logger.getLogger(G);
        this.createConversationOnSubmit = lVar.getUiConfiguration().e();
        this.navigation = lVar;
        ln0.i<Result<Conversation>> iVarA = dVar.a();
        this._conversation = iVarA;
        long jD = C0103f.d(dVar);
        this.openedTimestamp = jD;
        d0<String> d0VarA = s0.a("");
        this._draftMessage = d0VarA;
        this.draftMessage = ln0.k.c(d0VarA);
        d0<List<Attachment>> d0VarA2 = s0.a(CollectionsKt.emptyList());
        this._draftAttachments = d0VarA2;
        this.draftAttachments = ln0.k.c(d0VarA2);
        ln0.i<Result<RemoteConfiguration>> iVarA2 = C0106i.a(eVar);
        p0 p0VarA = s1.a(this);
        Result.Loading loading = Result.Loading.INSTANCE;
        d0<Result<RemoteConfiguration>> d0VarF = i2.k.f(iVarA2, p0VarA, loading);
        this._remoteConfiguration = d0VarF;
        p0 p0VarA2 = s1.a(this);
        n0.a aVar = n0.a;
        this.remoteConfiguration = ln0.k.c0(d0VarF, p0VarA2, aVar.d(), loading);
        d0<kk0.i.a> d0VarA3 = s0.a(kk0.i.a.Unsubmitted);
        this._preChatSubmissionStatus = d0VarA3;
        this.preChatSubmissionStatus = ln0.k.c(d0VarA3);
        d0<String> d0VarF2 = i2.k.f(new q(new n(new p(new o(getRemoteConfiguration())))), s1.a(this), null);
        this._fallbackMessage = d0VarF2;
        StateFlow<String> stateFlowC = ln0.k.c(d0VarF2);
        this.fallbackMessage = stateFlowC;
        this.conversation = ln0.k.c0(iVarA, s1.a(this), aVar.d(), loading);
        d0<ChatFeedPagingState> d0VarA4 = s0.a(new ChatFeedPagingState(null, null, null, 7, null));
        this._pagedItems = d0VarA4;
        this.pagedItems = ln0.k.c(d0VarA4);
        this.networkIndicatorState = ln0.k.c0(C0106i.c(eVar, s1.a(this)), s1.a(this), aVar.d(), oj0.e.a.None);
        this.isWithinBusinessHours = ln0.k.c0(C0106i.b(eVar, jD), s1.a(this), aVar.d(), Boolean.TRUE);
        this.queuePosition = ln0.k.c0(fVar.g(), s1.a(this), aVar.d(), (Object) null);
        this.progressIndicator = ln0.k.c0(ln0.k.m(fVar.f(), l(), new f(null)), s1.a(this), aVar.d(), (Object) null);
        this.conversationEntriesPagingData = C0103f.b(dVar, a());
        this.unreadMessageCount = ln0.k.c0(new r(iVarA), s1.a(this), aVar.d(), 0);
        this.attachments = new s(l());
        this.loadingStateResult = ln0.k.c0(yVar.c(getRemoteConfiguration(), stateFlowC, a(), Y(), l(), new e(this)), s1.a(this), aVar.d(), y.a.Loading);
        d0<kj0.a> d0VarA5 = s0.a((Object) null);
        this._lastOutboundEntry = d0VarA5;
        this.lastOutboundEntry = ln0.k.c(d0VarA5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        this._draftMessage.setValue("");
        this._draftAttachments.setValue(CollectionsKt.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit o0(Result<? extends ConversationEntry> result) {
        ConversationEntry conversationEntry = (ConversationEntry) com.salesforce.android.smi.common.api.ResultKt.getData(result);
        if (conversationEntry == null) {
            return null;
        }
        kj0.a aVar = (kj0.a) this._lastOutboundEntry.getValue();
        Long lValueOf = aVar != null ? Long.valueOf(aVar.getTimestamp()) : null;
        if (lValueOf == null || conversationEntry.getTimestamp() > lValueOf.longValue()) {
            this._lastOutboundEntry.setValue(i2.g.b(conversationEntry));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit p0(List<? extends Result<? extends ConversationEntry>> entryList) {
        Object next;
        if (entryList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : entryList) {
                if (obj instanceof Result.Success) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long timestamp = ((ConversationEntry) ((Result.Success) next).getData()).getTimestamp();
                    do {
                        Object next2 = it.next();
                        long timestamp2 = ((ConversationEntry) ((Result.Success) next2).getData()).getTimestamp();
                        if (timestamp < timestamp2) {
                            next = next2;
                            timestamp = timestamp2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Result.Success success = (Result.Success) next;
            if (success != null) {
                return o0(success);
            }
        }
        return null;
    }

    private final f2 r0() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new u(null), 3, (Object) null);
    }

    @Override // p002wj0.a
    public ln0.i<List<FileAsset>> A() {
        return this.attachments;
    }

    public final void N() {
        this._fallbackMessage.setValue((Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
    
        if (r11 == r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0159, code lost:
    
        if (r11 == r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015b, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(y.a aVar, Continuation<? super Unit> continuation) {
        d dVar;
        Result.Error error;
        String str;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.m = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objB = dVar2.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar2.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objB);
            this.logger.log(Level.INFO, "ExecuteLoadingAction for state: " + aVar.name());
            int i4 = b.a[aVar.ordinal()];
            if (i4 == 1) {
                this.navigation.b(p000sk0.a.ConversationStart);
            } else if (i4 == 2) {
                Object value = getRemoteConfiguration().getValue();
                error = value instanceof Result.Success ? (Result.Success) value : null;
                if (error != null) {
                    RemoteConfiguration remoteConfiguration = (RemoteConfiguration) error.getData();
                    boolean z = this.createConversationOnSubmit && !((ChatFeedPagingState) l().getValue()).e();
                    rh0.d dVar3 = this.conversationClient;
                    dVar2.j = aVar;
                    dVar2.m = 1;
                    objB = rh0.d.a.b(dVar3, remoteConfiguration, z, (Modality) null, dVar2, 4, (Object) null);
                }
            } else if (i4 == 3) {
                Object value2 = getRemoteConfiguration().getValue();
                Result.Success success = value2 instanceof Result.Success ? (Result.Success) value2 : null;
                if (success != null) {
                    RemoteConfiguration remoteConfiguration2 = (RemoteConfiguration) success.getData();
                    lj0.a.b bVarC = ((ChatFeedPagingState) l().getValue()).c();
                    if (bVarC != null) {
                        rh0.d dVar4 = this.conversationClient;
                        dVar2.j = aVar;
                        dVar2.m = 2;
                        objB = dVar4.i(bVarC, remoteConfiguration2, dVar2);
                    }
                }
            } else if (i4 == 4) {
                r0();
            } else if (i4 == 5) {
                z(kk0.i.a.Unsubmitted);
            }
        } else if (i3 == 1) {
            aVar = (y.a) dVar2.j;
            ResultKt.throwOnFailure(objB);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (y.a) dVar2.j;
            ResultKt.throwOnFailure(objB);
            Result.Error error2 = (Result) objB;
            Logger logger = this.logger;
            Intrinsics.checkNotNullExpressionValue(logger, "logger");
            Level level = Level.INFO;
            String simpleName = error2.getClass().getSimpleName();
            String simpleName2 = ConversationEntry.class.getSimpleName();
            error = error2 instanceof Result.Error ? error2 : null;
            if (error != null) {
                str = ": " + error.getException().getMessage();
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            logger.log(level, simpleName + "<" + simpleName2 + ">" + str);
        }
        this.logger.log(Level.INFO, "ExecuteLoadingAction complete for state: " + aVar.name());
        return Unit.INSTANCE;
    }

    public final ln0.i<i0<kj0.a>> P() {
        return this.conversationEntriesPagingData;
    }

    public final StateFlow<List<Attachment>> Q() {
        return this.draftAttachments;
    }

    public final StateFlow<String> R() {
        return this.draftMessage;
    }

    @Override // ln0.l
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public kj0.a.a e(String entryId) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        return ((ChatFeedPagingState) l().getValue()).a(entryId);
    }

    public final StateFlow<String> T() {
        return this.fallbackMessage;
    }

    public final StateFlow<kj0.a> U() {
        return this.lastOutboundEntry;
    }

    public final StateFlow<y.a> V() {
        return this.loadingStateResult;
    }

    public final StateFlow<oj0.e.a> W() {
        return this.networkIndicatorState;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final long getOpenedTimestamp() {
        return this.openedTimestamp;
    }

    public StateFlow<kk0.i.a> Y() {
        return this.preChatSubmissionStatus;
    }

    public final StateFlow<kj0.a.d> Z() {
        return this.progressIndicator;
    }

    @Override // kk0.i, ik0.a
    public StateFlow<Result<Conversation>> a() {
        return this.conversation;
    }

    public final StateFlow<kj0.a.d> a0() {
        return this.queuePosition;
    }

    @Override // ik0.a
    public Object b(Continuation<? super Result<Unit>> continuation) {
        return this.conversationClient.b(continuation);
    }

    public final StateFlow<Integer> b0() {
        return this.unreadMessageCount;
    }

    public final StateFlow<Boolean> c0() {
        return this.isWithinBusinessHours;
    }

    @Override // ik0.a
    public void d(OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "optionItem");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new l(optionItem, null), 3, (Object) null);
    }

    public final void d0() {
        RemoteConfiguration remoteConfiguration = (RemoteConfiguration) com.salesforce.android.smi.common.api.ResultKt.getData((Result) getRemoteConfiguration().getValue());
        Boolean boolValueOf = remoteConfiguration != null ? Boolean.valueOf(i2.z.b(remoteConfiguration)) : null;
        this.logger.log(Level.INFO, "onMidSessionStart - isOnlyHiddenPreChatEnabled: " + boolValueOf);
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            this.navigation.b(p000sk0.a.SessionStart);
        } else {
            z(kk0.i.a.Submitted);
        }
    }

    public final void e0(kj0.a.a entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (((entry instanceof lj0.a.b) || (entry instanceof lj0.a.C0023a)) && entry.getStatus() != ConversationEntryStatus.Read && !entry.getSender().isLocal() && (entry.getPayload() instanceof EntryPayload.MessagePayload)) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new g(entry, null), 3, (Object) null);
            this.logger.log(Level.INFO, "Read Entry: " + entry.getEntryId() + " - " + entry.getEntryType());
        }
    }

    public final f2 f0(kj0.a entry, boolean includeRemoteConfiguration) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new h(entry, includeRemoteConfiguration, this, null), 3, (Object) null);
    }

    public final void g0(Context context, List<? extends Uri> attachmentList, String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attachmentList, "attachmentList");
        if (attachmentList.size() != 1) {
            if (message != null) {
                i0(message);
            }
            message = null;
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new i(context, attachmentList, message, null), 3, (Object) null);
        this.logger.log(Level.INFO, "Send Attachments: " + attachmentList);
    }

    @Override // kk0.i
    public StateFlow<Result<RemoteConfiguration>> getRemoteConfiguration() {
        return this.remoteConfiguration;
    }

    public final void h0(ConversationEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new j(entry, null), 3, (Object) null);
    }

    public final f2 i0(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f2 f2VarD = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new k(message, this, null), 3, (Object) null);
        this.logger.log(Level.INFO, "Send Message: " + message);
        return f2VarD;
    }

    public final f2 j0() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new m(null), 3, (Object) null);
    }

    public final void k0() {
        this.coreClient.e(s1.a(this));
        this.logger.log(Level.INFO, "Start Stream");
    }

    @Override // ik0.a
    public StateFlow<ChatFeedPagingState> l() {
        return this.pagedItems;
    }

    public final void l0() {
        this.coreClient.stop();
        this.logger.log(Level.INFO, "Stop Stream");
    }

    @Override // ln0.l
    public boolean m(kj0.a entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        kj0.a.a aVar = entry instanceof kj0.a.a ? (kj0.a.a) entry : null;
        Message messageE = aVar != null ? i2.g.e(aVar) : null;
        Message.FormMessage formMessage = messageE instanceof Message.FormMessage ? (Message.FormMessage) messageE : null;
        if (formMessage == null) {
            return false;
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new t(formMessage, null), 3, (Object) null);
        return true;
    }

    public final void m0(List<Attachment> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        this._draftAttachments.setValue(attachments);
    }

    public final void n0(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this._draftMessage.setValue(message);
    }

    public final void q0(ChatFeedPagingState pagingItems) {
        Intrinsics.checkNotNullParameter(pagingItems, "pagingItems");
        this._pagedItems.setValue(pagingItems);
    }

    @Override // kk0.i
    public void z(kk0.i.a status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this._preChatSubmissionStatus.setValue(status);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ z(lj0.l lVar, rh0.e eVar, rh0.d dVar, y yVar, oj0.f fVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        rh0.e coreClient = (i2 & 2) != 0 ? lVar.getCoreClient() : eVar;
        rh0.d conversationClient = (i2 & 4) != 0 ? lVar.getConversationClient() : dVar;
        this(lVar, coreClient, conversationClient, (i2 & 8) != 0 ? new y(null, 1, null) : yVar, (i2 & 16) != 0 ? new oj0.f(conversationClient) : fVar);
    }
}
