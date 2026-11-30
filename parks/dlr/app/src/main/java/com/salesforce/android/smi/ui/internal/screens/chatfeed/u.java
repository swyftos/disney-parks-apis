package com.salesforce.android.smi.ui.internal.screens.chatfeed;

import a0.h0;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.lifecycle.e0;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AgentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import d0.e2;
import d9.i0;
import i1.h7;
import i1.l7;
import i1.z7;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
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
import n1.b3;
import n1.v4;
import n1.w3;
import n1.z4;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p003jj0.Attachment;
import p004xi0.m2;
import t2.j0;
import t2.t0;
import u8.f0;
import x2.d0;
import yi0.ChatFeedPagingState;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aº\u0001\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\b2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aw\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042B\u0010\u001d\u001a>\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00050\u001aH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001ao\u0010 \u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b2B\u0010\u001d\u001a>\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00050\u001aH\u0003¢\u0006\u0004\b \u0010!\u001a\u0088\u0003\u0010:\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\n\u0010)\u001a\u00060'j\u0002`(2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\b2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\b2\u001e\u0010,\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*\u0012\u0004\u0012\u00020\u00050\u001a2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00050\b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00050\b2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00050\b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u00105\u001a\u00020\u000e2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002060*2\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b2\u001a\b\u0002\u00109\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002060*\u0012\u0004\u0012\u00020\u00050\bH\u0001¢\u0006\u0004\b:\u0010;\u001a\u001d\u0010<\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b<\u0010=\"\u001c\u0010B\u001a\n ?*\u0004\u0018\u00010>0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006N²\u0006\u000e\u0010D\u001a\u0004\u0018\u00010C8\nX\u008a\u0084\u0002²\u0006\u000e\u0010E\u001a\u0004\u0018\u00010C8\nX\u008a\u0084\u0002²\u0006\u000e\u0010F\u001a\u0004\u0018\u00010\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010H\u001a\u00020G8\nX\u008a\u0084\u0002²\u0006\f\u0010J\u001a\u00020I8\nX\u008a\u0084\u0002²\u0006\f\u0010L\u001a\u00020K8\nX\u008a\u0084\u0002²\u0006\u000e\u0010M\u001a\u0004\u0018\u00010%8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u0012\u00107\u001a\b\u0012\u0004\u0012\u0002060*8\nX\u008a\u0084\u0002"}, d2 = {"Lu8/f0;", "backStackEntry", "Lvi0/l;", "globalState", "Lkotlin/Function0;", "", "navigateBack", "navigateToOptions", "Lkotlin/Function1;", "Lck0/a;", "Lkotlin/ParameterName;", "name", "mode", "navigateToPreChat", "", "attachmentId", "navigateToAttachmentViewer", "entryId", "navigateToForm", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/z;", "sharedViewModel", "openToEntryId", "F", "(Lu8/f0;Lvi0/l;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/z;Ljava/lang/String;Ln1/m;II)V", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "chatState", "Lkotlin/Function2;", "showSnackBar", "currentState", "content", "z", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Ln1/m;I)V", "u", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Ln1/m;I)V", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/x;", "state", "Le9/b;", "Lui0/a;", "pagingItems", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AgentConfiguration;", "agentConfiguration", "", "Landroid/net/Uri;", "onSend", "Lui0/a$a;", "onRead", "onRetry", "onMidSessionStart", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "onSelection", "onCancel", "sendTypingEvent", "draftMessage", "Ljj0/i;", "draftAttachments", "onDraftMessageChanged", "onDraftAttachmentsChanged", "X", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/x;Le9/b;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;III)V", "b0", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "Lui0/a$d;", "progressIndicator", "queuePosition", "fallbackMessage", "", "unreadMessageCount", "Lyi0/e$a;", "networkIndicatorState", "", "businessHours", "lastOutboundEntry", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleResumePauseEffectScope\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,320:1\n1282#2,6:321\n1282#2,6:327\n1282#2,6:334\n1282#2,6:340\n1282#2,6:346\n1282#2,6:352\n1282#2,6:358\n1282#2,6:364\n1282#2,6:371\n1282#2,6:433\n1282#2,6:439\n1282#2,6:445\n1282#2,6:451\n1282#2,6:457\n1282#2,6:463\n1282#2,6:469\n1282#2,6:475\n1282#2,6:481\n1282#2,6:487\n75#3:333\n75#3:370\n87#4:377\n84#4,9:378\n94#4:417\n80#5,6:387\n87#5,3:402\n90#5,2:411\n94#5:416\n391#6,9:393\n400#6,3:413\n4360#7,6:405\n713#8,5:418\n85#9:423\n85#9:424\n85#9:425\n85#9:426\n85#9:427\n85#9:428\n85#9:429\n85#9:430\n85#9:431\n85#9:432\n*S KotlinDebug\n*F\n+ 1 ChatFeedScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedScreenKt\n*L\n62#1:321,6\n66#1:327,6\n77#1:334,6\n179#1:340,6\n203#1:346,6\n206#1:352,6\n239#1:358,6\n240#1:364,6\n261#1:371,6\n115#1:433,6\n130#1:439,6\n133#1:445,6\n134#1:451,6\n135#1:457,6\n136#1:463,6\n137#1:469,6\n138#1:475,6\n142#1:481,6\n143#1:487,6\n76#1:333\n242#1:370\n257#1:377\n257#1:378,9\n257#1:417\n257#1:387,6\n257#1:402,3\n257#1:411,2\n257#1:416\n257#1:393,9\n257#1:413,3\n257#1:405,6\n70#1:418,5\n79#1:423\n80#1:424\n81#1:425\n82#1:426\n83#1:427\n84#1:428\n85#1:429\n86#1:430\n90#1:431\n91#1:432\n*E\n"})
public final class u {
    private static final Logger a = Logger.getLogger("ChatFeedScreen");

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        a(Object obj) {
            super(0, obj, z.class, "dismissFallbackMessage", "dismissFallbackMessage()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m75invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m75invoke() {
            ((z) ((CallableReference) this).receiver).A();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<List<? extends Attachment>, Unit> {
        b(Object obj) {
            super(1, obj, z.class, "updateDraftAttachments", "updateDraftAttachments(Ljava/util/List;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<Attachment>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(List<Attachment> list) {
            Intrinsics.checkNotNullParameter(list, "p0");
            ((z) ((CallableReference) this).receiver).Y(list);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function1<ui0.a.C0085a, Unit> {
        c(Object obj) {
            super(1, obj, z.class, "readEntry", "readEntry(Lcom/salesforce/android/smi/ui/ChatFeedEntry$ConversationEntryModel;)V", 0);
        }

        public final void a(ui0.a.C0085a c0085a) {
            Intrinsics.checkNotNullParameter(c0085a, "p0");
            ((z) ((CallableReference) this).receiver).S(c0085a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ui0.a.C0085a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        d(Object obj) {
            super(0, obj, z.class, "onMidSessionStart", "onMidSessionStart()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m76invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m76invoke() {
            ((z) ((CallableReference) this).receiver).R();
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
            ((z) ((CallableReference) this).receiver).V(conversationEntry);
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

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((z) ((CallableReference) this).receiver).Z(str);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/salesforce/android/smi/ui/internal/screens/chatfeed/u$h", "Lw5/n;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleResumePauseEffectScope$onPauseOrDispose$1\n+ 2 ChatFeedScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedScreenKt\n*L\n1#1,716:1\n71#2,3:717\n*E\n"})
    public static final class h implements w5.n {
        final /* synthetic */ w5.o a;
        final /* synthetic */ z b;

        public h(w5.o oVar, z zVar) {
            this.a = oVar;
            this.b = zVar;
        }

        public void a() {
            u.a.log(Level.INFO, "Lifecycle: Paused");
            this.b.stop();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class i extends FunctionReferenceImpl implements Function1<ChatFeedPagingState, Unit> {
        i(Object obj) {
            super(1, obj, z.class, "updatePagingItems", "updatePagingItems(Lcom/salesforce/android/smi/ui/internal/common/domain/ChatFeedPagingState;)V", 0);
        }

        public final void a(ChatFeedPagingState chatFeedPagingState) {
            Intrinsics.checkNotNullParameter(chatFeedPagingState, "p0");
            ((z) ((CallableReference) this).receiver).c0(chatFeedPagingState);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ChatFeedPagingState) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j implements PointerInputEventHandler {
        final /* synthetic */ g2.i a;

        j(g2.i iVar) {
            this.a = iVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(g2.i iVar, h2.e eVar) {
            g2.i.k(iVar, false, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final g2.i iVar = this.a;
            Object objK = e2.k(j0Var, (Function1) null, (Function1) null, (Function3) null, new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.v
                public final Object invoke(Object obj) {
                    return u.j.b(iVar, (h2.e) obj);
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
    public static final Unit B(boolean z, final Function0 function0, f3 f3Var, Function1 function1, n1.m mVar, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(f3Var, "$this$ScreenScaffold");
        Intrinsics.checkNotNullParameter(function1, "it");
        if ((i2 & 6) == 0) {
            i3 = (mVar.changed(f3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (mVar.e((i3 & 131) != 130, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1313617072, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedContainer.<anonymous> (ChatFeedScreen.kt:180)");
            }
            z.d.f(f3Var, !z, (androidx.compose.ui.e) null, androidx.compose.animation.f.o((h0) null, 0.0f, 3, (Object) null), androidx.compose.animation.j.a.a(), (String) null, v1.v.e(-2069022328, true, new Function3() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return u.C(function0, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, (i3 & 14) | 1575936, 18);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(Function0 function0, z.e eVar, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(-2069022328, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedContainer.<anonymous>.<anonymous> (ChatFeedScreen.kt:185)");
        }
        b0(function0, mVar, 0);
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(y.a aVar, Function4 function4, Function1 function1, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(function1, "showSnackBar");
        if ((i2 & 6) == 0) {
            i2 |= mVar.P(function1) ? 4 : 2;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(740954714, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedContainer.<anonymous> (ChatFeedScreen.kt:189)");
            }
            u(aVar, function1, function4, mVar, (i2 << 3) & 112);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(y.a aVar, Function0 function0, Function0 function1, Function4 function4, int i2, n1.m mVar, int i3) {
        z(aVar, function0, function1, function4, mVar, b3.a(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void F(@NotNull final f0 f0Var, @NotNull final vi0.l lVar, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @NotNull final Function1<? super n1.a, Unit> function2, @NotNull final Function1<? super String, Unit> function3, @NotNull final Function1<? super String, Unit> function4, @NotNull final z zVar, @Nullable String str, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        String string;
        n1.m mVar2;
        final String str2;
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(function0, "navigateBack");
        Intrinsics.checkNotNullParameter(function1, "navigateToOptions");
        Intrinsics.checkNotNullParameter(function2, "navigateToPreChat");
        Intrinsics.checkNotNullParameter(function3, "navigateToAttachmentViewer");
        Intrinsics.checkNotNullParameter(function4, "navigateToForm");
        Intrinsics.checkNotNullParameter(zVar, "sharedViewModel");
        n1.m mVarA = mVar.A(1708916132);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.P(f0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(lVar) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i4 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.P(function1) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= mVarA.P(function4) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= mVarA.P(zVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            if ((i3 & 256) == 0) {
                string = str;
                int i5 = mVarA.changed(string) ? 67108864 : 33554432;
                i4 |= i5;
            } else {
                string = str;
            }
            i4 |= i5;
        } else {
            string = str;
        }
        if (mVarA.e((38347923 & i4) != 38347922, i4 & 1)) {
            mVarA.Q();
            if ((i2 & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i3 & 256) != 0) {
                    i4 &= -234881025;
                }
            } else if ((i3 & 256) != 0) {
                Bundle bundleB = f0Var.b();
                string = bundleB != null ? bundleB.getString("entryId") : null;
                i4 &= -234881025;
            }
            String str3 = string;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1708916132, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedRoute (ChatFeedScreen.kt:60)");
            }
            boolean z = (i4 & 896) == 256;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.a
                    public final Object invoke() {
                        return u.G(function0);
                    }
                };
                mVarA.G(objN);
            }
            d.m.g(false, (Function0) objN, mVarA, 0, 1);
            Unit unit = Unit.INSTANCE;
            boolean zP = mVarA.P(zVar);
            Object objN2 = mVarA.N();
            if (zP || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.l
                    public final Object invoke(Object obj) {
                        return u.H(zVar, (w5.o) obj);
                    }
                };
                mVarA.G(objN2);
            }
            w5.m.q(unit, (e0) null, (Function1) objN2, mVarA, 6, 2);
            final Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            zm0.i<i0<ui0.a>> iVarC = zVar.C();
            boolean zP2 = mVarA.P(zVar);
            Object objN3 = mVarA.N();
            if (zP2 || objN3 == n1.m.a.a()) {
                objN3 = new i(zVar);
                mVarA.G(objN3);
            }
            final e9.b<ui0.a> bVarB = l2.i.b(iVarC, (KFunction) objN3, mVarA, 0);
            v4 v4VarA = w5.a.a(zVar.M(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA2 = w5.a.a(zVar.N(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            final v4 v4VarA3 = w5.a.a(zVar.G(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA4 = w5.a.a(zVar.P(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA5 = w5.a.a(zVar.J(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA6 = w5.a.a(zVar.Q(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA7 = w5.a.a(zVar.H(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA8 = w5.a.a(zVar.I(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            long openedTimestamp = zVar.getOpenedTimestamp();
            final v4 v4VarA9 = w5.a.a(zVar.E(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            final v4 v4VarA10 = w5.a.a(zVar.D(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            final ChatFeedState chatFeedState = new ChatFeedState(I(v4VarA8), openedTimestamp, lVar.getUiConfiguration().getAttachmentConfiguration(), Q(v4VarA), R(v4VarA2), T(v4VarA4), U(v4VarA5), V(v4VarA6), str3, W(v4VarA7));
            int i6 = i4 >> 3;
            z(I(v4VarA8), function0, function1, v1.v.e(-950054255, true, new Function4() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.m
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return u.L(chatFeedState, zVar, bVarB, lVar, function2, function3, function4, context, v4VarA3, v4VarA9, v4VarA10, (Function1) obj, (y.a) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }, mVarA, 54), mVarA, (i6 & 112) | 3072 | (i6 & 896));
            mVar2 = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
            str2 = str3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            str2 = string;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.n
                public final Object invoke(Object obj, Object obj2) {
                    return u.P(f0Var, lVar, function0, function1, function2, function3, function4, zVar, str2, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final w5.n H(z zVar, w5.o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "$this$LifecycleResumeEffect");
        a.log(Level.INFO, "Lifecycle: Resumed");
        zVar.start();
        return new h(oVar, zVar);
    }

    private static final y.a I(v4<? extends y.a> v4Var) {
        return (y.a) v4Var.getValue();
    }

    private static final String J(v4<String> v4Var) {
        return (String) v4Var.getValue();
    }

    private static final List<Attachment> K(v4<? extends List<Attachment>> v4Var) {
        return (List) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit L(ChatFeedState chatFeedState, final z zVar, e9.b bVar, vi0.l lVar, Function1 function1, Function1 function2, Function1 function3, final Context context, v4 v4Var, v4 v4Var2, v4 v4Var3, Function1 function4, y.a aVar, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        int i3;
        Intrinsics.checkNotNullParameter(function4, "showSnackBar");
        Intrinsics.checkNotNullParameter(aVar, "currentState");
        if ((i2 & 6) == 0) {
            i3 = i2 | (mVar.P(function4) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVar.w(aVar.ordinal()) ? 32 : 16;
        }
        if (mVar.e((i3 & 147) != 146, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-950054255, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedRoute.<anonymous> (ChatFeedScreen.kt:107)");
            }
            a.log(Level.INFO, "Current chat state: " + aVar);
            switch (k.a[aVar.ordinal()]) {
                case 1:
                case 2:
                    mVar.s(1825901254);
                    nj0.p.c(chatFeedState.j(), mVar, 0);
                    mVar.q();
                    break;
                case 3:
                    mVar.s(1825904420);
                    String strS = S(v4Var);
                    boolean zP = mVar.P(zVar);
                    Object objN = mVar.N();
                    if (zP || objN == n1.m.a.a()) {
                        objN = new a(zVar);
                        mVar.G(objN);
                    }
                    lj0.f.d(null, strS, (KFunction) objN, null, mVar, 0, 9);
                    mVar.q();
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    mVar.s(1825917029);
                    AgentConfiguration agentConfiguration = lVar.getUiConfiguration().getAgentConfiguration();
                    boolean zP2 = mVar.P(zVar) | mVar.P(context);
                    Object objN2 = mVar.N();
                    if (zP2 || objN2 == n1.m.a.a()) {
                        objN2 = new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.o
                            public final Object invoke(Object obj, Object obj2) {
                                return u.M(zVar, context, (String) obj, (List) obj2);
                            }
                        };
                        mVar.G(objN2);
                    }
                    Function2 function5 = (Function2) objN2;
                    boolean zP3 = mVar.P(zVar);
                    Object objN3 = mVar.N();
                    if (zP3 || objN3 == n1.m.a.a()) {
                        objN3 = new c(zVar);
                        mVar.G(objN3);
                    }
                    Function1 function6 = (KFunction) objN3;
                    boolean zP4 = mVar.P(zVar);
                    Object objN4 = mVar.N();
                    if (zP4 || objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.p
                            public final Object invoke(Object obj) {
                                return u.N(zVar, (ui0.a.C0085a) obj);
                            }
                        };
                        mVar.G(objN4);
                    }
                    Function1 function7 = (Function1) objN4;
                    boolean zP5 = mVar.P(zVar);
                    Object objN5 = mVar.N();
                    if (zP5 || objN5 == n1.m.a.a()) {
                        objN5 = new d(zVar);
                        mVar.G(objN5);
                    }
                    Function0 function0 = (KFunction) objN5;
                    boolean zP6 = mVar.P(zVar);
                    Object objN6 = mVar.N();
                    if (zP6 || objN6 == n1.m.a.a()) {
                        objN6 = new e(zVar);
                        mVar.G(objN6);
                    }
                    Function1 function8 = (KFunction) objN6;
                    boolean zP7 = mVar.P(zVar);
                    Object objN7 = mVar.N();
                    if (zP7 || objN7 == n1.m.a.a()) {
                        objN7 = new f(zVar);
                        mVar.G(objN7);
                    }
                    Function1 function9 = (KFunction) objN7;
                    boolean zP8 = mVar.P(zVar);
                    Object objN8 = mVar.N();
                    if (zP8 || objN8 == n1.m.a.a()) {
                        objN8 = new Function0() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.q
                            public final Object invoke() {
                                return u.O(zVar);
                            }
                        };
                        mVar.G(objN8);
                    }
                    Function0 function10 = (Function0) objN8;
                    String strJ = J(v4Var2);
                    List<Attachment> listK = K(v4Var3);
                    boolean zP9 = mVar.P(zVar);
                    Object objN9 = mVar.N();
                    if (zP9 || objN9 == n1.m.a.a()) {
                        objN9 = new g(zVar);
                        mVar.G(objN9);
                    }
                    Function1 function11 = (KFunction) objN9;
                    boolean zP10 = mVar.P(zVar);
                    Object objN10 = mVar.N();
                    if (zP10 || objN10 == n1.m.a.a()) {
                        objN10 = new b(zVar);
                        mVar.G(objN10);
                    }
                    X(chatFeedState, bVar, agentConfiguration, function1, function2, function3, function5, function6, function7, function0, function8, function9, function10, function4, strJ, listK, function11, (KFunction) objN10, mVar, e9.b.f << 3, (i3 << 9) & 7168, 0);
                    mVar.q();
                    break;
                default:
                    mVar.s(1825899989);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(z zVar, Context context, String str, List list) {
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(list, "attachments");
        zVar.U(context, list, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(z zVar, ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        zVar.T(c0085a, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(z zVar) {
        zVar.X();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(f0 f0Var, vi0.l lVar, Function0 function0, Function0 function1, Function1 function2, Function1 function3, Function1 function4, z zVar, String str, int i2, int i3, n1.m mVar, int i4) {
        F(f0Var, lVar, function0, function1, function2, function3, function4, zVar, str, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    private static final ui0.a.d Q(v4<? extends ui0.a.d> v4Var) {
        return (ui0.a.d) v4Var.getValue();
    }

    private static final ui0.a.d R(v4<? extends ui0.a.d> v4Var) {
        return (ui0.a.d) v4Var.getValue();
    }

    private static final String S(v4<String> v4Var) {
        return (String) v4Var.getValue();
    }

    private static final int T(v4<Integer> v4Var) {
        return ((Number) v4Var.getValue()).intValue();
    }

    private static final yi0.e.a U(v4<? extends yi0.e.a> v4Var) {
        return (yi0.e.a) v4Var.getValue();
    }

    private static final boolean V(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    private static final ui0.a W(v4<? extends ui0.a> v4Var) {
        return (ui0.a) v4Var.getValue();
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
    public static final void X(@NotNull final ChatFeedState chatFeedState, @NotNull final e9.b<ui0.a> bVar, @NotNull final AgentConfiguration agentConfiguration, @NotNull final Function1<? super n1.a, Unit> function1, @NotNull final Function1<? super String, Unit> function2, @NotNull final Function1<? super String, Unit> function3, @NotNull final Function2<? super String, ? super List<? extends Uri>, Unit> function4, @NotNull final Function1<? super ui0.a.C0085a, Unit> function5, @NotNull final Function1<? super ui0.a.C0085a, Unit> function6, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super OptionItem, Unit> function7, @NotNull final Function1<? super ui0.a.C0085a, Unit> function8, @NotNull final Function0<Unit> function9, @NotNull final Function1<? super String, Unit> function10, @Nullable String str, @Nullable List<Attachment> list, @Nullable Function1<? super String, Unit> function11, @Nullable Function1<? super List<Attachment>, Unit> function12, @Nullable n1.m mVar, final int i2, final int i3, final int i4) {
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
        n1.m mVar2;
        final String str2;
        final List<Attachment> list2;
        final Function1<? super String, Unit> function13;
        final Function1<? super List<Attachment>, Unit> function14;
        w3 w3VarC;
        String str3;
        List<Attachment> listEmptyList;
        Function1<? super String, Unit> function15;
        Function1<? super List<Attachment>, Unit> function16;
        AttachmentConfiguration attachmentConfiguration;
        boolean zP;
        Object objN;
        AttachmentConfiguration attachmentConfiguration2;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN2;
        Object objN3;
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
        n1.m mVarA2 = mVar.A(1724597789);
        if ((i2 & 6) == 0) {
            i5 = i2 | (mVarA2.P(chatFeedState) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= (i2 & 64) == 0 ? mVarA2.changed(bVar) : mVarA2.P(bVar) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i5 |= mVarA2.P(agentConfiguration) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= mVarA2.P(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= mVarA2.P(function2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= mVarA2.P(function3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= mVarA2.P(function4) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= mVarA2.P(function5) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= mVarA2.P(function6) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= mVarA2.P(function0) ? 536870912 : 268435456;
        }
        int i15 = i5;
        if ((i3 & 6) == 0) {
            i6 = i3 | (mVarA2.P(function7) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= mVarA2.P(function8) ? 32 : 16;
        }
        if ((i3 & KyberEngine.KyberPolyBytes) == 0) {
            i6 |= mVarA2.P(function9) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= mVarA2.P(function10) ? 2048 : 1024;
        }
        int i16 = i6;
        int i17 = i4 & 16384;
        if (i17 == 0) {
            i7 = i16;
            if ((i3 & 24576) == 0) {
                i7 |= mVarA2.changed(str) ? 16384 : 8192;
            }
            i8 = i4 & 32768;
            if (i8 != 0) {
                i7 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (mVarA2.P(list)) {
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
                if (mVarA2.P(function11)) {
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
                if (mVarA2.P(function12)) {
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
            if (mVarA2.e(z, i15 & 1)) {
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
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.h
                            public final Object invoke(Object obj) {
                                return u.Y((String) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function15 = (Function1) objN3;
                } else {
                    function15 = function11;
                }
                if (i12 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.i
                            public final Object invoke(Object obj) {
                                return u.Z((List) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function16 = (Function1) objN2;
                } else {
                    function16 = function12;
                }
                if (n1.w.P()) {
                    n1.w.Y(1724597789, i15, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedScreen (ChatFeedScreen.kt:240)");
                }
                g2.i iVar = (g2.i) mVarA2.l(g1.g());
                long openedTimestamp = chatFeedState.getOpenedTimestamp();
                attachmentConfiguration = chatFeedState.getAttachmentConfiguration();
                ui0.a.d progressIndicator = chatFeedState.getProgressIndicator();
                ui0.a.d queuePosition = chatFeedState.getQueuePosition();
                int unreadMessageCount = chatFeedState.getUnreadMessageCount();
                yi0.e.a networkIndicatorState = chatFeedState.getNetworkIndicatorState();
                boolean businessHours = chatFeedState.getBusinessHours();
                String openToEntryId = chatFeedState.getOpenToEntryId();
                ui0.a lastOutboundEntry = chatFeedState.getLastOutboundEntry();
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, zj0.k.j(z7.a, mVarA2, z7.b).getChatFeed().getChatBackground(), (x1) null, 2, (Object) null);
                Unit unit = Unit.INSTANCE;
                zP = mVarA2.P(iVar);
                objN = mVarA2.N();
                if (zP) {
                    attachmentConfiguration2 = attachmentConfiguration;
                } else {
                    attachmentConfiguration2 = attachmentConfiguration;
                    if (objN == n1.m.a.a()) {
                    }
                    androidx.compose.ui.e eVarC = t0.c(eVarD, unit, (PointerInputEventHandler) objN);
                    d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarC);
                    z2.g.a aVar = z2.g.k0;
                    function0A = aVar.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA, aVar.e());
                    z4.b(mVarA, i0VarF, aVar.g());
                    function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar.f());
                    g0 g0Var = g0.a;
                    int i18 = (e9.b.f << 6) | 6 | ((i15 << 3) & 896);
                    int i19 = i15 >> 6;
                    int i20 = i15 >> 3;
                    int i21 = i14 << 21;
                    AttachmentConfiguration attachmentConfiguration3 = attachmentConfiguration2;
                    ij0.e0.u(g0Var, openedTimestamp, bVar, progressIndicator, queuePosition, unreadMessageCount, networkIndicatorState, businessHours, openToEntryId, lastOutboundEntry, agentConfiguration, attachmentConfiguration3, function1, function2, function3, function5, function6, function7, function8, mVarA2, i18, (i19 & 3670016) | (i19 & 14) | (i20 & 896) | (i20 & 7168) | (i20 & 57344) | (458752 & i19) | (29360128 & i21) | (i21 & 234881024));
                    mVar2 = mVarA2;
                    int i22 = i14 << 9;
                    String str4 = str3;
                    List<Attachment> list3 = listEmptyList;
                    Function1<? super String, Unit> function17 = function15;
                    Function1<? super List<Attachment>, Unit> function18 = function16;
                    mj0.t0.V(chatFeedState.getChatState(), attachmentConfiguration3, function4, function0, false, function9, function10, str4, function17, list3, function18, mVar2, ((i15 >> 12) & 896) | ((i15 >> 18) & 7168) | (458752 & i22) | (3670016 & i22) | (i22 & 29360128) | ((i14 << 6) & 234881024) | ((i14 << 12) & 1879048192), (i14 >> 21) & 14, 16);
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str2 = str4;
                    function13 = function17;
                    list2 = list3;
                    function14 = function18;
                }
                objN = new j(iVar);
                mVarA2.G(objN);
                androidx.compose.ui.e eVarC2 = t0.c(eVarD, unit, (PointerInputEventHandler) objN);
                d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarC2);
                z2.g.a aVar2 = z2.g.k0;
                function0A = aVar2.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA2, aVar2.e());
                z4.b(mVarA, i0VarF2, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE2, aVar2.f());
                g0 g0Var2 = g0.a;
                int i110 = (e9.b.f << 6) | 6 | ((i15 << 3) & 896);
                int i111 = i15 >> 6;
                int i23 = i15 >> 3;
                int i24 = i14 << 21;
                AttachmentConfiguration attachmentConfiguration4 = attachmentConfiguration2;
                ij0.e0.u(g0Var2, openedTimestamp, bVar, progressIndicator, queuePosition, unreadMessageCount, networkIndicatorState, businessHours, openToEntryId, lastOutboundEntry, agentConfiguration, attachmentConfiguration4, function1, function2, function3, function5, function6, function7, function8, mVarA2, i110, (i111 & 3670016) | (i111 & 14) | (i23 & 896) | (i23 & 7168) | (i23 & 57344) | (458752 & i111) | (29360128 & i24) | (i24 & 234881024));
                mVar2 = mVarA2;
                int i25 = i14 << 9;
                String str5 = str3;
                List<Attachment> list4 = listEmptyList;
                Function1<? super String, Unit> function19 = function15;
                Function1<? super List<Attachment>, Unit> function110 = function16;
                mj0.t0.V(chatFeedState.getChatState(), attachmentConfiguration4, function4, function0, false, function9, function10, str5, function19, list4, function110, mVar2, ((i15 >> 12) & 896) | ((i15 >> 18) & 7168) | (458752 & i25) | (3670016 & i25) | (i25 & 29360128) | ((i14 << 6) & 234881024) | ((i14 << 12) & 1879048192), (i14 >> 21) & 14, 16);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                str2 = str5;
                function13 = function19;
                list2 = list4;
                function14 = function110;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                str2 = str;
                list2 = list;
                function13 = function11;
                function14 = function12;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.j
                    public final Object invoke(Object obj, Object obj2) {
                        return u.a0(chatFeedState, bVar, agentConfiguration, function1, function2, function3, function4, function5, function6, function0, function7, function8, function9, function10, str2, list2, function13, function14, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i7 = i16 | 24576;
        i8 = i4 & 32768;
        if (i8 != 0) {
            i7 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (mVarA2.P(list)) {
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
            if (mVarA2.P(function11)) {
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
            if (mVarA2.P(function12)) {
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
        if (mVarA2.e(z, i15 & 1)) {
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
                objN3 = mVarA2.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.h
                        public final Object invoke(Object obj) {
                            return u.Y((String) obj);
                        }
                    };
                    mVarA2.G(objN3);
                }
                function15 = (Function1) objN3;
            } else {
                function15 = function11;
            }
            if (i12 != 0) {
                objN2 = mVarA2.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.i
                        public final Object invoke(Object obj) {
                            return u.Z((List) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                function16 = (Function1) objN2;
            } else {
                function16 = function12;
            }
            if (n1.w.P()) {
                n1.w.Y(1724597789, i15, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedScreen (ChatFeedScreen.kt:240)");
            }
            g2.i iVar2 = (g2.i) mVarA2.l(g1.g());
            long openedTimestamp2 = chatFeedState.getOpenedTimestamp();
            attachmentConfiguration = chatFeedState.getAttachmentConfiguration();
            ui0.a.d progressIndicator2 = chatFeedState.getProgressIndicator();
            ui0.a.d queuePosition2 = chatFeedState.getQueuePosition();
            int unreadMessageCount2 = chatFeedState.getUnreadMessageCount();
            yi0.e.a networkIndicatorState2 = chatFeedState.getNetworkIndicatorState();
            boolean businessHours2 = chatFeedState.getBusinessHours();
            String openToEntryId2 = chatFeedState.getOpenToEntryId();
            ui0.a lastOutboundEntry2 = chatFeedState.getLastOutboundEntry();
            androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, zj0.k.j(z7.a, mVarA2, z7.b).getChatFeed().getChatBackground(), (x1) null, 2, (Object) null);
            Unit unit2 = Unit.INSTANCE;
            zP = mVarA2.P(iVar2);
            objN = mVarA2.N();
            if (zP) {
                attachmentConfiguration2 = attachmentConfiguration;
                if (objN == n1.m.a.a()) {
                }
                androidx.compose.ui.e eVarC3 = t0.c(eVarD2, unit2, (PointerInputEventHandler) objN);
                d0 d0VarA3 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarC3);
                z2.g.a aVar3 = z2.g.k0;
                function0A = aVar3.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA3, aVar3.e());
                z4.b(mVarA, i0VarF3, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar3.f());
                g0 g0Var3 = g0.a;
                int i112 = (e9.b.f << 6) | 6 | ((i15 << 3) & 896);
                int i113 = i15 >> 6;
                int i26 = i15 >> 3;
                int i27 = i14 << 21;
                AttachmentConfiguration attachmentConfiguration5 = attachmentConfiguration2;
                ij0.e0.u(g0Var3, openedTimestamp2, bVar, progressIndicator2, queuePosition2, unreadMessageCount2, networkIndicatorState2, businessHours2, openToEntryId2, lastOutboundEntry2, agentConfiguration, attachmentConfiguration5, function1, function2, function3, function5, function6, function7, function8, mVarA2, i112, (i113 & 3670016) | (i113 & 14) | (i26 & 896) | (i26 & 7168) | (i26 & 57344) | (458752 & i113) | (29360128 & i27) | (i27 & 234881024));
                mVar2 = mVarA2;
                int i28 = i14 << 9;
                String str6 = str3;
                List<Attachment> list5 = listEmptyList;
                Function1<? super String, Unit> function111 = function15;
                Function1<? super List<Attachment>, Unit> function112 = function16;
                mj0.t0.V(chatFeedState.getChatState(), attachmentConfiguration5, function4, function0, false, function9, function10, str6, function111, list5, function112, mVar2, ((i15 >> 12) & 896) | ((i15 >> 18) & 7168) | (458752 & i28) | (3670016 & i28) | (i28 & 29360128) | ((i14 << 6) & 234881024) | ((i14 << 12) & 1879048192), (i14 >> 21) & 14, 16);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                str2 = str6;
                function13 = function111;
                list2 = list5;
                function14 = function112;
            } else {
                attachmentConfiguration2 = attachmentConfiguration;
            }
            objN = new j(iVar2);
            mVarA2.G(objN);
            androidx.compose.ui.e eVarC4 = t0.c(eVarD2, unit2, (PointerInputEventHandler) objN);
            d0 d0VarA4 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarC4);
            z2.g.a aVar4 = z2.g.k0;
            function0A = aVar4.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA4, aVar4.e());
            z4.b(mVarA, i0VarF4, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar4.f());
            g0 g0Var4 = g0.a;
            int i114 = (e9.b.f << 6) | 6 | ((i15 << 3) & 896);
            int i115 = i15 >> 6;
            int i29 = i15 >> 3;
            int i210 = i14 << 21;
            AttachmentConfiguration attachmentConfiguration6 = attachmentConfiguration2;
            ij0.e0.u(g0Var4, openedTimestamp2, bVar, progressIndicator2, queuePosition2, unreadMessageCount2, networkIndicatorState2, businessHours2, openToEntryId2, lastOutboundEntry2, agentConfiguration, attachmentConfiguration6, function1, function2, function3, function5, function6, function7, function8, mVarA2, i114, (i115 & 3670016) | (i115 & 14) | (i29 & 896) | (i29 & 7168) | (i29 & 57344) | (458752 & i115) | (29360128 & i210) | (i210 & 234881024));
            mVar2 = mVarA2;
            int i211 = i14 << 9;
            String str7 = str3;
            List<Attachment> list6 = listEmptyList;
            Function1<? super String, Unit> function113 = function15;
            Function1<? super List<Attachment>, Unit> function114 = function16;
            mj0.t0.V(chatFeedState.getChatState(), attachmentConfiguration6, function4, function0, false, function9, function10, str7, function113, list6, function114, mVar2, ((i15 >> 12) & 896) | ((i15 >> 18) & 7168) | (458752 & i211) | (3670016 & i211) | (i211 & 29360128) | ((i14 << 6) & 234881024) | ((i14 << 12) & 1879048192), (i14 >> 21) & 14, 16);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            str2 = str7;
            function13 = function113;
            list2 = list6;
            function14 = function114;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            str2 = str;
            list2 = list;
            function13 = function11;
            function14 = function12;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.j
                public final Object invoke(Object obj, Object obj2) {
                    return u.a0(chatFeedState, bVar, agentConfiguration, function1, function2, function3, function4, function5, function6, function0, function7, function8, function9, function10, str2, list2, function13, function14, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit a0(ChatFeedState chatFeedState, e9.b bVar, AgentConfiguration agentConfiguration, Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function1 function5, Function1 function6, Function0 function0, Function1 function7, Function1 function8, Function0 function9, Function1 function10, String str, List list, Function1 function11, Function1 function12, int i2, int i3, int i4, n1.m mVar, int i5) {
        X(chatFeedState, bVar, agentConfiguration, function1, function2, function3, function4, function5, function6, function0, function7, function8, function9, function10, str, list, function11, function12, mVar, b3.a(i2 | 1), b3.a(i3), i4);
        return Unit.INSTANCE;
    }

    private static final void b0(Function0<Unit> function0, n1.m mVar, final int i2) {
        int i3;
        final Function0<Unit> function1;
        n1.m mVarA = mVar.A(-1348920499);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.P(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (mVarA.e((i3 & 3) != 2, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1348920499, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedTopBarActions (ChatFeedScreen.kt:303)");
            }
            function1 = function0;
            l7.c(function1, androidx.compose.ui.e.a, false, (h7) null, (f0.m) null, (x1) null, b0.a.b(), mVarA, (i3 & 14) | 1572912, 60);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function1 = function0;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.k
                public final Object invoke(Object obj, Object obj2) {
                    return u.c0(function1, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(Function0 function0, int i2, n1.m mVar, int i3) {
        b0(function0, mVar, b3.a(i2 | 1));
        return Unit.INSTANCE;
    }

    private static final void u(y.a aVar, final Function1<? super String, Unit> function1, final Function4<? super Function1<? super String, Unit>, ? super y.a, ? super n1.m, ? super Integer, Unit> function4, n1.m mVar, final int i2) {
        int i3;
        final y.a aVar2;
        n1.m mVarA = mVar.A(2009064659);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.w(aVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(function4) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2009064659, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedAnimatedContent (ChatFeedScreen.kt:198)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.d
                    public final Object invoke(Object obj) {
                        return u.v((androidx.compose.animation.d) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function2 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar3.a()) {
                objN2 = new Function1() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.e
                    public final Object invoke(Object obj) {
                        return u.w((y.a) obj);
                    }
                };
                mVarA.G(objN2);
            }
            aVar2 = aVar;
            androidx.compose.animation.a.b(aVar2, (androidx.compose.ui.e) null, function2, (b2.e) null, "ChatStateAnimation", (Function1) objN2, v1.v.e(-1802592889, true, new Function4() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.f
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return u.x(function4, function1, (z.b) obj, (y.a) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }, mVarA, 54), mVarA, (i3 & 14) | 1794432, 10);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            aVar2 = aVar;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.g
                public final Object invoke(Object obj, Object obj2) {
                    return u.y(aVar2, function1, function4, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z.i v(androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$AnimatedContent");
        wi0.e eVar = wi0.e.a;
        return androidx.compose.animation.a.f(wi0.e.j(eVar, 0, 0, 3, null), wi0.e.l(eVar, 0, 0, 3, null));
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
    public static final Unit x(Function4 function4, Function1 function1, z.b bVar, y.a aVar, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(aVar, "currentState");
        if (n1.w.P()) {
            n1.w.Y(-1802592889, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedAnimatedContent.<anonymous> (ChatFeedScreen.kt:216)");
        }
        function4.invoke(function1, aVar, mVar, Integer.valueOf(i2 & 112));
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(y.a aVar, Function1 function1, Function4 function4, int i2, n1.m mVar, int i3) {
        u(aVar, function1, function4, mVar, b3.a(i2 | 1));
        return Unit.INSTANCE;
    }

    private static final void z(y.a aVar, final Function0<Unit> function0, final Function0<Unit> function1, final Function4<? super Function1<? super String, Unit>, ? super y.a, ? super n1.m, ? super Integer, Unit> function4, n1.m mVar, final int i2) {
        int i3;
        final y.a aVar2;
        n1.m mVarA = mVar.A(1156861065);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.w(aVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= mVarA.P(function4) ? NewHope.SENDB_BYTES : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1156861065, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedContainer (ChatFeedScreen.kt:167)");
            }
            int i4 = k.a[aVar.ordinal()];
            final boolean z = i4 == 1 || i4 == 2 || i4 == 3;
            int i5 = ui0.h.r;
            boolean z2 = (i3 & 112) == 32;
            Object objN = mVarA.N();
            if (z2 || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.r
                    public final Object invoke() {
                        return u.A(function0);
                    }
                };
                mVarA.G(objN);
            }
            aVar2 = aVar;
            m2.w(i5, (Function0) objN, null, v1.v.e(1313617072, true, new Function4() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.s
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return u.B(z, function1, (f3) obj, (Function1) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }, mVarA, 54), 0L, v1.v.e(740954714, true, new Function3() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.t
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return u.D(aVar2, function4, (Function1) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 199680, 20);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            aVar2 = aVar;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.b
                public final Object invoke(Object obj, Object obj2) {
                    return u.E(aVar2, function0, function1, function4, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
