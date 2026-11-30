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
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.FallbackMessageConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import d9.i0;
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
import l2.C0118f;
import l2.c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p003jj0.Attachment;
import yi0.ChatFeedPagingState;
import zm0.d0;
import zm0.n0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 s2\u00020\u00012\u00020\u0002:\u0001UB7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0011¢\u0006\u0004\b%\u0010\u0015J\r\u0010&\u001a\u00020\u0011¢\u0006\u0004\b&\u0010\u0015J\u0015\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\u001b¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020(¢\u0006\u0004\b+\u0010,J/\u00102\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u001b¢\u0006\u0004\b4\u00105J\u001b\u00108\u001a\u00020\u00112\f\u00107\u001a\b\u0012\u0004\u0012\u0002060/¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00020(2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020\"¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00112\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\u00112\u0006\u0010!\u001a\u00020C¢\u0006\u0004\bD\u0010EJ\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00110FH\u0096@¢\u0006\u0004\bG\u0010HJ\u0018\u0010K\u001a\u00020\u00112\u0006\u0010J\u001a\u00020IH\u0087@¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020(H\u0002¢\u0006\u0004\bM\u0010,J\u000f\u0010N\u001a\u00020\u0011H\u0002¢\u0006\u0004\bN\u0010\u0015J\u001f\u0010P\u001a\u0004\u0018\u00010\u00112\f\u0010O\u001a\b\u0012\u0004\u0012\u00020C0FH\u0002¢\u0006\u0004\bP\u0010QJ'\u0010S\u001a\u0004\u0018\u00010\u00112\u0014\u0010R\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0F\u0018\u00010/H\u0002¢\u0006\u0004\bS\u0010TR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010WR\u001c\u0010\\\u001a\n Y*\u0004\u0018\u00010X0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010]\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00104R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R \u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0F0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0017\u0010l\u001a\u00020g8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001b0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001b0q8\u0006¢\u0006\f\n\u0004\b#\u0010r\u001a\u0004\bs\u0010tR \u0010w\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060/0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010oR#\u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060/0q8\u0006¢\u0006\f\n\u0004\bx\u0010r\u001a\u0004\by\u0010tR$\u0010~\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060{j\u0002`|0F0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010oR,\u0010\u0081\u0001\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060{j\u0002`|0F0q8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b\u007f\u0010r\u001a\u0005\b\u0080\u0001\u0010tR\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010oR#\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0q8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010r\u001a\u0005\b\u0085\u0001\u0010tR\u001e\u0010\u0088\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010oR!\u0010\u008a\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0q8\u0006¢\u0006\r\n\u0004\b\u0012\u0010r\u001a\u0005\b\u0089\u0001\u0010tR(\u0010\u008c\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0F0q8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u008b\u0001\u0010r\u001a\u0004\bU\u0010tR\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010oR\"\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170q8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u008f\u0001\u0010r\u001a\u0004\bx\u0010tR \u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0091\u00010q8\u0006¢\u0006\r\n\u0005\b\u0092\u0001\u0010r\u001a\u0004\bi\u0010tR \u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\"0q8\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010r\u001a\u0005\b\u0095\u0001\u0010tR#\u0010\u009a\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010q8\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010r\u001a\u0005\b\u0099\u0001\u0010tR#\u0010\u009d\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010q8\u0006¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010r\u001a\u0005\b\u009c\u0001\u0010tR(\u0010¢\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020 0\u009e\u00010b8\u0006¢\u0006\u000f\n\u0005\b\u009f\u0001\u0010e\u001a\u0006\b \u0001\u0010¡\u0001R \u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010q8\u0006¢\u0006\r\n\u0004\bN\u0010r\u001a\u0005\b¤\u0001\u0010tR)\u00107\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¦\u00010/0b8\u0016X\u0096\u0004¢\u0006\u000e\n\u0004\b\u0014\u0010e\u001a\u0006\b\u0087\u0001\u0010¡\u0001R\u001f\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020I0q8\u0006¢\u0006\r\n\u0004\bK\u0010r\u001a\u0005\b§\u0001\u0010tR\u001e\u0010©\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0001\u0010oR!\u0010«\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0q8\u0006¢\u0006\r\n\u0004\by\u0010r\u001a\u0005\bª\u0001\u0010t¨\u0006¬\u0001"}, d2 = {"Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/z;", "", "Landroidx/lifecycle/r1;", "Lvi0/l;", "globalState", "Lah0/f;", "coreClient", "Lah0/d;", "conversationClient", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y;", "chatFeedStateManager", "Lyi0/f;", "progressIndicatorManager", "<init>", "(Lvi0/l;Lah0/f;Lah0/d;Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y;Lyi0/f;)V", "Luj0/i$a;", "status", "", "q", "(Luj0/i$a;)V", "A", "()V", "R", "Lyi0/b;", "pagingItems", "c0", "(Lyi0/b;)V", "", "entryId", "Lui0/a$a;", "F", "(Ljava/lang/String;)Lui0/a$a;", "Lui0/a;", "entry", "", "i", "(Lui0/a;)Z", "start", "stop", "message", "Lkotlinx/coroutines/f2;", "W", "(Ljava/lang/String;)Lkotlinx/coroutines/f2;", "X", "()Lkotlinx/coroutines/f2;", "Landroid/content/Context;", "context", "", "Landroid/net/Uri;", "attachmentList", "U", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;)V", "Z", "(Ljava/lang/String;)V", "Ljj0/i;", "attachments", "Y", "(Ljava/util/List;)V", "includeRemoteConfiguration", "T", "(Lui0/a;Z)Lkotlinx/coroutines/f2;", "S", "(Lui0/a$a;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "optionItem", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "V", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "Lcom/salesforce/android/smi/common/api/Result;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "state", "B", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d0", "z", "result", "a0", "(Lcom/salesforce/android/smi/common/api/Result;)Lkotlin/Unit;", "entryList", "b0", "(Ljava/util/List;)Lkotlin/Unit;", "a", "Lah0/f;", "Lah0/d;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "c", "Ljava/util/logging/Logger;", "logger", "createConversationOnSubmit", "Lck0/e;", "e", "Lck0/e;", "navigation", "Lzm0/i;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "f", "Lzm0/i;", "_conversation", "", "g", "J", "K", "()J", "openedTimestamp", "Lzm0/d0;", "h", "Lzm0/d0;", "_draftMessage", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "E", "()Lkotlinx/coroutines/flow/StateFlow;", "draftMessage", "j", "_draftAttachments", "k", "D", "draftAttachments", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "l", "_remoteConfiguration", "m", "getRemoteConfiguration", "remoteConfiguration", "n", "_preChatSubmissionStatus", "o", "L", "preChatSubmissionStatus", "p", "_fallbackMessage", "G", "fallbackMessage", "r", "conversation", "s", "_pagedItems", "t", "pagedItems", "Lyi0/e$a;", "u", "networkIndicatorState", "v", "Q", "isWithinBusinessHours", "Lui0/a$d;", "w", "N", "queuePosition", "x", "M", "progressIndicator", "Ld9/i0;", "y", "C", "()Lzm0/i;", "conversationEntriesPagingData", "", "P", "unreadMessageCount", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "I", "loadingStateResult", "_lastOutboundEntry", "H", "lastOutboundEntry", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 GeneralUtilsExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/GeneralUtilsExtKt\n*L\n1#1,367:1\n32#2:368\n17#2:369\n19#2:373\n49#2:374\n51#2:378\n17#2:379\n19#2:383\n49#2:384\n51#2:388\n49#2:389\n51#2:393\n49#2:394\n51#2:398\n46#3:370\n51#3:372\n46#3:375\n51#3:377\n46#3:380\n51#3:382\n46#3:385\n51#3:387\n46#3:390\n51#3:392\n46#3:395\n51#3:397\n105#4:371\n105#4:376\n105#4:381\n105#4:386\n105#4:391\n105#4:396\n1#5:399\n1#5:429\n808#6,11:400\n1999#6,14:411\n28#7,4:425\n32#7:430\n*S KotlinDebug\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n93#1:368\n93#1:369\n93#1:373\n94#1:374\n94#1:378\n95#1:379\n95#1:383\n96#1:384\n96#1:388\n161#1:389\n161#1:393\n180#1:394\n180#1:398\n93#1:370\n93#1:372\n94#1:375\n94#1:377\n95#1:380\n95#1:382\n96#1:385\n96#1:387\n161#1:390\n161#1:392\n180#1:395\n180#1:397\n93#1:371\n94#1:376\n95#1:381\n96#1:386\n161#1:391\n180#1:396\n346#1:429\n323#1:400,11\n324#1:411,14\n346#1:425,4\n346#1:430\n*E\n"})
public final class z extends r1 implements uj0.i, zm0.l, p002gj0.a, sj0.a {
    public static final int F = 8;
    private static final String G = z.class.getName();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final zm0.i<List<FileAsset>> attachments;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<y.a> loadingStateResult;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final d0<ui0.a> _lastOutboundEntry;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<ui0.a> lastOutboundEntry;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ah0.f coreClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ah0.d conversationClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean createConversationOnSubmit;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final n1.e navigation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final zm0.i<Result<Conversation>> _conversation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long openedTimestamp;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final d0<String> _draftMessage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<String> draftMessage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final d0<List<Attachment>> _draftAttachments;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<List<Attachment>> draftAttachments;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final d0<Result<RemoteConfiguration>> _remoteConfiguration;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Result<RemoteConfiguration>> remoteConfiguration;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final d0<uj0.i.a> _preChatSubmissionStatus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<uj0.i.a> preChatSubmissionStatus;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final d0<String> _fallbackMessage;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<String> fallbackMessage;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Result<Conversation>> conversation;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private final d0<ChatFeedPagingState> _pagedItems;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<ChatFeedPagingState> pagedItems;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<yi0.e.a> networkIndicatorState;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Boolean> isWithinBusinessHours;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<ui0.a.d> queuePosition;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<ui0.a.d> progressIndicator;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    private final zm0.i<i0<ui0.a>> conversationEntriesPagingData;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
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
            return ComparisonsKt.compareValues(Long.valueOf(((vi0.a.b) t2).getTimestamp()), Long.valueOf(((vi0.a.b) t).getTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel", f = "ChatFeedViewModel.kt", i = {0, 1}, l = {338, 346}, m = "executeLoadingAction", n = {"state", "state"}, s = {"L$0", "L$0"}, v = 1)
    static final class d extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return z.this.B(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function2<y.a, Continuation<? super Unit>, Object>, SuspendFunction {
        e(Object obj) {
            super(2, obj, z.class, "executeLoadingAction", "executeLoadingAction(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedStateManager$ChatState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(y.a aVar, Continuation<? super Unit> continuation) {
            return ((z) ((CallableReference) this).receiver).B(aVar, continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lui0/a$d;", "progress", "Lyi0/b;", "paging", "<anonymous>", "(Lui0/a$d;Lyi0/b;)Lui0/a$d;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$progressIndicator$1", f = "ChatFeedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nChatFeedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel$progressIndicator$1\n+ 2 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,367:1\n148#2,8:368\n1#3:376\n*S KotlinDebug\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel$progressIndicator$1\n*L\n138#1:368,8\n138#1:376\n*E\n"})
    static final class f extends SuspendLambda implements Function3<ui0.a.d, ChatFeedPagingState, Continuation<? super ui0.a.d>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;

        f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ui0.a.d dVar, ChatFeedPagingState chatFeedPagingState, Continuation<? super ui0.a.d> continuation) {
            f fVar = z.this.new f(continuation);
            fVar.p = dVar;
            fVar.q = chatFeedPagingState;
            return fVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            ui0.a aVar;
            ui0.a.d dVarF;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ui0.a.d dVar = (ui0.a.d) this.p;
            d9.t<ui0.a> tVarB = ((ChatFeedPagingState) this.q).b();
            if (tVarB != null && (aVar = (ui0.a) CollectionsKt.firstOrNull(tVarB)) != null) {
                vi0.a.b bVar = aVar instanceof vi0.a.b ? (vi0.a.b) aVar : null;
                if (bVar == null || bVar.getIsOutboundEntry() || bVar.getTimestamp() <= dVar.getTimestamp()) {
                    aVar = null;
                }
                if (aVar != null && (dVarF = l2.b.f(dVar)) != null) {
                    return dVarF;
                }
            }
            return dVar;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$readEntry$1", f = "ChatFeedViewModel.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ui0.a.C0085a q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ui0.a.C0085a c0085a, Continuation<? super g> continuation) {
            super(2, continuation);
            this.q = c0085a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new g(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ah0.d dVar = z.this.conversationClient;
                ui0.a.C0085a c0085a = this.q;
                this.o = 1;
                if (dVar.h(c0085a, this) == coroutine_suspended) {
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
        Object o;
        int p;
        final /* synthetic */ ui0.a q;
        final /* synthetic */ boolean r;
        final /* synthetic */ z s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ui0.a aVar, boolean z, z zVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.q = aVar;
            this.r = z;
            this.s = zVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.q, this.r, this.s, continuation);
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
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationEntry conversationEntry = this.q;
                result = null;
                vi0.a.b bVar = conversationEntry instanceof vi0.a.b ? (vi0.a.b) conversationEntry : null;
                if (bVar != null) {
                    boolean z = this.r;
                    zVar = this.s;
                    if (z) {
                        Object value = zVar.getRemoteConfiguration().getValue();
                        Result.Success success = value instanceof Result.Success ? (Result.Success) value : null;
                        if (success == null || (remoteConfiguration = (RemoteConfiguration) success.getData()) == null) {
                            hVar = this;
                        } else {
                            c0 c0VarE = C0118f.e(zVar.conversationClient);
                            this.o = zVar;
                            this.p = 1;
                            obj = c0VarE.d(bVar, remoteConfiguration, this);
                            if (obj != coroutine_suspended) {
                                zVar2 = zVar;
                                result = (Result) obj;
                                hVar = this;
                                zVar = zVar2;
                            }
                        }
                        if (result != null) {
                            zVar.a0(result);
                        }
                    } else {
                        if (z) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c0 c0VarE2 = C0118f.e(zVar.conversationClient);
                        this.o = zVar;
                        this.p = 2;
                        hVar = this;
                        obj = c0.e(c0VarE2, bVar, null, hVar, 2, null);
                        if (obj != coroutine_suspended) {
                            zVar2 = zVar;
                            result = (Result) obj;
                            zVar = zVar2;
                            if (result != null) {
                                zVar.a0(result);
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                hVar = this;
            } else if (i == 1) {
                zVar2 = (z) this.o;
                ResultKt.throwOnFailure(obj);
                result = (Result) obj;
                hVar = this;
                zVar = zVar2;
                if (result != null) {
                    zVar.a0(result);
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar2 = (z) this.o;
                ResultKt.throwOnFailure(obj);
                hVar = this;
                result = (Result) obj;
                zVar = zVar2;
                if (result != null) {
                    zVar.a0(result);
                }
            }
            z zVar3 = hVar.s;
            ui0.a aVar = hVar.q;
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
        int o;
        final /* synthetic */ Context q;
        final /* synthetic */ List<Uri> r;
        final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(Context context, List<? extends Uri> list, String str, Continuation<? super i> continuation) {
            super(2, continuation);
            this.q = context;
            this.r = list;
            this.s = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new i(this.q, this.r, this.s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0VarE = C0118f.e(z.this.conversationClient);
                Context context = this.q;
                List<Uri> list = this.r;
                String str = this.s;
                this.o = 1;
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
            z.this.b0((List) com.salesforce.android.smi.common.api.ResultKt.getData((Result) obj));
            z.this.z();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$sendCancel$1", f = "ChatFeedViewModel.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ConversationEntry q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ConversationEntry conversationEntry, Continuation<? super j> continuation) {
            super(2, continuation);
            this.q = conversationEntry;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new j(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0VarE = C0118f.e(z.this.conversationClient);
                ConversationEntry conversationEntry = this.q;
                this.o = 1;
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
        int o;
        final /* synthetic */ String p;
        final /* synthetic */ z q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, z zVar, Continuation<? super k> continuation) {
            super(2, continuation);
            this.p = str;
            this.q = zVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!StringsKt.isBlank(this.p)) {
                    c0 c0VarE = C0118f.e(this.q.conversationClient);
                    String str = this.p;
                    this.o = 1;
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
            z zVar = this.q;
            zVar.a0((Result) obj);
            zVar.z();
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
        int o;
        final /* synthetic */ OptionItem q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(OptionItem optionItem, Continuation<? super l> continuation) {
            super(2, continuation);
            this.q = optionItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new l(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0VarE = C0118f.e(z.this.conversationClient);
                OptionItem optionItem = this.q;
                this.o = 1;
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
            z.this.a0((Result) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$sendTypingEvent$1", f = "ChatFeedViewModel.kt", i = {}, l = {225}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new m(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ah0.d dVar = z.this.conversationClient;
                this.o = 1;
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class n implements zm0.i<FallbackMessageConfiguration> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n1#1,49:1\n18#2:50\n19#2:52\n95#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$n$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$filter$1$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0006a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0006a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0006a c0006a;
                if (continuation instanceof C0006a) {
                    c0006a = (C0006a) continuation;
                    int i = c0006a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0006a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0006a = new C0006a(continuation);
                    }
                } else {
                    c0006a = new C0006a(continuation);
                }
                Object obj2 = c0006a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0006a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    FallbackMessageConfiguration fallbackMessageConfiguration = (FallbackMessageConfiguration) obj;
                    if (fallbackMessageConfiguration.isEnabled() && fallbackMessageConfiguration.getContent() != null) {
                        c0006a.p = 1;
                        if (jVar.emit(obj, c0006a) == coroutine_suspended) {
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

        public n(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class o implements zm0.i<Object> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$o$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$filterIsInstance$1$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0007a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0007a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0007a c0007a;
                if (continuation instanceof C0007a) {
                    c0007a = (C0007a) continuation;
                    int i = c0007a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0007a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0007a = new C0007a(continuation);
                    }
                } else {
                    c0007a = new C0007a(continuation);
                }
                Object obj2 = c0007a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0007a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    if (obj instanceof Result.Success) {
                        c0007a.p = 1;
                        if (jVar.emit(obj, c0007a) == coroutine_suspended) {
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

        public o(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class p implements zm0.i<FallbackMessageConfiguration> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n1#1,49:1\n50#2:50\n94#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$p$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$map$1$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0008a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0008a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0008a c0008a;
                if (continuation instanceof C0008a) {
                    c0008a = (C0008a) continuation;
                    int i = c0008a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0008a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0008a = new C0008a(continuation);
                    }
                } else {
                    c0008a = new C0008a(continuation);
                }
                Object obj2 = c0008a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0008a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    FallbackMessageConfiguration fallbackMessage = ((RemoteConfiguration) ((Result.Success) obj).getData()).getFallbackMessage();
                    c0008a.p = 1;
                    if (jVar.emit(fallbackMessage, c0008a) == coroutine_suspended) {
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

        public p(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class q implements zm0.i<String> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n1#1,49:1\n50#2:50\n96#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$q$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$map$2$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0009a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0009a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0009a c0009a;
                if (continuation instanceof C0009a) {
                    c0009a = (C0009a) continuation;
                    int i = c0009a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0009a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0009a = new C0009a(continuation);
                    }
                } else {
                    c0009a = new C0009a(continuation);
                }
                Object obj2 = c0009a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0009a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    String content = ((FallbackMessageConfiguration) obj).getContent();
                    c0009a.p = 1;
                    if (jVar.emit(content, c0009a) == coroutine_suspended) {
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

        public q(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class r implements zm0.i<Integer> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n1#1,49:1\n50#2:50\n161#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$r$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$map$3$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0010a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0010a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0010a c0010a;
                if (continuation instanceof C0010a) {
                    c0010a = (C0010a) continuation;
                    int i = c0010a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0010a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0010a = new C0010a(continuation);
                    }
                } else {
                    c0010a = new C0010a(continuation);
                }
                Object obj2 = c0010a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0010a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    Conversation conversation = (Conversation) com.salesforce.android.smi.common.api.ResultKt.getData((Result) obj);
                    Integer numBoxInt = Boxing.boxInt(conversation != null ? conversation.getUnreadMessageCount() : 0);
                    c0010a.p = 1;
                    if (jVar.emit(numBoxInt, c0010a) == coroutine_suspended) {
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

        public r(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class s implements zm0.i<List<? extends FileAsset>> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n50#2:50\n181#3,7:51\n808#4,11:58\n1068#4:69\n1617#4,9:70\n1869#4:79\n1870#4:81\n1626#4:82\n1#5:80\n*S KotlinDebug\n*F\n+ 1 ChatFeedViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedViewModel\n*L\n182#1:58,11\n183#1:69\n184#1:70,9\n184#1:79\n184#1:81\n184#1:82\n184#1:80\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.z$s$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$special$$inlined$map$4$2", f = "ChatFeedViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0011a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0011a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0011a c0011a;
                List listEmptyList;
                List listE;
                if (continuation instanceof C0011a) {
                    c0011a = (C0011a) continuation;
                    int i = c0011a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0011a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0011a = new C0011a(continuation);
                    }
                } else {
                    c0011a = new C0011a(continuation);
                }
                Object obj2 = c0011a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0011a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.a;
                    d9.t<ui0.a> tVarB = ((ChatFeedPagingState) obj).b();
                    if (tVarB == null || (listE = tVarB.e()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (T t : listE) {
                            if (t instanceof vi0.a.b) {
                                arrayList.add(t);
                            }
                        }
                        List listSortedWith = CollectionsKt.sortedWith(arrayList, new c());
                        if (listSortedWith != null) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it = listSortedWith.iterator();
                            while (it.hasNext()) {
                                StaticContentFormat.AttachmentsFormat attachmentsFormatF = l2.g.f((vi0.a.b) it.next());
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
                    c0011a.p = 1;
                    if (jVar.emit(listEmptyList, c0011a) == coroutine_suspended) {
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

        public s(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$submitForm$1$1", f = "ChatFeedViewModel.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class t extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Message.FormMessage q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(Message.FormMessage formMessage, Continuation<? super t> continuation) {
            super(2, continuation);
            this.q = formMessage;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new t(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0VarE = C0118f.e(z.this.conversationClient);
                Message.FormMessage formMessage = this.q;
                this.o = 1;
                if (c0VarE.i(formMessage, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ck0.e.a.a(z.this.navigation, null, 1, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedViewModel$updateRemoteConfiguration$1", f = "ChatFeedViewModel.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class u extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object o;
        int p;

        u(Continuation<? super u> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new u(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            d0 d0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var2 = z.this._remoteConfiguration;
                ah0.f fVar = z.this.coreClient;
                this.o = d0Var2;
                this.p = 1;
                Object objB = fVar.b(this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objB;
                d0Var = d0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0Var = (d0) this.o;
                ResultKt.throwOnFailure(obj);
            }
            d0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public z(@NotNull vi0.l lVar, @NotNull ah0.f fVar, @NotNull ah0.d dVar, @NotNull y yVar, @NotNull yi0.f fVar2) {
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(fVar, "coreClient");
        Intrinsics.checkNotNullParameter(dVar, "conversationClient");
        Intrinsics.checkNotNullParameter(yVar, "chatFeedStateManager");
        Intrinsics.checkNotNullParameter(fVar2, "progressIndicatorManager");
        this.coreClient = fVar;
        this.conversationClient = dVar;
        this.logger = Logger.getLogger(G);
        this.createConversationOnSubmit = lVar.getUiConfiguration().getCreateConversationOnSubmit();
        this.navigation = lVar;
        zm0.i<Result<Conversation>> iVarA = dVar.a();
        this._conversation = iVarA;
        long jD = C0118f.d(dVar);
        this.openedTimestamp = jD;
        d0<String> d0VarA = s0.a("");
        this._draftMessage = d0VarA;
        this.draftMessage = zm0.k.c(d0VarA);
        d0<List<Attachment>> d0VarA2 = s0.a(CollectionsKt.emptyList());
        this._draftAttachments = d0VarA2;
        this.draftAttachments = zm0.k.c(d0VarA2);
        zm0.i<Result<RemoteConfiguration>> iVarA2 = l2.f.a(fVar);
        p0 p0VarA = s1.a(this);
        Result.Loading loading = Result.Loading.INSTANCE;
        d0<Result<RemoteConfiguration>> d0VarF = l2.k.f(iVarA2, p0VarA, loading);
        this._remoteConfiguration = d0VarF;
        p0 p0VarA2 = s1.a(this);
        n0.a aVar = n0.a;
        this.remoteConfiguration = zm0.k.e0(d0VarF, p0VarA2, aVar.d(), loading);
        d0<uj0.i.a> d0VarA3 = s0.a(uj0.i.a.Unsubmitted);
        this._preChatSubmissionStatus = d0VarA3;
        this.preChatSubmissionStatus = zm0.k.c(d0VarA3);
        d0<String> d0VarF2 = l2.k.f(new q(new n(new p(new o(getRemoteConfiguration())))), s1.a(this), null);
        this._fallbackMessage = d0VarF2;
        StateFlow<String> stateFlowC = zm0.k.c(d0VarF2);
        this.fallbackMessage = stateFlowC;
        this.conversation = zm0.k.e0(iVarA, s1.a(this), aVar.d(), loading);
        d0<ChatFeedPagingState> d0VarA4 = s0.a(new ChatFeedPagingState(null, null, null, 7, null));
        this._pagedItems = d0VarA4;
        this.pagedItems = zm0.k.c(d0VarA4);
        this.networkIndicatorState = zm0.k.e0(l2.f.c(fVar, s1.a(this)), s1.a(this), aVar.d(), yi0.e.a.None);
        this.isWithinBusinessHours = zm0.k.e0(l2.f.b(fVar, jD), s1.a(this), aVar.d(), Boolean.TRUE);
        this.queuePosition = zm0.k.e0(fVar2.g(), s1.a(this), aVar.d(), (Object) null);
        this.progressIndicator = zm0.k.e0(zm0.k.m(fVar2.f(), k(), new f(null)), s1.a(this), aVar.d(), (Object) null);
        this.conversationEntriesPagingData = C0118f.b(dVar, a());
        this.unreadMessageCount = zm0.k.e0(new r(iVarA), s1.a(this), aVar.d(), 0);
        this.attachments = new s(k());
        this.loadingStateResult = zm0.k.e0(yVar.c(getRemoteConfiguration(), stateFlowC, a(), L(), k(), new e(this)), s1.a(this), aVar.d(), y.a.Loading);
        d0<ui0.a> d0VarA5 = s0.a((Object) null);
        this._lastOutboundEntry = d0VarA5;
        this.lastOutboundEntry = zm0.k.c(d0VarA5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit a0(Result<? extends ConversationEntry> result) {
        ConversationEntry conversationEntry = (ConversationEntry) com.salesforce.android.smi.common.api.ResultKt.getData(result);
        if (conversationEntry == null) {
            return null;
        }
        ui0.a aVar = (ui0.a) this._lastOutboundEntry.getValue();
        Long lValueOf = aVar != null ? Long.valueOf(aVar.getTimestamp()) : null;
        if (lValueOf == null || conversationEntry.getTimestamp() > lValueOf.longValue()) {
            this._lastOutboundEntry.setValue(l2.g.b(conversationEntry));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit b0(List<? extends Result<? extends ConversationEntry>> entryList) {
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
                return a0(success);
            }
        }
        return null;
    }

    private final f2 d0() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new u(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        this._draftMessage.setValue("");
        this._draftAttachments.setValue(CollectionsKt.emptyList());
    }

    public final void A() {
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
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(@org.jetbrains.annotations.NotNull com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.android.smi.ui.internal.screens.chatfeed.z.B(com.salesforce.android.smi.ui.internal.screens.chatfeed.y$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final zm0.i<i0<ui0.a>> C() {
        return this.conversationEntriesPagingData;
    }

    @NotNull
    public final StateFlow<List<Attachment>> D() {
        return this.draftAttachments;
    }

    @NotNull
    public final StateFlow<String> E() {
        return this.draftMessage;
    }

    @Override // zm0.l
    @Nullable
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public ui0.a.C0085a g(@NotNull String entryId) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        return ((ChatFeedPagingState) k().getValue()).a(entryId);
    }

    @NotNull
    public final StateFlow<String> G() {
        return this.fallbackMessage;
    }

    @NotNull
    public final StateFlow<ui0.a> H() {
        return this.lastOutboundEntry;
    }

    @NotNull
    public final StateFlow<y.a> I() {
        return this.loadingStateResult;
    }

    @NotNull
    public final StateFlow<yi0.e.a> J() {
        return this.networkIndicatorState;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final long getOpenedTimestamp() {
        return this.openedTimestamp;
    }

    @NotNull
    public StateFlow<uj0.i.a> L() {
        return this.preChatSubmissionStatus;
    }

    @NotNull
    public final StateFlow<ui0.a.d> M() {
        return this.progressIndicator;
    }

    @NotNull
    public final StateFlow<ui0.a.d> N() {
        return this.queuePosition;
    }

    @NotNull
    public final StateFlow<Integer> P() {
        return this.unreadMessageCount;
    }

    @NotNull
    public final StateFlow<Boolean> Q() {
        return this.isWithinBusinessHours;
    }

    public final void R() {
        RemoteConfiguration remoteConfiguration = (RemoteConfiguration) com.salesforce.android.smi.common.api.ResultKt.getData((Result) getRemoteConfiguration().getValue());
        Boolean boolValueOf = remoteConfiguration != null ? Boolean.valueOf(l2.z.b(remoteConfiguration)) : null;
        this.logger.log(Level.INFO, "onMidSessionStart - isOnlyHiddenPreChatEnabled: " + boolValueOf);
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            this.navigation.b(n1.a.SessionStart);
        } else {
            q(uj0.i.a.Submitted);
        }
    }

    public final void S(@NotNull ui0.a.C0085a entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (((entry instanceof vi0.a.b) || (entry instanceof vi0.a.C0092a)) && entry.getStatus() != ConversationEntryStatus.Read && !entry.getSender().isLocal() && (entry.getPayload() instanceof EntryPayload.MessagePayload)) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new g(entry, null), 3, (Object) null);
            this.logger.log(Level.INFO, "Read Entry: " + entry.getEntryId() + " - " + entry.getEntryType());
        }
    }

    @NotNull
    public final f2 T(@NotNull ui0.a entry, boolean includeRemoteConfiguration) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new h(entry, includeRemoteConfiguration, this, null), 3, (Object) null);
    }

    public final void U(@NotNull Context context, @NotNull List<? extends Uri> attachmentList, @Nullable String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attachmentList, "attachmentList");
        if (attachmentList.size() != 1) {
            if (message != null) {
                W(message);
            }
            message = null;
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new i(context, attachmentList, message, null), 3, (Object) null);
        this.logger.log(Level.INFO, "Send Attachments: " + attachmentList);
    }

    public final void V(@NotNull ConversationEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new j(entry, null), 3, (Object) null);
    }

    @NotNull
    public final f2 W(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f2 f2VarD = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new k(message, this, null), 3, (Object) null);
        this.logger.log(Level.INFO, "Send Message: " + message);
        return f2VarD;
    }

    @NotNull
    public final f2 X() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new m(null), 3, (Object) null);
    }

    public final void Y(@NotNull List<Attachment> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        this._draftAttachments.setValue(attachments);
    }

    public final void Z(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this._draftMessage.setValue(message);
    }

    @Override // uj0.i, sj0.a
    @NotNull
    public StateFlow<Result<Conversation>> a() {
        return this.conversation;
    }

    @Override // sj0.a
    @Nullable
    public Object b(@NotNull Continuation<? super Result<Unit>> continuation) {
        return this.conversationClient.b(continuation);
    }

    public final void c0(@NotNull ChatFeedPagingState pagingItems) {
        Intrinsics.checkNotNullParameter(pagingItems, "pagingItems");
        this._pagedItems.setValue(pagingItems);
    }

    @Override // sj0.a
    public void d(@NotNull OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "optionItem");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new l(optionItem, null), 3, (Object) null);
    }

    @Override // uj0.i
    @NotNull
    public StateFlow<Result<RemoteConfiguration>> getRemoteConfiguration() {
        return this.remoteConfiguration;
    }

    @Override // zm0.l
    public boolean i(@NotNull ui0.a entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        ui0.a.C0085a c0085a = entry instanceof ui0.a.C0085a ? (ui0.a.C0085a) entry : null;
        Message messageE = c0085a != null ? l2.g.e(c0085a) : null;
        Message.FormMessage formMessage = messageE instanceof Message.FormMessage ? (Message.FormMessage) messageE : null;
        if (formMessage == null) {
            return false;
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new t(formMessage, null), 3, (Object) null);
        return true;
    }

    @Override // sj0.a
    @NotNull
    public StateFlow<ChatFeedPagingState> k() {
        return this.pagedItems;
    }

    @Override // p002gj0.a
    @NotNull
    public zm0.i<List<FileAsset>> p() {
        return this.attachments;
    }

    @Override // uj0.i
    public void q(@NotNull uj0.i.a status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this._preChatSubmissionStatus.setValue(status);
    }

    public final void start() {
        this.coreClient.j(s1.a(this));
        this.logger.log(Level.INFO, "Start Stream");
    }

    public final void stop() {
        this.coreClient.stop();
        this.logger.log(Level.INFO, "Stop Stream");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ z(vi0.l lVar, ah0.f fVar, ah0.d dVar, y yVar, yi0.f fVar2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        ah0.f coreClient = (i2 & 2) != 0 ? lVar.getCoreClient() : fVar;
        ah0.d conversationClient = (i2 & 4) != 0 ? lVar.getConversationClient() : dVar;
        this(lVar, coreClient, conversationClient, (i2 & 8) != 0 ? new y(null, 1, null) : yVar, (i2 & 16) != 0 ? new yi0.f(conversationClient) : fVar2);
    }
}
