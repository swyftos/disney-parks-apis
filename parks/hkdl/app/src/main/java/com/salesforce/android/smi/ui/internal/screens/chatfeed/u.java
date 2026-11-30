package com.salesforce.android.smi.ui.internal.screens.chatfeed;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.layout.e3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.lifecycle.e0;
import androidx.navigation.f0;
import c0.d2;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AgentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import com.twobigears.audio360.AudioEngine;
import g1.c7;
import g1.g7;
import g1.u7;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.m2;
import k1.n3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import oj0.ChatFeedPagingState;
import p003zj0.Attachment;
import q2.j0;
import q2.t0;
import u2.d0;
import w8.i0;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aº\u0001\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\b2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aw\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042B\u0010\u001d\u001a>\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00050\u001aH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001ao\u0010 \u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b2B\u0010\u001d\u001a>\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00050\u001aH\u0003¢\u0006\u0004\b \u0010!\u001a\u0088\u0003\u0010:\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\n\u0010)\u001a\u00060'j\u0002`(2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\b2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\b2\u001e\u0010,\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*\u0012\u0004\u0012\u00020\u00050\u001a2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00050\b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00050\b2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00050\b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u00105\u001a\u00020\u000e2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002060*2\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b2\u001a\b\u0002\u00109\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002060*\u0012\u0004\u0012\u00020\u00050\bH\u0001¢\u0006\u0004\b:\u0010;\u001a\u001d\u0010<\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b<\u0010=\"\u001c\u0010B\u001a\n ?*\u0004\u0018\u00010>0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006N²\u0006\u000e\u0010D\u001a\u0004\u0018\u00010C8\nX\u008a\u0084\u0002²\u0006\u000e\u0010E\u001a\u0004\u0018\u00010C8\nX\u008a\u0084\u0002²\u0006\u000e\u0010F\u001a\u0004\u0018\u00010\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010H\u001a\u00020G8\nX\u008a\u0084\u0002²\u0006\f\u0010J\u001a\u00020I8\nX\u008a\u0084\u0002²\u0006\f\u0010L\u001a\u00020K8\nX\u008a\u0084\u0002²\u0006\u000e\u0010M\u001a\u0004\u0018\u00010%8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u0012\u00107\u001a\b\u0012\u0004\u0012\u0002060*8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/navigation/f0;", "backStackEntry", "Llj0/l;", "globalState", "Lkotlin/Function0;", "", "navigateBack", "navigateToOptions", "Lkotlin/Function1;", "Lsk0/a;", "Lkotlin/ParameterName;", "name", "mode", "navigateToPreChat", "", "attachmentId", "navigateToAttachmentViewer", "entryId", "navigateToForm", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/z;", "sharedViewModel", "openToEntryId", "F", "(Landroidx/navigation/f0;Llj0/l;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/z;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "chatState", "Lkotlin/Function2;", "showSnackBar", "currentState", "content", "z", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "u", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/x;", "state", "Lx8/b;", "Lkj0/a;", "pagingItems", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AgentConfiguration;", "agentConfiguration", "", "Landroid/net/Uri;", "onSend", "Lkj0/a$a;", "onRead", "onRetry", "onMidSessionStart", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "onSelection", "onCancel", "sendTypingEvent", "draftMessage", "Lzj0/i;", "draftAttachments", "onDraftMessageChanged", "onDraftAttachmentsChanged", "X", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/x;Lx8/b;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "b0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "Lkj0/a$d;", "progressIndicator", "queuePosition", "fallbackMessage", "", "unreadMessageCount", "Loj0/e$a;", "networkIndicatorState", "", "businessHours", "lastOutboundEntry", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleResumePauseEffectScope\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,320:1\n1282#2,6:321\n1282#2,6:327\n1282#2,6:334\n1282#2,6:340\n1282#2,6:346\n1282#2,6:352\n1282#2,6:358\n1282#2,6:364\n1282#2,6:371\n1282#2,6:433\n1282#2,6:439\n1282#2,6:445\n1282#2,6:451\n1282#2,6:457\n1282#2,6:463\n1282#2,6:469\n1282#2,6:475\n1282#2,6:481\n1282#2,6:487\n75#3:333\n75#3:370\n87#4:377\n84#4,9:378\n94#4:417\n80#5,6:387\n87#5,3:402\n90#5,2:411\n94#5:416\n391#6,9:393\n400#6,3:413\n4360#7,6:405\n713#8,5:418\n85#9:423\n85#9:424\n85#9:425\n85#9:426\n85#9:427\n85#9:428\n85#9:429\n85#9:430\n85#9:431\n85#9:432\n*S KotlinDebug\n*F\n+ 1 ChatFeedScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedScreenKt\n*L\n62#1:321,6\n66#1:327,6\n77#1:334,6\n179#1:340,6\n203#1:346,6\n206#1:352,6\n239#1:358,6\n240#1:364,6\n261#1:371,6\n115#1:433,6\n130#1:439,6\n133#1:445,6\n134#1:451,6\n135#1:457,6\n136#1:463,6\n137#1:469,6\n138#1:475,6\n142#1:481,6\n143#1:487,6\n76#1:333\n242#1:370\n257#1:377\n257#1:378,9\n257#1:417\n257#1:387,6\n257#1:402,3\n257#1:411,2\n257#1:416\n257#1:393,9\n257#1:413,3\n257#1:405,6\n70#1:418,5\n79#1:423\n80#1:424\n81#1:425\n82#1:426\n83#1:427\n84#1:428\n85#1:429\n86#1:430\n90#1:431\n91#1:432\n*E\n"})
public final class u {
    private static final Logger a = Logger.getLogger("ChatFeedScreen");

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        a(Object obj) {
            super(0, obj, z.class, "dismissFallbackMessage", "dismissFallbackMessage()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m28invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m28invoke() {
            ((z) ((CallableReference) this).receiver).N();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<List<? extends Attachment>, Unit> {
        b(Object obj) {
            super(1, obj, z.class, "updateDraftAttachments", "updateDraftAttachments(Ljava/util/List;)V", 0);
        }

        public final void a(List<Attachment> list) {
            Intrinsics.checkNotNullParameter(list, "p0");
            ((z) ((CallableReference) this).receiver).m0(list);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function1<kj0.a.a, Unit> {
        c(Object obj) {
            super(1, obj, z.class, "readEntry", "readEntry(Lcom/salesforce/android/smi/ui/ChatFeedEntry$ConversationEntryModel;)V", 0);
        }

        public final void a(kj0.a.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "p0");
            ((z) ((CallableReference) this).receiver).e0(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kj0.a.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        d(Object obj) {
            super(0, obj, z.class, "onMidSessionStart", "onMidSessionStart()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m29invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m29invoke() {
            ((z) ((CallableReference) this).receiver).d0();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<OptionItem, Unit> {
        e(Object obj) {
            super(1, obj, z.class, "sendReply", "sendReply(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;)V", 0);
        }

        public final void a(OptionItem optionItem) {
            Intrinsics.checkNotNullParameter(optionItem, "p0");
            ((z) ((CallableReference) this).receiver).d(optionItem);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((OptionItem) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<ConversationEntry, Unit> {
        f(Object obj) {
            super(1, obj, z.class, "sendCancel", "sendCancel(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", 0);
        }

        public final void a(ConversationEntry conversationEntry) {
            Intrinsics.checkNotNullParameter(conversationEntry, "p0");
            ((z) ((CallableReference) this).receiver).h0(conversationEntry);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ConversationEntry) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function1<String, Unit> {
        g(Object obj) {
            super(1, obj, z.class, "updateDraftMessage", "updateDraftMessage(Ljava/lang/String;)V", 0);
        }

        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((z) ((CallableReference) this).receiver).n0(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/salesforce/android/smi/ui/internal/screens/chatfeed/u$h", "Lq5/k;", "", "runPauseOrOnDisposeEffect", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleResumePauseEffectScope$onPauseOrDispose$1\n+ 2 ChatFeedScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedScreenKt\n*L\n1#1,716:1\n71#2,3:717\n*E\n"})
    public static final class h implements q5.k {
        final /* synthetic */ q5.l a;
        final /* synthetic */ z b;

        public h(q5.l lVar, z zVar) {
            this.a = lVar;
            this.b = zVar;
        }

        public void runPauseOrOnDisposeEffect() {
            u.a.log(Level.INFO, "Lifecycle: Paused");
            this.b.l0();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class i extends FunctionReferenceImpl implements Function1<ChatFeedPagingState, Unit> {
        i(Object obj) {
            super(1, obj, z.class, "updatePagingItems", "updatePagingItems(Lcom/salesforce/android/smi/ui/internal/common/domain/ChatFeedPagingState;)V", 0);
        }

        public final void a(ChatFeedPagingState chatFeedPagingState) {
            Intrinsics.checkNotNullParameter(chatFeedPagingState, "p0");
            ((z) ((CallableReference) this).receiver).q0(chatFeedPagingState);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ChatFeedPagingState) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j implements PointerInputEventHandler {
        final /* synthetic */ d2.i a;

        j(d2.i iVar) {
            this.a = iVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(d2.i iVar, e2.e eVar) {
            d2.i.n(iVar, false, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final d2.i iVar = this.a;
            Object objK = d2.k(j0Var, (Function1) null, (Function1) null, (Function3) null, new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.v
                public final Object invoke(Object obj) {
                    return u.j.b(iVar, (e2.e) obj);
                }
            }, continuation, 7, (Object) null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class k {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y.a.values().length];
            try {
                iArr[y.a.Loading.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.a.PreChat.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y.a.FallbackMessage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[y.a.Closed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[y.a.PreChatSubmitted.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[y.a.MidSessionPreChatRequired.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[y.a.MidSessionPreChatSubmitted.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[y.a.ChatFeed.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(boolean z, final Function0 function0, e3 e3Var, Function1 function1, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(e3Var, "$this$ScreenScaffold");
        Intrinsics.checkNotNullParameter(function1, "it");
        if ((i2 & 6) == 0) {
            i3 = (composer.changed(e3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (composer.g((i3 & 131) != 130, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1313617072, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedContainer.<anonymous> (ChatFeedScreen.kt:180)");
            }
            y.d.e(e3Var, !z, (Modifier) null, androidx.compose.animation.f.o((h0) null, 0.0f, 3, (Object) null), androidx.compose.animation.j.a.a(), (String) null, s1.v.e(-2069022328, true, new Function3() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return u.C(function0, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, (i3 & 14) | 1575936, 18);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(Function0 function0, y.e eVar, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-2069022328, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedContainer.<anonymous>.<anonymous> (ChatFeedScreen.kt:185)");
        }
        b0(function0, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(y.a aVar, Function4 function4, Function1 function1, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(function1, "showSnackBar");
        if ((i2 & 6) == 0) {
            i2 |= composer.R(function1) ? 4 : 2;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(740954714, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedContainer.<anonymous> (ChatFeedScreen.kt:189)");
            }
            u(aVar, function1, function4, composer, (i2 << 3) & 112);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(y.a aVar, Function0 function0, Function0 function1, Function4 function4, int i2, Composer composer, int i3) {
        z(aVar, function0, function1, function4, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void F(final f0 f0Var, final lj0.l lVar, final Function0<Unit> function0, final Function0<Unit> function1, final Function1<? super p000sk0.a, Unit> function2, final Function1<? super String, Unit> function3, final Function1<? super String, Unit> function4, final z zVar, String str, Composer composer, final int i2, final int i3) {
        int i4;
        String string;
        Composer composer2;
        final String str2;
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(function0, "navigateBack");
        Intrinsics.checkNotNullParameter(function1, "navigateToOptions");
        Intrinsics.checkNotNullParameter(function2, "navigateToPreChat");
        Intrinsics.checkNotNullParameter(function3, "navigateToAttachmentViewer");
        Intrinsics.checkNotNullParameter(function4, "navigateToForm");
        Intrinsics.checkNotNullParameter(zVar, "sharedViewModel");
        Composer composerD = composer.D(1708916132);
        if ((i2 & 6) == 0) {
            i4 = (composerD.R(f0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.R(lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerD.R(function0) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerD.R(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerD.R(function3) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerD.R(function4) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= composerD.R(zVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0) {
                string = str;
                int i5 = composerD.changed(string) ? 67108864 : 33554432;
                i4 |= i5;
            } else {
                string = str;
            }
            i4 |= i5;
        } else {
            string = str;
        }
        if (composerD.g((38347923 & i4) != 38347922, i4 & 1)) {
            composerD.S();
            if ((i2 & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                    i4 &= -234881025;
                }
            } else if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                Bundle bundleB = f0Var.b();
                string = bundleB != null ? bundleB.getString("entryId") : null;
                i4 &= -234881025;
            }
            String str3 = string;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1708916132, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedRoute (ChatFeedScreen.kt:60)");
            }
            boolean z = (i4 & 896) == 256;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.a
                    public final Object invoke() {
                        return u.G(function0);
                    }
                };
                composerD.I(objO);
            }
            d.m.g(false, (Function0) objO, composerD, 0, 1);
            Unit unit = Unit.INSTANCE;
            boolean zR = composerD.R(zVar);
            Object objO2 = composerD.O();
            if (zR || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.l
                    public final Object invoke(Object obj) {
                        return u.H(zVar, (q5.l) obj);
                    }
                };
                composerD.I(objO2);
            }
            q5.j.i(unit, (e0) null, (Function1) objO2, composerD, 6, 2);
            final Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            ln0.i<i0<kj0.a>> iVarP = zVar.P();
            boolean zR2 = composerD.R(zVar);
            Object objO3 = composerD.O();
            if (zR2 || objO3 == Composer.a.a()) {
                objO3 = new i(zVar);
                composerD.I(objO3);
            }
            final x8.b<kj0.a> bVarB = i2.i.b(iVarP, (KFunction) objO3, composerD, 0);
            n3 n3VarA = q5.a.a(zVar.Z(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA2 = q5.a.a(zVar.a0(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            final n3 n3VarA3 = q5.a.a(zVar.T(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA4 = q5.a.a(zVar.b0(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA5 = q5.a.a(zVar.W(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA6 = q5.a.a(zVar.c0(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA7 = q5.a.a(zVar.U(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA8 = q5.a.a(zVar.V(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            long openedTimestamp = zVar.getOpenedTimestamp();
            final n3 n3VarA9 = q5.a.a(zVar.R(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            final n3 n3VarA10 = q5.a.a(zVar.Q(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            final ChatFeedState chatFeedState = new ChatFeedState(I(n3VarA8), openedTimestamp, lVar.getUiConfiguration().b(), Q(n3VarA), R(n3VarA2), T(n3VarA4), U(n3VarA5), V(n3VarA6), str3, W(n3VarA7));
            int i6 = i4 >> 3;
            z(I(n3VarA8), function0, function1, s1.v.e(-950054255, true, new Function4() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.m
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return u.L(chatFeedState, zVar, bVarB, lVar, function2, function3, function4, context, n3VarA3, n3VarA9, n3VarA10, (Function1) obj, (y.a) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerD, 54), composerD, (i6 & 112) | 3072 | (i6 & 896));
            composer2 = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str2 = str3;
        } else {
            composer2 = composerD;
            composer2.r();
            str2 = string;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.n
                public final Object invoke(Object obj, Object obj2) {
                    return u.P(f0Var, lVar, function0, function1, function2, function3, function4, zVar, str2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q5.k H(z zVar, q5.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "$this$LifecycleResumeEffect");
        a.log(Level.INFO, "Lifecycle: Resumed");
        zVar.k0();
        return new h(lVar, zVar);
    }

    private static final y.a I(n3<? extends y.a> n3Var) {
        return (y.a) n3Var.getValue();
    }

    private static final String J(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final List<Attachment> K(n3<? extends List<Attachment>> n3Var) {
        return (List) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit L(ChatFeedState chatFeedState, final z zVar, x8.b bVar, lj0.l lVar, Function1 function1, Function1 function2, Function1 function3, final Context context, n3 n3Var, n3 n3Var2, n3 n3Var3, Function1 function4, y.a aVar, Composer composer, int i2) throws NoWhenBranchMatchedException {
        int i3;
        Intrinsics.checkNotNullParameter(function4, "showSnackBar");
        Intrinsics.checkNotNullParameter(aVar, "currentState");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.R(function4) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.z(aVar.ordinal()) ? 32 : 16;
        }
        if (composer.g((i3 & 147) != 146, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-950054255, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedRoute.<anonymous> (ChatFeedScreen.kt:107)");
            }
            a.log(Level.INFO, "Current chat state: " + aVar);
            switch (k.a[aVar.ordinal()]) {
                case 1:
                case 2:
                    composer.v(1825901254);
                    dk0.p.c(chatFeedState.j(), composer, 0);
                    composer.t();
                    break;
                case 3:
                    composer.v(1825904420);
                    String strS = S(n3Var);
                    boolean zR = composer.R(zVar);
                    Object objO = composer.O();
                    if (zR || objO == Composer.a.a()) {
                        objO = new a(zVar);
                        composer.I(objO);
                    }
                    bk0.f.d(null, strS, (KFunction) objO, null, composer, 0, 9);
                    composer.t();
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    composer.v(1825917029);
                    AgentConfiguration agentConfigurationA = lVar.getUiConfiguration().a();
                    boolean zR2 = composer.R(zVar) | composer.R(context);
                    Object objO2 = composer.O();
                    if (zR2 || objO2 == Composer.a.a()) {
                        objO2 = new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.o
                            public final Object invoke(Object obj, Object obj2) {
                                return u.M(zVar, context, (String) obj, (List) obj2);
                            }
                        };
                        composer.I(objO2);
                    }
                    Function2 function5 = (Function2) objO2;
                    boolean zR3 = composer.R(zVar);
                    Object objO3 = composer.O();
                    if (zR3 || objO3 == Composer.a.a()) {
                        objO3 = new c(zVar);
                        composer.I(objO3);
                    }
                    Function1 function6 = (KFunction) objO3;
                    boolean zR4 = composer.R(zVar);
                    Object objO4 = composer.O();
                    if (zR4 || objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.p
                            public final Object invoke(Object obj) {
                                return u.N(zVar, (kj0.a.a) obj);
                            }
                        };
                        composer.I(objO4);
                    }
                    Function1 function7 = (Function1) objO4;
                    boolean zR5 = composer.R(zVar);
                    Object objO5 = composer.O();
                    if (zR5 || objO5 == Composer.a.a()) {
                        objO5 = new d(zVar);
                        composer.I(objO5);
                    }
                    Function0 function0 = (KFunction) objO5;
                    boolean zR6 = composer.R(zVar);
                    Object objO6 = composer.O();
                    if (zR6 || objO6 == Composer.a.a()) {
                        objO6 = new e(zVar);
                        composer.I(objO6);
                    }
                    Function1 function8 = (KFunction) objO6;
                    boolean zR7 = composer.R(zVar);
                    Object objO7 = composer.O();
                    if (zR7 || objO7 == Composer.a.a()) {
                        objO7 = new f(zVar);
                        composer.I(objO7);
                    }
                    Function1 function9 = (KFunction) objO7;
                    boolean zR8 = composer.R(zVar);
                    Object objO8 = composer.O();
                    if (zR8 || objO8 == Composer.a.a()) {
                        objO8 = new Function0() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.q
                            public final Object invoke() {
                                return u.O(zVar);
                            }
                        };
                        composer.I(objO8);
                    }
                    Function0 function10 = (Function0) objO8;
                    String strJ = J(n3Var2);
                    List<Attachment> listK = K(n3Var3);
                    boolean zR9 = composer.R(zVar);
                    Object objO9 = composer.O();
                    if (zR9 || objO9 == Composer.a.a()) {
                        objO9 = new g(zVar);
                        composer.I(objO9);
                    }
                    Function1 function11 = (KFunction) objO9;
                    boolean zR10 = composer.R(zVar);
                    Object objO10 = composer.O();
                    if (zR10 || objO10 == Composer.a.a()) {
                        objO10 = new b(zVar);
                        composer.I(objO10);
                    }
                    X(chatFeedState, bVar, agentConfigurationA, function1, function2, function3, function5, function6, function7, function0, function8, function9, function10, function4, strJ, listK, function11, (KFunction) objO10, composer, x8.b.f << 3, (i3 << 9) & 7168, 0);
                    composer.t();
                    break;
                default:
                    composer.v(1825899989);
                    composer.t();
                    throw new NoWhenBranchMatchedException();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(z zVar, Context context, String str, List list) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(list, "attachments");
        zVar.g0(context, list, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(z zVar, kj0.a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        zVar.f0(aVar, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(z zVar) {
        zVar.j0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(f0 f0Var, lj0.l lVar, Function0 function0, Function0 function1, Function1 function2, Function1 function3, Function1 function4, z zVar, String str, int i2, int i3, Composer composer, int i4) {
        F(f0Var, lVar, function0, function1, function2, function3, function4, zVar, str, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    private static final kj0.a.d Q(n3<? extends kj0.a.d> n3Var) {
        return (kj0.a.d) n3Var.getValue();
    }

    private static final kj0.a.d R(n3<? extends kj0.a.d> n3Var) {
        return (kj0.a.d) n3Var.getValue();
    }

    private static final String S(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final int T(n3<Integer> n3Var) {
        return ((Number) n3Var.getValue()).intValue();
    }

    private static final oj0.e.a U(n3<? extends oj0.e.a> n3Var) {
        return (oj0.e.a) n3Var.getValue();
    }

    private static final boolean V(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    private static final kj0.a W(n3<? extends kj0.a> n3Var) {
        return (kj0.a) n3Var.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01be  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:126:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01da  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:151:0x021c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x0227  */
    /* JADX WARN: Code duplicated, block: B:156:0x022c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0230  */
    /* JADX WARN: Code duplicated, block: B:159:0x0237  */
    /* JADX WARN: Code duplicated, block: B:161:0x023b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0247  */
    /* JADX WARN: Code duplicated, block: B:165:0x0254  */
    /* JADX WARN: Code duplicated, block: B:167:0x0258  */
    /* JADX WARN: Code duplicated, block: B:169:0x0264  */
    /* JADX WARN: Code duplicated, block: B:171:0x0271  */
    /* JADX WARN: Code duplicated, block: B:174:0x0279  */
    /* JADX WARN: Code duplicated, block: B:177:0x02db  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:184:0x0325  */
    /* JADX WARN: Code duplicated, block: B:187:0x0331  */
    /* JADX WARN: Code duplicated, block: B:188:0x0335  */
    /* JADX WARN: Code duplicated, block: B:191:0x0356  */
    /* JADX WARN: Code duplicated, block: B:193:0x0364  */
    /* JADX WARN: Code duplicated, block: B:196:0x0411  */
    /* JADX WARN: Code duplicated, block: B:198:0x041c  */
    /* JADX WARN: Code duplicated, block: B:201:0x042e  */
    /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
    public static final void X(final ChatFeedState chatFeedState, final x8.b<kj0.a> bVar, final AgentConfiguration agentConfiguration, final Function1<? super p000sk0.a, Unit> function1, final Function1<? super String, Unit> function2, final Function1<? super String, Unit> function3, final Function2<? super String, ? super List<? extends Uri>, Unit> function4, final Function1<? super kj0.a.a, Unit> function5, final Function1<? super kj0.a.a, Unit> function6, final Function0<Unit> function0, final Function1<? super OptionItem, Unit> function7, final Function1<? super kj0.a.a, Unit> function8, final Function0<Unit> function9, final Function1<? super String, Unit> function10, String str, List<Attachment> list, Function1<? super String, Unit> function11, Function1<? super List<Attachment>, Unit> function12, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z;
        Composer composer2;
        final String str2;
        final List<Attachment> list2;
        final Function1<? super String, Unit> function13;
        final Function1<? super List<Attachment>, Unit> function14;
        d3 d3VarF;
        String str3;
        List<Attachment> listEmptyList;
        Function1<? super String, Unit> function15;
        Function1<? super List<Attachment>, Unit> function16;
        AttachmentConfiguration attachmentConfiguration;
        boolean zR;
        Object objO;
        AttachmentConfiguration attachmentConfiguration2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO2;
        Object objO3;
        Intrinsics.checkNotNullParameter(chatFeedState, "state");
        Intrinsics.checkNotNullParameter(bVar, "pagingItems");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        Intrinsics.checkNotNullParameter(function1, "navigateToPreChat");
        Intrinsics.checkNotNullParameter(function2, "navigateToAttachmentViewer");
        Intrinsics.checkNotNullParameter(function3, "navigateToForm");
        Intrinsics.checkNotNullParameter(function4, "onSend");
        Intrinsics.checkNotNullParameter(function5, "onRead");
        Intrinsics.checkNotNullParameter(function6, "onRetry");
        Intrinsics.checkNotNullParameter(function0, "onMidSessionStart");
        Intrinsics.checkNotNullParameter(function7, "onSelection");
        Intrinsics.checkNotNullParameter(function8, "onCancel");
        Intrinsics.checkNotNullParameter(function9, "sendTypingEvent");
        Intrinsics.checkNotNullParameter(function10, "showSnackBar");
        Composer composerD = composer.D(1724597789);
        if ((i2 & 6) == 0) {
            i5 = i2 | (composerD.R(chatFeedState) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= (i2 & 64) == 0 ? composerD.changed(bVar) : composerD.R(bVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= composerD.R(agentConfiguration) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= composerD.R(function2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= composerD.R(function3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= composerD.R(function4) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= composerD.R(function5) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= composerD.R(function6) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= composerD.R(function0) ? 536870912 : 268435456;
        }
        int i15 = i5;
        if ((i3 & 6) == 0) {
            i6 = i3 | (composerD.R(function7) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= composerD.R(function8) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= composerD.R(function9) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= composerD.R(function10) ? 2048 : 1024;
        }
        int i16 = i6;
        int i17 = i4 & 16384;
        if (i17 == 0) {
            i7 = i16;
            if ((i3 & 24576) == 0) {
                i7 |= composerD.changed(str) ? 16384 : 8192;
            }
            i8 = i4 & 32768;
            if (i8 != 0) {
                i7 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerD.R(list)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i7 |= i9;
            }
            i10 = i4 & 65536;
            if (i10 != 0) {
                i7 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerD.R(function11)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i7 |= i11;
            }
            i12 = i4 & 131072;
            if (i12 != 0) {
                i7 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerD.R(function12)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i7 |= i13;
            }
            i14 = i7;
            if ((i15 & 306783379) == 306783378 || (4793491 & i14) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i15 & 1)) {
                if (i17 != 0) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                if (i8 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i10 != 0) {
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.h
                            public final Object invoke(Object obj) {
                                return u.Y((String) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function15 = (Function1) objO3;
                } else {
                    function15 = function11;
                }
                if (i12 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.i
                            public final Object invoke(Object obj) {
                                return u.Z((List) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function16 = (Function1) objO2;
                } else {
                    function16 = function12;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1724597789, i15, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedScreen (ChatFeedScreen.kt:240)");
                }
                d2.i iVar = (d2.i) composerD.p(g1.g());
                long openedTimestamp = chatFeedState.getOpenedTimestamp();
                attachmentConfiguration = chatFeedState.getAttachmentConfiguration();
                kj0.a.d progressIndicator = chatFeedState.getProgressIndicator();
                kj0.a.d queuePosition = chatFeedState.getQueuePosition();
                int unreadMessageCount = chatFeedState.getUnreadMessageCount();
                oj0.e.a networkIndicatorState = chatFeedState.getNetworkIndicatorState();
                boolean businessHours = chatFeedState.getBusinessHours();
                String openToEntryId = chatFeedState.getOpenToEntryId();
                kj0.a lastOutboundEntry = chatFeedState.getLastOutboundEntry();
                Modifier modifierD = androidx.compose.foundation.h.d(Modifier.a, pk0.k.j(u7.a, composerD, u7.b).getChatFeed().getChatBackground(), (x1) null, 2, (Object) null);
                Unit unit = Unit.INSTANCE;
                zR = composerD.R(iVar);
                objO = composerD.O();
                if (zR) {
                    attachmentConfiguration2 = attachmentConfiguration;
                } else {
                    attachmentConfiguration2 = attachmentConfiguration;
                    if (objO == Composer.a.a()) {
                    }
                    Modifier modifierC = t0.c(modifierD, unit, (PointerInputEventHandler) objO);
                    d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierC);
                    w2.g.a aVar = w2.g.y0;
                    function0A = aVar.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA, aVar.e());
                    q3.b(composerA, c0VarI, aVar.g());
                    function2B = aVar.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    int i18 = (x8.b.f << 6) | 6 | ((i15 << 3) & 896);
                    int i19 = i15 >> 6;
                    int i20 = i15 >> 3;
                    int i21 = i14 << 21;
                    AttachmentConfiguration attachmentConfiguration3 = attachmentConfiguration2;
                    kj0.e0.u(f0Var, openedTimestamp, bVar, progressIndicator, queuePosition, unreadMessageCount, networkIndicatorState, businessHours, openToEntryId, lastOutboundEntry, agentConfiguration, attachmentConfiguration3, function1, function2, function3, function5, function6, function7, function8, composerD, i18, (i19 & 3670016) | (i19 & 14) | (i20 & 896) | (i20 & 7168) | (i20 & 57344) | (458752 & i19) | (29360128 & i21) | (i21 & 234881024));
                    composer2 = composerD;
                    int i22 = i14 << 9;
                    String str4 = str3;
                    List<Attachment> list3 = listEmptyList;
                    Function1<? super String, Unit> function17 = function15;
                    Function1<? super List<Attachment>, Unit> function18 = function16;
                    ck0.t0.V(chatFeedState.getChatState(), attachmentConfiguration3, function4, function0, false, function9, function10, str4, function17, list3, function18, composer2, ((i15 >> 12) & 896) | ((i15 >> 18) & 7168) | (458752 & i22) | (3670016 & i22) | (i22 & 29360128) | ((i14 << 6) & 234881024) | ((i14 << 12) & 1879048192), (i14 >> 21) & 14, 16);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str4;
                    function13 = function17;
                    list2 = list3;
                    function14 = function18;
                }
                objO = new j(iVar);
                composerD.I(objO);
                Modifier modifierC2 = t0.c(modifierD, unit, (PointerInputEventHandler) objO);
                d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierC2);
                w2.g.a aVar2 = w2.g.y0;
                function0A = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA2, aVar2.e());
                q3.b(composerA, c0VarI2, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar2.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                int i110 = (x8.b.f << 6) | 6 | ((i15 << 3) & 896);
                int i111 = i15 >> 6;
                int i23 = i15 >> 3;
                int i24 = i14 << 21;
                AttachmentConfiguration attachmentConfiguration4 = attachmentConfiguration2;
                kj0.e0.u(f0Var2, openedTimestamp, bVar, progressIndicator, queuePosition, unreadMessageCount, networkIndicatorState, businessHours, openToEntryId, lastOutboundEntry, agentConfiguration, attachmentConfiguration4, function1, function2, function3, function5, function6, function7, function8, composerD, i110, (i111 & 3670016) | (i111 & 14) | (i23 & 896) | (i23 & 7168) | (i23 & 57344) | (458752 & i111) | (29360128 & i24) | (i24 & 234881024));
                composer2 = composerD;
                int i25 = i14 << 9;
                String str5 = str3;
                List<Attachment> list4 = listEmptyList;
                Function1<? super String, Unit> function19 = function15;
                Function1<? super List<Attachment>, Unit> function110 = function16;
                ck0.t0.V(chatFeedState.getChatState(), attachmentConfiguration4, function4, function0, false, function9, function10, str5, function19, list4, function110, composer2, ((i15 >> 12) & 896) | ((i15 >> 18) & 7168) | (458752 & i25) | (3670016 & i25) | (i25 & 29360128) | ((i14 << 6) & 234881024) | ((i14 << 12) & 1879048192), (i14 >> 21) & 14, 16);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str5;
                function13 = function19;
                list2 = list4;
                function14 = function110;
            } else {
                composer2 = composerD;
                composer2.r();
                str2 = str;
                list2 = list;
                function13 = function11;
                function14 = function12;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.j
                    public final Object invoke(Object obj, Object obj2) {
                        return u.a0(chatFeedState, bVar, agentConfiguration, function1, function2, function3, function4, function5, function6, function0, function7, function8, function9, function10, str2, list2, function13, function14, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i7 = i16 | 24576;
        i8 = i4 & 32768;
        if (i8 != 0) {
            i7 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerD.R(list)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i7 |= i9;
        }
        i10 = i4 & 65536;
        if (i10 != 0) {
            i7 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerD.R(function11)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i7 |= i11;
        }
        i12 = i4 & 131072;
        if (i12 != 0) {
            i7 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerD.R(function12)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i7 |= i13;
        }
        i14 = i7;
        if ((i15 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (composerD.g(z, i15 & 1)) {
            if (i17 != 0) {
                str3 = "";
            } else {
                str3 = str;
            }
            if (i8 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            if (i10 != 0) {
                objO3 = composerD.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.h
                        public final Object invoke(Object obj) {
                            return u.Y((String) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                function15 = (Function1) objO3;
            } else {
                function15 = function11;
            }
            if (i12 != 0) {
                objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.i
                        public final Object invoke(Object obj) {
                            return u.Z((List) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                function16 = (Function1) objO2;
            } else {
                function16 = function12;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1724597789, i15, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedScreen (ChatFeedScreen.kt:240)");
            }
            d2.i iVar2 = (d2.i) composerD.p(g1.g());
            long openedTimestamp2 = chatFeedState.getOpenedTimestamp();
            attachmentConfiguration = chatFeedState.getAttachmentConfiguration();
            kj0.a.d progressIndicator2 = chatFeedState.getProgressIndicator();
            kj0.a.d queuePosition2 = chatFeedState.getQueuePosition();
            int unreadMessageCount2 = chatFeedState.getUnreadMessageCount();
            oj0.e.a networkIndicatorState2 = chatFeedState.getNetworkIndicatorState();
            boolean businessHours2 = chatFeedState.getBusinessHours();
            String openToEntryId2 = chatFeedState.getOpenToEntryId();
            kj0.a lastOutboundEntry2 = chatFeedState.getLastOutboundEntry();
            Modifier modifierD2 = androidx.compose.foundation.h.d(Modifier.a, pk0.k.j(u7.a, composerD, u7.b).getChatFeed().getChatBackground(), (x1) null, 2, (Object) null);
            Unit unit2 = Unit.INSTANCE;
            zR = composerD.R(iVar2);
            objO = composerD.O();
            if (zR) {
                attachmentConfiguration2 = attachmentConfiguration;
                if (objO == Composer.a.a()) {
                }
                Modifier modifierC3 = t0.c(modifierD2, unit2, (PointerInputEventHandler) objO);
                d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierC3);
                w2.g.a aVar3 = w2.g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA3, aVar3.e());
                q3.b(composerA, c0VarI3, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar3.f());
                androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                int i112 = (x8.b.f << 6) | 6 | ((i15 << 3) & 896);
                int i113 = i15 >> 6;
                int i26 = i15 >> 3;
                int i27 = i14 << 21;
                AttachmentConfiguration attachmentConfiguration5 = attachmentConfiguration2;
                kj0.e0.u(f0Var3, openedTimestamp2, bVar, progressIndicator2, queuePosition2, unreadMessageCount2, networkIndicatorState2, businessHours2, openToEntryId2, lastOutboundEntry2, agentConfiguration, attachmentConfiguration5, function1, function2, function3, function5, function6, function7, function8, composerD, i112, (i113 & 3670016) | (i113 & 14) | (i26 & 896) | (i26 & 7168) | (i26 & 57344) | (458752 & i113) | (29360128 & i27) | (i27 & 234881024));
                composer2 = composerD;
                int i28 = i14 << 9;
                String str6 = str3;
                List<Attachment> list5 = listEmptyList;
                Function1<? super String, Unit> function111 = function15;
                Function1<? super List<Attachment>, Unit> function112 = function16;
                ck0.t0.V(chatFeedState.getChatState(), attachmentConfiguration5, function4, function0, false, function9, function10, str6, function111, list5, function112, composer2, ((i15 >> 12) & 896) | ((i15 >> 18) & 7168) | (458752 & i28) | (3670016 & i28) | (i28 & 29360128) | ((i14 << 6) & 234881024) | ((i14 << 12) & 1879048192), (i14 >> 21) & 14, 16);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str6;
                function13 = function111;
                list2 = list5;
                function14 = function112;
            } else {
                attachmentConfiguration2 = attachmentConfiguration;
            }
            objO = new j(iVar2);
            composerD.I(objO);
            Modifier modifierC4 = t0.c(modifierD2, unit2, (PointerInputEventHandler) objO);
            d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierC4);
            w2.g.a aVar4 = w2.g.y0;
            function0A = aVar4.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA4, aVar4.e());
            q3.b(composerA, c0VarI4, aVar4.g());
            function2B = aVar4.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar4.f());
            androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
            int i114 = (x8.b.f << 6) | 6 | ((i15 << 3) & 896);
            int i115 = i15 >> 6;
            int i29 = i15 >> 3;
            int i210 = i14 << 21;
            AttachmentConfiguration attachmentConfiguration6 = attachmentConfiguration2;
            kj0.e0.u(f0Var4, openedTimestamp2, bVar, progressIndicator2, queuePosition2, unreadMessageCount2, networkIndicatorState2, businessHours2, openToEntryId2, lastOutboundEntry2, agentConfiguration, attachmentConfiguration6, function1, function2, function3, function5, function6, function7, function8, composerD, i114, (i115 & 3670016) | (i115 & 14) | (i29 & 896) | (i29 & 7168) | (i29 & 57344) | (458752 & i115) | (29360128 & i210) | (i210 & 234881024));
            composer2 = composerD;
            int i211 = i14 << 9;
            String str7 = str3;
            List<Attachment> list6 = listEmptyList;
            Function1<? super String, Unit> function113 = function15;
            Function1<? super List<Attachment>, Unit> function114 = function16;
            ck0.t0.V(chatFeedState.getChatState(), attachmentConfiguration6, function4, function0, false, function9, function10, str7, function113, list6, function114, composer2, ((i15 >> 12) & 896) | ((i15 >> 18) & 7168) | (458752 & i211) | (3670016 & i211) | (i211 & 29360128) | ((i14 << 6) & 234881024) | ((i14 << 12) & 1879048192), (i14 >> 21) & 14, 16);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str2 = str7;
            function13 = function113;
            list2 = list6;
            function14 = function114;
        } else {
            composer2 = composerD;
            composer2.r();
            str2 = str;
            list2 = list;
            function13 = function11;
            function14 = function12;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.j
                public final Object invoke(Object obj, Object obj2) {
                    return u.a0(chatFeedState, bVar, agentConfiguration, function1, function2, function3, function4, function5, function6, function0, function7, function8, function9, function10, str2, list2, function13, function14, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(ChatFeedState chatFeedState, x8.b bVar, AgentConfiguration agentConfiguration, Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function1 function5, Function1 function6, Function0 function0, Function1 function7, Function1 function8, Function0 function9, Function1 function10, String str, List list, Function1 function11, Function1 function12, int i2, int i3, int i4, Composer composer, int i5) {
        X(chatFeedState, bVar, agentConfiguration, function1, function2, function3, function4, function5, function6, function0, function7, function8, function9, function10, str, list, function11, function12, composer, k2.a(i2 | 1), k2.a(i3), i4);
        return Unit.INSTANCE;
    }

    private static final void b0(Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        final Function0<Unit> function1;
        Composer composerD = composer.D(-1348920499);
        if ((i2 & 6) == 0) {
            i3 = (composerD.R(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (composerD.g((i3 & 3) != 2, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1348920499, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedTopBarActions (ChatFeedScreen.kt:303)");
            }
            function1 = function0;
            g7.c(function1, Modifier.a, false, (c7) null, (e0.m) null, (x1) null, b0.a.b(), composerD, (i3 & 14) | 1572912, 60);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            function1 = function0;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.k
                public final Object invoke(Object obj, Object obj2) {
                    return u.c0(function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(Function0 function0, int i2, Composer composer, int i3) {
        b0(function0, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }

    private static final void u(y.a aVar, final Function1<? super String, Unit> function1, final Function4<? super Function1<? super String, Unit>, ? super y.a, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i2) {
        int i3;
        final y.a aVar2;
        Composer composerD = composer.D(2009064659);
        if ((i2 & 6) == 0) {
            i3 = (composerD.z(aVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerD.R(function4) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2009064659, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedAnimatedContent (ChatFeedScreen.kt:198)");
            }
            Object objO = composerD.O();
            Composer.a aVar3 = Composer.a;
            if (objO == aVar3.a()) {
                objO = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.d
                    public final Object invoke(Object obj) {
                        return u.v((androidx.compose.animation.d) obj);
                    }
                };
                composerD.I(objO);
            }
            Function1 function2 = (Function1) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar3.a()) {
                objO2 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.e
                    public final Object invoke(Object obj) {
                        return u.w((y.a) obj);
                    }
                };
                composerD.I(objO2);
            }
            aVar2 = aVar;
            androidx.compose.animation.a.a(aVar2, (Modifier) null, function2, (y1.e) null, "ChatStateAnimation", (Function1) objO2, s1.v.e(-1802592889, true, new Function4() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.f
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return u.x(function4, function1, (y.b) obj, (y.a) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerD, 54), composerD, (i3 & 14) | 1794432, 10);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            aVar2 = aVar;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.g
                public final Object invoke(Object obj, Object obj2) {
                    return u.y(aVar2, function1, function4, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y.i v(androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$AnimatedContent");
        mj0.e eVar = mj0.e.a;
        return androidx.compose.animation.a.f(mj0.e.j(eVar, 0, 0, 3, null), mj0.e.l(eVar, 0, 0, 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object w(y.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        int i2 = k.a[aVar.ordinal()];
        int i3 = 1;
        if (i2 == 1 || i2 == 2) {
            i3 = 0;
        } else if (i2 != 3) {
            i3 = 2;
        }
        return Integer.valueOf(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(Function4 function4, Function1 function1, y.b bVar, y.a aVar, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(aVar, "currentState");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1802592889, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedAnimatedContent.<anonymous> (ChatFeedScreen.kt:216)");
        }
        function4.invoke(function1, aVar, composer, Integer.valueOf(i2 & 112));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(y.a aVar, Function1 function1, Function4 function4, int i2, Composer composer, int i3) {
        u(aVar, function1, function4, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }

    private static final void z(y.a aVar, final Function0<Unit> function0, final Function0<Unit> function1, final Function4<? super Function1<? super String, Unit>, ? super y.a, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i2) {
        int i3;
        final y.a aVar2;
        Composer composerD = composer.D(1156861065);
        if ((i2 & 6) == 0) {
            i3 = (composerD.z(aVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerD.R(function4) ? 2048 : 1024;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1156861065, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedContainer (ChatFeedScreen.kt:167)");
            }
            int i4 = k.a[aVar.ordinal()];
            final boolean z = i4 == 1 || i4 == 2 || i4 == 3;
            int i5 = kj0.h.r;
            boolean z2 = (i3 & 112) == 32;
            Object objO = composerD.O();
            if (z2 || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.r
                    public final Object invoke() {
                        return u.A(function0);
                    }
                };
                composerD.I(objO);
            }
            aVar2 = aVar;
            m2.w(i5, (Function0) objO, null, s1.v.e(1313617072, true, new Function4() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.s
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return u.B(z, function1, (e3) obj, (Function1) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerD, 54), 0L, s1.v.e(740954714, true, new Function3() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.t
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return u.D(aVar2, function4, (Function1) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 199680, 20);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            aVar2 = aVar;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.b
                public final Object invoke(Object obj, Object obj2) {
                    return u.E(aVar2, function0, function1, function4, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
