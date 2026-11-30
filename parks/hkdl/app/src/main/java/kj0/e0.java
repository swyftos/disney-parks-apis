package kj0;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import c0.w0;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AgentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import h0.h;
import i2.m;
import k1.b0;
import k1.c0;
import k1.d3;
import k1.g;
import k1.h2;
import k1.k2;
import k1.l3;
import k1.n3;
import k1.o1;
import k1.q0;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import oj0.e;
import p003zj0.EntryFocusState;
import p003zj0.g2;
import s1.v;
import u2.d0;
import w8.u;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a¸\u0002\u0010(\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u00132\u0006\u0010\u0016\u001a\u00020\u00152!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u00172#\u0010\u001f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001c0\u00172!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u0017H\u0001¢\u0006\u0004\b(\u0010)\u001aØ\u0001\u0010.\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\r2\u0006\u0010-\u001a\u00020,2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u00172#\u0010\u001f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001c0\u00172!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u0017H\u0003¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001c00H\u0003¢\u0006\u0004\b2\u00103¨\u00068²\u0006\f\u00104\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u0010\u00107\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u00020,8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/foundation/layout/e0;", "", "openedTimestamp", "Lx8/b;", "Lkj0/a;", "pagingItems", "Lkj0/a$d;", "progressIndicator", "queuePosition", "", "unreadMessageCount", "Loj0/e$a;", "networkIndicatorState", "", "businessHours", "", "openToEntryId", "lastOutboundEntry", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AgentConfiguration;", "agentConfiguration", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "attachmentConfiguration", "Lkotlin/Function1;", "Lsk0/a;", "Lkotlin/ParameterName;", "name", "mode", "", "navigateToPreChat", "attachmentId", "navigateToAttachmentViewer", "entryId", "navigateToForm", "Lkj0/a$a;", "onRead", "onRetry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "onSelection", "onCancel", "u", "(Landroidx/compose/foundation/layout/e0;JLx8/b;Lkj0/a$d;Lkj0/a$d;ILoj0/e$a;ZLjava/lang/String;Lkj0/a;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "entry", "useHumanAgentAvatar", "Lzj0/f0;", "entryFocusState", "Q", "(Lkj0/a;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;ZLzj0/f0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "content", "T", "(Lkj0/a;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "isScrolledBack", "isScrollInProgress", "firstFullyVisibleItemIndex", "scrolledToOutbound", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeed.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeed.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ChatFeedKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,304:1\n607#2:305\n604#2,6:306\n1282#3,3:312\n1285#3,3:316\n1282#3,6:319\n1282#3,6:325\n1282#3,6:331\n1282#3,6:337\n1282#3,6:343\n1282#3,6:349\n1282#3,6:355\n1282#3,6:361\n1282#3,6:439\n1282#3,6:445\n1282#3,6:455\n1282#3,6:508\n1282#3,6:601\n1282#3,6:607\n1282#3,6:613\n1282#3,6:619\n1282#3,6:625\n1282#3,6:631\n1282#3,6:637\n605#4:315\n70#5:367\n68#5,8:368\n77#5:464\n70#5:465\n66#5,10:466\n77#5:506\n70#5:514\n67#5,9:515\n77#5:554\n80#6,6:376\n87#6,3:391\n90#6,2:400\n80#6,6:412\n87#6,3:427\n90#6,2:436\n94#6:453\n94#6:463\n80#6,6:476\n87#6,3:491\n90#6,2:500\n94#6:505\n80#6,6:524\n87#6,3:539\n90#6,2:548\n94#6:553\n80#6,6:574\n87#6,3:589\n90#6,2:598\n94#6:645\n391#7,9:382\n400#7:402\n391#7,9:418\n400#7:438\n401#7,2:451\n401#7,2:461\n391#7,9:482\n400#7,3:502\n391#7,9:530\n400#7,3:550\n391#7,9:580\n400#7:600\n401#7,2:643\n4360#8,6:394\n4360#8,6:430\n4360#8,6:494\n4360#8,6:542\n4360#8,6:592\n87#9:403\n85#9,8:404\n94#9:454\n87#9:563\n83#9,10:564\n94#9:646\n75#10:507\n85#11:555\n85#11:556\n85#11:557\n85#11:558\n117#11,2:559\n85#11:561\n1#12:562\n*S KotlinDebug\n*F\n+ 1 ChatFeed.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ChatFeedKt\n*L\n82#1:305\n82#1:306,6\n82#1:312,3\n82#1:316,3\n83#1:319,6\n85#1:325,6\n86#1:331,6\n93#1:337,6\n94#1:343,6\n101#1:349,6\n115#1:355,6\n123#1:361,6\n147#1:439,6\n154#1:445,6\n194#1:455,6\n261#1:508,6\n293#1:601,6\n294#1:607,6\n295#1:613,6\n296#1:619,6\n297#1:625,6\n298#1:631,6\n299#1:637,6\n82#1:315\n133#1:367\n133#1:368,8\n133#1:464\n214#1:465\n214#1:466,10\n214#1:506\n257#1:514\n257#1:515,9\n257#1:554\n133#1:376,6\n133#1:391,3\n133#1:400,2\n140#1:412,6\n140#1:427,3\n140#1:436,2\n140#1:453\n133#1:463\n214#1:476,6\n214#1:491,3\n214#1:500,2\n214#1:505\n257#1:524,6\n257#1:539,3\n257#1:548,2\n257#1:553\n280#1:574,6\n280#1:589,3\n280#1:598,2\n280#1:645\n133#1:382,9\n133#1:402\n140#1:418,9\n140#1:438\n140#1:451,2\n133#1:461,2\n214#1:482,9\n214#1:502,3\n257#1:530,9\n257#1:550,3\n280#1:580,9\n280#1:600\n280#1:643,2\n133#1:394,6\n140#1:430,6\n214#1:494,6\n257#1:542,6\n280#1:592,6\n140#1:403\n140#1:404,8\n140#1:454\n280#1:563\n280#1:564,10\n280#1:646\n254#1:507\n83#1:555\n85#1:556\n86#1:557\n93#1:558\n93#1:559,2\n94#1:561\n*E\n"})
public final class e0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeedKt$ChatFeed$1$1", f = "ChatFeed.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ kj0.a k;
        final /* synthetic */ LazyListState l;
        final /* synthetic */ o1<String> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kj0.a aVar, LazyListState lazyListState, o1<String> o1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = aVar;
            this.l = lazyListState;
            this.m = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, this.m, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x003a  */
        /* JADX WARN: Code duplicated, block: B:19:0x0040  */
        /* JADX WARN: Code duplicated, block: B:22:0x0051 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            LazyListState lazyListState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (e0.O(this.m) != null) {
                    kj0.a aVar = this.k;
                    if (!Intrinsics.areEqual(aVar != null ? aVar.getKeyId() : null, e0.O(this.m))) {
                        o1<String> o1Var = this.m;
                        kj0.a aVar2 = this.k;
                        e0.P(o1Var, aVar2 != null ? aVar2.getKeyId() : null);
                        lazyListState = this.l;
                        this.j = 1;
                        if (m.c(lazyListState, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    o1<String> o1Var2 = this.m;
                    kj0.a aVar3 = this.k;
                    e0.P(o1Var2, aVar3 != null ? aVar3.getKeyId() : null);
                    lazyListState = this.l;
                    this.j = 1;
                    if (m.c(lazyListState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeedKt$ChatFeed$2$1", f = "ChatFeed.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ x8.b<kj0.a> k;
        final /* synthetic */ LazyListState l;
        final /* synthetic */ kj0.a.d m;
        final /* synthetic */ n3<Boolean> n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x8.b<kj0.a> bVar, LazyListState lazyListState, kj0.a.d dVar, n3<Boolean> n3Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = bVar;
            this.l = lazyListState;
            this.m = dVar;
            this.n = n3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean c(kj0.a.d dVar, boolean z, n3 n3Var) {
            if (e0.w(n3Var)) {
                return false;
            }
            return (dVar != null && dVar.b()) || z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, this.m, this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final boolean z = this.k.i().e().f() instanceof u.c;
                LazyListState lazyListState = this.l;
                x8.b<kj0.a> bVar = this.k;
                final kj0.a.d dVar = this.m;
                final n3<Boolean> n3Var = this.n;
                Function0 function0 = new Function0() { // from class: yj0.f0
                    public final Object invoke() {
                        return Boolean.valueOf(e0.b.c(dVar, z, n3Var));
                    }
                };
                this.j = 1;
                if (m.d(lazyListState, bVar, function0, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeedKt$ChatFeed$3$1", f = "ChatFeed.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        final /* synthetic */ o1<EntryFocusState> l;
        final /* synthetic */ x8.b<kj0.a> m;
        final /* synthetic */ LazyListState n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(o1<EntryFocusState> o1Var, x8.b<kj0.a> bVar, LazyListState lazyListState, Continuation<? super c> continuation) {
            super(2, continuation);
            this.l = o1Var;
            this.m = bVar;
            this.n = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.l, this.m, this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            o1<EntryFocusState> o1Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e0.x(this.l);
                x8.b<kj0.a> bVar = this.m;
                LazyListState lazyListState = this.n;
                o1<EntryFocusState> o1Var2 = this.l;
                if ((bVar.i().e().f() instanceof u.c) && !e0.x(o1Var2).getIsScrolled()) {
                    String entryId = e0.x(o1Var2).getEntryId();
                    this.j = o1Var2;
                    this.k = 1;
                    if (m.e(lazyListState, entryId, bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    o1Var = o1Var2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o1Var = (o1) this.j;
            ResultKt.throwOnFailure(obj);
            e0.x(o1Var).k(true);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeedKt$ChatFeed$4$2$1$1", f = "ChatFeed.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ LazyListState k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(LazyListState lazyListState, Continuation<? super d> continuation) {
            super(2, continuation);
            this.k = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LazyListState lazyListState = this.k;
                this.j = 1;
                if (m.c(lazyListState, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(final kj0.a.d dVar, final kj0.a.d dVar2, final AgentConfiguration agentConfiguration, h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-293753847, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:155)");
            }
            T(dVar, v.e(-1734470817, true, new Function2() { // from class: yj0.p
                public final Object invoke(Object obj, Object obj2) {
                    return e0.B(dVar, dVar2, agentConfiguration, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit B(kj0.a.d dVar, kj0.a.d dVar2, AgentConfiguration agentConfiguration, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1734470817, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:156)");
            }
            ak0.o1.q(dVar, dVar2, agentConfiguration.getUseProgressIndicators(), composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object C(kj0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return aVar.getKeyId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object D(kj0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return aVar.getContentType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(x8.b bVar, final AttachmentConfiguration attachmentConfiguration, final AgentConfiguration agentConfiguration, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function1 function5, final Function1 function6, final o1 o1Var, h hVar, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.z(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (composer.g((i3 & 145) != 144, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1800846546, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:165)");
            }
            final kj0.a aVar = (kj0.a) bVar.f(i);
            T(aVar, v.e(-1247311576, true, new Function2() { // from class: yj0.o
                public final Object invoke(Object obj, Object obj2) {
                    return e0.F(aVar, attachmentConfiguration, agentConfiguration, function1, function2, function3, function4, function5, function6, o1Var, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit F(kj0.a aVar, AttachmentConfiguration attachmentConfiguration, AgentConfiguration agentConfiguration, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, o1 o1Var, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1247311576, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:167)");
            }
            Q(aVar, attachmentConfiguration, agentConfiguration.getUseHumanAgentAvatar(), x(o1Var), function1, function2, function3, function4, function5, function6, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(final kj0.a.b bVar, final Function1 function1, h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1869038912, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:183)");
            }
            T(bVar, v.e(876389526, true, new Function2() { // from class: yj0.n
                public final Object invoke(Object obj, Object obj2) {
                    return e0.H(bVar, function1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(kj0.a.b bVar, Function1 function1, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(876389526, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:184)");
            }
            C0110l3.i(bVar, function1, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(p0 p0Var, LazyListState lazyListState) {
        i.d(p0Var, (CoroutineContext) null, (r0) null, new d(lazyListState, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(androidx.compose.foundation.layout.e0 e0Var, long j, x8.b bVar, kj0.a.d dVar, kj0.a.d dVar2, int i, e.a aVar, boolean z, String str, kj0.a aVar2, AgentConfiguration agentConfiguration, AttachmentConfiguration attachmentConfiguration, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, int i2, int i3, Composer composer, int i4) {
        u(e0Var, j, bVar, dVar, dVar2, i, aVar, z, str, aVar2, agentConfiguration, attachmentConfiguration, function1, function2, function3, function4, function5, function6, function7, composer, k2.a(i2 | 1), k2.a(i3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K(LazyListState lazyListState) {
        return lazyListState.isScrollInProgress();
    }

    private static final boolean L(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int M(LazyListState lazyListState) {
        return m.a(lazyListState);
    }

    private static final int N(n3<Integer> n3Var) {
        return ((Number) n3Var.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String O(o1<String> o1Var) {
        return (String) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(o1<String> o1Var, String str) {
        o1Var.setValue(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void Q(final kj0.a aVar, final AttachmentConfiguration attachmentConfiguration, final boolean z, final EntryFocusState entryFocusState, final Function1<? super p000sk0.a, Unit> function1, final Function1<? super String, Unit> function2, final Function1<? super String, Unit> function3, final Function1<? super kj0.a.a, Unit> function4, final Function1<? super OptionItem, Unit> function5, final Function1<? super kj0.a.a, Unit> function6, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Function1<? super String, Unit> function7;
        final Function1<? super OptionItem, Unit> function8;
        Function1<? super kj0.a.a, Unit> function9;
        Composer composer2;
        Unit unit;
        Composer composerD = composer.D(1650850432);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerD.changed(aVar) : composerD.R(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(attachmentConfiguration) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(entryFocusState) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.R(function2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            function7 = function3;
            i2 |= composerD.R(function7) ? 1048576 : 524288;
        } else {
            function7 = function3;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerD.R(function4) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            function8 = function5;
            i2 |= composerD.R(function8) ? 67108864 : 33554432;
        } else {
            function8 = function5;
        }
        if ((805306368 & i) == 0) {
            function9 = function6;
            i2 |= composerD.R(function9) ? 536870912 : 268435456;
        } else {
            function9 = function6;
        }
        if (composerD.g((306783379 & i2) != 306783378, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1650850432, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.EntryContainer (ChatFeed.kt:211)");
            }
            if (aVar == null) {
                composerD.v(-1184728597);
                composerD.t();
                unit = null;
            } else {
                composerD.v(-1184728596);
                Modifier.a aVar2 = Modifier.a;
                d0 d0VarI = p.i(y1.e.a.o(), false);
                int iHashCode = Long.hashCode(g.b(composerD, 0));
                int i3 = i2;
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar2);
                w2.g.a aVar3 = w2.g.y0;
                Function0 function0A = aVar3.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                Composer composerA = q3.a(composerD);
                q3.b(composerA, d0VarI, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                Function2 function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                if (aVar instanceof kj0.a.c) {
                    composerD.v(1750871397);
                    C0110l3.i(aVar, function1, composerD, (i3 & 14) | ((i3 >> 9) & 112));
                    composerD.t();
                } else if (aVar instanceof kj0.a.a) {
                    composerD.v(1750876567);
                    final Function1<? super kj0.a.a, Unit> function10 = function9;
                    b0.c(g2.c().d(entryFocusState), v.e(-966004555, true, new Function2() { // from class: yj0.t
                        public final Object invoke(Object obj, Object obj2) {
                            return e0.R(aVar, z, attachmentConfiguration, function2, function7, function4, function8, function10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), composerD, h2.i | 48);
                    composerD.t();
                } else if (aVar instanceof kj0.a.b) {
                    composerD.v(1750911141);
                    C0110l3.i(aVar, function1, composerD, (i3 & 14) | ((i3 >> 9) & 112));
                    composerD.t();
                } else {
                    if (!(aVar instanceof kj0.a.d) && !(aVar instanceof kj0.a.e)) {
                        composerD.v(1750870618);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(1750917848);
                    composerD.t();
                }
                composerD.l();
                composerD.t();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                composerD.v(1624400378);
                composer2 = composerD;
                dk0.m.h(false, 0.0f, 0.0f, composer2, 0, 7);
                composer2.t();
            } else {
                composer2 = composerD;
                composer2.v(1624350747);
                composer2.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.u
                public final Object invoke(Object obj, Object obj2) {
                    return e0.S(aVar, attachmentConfiguration, z, entryFocusState, function1, function2, function3, function4, function5, function6, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit R(kj0.a aVar, boolean z, AttachmentConfiguration attachmentConfiguration, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-966004555, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.EntryContainer.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:219)");
            }
            lj0.a aVarB = i2.b.b((kj0.a.a) aVar);
            if (aVarB instanceof lj0.a.C0023a) {
                composer.v(-617436464);
                i.i((lj0.a.C0023a) aVarB, z, composer, 0);
                composer.t();
            } else if (aVarB instanceof lj0.a.b) {
                composer.v(-617430698);
                p2.E((lj0.a.b) aVarB, attachmentConfiguration, z, function1, function2, function3, function4, function5, composer, 0);
                composer.t();
            } else {
                if (!(aVarB instanceof lj0.a.c)) {
                    composer.v(-617439648);
                    composer.t();
                    throw new NoWhenBranchMatchedException();
                }
                composer.v(-617411495);
                composer.t();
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
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit S(kj0.a aVar, AttachmentConfiguration attachmentConfiguration, boolean z, EntryFocusState entryFocusState, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        Q(aVar, attachmentConfiguration, z, entryFocusState, function1, function2, function3, function4, function5, function6, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void T(final kj0.a aVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-709631354);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerD.changed(aVar) : composerD.R(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-709631354, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.OverridableEntryContainer (ChatFeed.kt:252)");
            }
            l lVar = (l) composerD.p(k1.g2.c());
            Unit unit = null;
            final Float fValueOf = aVar != null ? Float.valueOf(aVar.getTimestamp()) : null;
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            boolean zChanged = composerD.changed(fValueOf);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: yj0.q
                    public final Object invoke(Object obj) {
                        return e0.U(fValueOf, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = d3.u.e(modifierH, true, (Function1) objO);
            d0 d0VarI = p.i(y1.e.a.o(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierE);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            if (aVar == null) {
                composerD.v(-1657275124);
                composerD.t();
            } else {
                composerD.v(-1657275123);
                lVar.a(aVar, v.e(1689528846, true, new Function2() { // from class: yj0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return e0.V(function2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, (i2 & 14) | 48);
                composerD.t();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                composerD.v(916374229);
                function2.invoke(composerD, Integer.valueOf((i2 >> 3) & 14));
                composerD.t();
            } else {
                composerD.v(916370633);
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.s
                public final Object invoke(Object obj, Object obj2) {
                    return e0.W(aVar, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(Float f, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (f != null) {
            d3.d0.C0(f0Var, f.floatValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Function2 function2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1689528846, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.OverridableEntryContainer.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:266)");
            }
            function2.invoke(composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(kj0.a aVar, Function2 function2, int i, Composer composer, int i2) {
        T(aVar, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void u(final androidx.compose.foundation.layout.e0 e0Var, final long j, final x8.b<kj0.a> bVar, final kj0.a.d dVar, final kj0.a.d dVar2, final int i, final e.a aVar, final boolean z, final String str, final kj0.a aVar2, final AgentConfiguration agentConfiguration, final AttachmentConfiguration attachmentConfiguration, final Function1<? super p000sk0.a, Unit> function1, final Function1<? super String, Unit> function2, final Function1<? super String, Unit> function3, final Function1<? super kj0.a.a, Unit> function4, final Function1<? super kj0.a.a, Unit> function5, final Function1<? super OptionItem, Unit> function6, final Function1<? super kj0.a.a, Unit> function7, Composer composer, final int i2, final int i3) {
        int i4;
        kj0.a aVar3;
        int i5;
        Composer composer2;
        Object bVar2;
        char c2;
        n3 n3Var;
        Object obj;
        Composer composer3;
        lj0.a.b bVarH;
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "pagingItems");
        Intrinsics.checkNotNullParameter(aVar, "networkIndicatorState");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Intrinsics.checkNotNullParameter(function1, "navigateToPreChat");
        Intrinsics.checkNotNullParameter(function2, "navigateToAttachmentViewer");
        Intrinsics.checkNotNullParameter(function3, "navigateToForm");
        Intrinsics.checkNotNullParameter(function4, "onRead");
        Intrinsics.checkNotNullParameter(function5, "onRetry");
        Intrinsics.checkNotNullParameter(function6, "onSelection");
        Intrinsics.checkNotNullParameter(function7, "onCancel");
        Composer composerD = composer.D(-748928328);
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerD.changed(e0Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.A(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? composerD.changed(bVar) : composerD.R(bVar) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerD.R(dVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerD.R(dVar2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= composerD.z(i) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= composerD.z(aVar.ordinal()) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= composerD.w(z) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= composerD.changed(str) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            aVar3 = aVar2;
            i4 |= (i2 & 1073741824) == 0 ? composerD.changed(aVar3) : composerD.R(aVar3) ? 536870912 : 268435456;
        } else {
            aVar3 = aVar2;
        }
        int i6 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (composerD.R(agentConfiguration) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerD.R(attachmentConfiguration) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= composerD.R(function3) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= composerD.R(function4) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= composerD.R(function5) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= composerD.R(function6) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= composerD.R(function7) ? 67108864 : 33554432;
        }
        int i7 = i5;
        if (composerD.g(((i6 & 306783379) == 306783378 && (38347923 & i7) == 38347922) ? false : true, i6 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-748928328, i6, i7, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed (ChatFeed.kt:79)");
            }
            final LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, composerD, 0, 3);
            Object objO = composerD.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            final p0 p0Var = (p0) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar4.a()) {
                objO2 = androidx.compose.runtime.d0.e(new Function0() { // from class: yj0.k
                    public final Object invoke() {
                        return Boolean.valueOf(e0.v(lazyListStateC));
                    }
                });
                composerD.I(objO2);
            }
            n3 n3Var2 = (n3) objO2;
            Object objO3 = composerD.O();
            if (objO3 == aVar4.a()) {
                objO3 = androidx.compose.runtime.d0.e(new Function0() { // from class: yj0.v
                    public final Object invoke() {
                        return Boolean.valueOf(e0.K(lazyListStateC));
                    }
                });
                composerD.I(objO3);
            }
            n3 n3Var3 = (n3) objO3;
            Object objO4 = composerD.O();
            if (objO4 == aVar4.a()) {
                objO4 = androidx.compose.runtime.d0.e(new Function0() { // from class: yj0.w
                    public final Object invoke() {
                        return Integer.valueOf(e0.M(lazyListStateC));
                    }
                });
                composerD.I(objO4);
            }
            n3 n3Var4 = (n3) objO4;
            kj0.a aVar5 = (kj0.a) CollectionsKt.lastOrNull(bVar.h().d());
            final kj0.a.b bVar3 = new kj0.a.b(aVar5 != null ? aVar5.getTimestamp() : j);
            Object objO5 = composerD.O();
            if (objO5 == aVar4.a()) {
                objO5 = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                composerD.I(objO5);
            }
            o1 o1Var = (o1) objO5;
            Object objO6 = composerD.O();
            if (objO6 == aVar4.a()) {
                objO6 = androidx.compose.runtime.d0.i(new EntryFocusState(str), (l3) null, 2, (Object) null);
                composerD.I(objO6);
            }
            final o1 o1Var2 = (o1) objO6;
            if (!L(n3Var3) && (bVarH = i2.i.h(bVar, N(n3Var4))) != null) {
                function4.invoke(bVarH);
                Unit unit = Unit.INSTANCE;
            }
            String keyId = aVar3 != null ? aVar3.getKeyId() : null;
            boolean zChanged = ((1879048192 & i6) == 536870912 || ((i6 & 1073741824) != 0 && composerD.R(aVar3))) | composerD.changed(lazyListStateC);
            Object objO7 = composerD.O();
            if (zChanged || objO7 == aVar4.a()) {
                objO7 = new a(aVar3, lazyListStateC, o1Var, null);
                composerD.I(objO7);
            }
            q0.g(keyId, (Function2) objO7, composerD, 0);
            u uVarF = bVar.i().e().f();
            Boolean boolValueOf = dVar != null ? Boolean.valueOf(dVar.b()) : null;
            Boolean boolValueOf2 = Boolean.valueOf(w(n3Var2));
            int i8 = i6 & 896;
            boolean zChanged2 = (i8 == 256 || ((i6 & 512) != 0 && composerD.R(bVar))) | composerD.changed(lazyListStateC) | composerD.R(dVar);
            Object objO8 = composerD.O();
            if (zChanged2 || objO8 == aVar4.a()) {
                c2 = 256;
                bVar2 = new b(bVar, lazyListStateC, dVar, n3Var2, null);
                n3Var = n3Var2;
                composerD.I(bVar2);
            } else {
                bVar2 = objO8;
                n3Var = n3Var2;
                c2 = 256;
            }
            q0.e(uVarF, boolValueOf, boolValueOf2, (Function2) bVar2, composerD, 0);
            u uVarF2 = bVar.i().e().f();
            boolean zChanged3 = (i8 == c2 || ((i6 & 512) != 0 && composerD.R(bVar))) | composerD.changed(lazyListStateC);
            Object objO9 = composerD.O();
            if (zChanged3 || objO9 == aVar4.a()) {
                obj = null;
                objO9 = new c(o1Var2, bVar, lazyListStateC, null);
                composerD.I(objO9);
            } else {
                obj = null;
            }
            q0.g(uVarF2, (Function2) objO9, composerD, 0);
            final String strA = b3.h.a(h.q, composerD, 0);
            Modifier.a aVar6 = Modifier.a;
            Modifier modifierC = androidx.compose.foundation.layout.e0.c(e0Var, g3.f(aVar6, 0.0f, 1, obj), 1.0f, false, 2, (Object) null);
            y1.e.a aVar7 = y1.e.a;
            d0 d0VarI = p.i(aVar7.b(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierC);
            w2.g.a aVar8 = w2.g.y0;
            Function0 function0A = aVar8.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar8.e());
            q3.b(composerA, c0VarI, aVar8.g());
            Function2 function2B = aVar8.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar8.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            Modifier modifierF = g3.f(aVar6, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            d0 d0VarA = androidx.compose.foundation.layout.b0.a(iVar.d(), aVar7.k(), composerD, 6);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF);
            Function0 function0A2 = aVar8.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA, aVar8.e());
            q3.b(composerA2, c0VarI2, aVar8.g());
            Function2 function2B2 = aVar8.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar8.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            f3.i(aVar, z, composerD, (i6 >> 18) & 126);
            Modifier modifierP = o2.p(g3.f(aVar6, 0.0f, 1, (Object) null), pk0.a.c.a.a(), 0.0f, 2, (Object) null);
            boolean zChanged4 = composerD.changed(strA);
            Object objO10 = composerD.O();
            if (zChanged4 || objO10 == aVar4.a()) {
                objO10 = new Function1() { // from class: yj0.x
                    public final Object invoke(Object obj2) {
                        return e0.y(strA, (f0) obj2);
                    }
                };
                composerD.I(objO10);
            }
            Modifier modifierF2 = d3.u.f(modifierP, false, (Function1) objO10, 1, (Object) null);
            androidx.compose.foundation.layout.i.f fVarR = iVar.r(pk0.a.a.a());
            boolean zR = composerD.R(dVar) | composerD.R(dVar2) | composerD.R(agentConfiguration) | (i8 == 256 || ((i6 & 512) != 0 && composerD.R(bVar))) | composerD.R(attachmentConfiguration) | ((i7 & 896) == 256) | ((i7 & 7168) == 2048) | ((57344 & i7) == 16384) | ((3670016 & i7) == 1048576) | ((29360128 & i7) == 8388608) | ((234881024 & i7) == 67108864) | composerD.changed(bVar3);
            Object objO11 = composerD.O();
            if (zR || objO11 == aVar4.a()) {
                composer3 = composerD;
                Function1 function8 = new Function1() { // from class: yj0.y
                    public final Object invoke(Object obj2) {
                        return e0.z(bVar, bVar3, dVar, dVar2, agentConfiguration, attachmentConfiguration, function1, function2, function3, function5, function6, function7, o1Var2, (LazyListScope) obj2);
                    }
                };
                composer3.I(function8);
                objO11 = function8;
            } else {
                composer3 = composerD;
            }
            composer2 = composer3;
            LazyDslKt.LazyColumn(modifierF2, lazyListStateC, (r2) null, true, fVarR, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO11, composer2, 27648, 484);
            composer2.l();
            boolean zW = w(n3Var);
            boolean zR2 = composer2.R((Object) r19) | composer2.changed(lazyListStateC);
            Object objO12 = composer2.O();
            if (zR2 || objO12 == aVar4.a()) {
                objO12 = new Function0() { // from class: yj0.z
                    public final Object invoke() {
                        return e0.I(p0Var, lazyListStateC);
                    }
                };
                composer2.I(objO12);
            }
            z2.j(zW, i, null, (Function0) objO12, composer2, (i6 >> 12) & 112, 4);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.a0
                public final Object invoke(Object obj2, Object obj3) {
                    return e0.J(e0Var, j, bVar, dVar, dVar2, i, aVar, z, str, aVar2, agentConfiguration, attachmentConfiguration, function1, function2, function3, function4, function5, function6, function7, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(LazyListState lazyListState) {
        return m.b(lazyListState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryFocusState x(o1<EntryFocusState> o1Var) {
        return (EntryFocusState) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.k0(f0Var, str);
        d3.d0.B0(f0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(final x8.b bVar, final kj0.a.b bVar2, final kj0.a.d dVar, final kj0.a.d dVar2, final AgentConfiguration agentConfiguration, final AttachmentConfiguration attachmentConfiguration, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function1 function5, final Function1 function6, final o1 o1Var, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, "typingIndicator", (Object) null, v.c(-293753847, true, new Function3() { // from class: yj0.b0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e0.A(dVar, dVar2, agentConfiguration, (h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        lazyListScope.items(bVar.g(), x8.a.b(bVar, new Function1() { // from class: yj0.c0
            public final Object invoke(Object obj) {
                return e0.C((a) obj);
            }
        }), x8.a.a(bVar, new Function1() { // from class: yj0.d0
            public final Object invoke(Object obj) {
                return e0.D((a) obj);
            }
        }), v.c(1800846546, true, new Function4() { // from class: yj0.l
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return e0.E(bVar, attachmentConfiguration, agentConfiguration, function1, function2, function3, function4, function5, function6, o1Var, (h) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }));
        LazyListScope.item$default(lazyListScope, bVar2.getKeyId(), (Object) null, v.c(-1869038912, true, new Function3() { // from class: yj0.m
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e0.G(bVar2, function1, (h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        return Unit.INSTANCE;
    }
}
