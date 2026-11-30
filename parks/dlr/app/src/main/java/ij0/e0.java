package ij0;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AgentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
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
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p003jj0.EntryFocusState;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a¸\u0002\u0010(\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u00132\u0006\u0010\u0016\u001a\u00020\u00152!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u00172#\u0010\u001f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001c0\u00172!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u0017H\u0001¢\u0006\u0004\b(\u0010)\u001aØ\u0001\u0010.\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\r2\u0006\u0010-\u001a\u00020,2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u00172#\u0010\u001f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001c0\u00172!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001c0\u00172\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u0017H\u0003¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001c00H\u0003¢\u0006\u0004\b2\u00103¨\u00068²\u0006\f\u00104\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u0010\u00107\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u00020,8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/foundation/layout/f0;", "", "openedTimestamp", "Le9/b;", "Lui0/a;", "pagingItems", "Lui0/a$d;", "progressIndicator", "queuePosition", "", "unreadMessageCount", "Lyi0/e$a;", "networkIndicatorState", "", "businessHours", "", "openToEntryId", "lastOutboundEntry", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AgentConfiguration;", "agentConfiguration", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "attachmentConfiguration", "Lkotlin/Function1;", "Lck0/a;", "Lkotlin/ParameterName;", "name", "mode", "", "navigateToPreChat", "attachmentId", "navigateToAttachmentViewer", "entryId", "navigateToForm", "Lui0/a$a;", "onRead", "onRetry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "onSelection", "onCancel", "u", "(Landroidx/compose/foundation/layout/f0;JLe9/b;Lui0/a$d;Lui0/a$d;ILyi0/e$a;ZLjava/lang/String;Lui0/a;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "entry", "useHumanAgentAvatar", "Ljj0/f0;", "entryFocusState", "Q", "(Lui0/a;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;ZLjj0/f0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Lkotlin/Function0;", "content", "T", "(Lui0/a;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "isScrolledBack", "isScrollInProgress", "firstFullyVisibleItemIndex", "scrolledToOutbound", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeed.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeed.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ChatFeedKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,304:1\n607#2:305\n604#2,6:306\n1282#3,3:312\n1285#3,3:316\n1282#3,6:319\n1282#3,6:325\n1282#3,6:331\n1282#3,6:337\n1282#3,6:343\n1282#3,6:349\n1282#3,6:355\n1282#3,6:361\n1282#3,6:439\n1282#3,6:445\n1282#3,6:455\n1282#3,6:508\n1282#3,6:601\n1282#3,6:607\n1282#3,6:613\n1282#3,6:619\n1282#3,6:625\n1282#3,6:631\n1282#3,6:637\n605#4:315\n70#5:367\n68#5,8:368\n77#5:464\n70#5:465\n66#5,10:466\n77#5:506\n70#5:514\n67#5,9:515\n77#5:554\n80#6,6:376\n87#6,3:391\n90#6,2:400\n80#6,6:412\n87#6,3:427\n90#6,2:436\n94#6:453\n94#6:463\n80#6,6:476\n87#6,3:491\n90#6,2:500\n94#6:505\n80#6,6:524\n87#6,3:539\n90#6,2:548\n94#6:553\n80#6,6:574\n87#6,3:589\n90#6,2:598\n94#6:645\n391#7,9:382\n400#7:402\n391#7,9:418\n400#7:438\n401#7,2:451\n401#7,2:461\n391#7,9:482\n400#7,3:502\n391#7,9:530\n400#7,3:550\n391#7,9:580\n400#7:600\n401#7,2:643\n4360#8,6:394\n4360#8,6:430\n4360#8,6:494\n4360#8,6:542\n4360#8,6:592\n87#9:403\n85#9,8:404\n94#9:454\n87#9:563\n83#9,10:564\n94#9:646\n75#10:507\n85#11:555\n85#11:556\n85#11:557\n85#11:558\n117#11,2:559\n85#11:561\n1#12:562\n*S KotlinDebug\n*F\n+ 1 ChatFeed.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ChatFeedKt\n*L\n82#1:305\n82#1:306,6\n82#1:312,3\n82#1:316,3\n83#1:319,6\n85#1:325,6\n86#1:331,6\n93#1:337,6\n94#1:343,6\n101#1:349,6\n115#1:355,6\n123#1:361,6\n147#1:439,6\n154#1:445,6\n194#1:455,6\n261#1:508,6\n293#1:601,6\n294#1:607,6\n295#1:613,6\n296#1:619,6\n297#1:625,6\n298#1:631,6\n299#1:637,6\n82#1:315\n133#1:367\n133#1:368,8\n133#1:464\n214#1:465\n214#1:466,10\n214#1:506\n257#1:514\n257#1:515,9\n257#1:554\n133#1:376,6\n133#1:391,3\n133#1:400,2\n140#1:412,6\n140#1:427,3\n140#1:436,2\n140#1:453\n133#1:463\n214#1:476,6\n214#1:491,3\n214#1:500,2\n214#1:505\n257#1:524,6\n257#1:539,3\n257#1:548,2\n257#1:553\n280#1:574,6\n280#1:589,3\n280#1:598,2\n280#1:645\n133#1:382,9\n133#1:402\n140#1:418,9\n140#1:438\n140#1:451,2\n133#1:461,2\n214#1:482,9\n214#1:502,3\n257#1:530,9\n257#1:550,3\n280#1:580,9\n280#1:600\n280#1:643,2\n133#1:394,6\n140#1:430,6\n214#1:494,6\n257#1:542,6\n280#1:592,6\n140#1:403\n140#1:404,8\n140#1:454\n280#1:563\n280#1:564,10\n280#1:646\n254#1:507\n83#1:555\n85#1:556\n86#1:557\n93#1:558\n93#1:559,2\n94#1:561\n*E\n"})
public final class e0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeedKt$ChatFeed$1$1", f = "ChatFeed.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ui0.a p;
        final /* synthetic */ LazyListState q;
        final /* synthetic */ n1.b2<String> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ui0.a aVar, LazyListState lazyListState, n1.b2<String> b2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = aVar;
            this.q = lazyListState;
            this.r = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x003a  */
        /* JADX WARN: Code duplicated, block: B:19:0x0040  */
        /* JADX WARN: Code duplicated, block: B:22:0x0051 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            LazyListState lazyListState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (e0.O(this.r) != null) {
                    ui0.a aVar = this.p;
                    if (!Intrinsics.areEqual(aVar != null ? aVar.getKeyId() : null, e0.O(this.r))) {
                        n1.b2<String> b2Var = this.r;
                        ui0.a aVar2 = this.p;
                        e0.P(b2Var, aVar2 != null ? aVar2.getKeyId() : null);
                        lazyListState = this.q;
                        this.o = 1;
                        if (l2.m.d(lazyListState, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    n1.b2<String> b2Var2 = this.r;
                    ui0.a aVar3 = this.p;
                    e0.P(b2Var2, aVar3 != null ? aVar3.getKeyId() : null);
                    lazyListState = this.q;
                    this.o = 1;
                    if (l2.m.d(lazyListState, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeedKt$ChatFeed$2$1", f = "ChatFeed.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ e9.b<ui0.a> p;
        final /* synthetic */ LazyListState q;
        final /* synthetic */ ui0.a.d r;
        final /* synthetic */ v4<Boolean> s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e9.b<ui0.a> bVar, LazyListState lazyListState, ui0.a.d dVar, v4<Boolean> v4Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = bVar;
            this.q = lazyListState;
            this.r = dVar;
            this.s = v4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean c(ui0.a.d dVar, boolean z, v4 v4Var) {
            if (e0.w(v4Var)) {
                return false;
            }
            return (dVar != null && dVar.getIsActive()) || z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, this.r, this.s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final boolean z = this.p.i().e().f() instanceof d9.u.c;
                LazyListState lazyListState = this.q;
                e9.b<ui0.a> bVar = this.p;
                final ui0.a.d dVar = this.r;
                final v4<Boolean> v4Var = this.s;
                Function0 function0 = new Function0() { // from class: ij0.f0
                    public final Object invoke() {
                        return Boolean.valueOf(e0.b.c(dVar, z, v4Var));
                    }
                };
                this.o = 1;
                if (l2.m.c(lazyListState, bVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeedKt$ChatFeed$3$1", f = "ChatFeed.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        final /* synthetic */ n1.b2<EntryFocusState> q;
        final /* synthetic */ e9.b<ui0.a> r;
        final /* synthetic */ LazyListState s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n1.b2<EntryFocusState> b2Var, e9.b<ui0.a> bVar, LazyListState lazyListState, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = b2Var;
            this.r = bVar;
            this.s = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.q, this.r, this.s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            n1.b2<EntryFocusState> b2Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e0.x(this.q);
                e9.b<ui0.a> bVar = this.r;
                LazyListState lazyListState = this.s;
                n1.b2<EntryFocusState> b2Var2 = this.q;
                if ((bVar.i().e().f() instanceof d9.u.c) && !e0.x(b2Var2).getIsScrolled()) {
                    String entryId = e0.x(b2Var2).getEntryId();
                    this.o = b2Var2;
                    this.p = 1;
                    if (l2.m.e(lazyListState, entryId, bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    b2Var = b2Var2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b2Var = (n1.b2) this.o;
            ResultKt.throwOnFailure(obj);
            e0.x(b2Var).k(true);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeedKt$ChatFeed$4$2$1$1", f = "ChatFeed.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ LazyListState p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(LazyListState lazyListState, Continuation<? super d> continuation) {
            super(2, continuation);
            this.p = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LazyListState lazyListState = this.p;
                this.o = 1;
                if (l2.m.d(lazyListState, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(final ui0.a.d dVar, final ui0.a.d dVar2, final AgentConfiguration agentConfiguration, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-293753847, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:155)");
            }
            T(dVar, v1.v.e(-1734470817, true, new Function2() { // from class: ij0.p
                public final Object invoke(Object obj, Object obj2) {
                    return e0.B(dVar, dVar2, agentConfiguration, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit B(ui0.a.d dVar, ui0.a.d dVar2, AgentConfiguration agentConfiguration, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1734470817, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:156)");
            }
            kj0.o1.q(dVar, dVar2, agentConfiguration.getUseProgressIndicators(), mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object C(ui0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return aVar.getKeyId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object D(ui0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return aVar.getContentType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(e9.b bVar, final AttachmentConfiguration attachmentConfiguration, final AgentConfiguration agentConfiguration, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function1 function5, final Function1 function6, final n1.b2 b2Var, i0.h hVar, int i, n1.m mVar, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (mVar.w(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (mVar.e((i3 & 145) != 144, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1800846546, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:165)");
            }
            final ui0.a aVar = (ui0.a) bVar.f(i);
            T(aVar, v1.v.e(-1247311576, true, new Function2() { // from class: ij0.o
                public final Object invoke(Object obj, Object obj2) {
                    return e0.F(aVar, attachmentConfiguration, agentConfiguration, function1, function2, function3, function4, function5, function6, b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit F(ui0.a aVar, AttachmentConfiguration attachmentConfiguration, AgentConfiguration agentConfiguration, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, n1.b2 b2Var, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1247311576, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:167)");
            }
            Q(aVar, attachmentConfiguration, agentConfiguration.getUseHumanAgentAvatar(), x(b2Var), function1, function2, function3, function4, function5, function6, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(final ui0.a.b bVar, final Function1 function1, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1869038912, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:183)");
            }
            T(bVar, v1.v.e(876389526, true, new Function2() { // from class: ij0.n
                public final Object invoke(Object obj, Object obj2) {
                    return e0.H(bVar, function1, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(ui0.a.b bVar, Function1 function1, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(876389526, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:184)");
            }
            l3.i(bVar, function1, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(kotlinx.coroutines.p0 p0Var, LazyListState lazyListState) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(lazyListState, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(androidx.compose.foundation.layout.f0 f0Var, long j, e9.b bVar, ui0.a.d dVar, ui0.a.d dVar2, int i, yi0.e.a aVar, boolean z, String str, ui0.a aVar2, AgentConfiguration agentConfiguration, AttachmentConfiguration attachmentConfiguration, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, int i2, int i3, n1.m mVar, int i4) {
        u(f0Var, j, bVar, dVar, dVar2, i, aVar, z, str, aVar2, agentConfiguration, attachmentConfiguration, function1, function2, function3, function4, function5, function6, function7, mVar, n1.b3.a(i2 | 1), n1.b3.a(i3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K(LazyListState lazyListState) {
        return lazyListState.isScrollInProgress();
    }

    private static final boolean L(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int M(LazyListState lazyListState) {
        return l2.m.a(lazyListState);
    }

    private static final int N(v4<Integer> v4Var) {
        return ((Number) v4Var.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String O(n1.b2<String> b2Var) {
        return (String) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(n1.b2<String> b2Var, String str) {
        b2Var.setValue(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void Q(final ui0.a aVar, final AttachmentConfiguration attachmentConfiguration, final boolean z, final EntryFocusState entryFocusState, final Function1<? super n1.a, Unit> function1, final Function1<? super String, Unit> function2, final Function1<? super String, Unit> function3, final Function1<? super ui0.a.C0085a, Unit> function4, final Function1<? super OptionItem, Unit> function5, final Function1<? super ui0.a.C0085a, Unit> function6, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Function1<? super String, Unit> function7;
        final Function1<? super OptionItem, Unit> function8;
        Function1<? super ui0.a.C0085a, Unit> function9;
        n1.m mVar2;
        Unit unit;
        n1.m mVarA = mVar.A(1650850432);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(aVar) : mVarA.P(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(attachmentConfiguration) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(entryFocusState) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            function7 = function3;
            i2 |= mVarA.P(function7) ? 1048576 : 524288;
        } else {
            function7 = function3;
        }
        if ((12582912 & i) == 0) {
            i2 |= mVarA.P(function4) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            function8 = function5;
            i2 |= mVarA.P(function8) ? 67108864 : 33554432;
        } else {
            function8 = function5;
        }
        if ((805306368 & i) == 0) {
            function9 = function6;
            i2 |= mVarA.P(function9) ? 536870912 : 268435456;
        } else {
            function9 = function6;
        }
        if (mVarA.e((306783379 & i2) != 306783378, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1650850432, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.EntryContainer (ChatFeed.kt:211)");
            }
            if (aVar == null) {
                mVarA.s(-1184728597);
                mVarA.q();
                unit = null;
            } else {
                mVarA.s(-1184728596);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                int i3 = i2;
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar2);
                z2.g.a aVar3 = z2.g.k0;
                Function0 function0A = aVar3.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                n1.m mVarA2 = z4.a(mVarA);
                z4.b(mVarA2, d0VarI, aVar3.e());
                z4.b(mVarA2, i0VarF, aVar3.g());
                Function2 function2B = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                if (aVar instanceof ui0.a.c) {
                    mVarA.s(1750871397);
                    l3.i(aVar, function1, mVarA, (i3 & 14) | ((i3 >> 9) & 112));
                    mVarA.q();
                } else if (aVar instanceof ui0.a.C0085a) {
                    mVarA.s(1750876567);
                    final Function1<? super ui0.a.C0085a, Unit> function10 = function9;
                    n1.h0.c(p003jj0.w2.c().d(entryFocusState), v1.v.e(-966004555, true, new Function2() { // from class: ij0.t
                        public final Object invoke(Object obj, Object obj2) {
                            return e0.R(aVar, z, attachmentConfiguration, function2, function7, function4, function8, function10, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, n1.x2.i | 48);
                    mVarA.q();
                } else if (aVar instanceof ui0.a.b) {
                    mVarA.s(1750911141);
                    l3.i(aVar, function1, mVarA, (i3 & 14) | ((i3 >> 9) & 112));
                    mVarA.q();
                } else {
                    if (!(aVar instanceof ui0.a.d) && !(aVar instanceof ui0.a.e)) {
                        mVarA.s(1750870618);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(1750917848);
                    mVarA.q();
                }
                mVarA.i();
                mVarA.q();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                mVarA.s(1624400378);
                mVar2 = mVarA;
                nj0.m.h(false, 0.0f, 0.0f, mVar2, 0, 7);
                mVar2.q();
            } else {
                mVar2 = mVarA;
                mVar2.s(1624350747);
                mVar2.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.u
                public final Object invoke(Object obj, Object obj2) {
                    return e0.S(aVar, attachmentConfiguration, z, entryFocusState, function1, function2, function3, function4, function5, function6, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit R(ui0.a aVar, boolean z, AttachmentConfiguration attachmentConfiguration, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-966004555, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.EntryContainer.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:219)");
            }
            vi0.a aVarB = l2.b.b((ui0.a.C0085a) aVar);
            if (aVarB instanceof vi0.a.C0092a) {
                mVar.s(-617436464);
                i.i((vi0.a.C0092a) aVarB, z, mVar, 0);
                mVar.q();
            } else if (aVarB instanceof vi0.a.b) {
                mVar.s(-617430698);
                p2.E((vi0.a.b) aVarB, attachmentConfiguration, z, function1, function2, function3, function4, function5, mVar, 0);
                mVar.q();
            } else {
                if (!(aVarB instanceof vi0.a.c)) {
                    mVar.s(-617439648);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(-617411495);
                mVar.q();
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
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit S(ui0.a aVar, AttachmentConfiguration attachmentConfiguration, boolean z, EntryFocusState entryFocusState, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        Q(aVar, attachmentConfiguration, z, entryFocusState, function1, function2, function3, function4, function5, function6, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void T(final ui0.a aVar, final Function2<? super n1.m, ? super Integer, Unit> function2, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-709631354);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(aVar) : mVarA.P(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-709631354, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.OverridableEntryContainer (ChatFeed.kt:252)");
            }
            ui0.l lVar = (ui0.l) mVarA.l(p004xi0.w2.c());
            Unit unit = null;
            final Float fValueOf = aVar != null ? Float.valueOf(aVar.getTimestamp()) : null;
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            boolean zChanged = mVarA.changed(fValueOf);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: ij0.q
                    public final Object invoke(Object obj) {
                        return e0.U(fValueOf, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = g3.u.e(eVarH, true, (Function1) objN);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            if (aVar == null) {
                mVarA.s(-1657275124);
                mVarA.q();
            } else {
                mVarA.s(-1657275123);
                lVar.d(aVar, v1.v.e(1689528846, true, new Function2() { // from class: ij0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return e0.V(function2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, (i2 & 14) | 48);
                mVarA.q();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                mVarA.s(916374229);
                function2.invoke(mVarA, Integer.valueOf((i2 >> 3) & 14));
                mVarA.q();
            } else {
                mVarA.s(916370633);
                mVarA.q();
            }
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.s
                public final Object invoke(Object obj, Object obj2) {
                    return e0.W(aVar, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(Float f, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        if (f != null) {
            g3.d0.G0(g0Var, f.floatValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Function2 function2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1689528846, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.OverridableEntryContainer.<anonymous>.<anonymous>.<anonymous> (ChatFeed.kt:266)");
            }
            function2.invoke(mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(ui0.a aVar, Function2 function2, int i, n1.m mVar, int i2) {
        T(aVar, function2, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void u(@NotNull final androidx.compose.foundation.layout.f0 f0Var, final long j, @NotNull final e9.b<ui0.a> bVar, @Nullable final ui0.a.d dVar, @Nullable final ui0.a.d dVar2, final int i, @NotNull final yi0.e.a aVar, final boolean z, @Nullable final String str, @Nullable final ui0.a aVar2, @NotNull final AgentConfiguration agentConfiguration, @NotNull final AttachmentConfiguration attachmentConfiguration, @NotNull final Function1<? super n1.a, Unit> function1, @NotNull final Function1<? super String, Unit> function2, @NotNull final Function1<? super String, Unit> function3, @NotNull final Function1<? super ui0.a.C0085a, Unit> function4, @NotNull final Function1<? super ui0.a.C0085a, Unit> function5, @NotNull final Function1<? super OptionItem, Unit> function6, @NotNull final Function1<? super ui0.a.C0085a, Unit> function7, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        ui0.a aVar3;
        int i5;
        n1.m mVar2;
        Object bVar2;
        char c2;
        v4 v4Var;
        Object obj;
        n1.m mVar3;
        vi0.a.b bVarH;
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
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
        n1.m mVarA = mVar.A(-748928328);
        if ((i2 & 6) == 0) {
            i4 = i2 | (mVarA.changed(f0Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.x(j) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i4 |= (i2 & 512) == 0 ? mVarA.changed(bVar) : mVarA.P(bVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.P(dVar) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA.P(dVar2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= mVarA.w(i) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= mVarA.w(aVar.ordinal()) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= mVarA.t(z) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= mVarA.changed(str) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            aVar3 = aVar2;
            i4 |= (i2 & 1073741824) == 0 ? mVarA.changed(aVar3) : mVarA.P(aVar3) ? 536870912 : 268435456;
        } else {
            aVar3 = aVar2;
        }
        int i6 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (mVarA.P(agentConfiguration) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= mVarA.P(attachmentConfiguration) ? 32 : 16;
        }
        if ((i3 & KyberEngine.KyberPolyBytes) == 0) {
            i5 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= mVarA.P(function2) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= mVarA.P(function3) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= mVarA.P(function4) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= mVarA.P(function5) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= mVarA.P(function6) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= mVarA.P(function7) ? 67108864 : 33554432;
        }
        int i7 = i5;
        if (mVarA.e(((i6 & 306783379) == 306783378 && (38347923 & i7) == 38347922) ? false : true, i6 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-748928328, i6, i7, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ChatFeed (ChatFeed.kt:79)");
            }
            final LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, mVarA, 0, 3);
            Object objN = mVarA.N();
            n1.m.a aVar4 = n1.m.a;
            if (objN == aVar4.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar4.a()) {
                objN2 = j4.d(new Function0() { // from class: ij0.k
                    public final Object invoke() {
                        return Boolean.valueOf(e0.v(lazyListStateC));
                    }
                });
                mVarA.G(objN2);
            }
            v4 v4Var2 = (v4) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar4.a()) {
                objN3 = j4.d(new Function0() { // from class: ij0.v
                    public final Object invoke() {
                        return Boolean.valueOf(e0.K(lazyListStateC));
                    }
                });
                mVarA.G(objN3);
            }
            v4 v4Var3 = (v4) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == aVar4.a()) {
                objN4 = j4.d(new Function0() { // from class: ij0.w
                    public final Object invoke() {
                        return Integer.valueOf(e0.M(lazyListStateC));
                    }
                });
                mVarA.G(objN4);
            }
            v4 v4Var4 = (v4) objN4;
            ui0.a aVar5 = (ui0.a) CollectionsKt.lastOrNull(bVar.h().e());
            final ui0.a.b bVar3 = new ui0.a.b(aVar5 != null ? aVar5.getTimestamp() : j);
            Object objN5 = mVarA.N();
            if (objN5 == aVar4.a()) {
                objN5 = j4.i((Object) null, (i4) null, 2, (Object) null);
                mVarA.G(objN5);
            }
            n1.b2 b2Var = (n1.b2) objN5;
            Object objN6 = mVarA.N();
            if (objN6 == aVar4.a()) {
                objN6 = j4.i(new EntryFocusState(str), (i4) null, 2, (Object) null);
                mVarA.G(objN6);
            }
            final n1.b2 b2Var2 = (n1.b2) objN6;
            if (!L(v4Var3) && (bVarH = l2.i.h(bVar, N(v4Var4))) != null) {
                function4.invoke(bVarH);
                Unit unit = Unit.INSTANCE;
            }
            String keyId = aVar3 != null ? aVar3.getKeyId() : null;
            boolean zChanged = ((1879048192 & i6) == 536870912 || ((i6 & 1073741824) != 0 && mVarA.P(aVar3))) | mVarA.changed(lazyListStateC);
            Object objN7 = mVarA.N();
            if (zChanged || objN7 == aVar4.a()) {
                objN7 = new a(aVar3, lazyListStateC, b2Var, null);
                mVarA.G(objN7);
            }
            n1.z0.g(keyId, (Function2) objN7, mVarA, 0);
            d9.u uVarF = bVar.i().e().f();
            Boolean boolValueOf = dVar != null ? Boolean.valueOf(dVar.getIsActive()) : null;
            Boolean boolValueOf2 = Boolean.valueOf(w(v4Var2));
            int i8 = i6 & 896;
            boolean zChanged2 = (i8 == 256 || ((i6 & 512) != 0 && mVarA.P(bVar))) | mVarA.changed(lazyListStateC) | mVarA.P(dVar);
            Object objN8 = mVarA.N();
            if (zChanged2 || objN8 == aVar4.a()) {
                c2 = 256;
                bVar2 = new b(bVar, lazyListStateC, dVar, v4Var2, null);
                v4Var = v4Var2;
                mVarA.G(bVar2);
            } else {
                bVar2 = objN8;
                v4Var = v4Var2;
                c2 = 256;
            }
            n1.z0.e(uVarF, boolValueOf, boolValueOf2, (Function2) bVar2, mVarA, 0);
            d9.u uVarF2 = bVar.i().e().f();
            boolean zChanged3 = (i8 == c2 || ((i6 & 512) != 0 && mVarA.P(bVar))) | mVarA.changed(lazyListStateC);
            Object objN9 = mVarA.N();
            if (zChanged3 || objN9 == aVar4.a()) {
                obj = null;
                objN9 = new c(b2Var2, bVar, lazyListStateC, null);
                mVarA.G(objN9);
            } else {
                obj = null;
            }
            n1.z0.g(uVarF2, (Function2) objN9, mVarA, 0);
            final String strA = e3.h.a(ui0.h.q, mVarA, 0);
            androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarC = androidx.compose.foundation.layout.f0.c(f0Var, androidx.compose.foundation.layout.i3.f(aVar6, 0.0f, 1, obj), 1.0f, false, 2, (Object) null);
            b2.e.a aVar7 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar7.b(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarC);
            z2.g.a aVar8 = z2.g.k0;
            Function0 function0A = aVar8.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar8.e());
            z4.b(mVarA2, i0VarF, aVar8.g());
            Function2 function2B = aVar8.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar8.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(aVar6, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.d(), aVar7.k(), mVarA, 6);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarF);
            Function0 function0A2 = aVar8.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar8.e());
            z4.b(mVarA3, i0VarF2, aVar8.g());
            Function2 function2B2 = aVar8.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar8.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            f3.i(aVar, z, mVarA, (i6 >> 18) & 126);
            androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.f(aVar6, 0.0f, 1, (Object) null), zj0.a.c.a.a(), 0.0f, 2, (Object) null);
            boolean zChanged4 = mVarA.changed(strA);
            Object objN10 = mVarA.N();
            if (zChanged4 || objN10 == aVar4.a()) {
                objN10 = new Function1() { // from class: ij0.x
                    public final Object invoke(Object obj2) {
                        return e0.y(strA, (g3.g0) obj2);
                    }
                };
                mVarA.G(objN10);
            }
            androidx.compose.ui.e eVarF2 = g3.u.f(eVarP, false, (Function1) objN10, 1, (Object) null);
            androidx.compose.foundation.layout.j.f fVarR = jVar.r(zj0.a.a.a());
            boolean zP = mVarA.P(dVar) | mVarA.P(dVar2) | mVarA.P(agentConfiguration) | (i8 == 256 || ((i6 & 512) != 0 && mVarA.P(bVar))) | mVarA.P(attachmentConfiguration) | ((i7 & 896) == 256) | ((i7 & 7168) == 2048) | ((57344 & i7) == 16384) | ((3670016 & i7) == 1048576) | ((29360128 & i7) == 8388608) | ((234881024 & i7) == 67108864) | mVarA.changed(bVar3);
            Object objN11 = mVarA.N();
            if (zP || objN11 == aVar4.a()) {
                mVar3 = mVarA;
                Function1 function8 = new Function1() { // from class: ij0.y
                    public final Object invoke(Object obj2) {
                        return e0.z(bVar, bVar3, dVar, dVar2, agentConfiguration, attachmentConfiguration, function1, function2, function3, function5, function6, function7, b2Var2, (LazyListScope) obj2);
                    }
                };
                mVar3.G(function8);
                objN11 = function8;
            } else {
                mVar3 = mVarA;
            }
            mVar2 = mVar3;
            LazyDslKt.LazyColumn(eVarF2, lazyListStateC, (androidx.compose.foundation.layout.s2) null, true, fVarR, (b2.e.b) null, (d0.w0) null, false, (OverscrollEffect) null, (Function1) objN11, mVar2, 27648, 484);
            mVar2.i();
            boolean zW = w(v4Var);
            boolean zP2 = mVar2.P((Object) r19) | mVar2.changed(lazyListStateC);
            Object objN12 = mVar2.N();
            if (zP2 || objN12 == aVar4.a()) {
                objN12 = new Function0() { // from class: ij0.z
                    public final Object invoke() {
                        return e0.I(p0Var, lazyListStateC);
                    }
                };
                mVar2.G(objN12);
            }
            z2.j(zW, i, null, (Function0) objN12, mVar2, (i6 >> 12) & 112, 4);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.a0
                public final Object invoke(Object obj2, Object obj3) {
                    return e0.J(f0Var, j, bVar, dVar, dVar2, i, aVar, z, str, aVar2, agentConfiguration, attachmentConfiguration, function1, function2, function3, function4, function5, function6, function7, i2, i3, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(LazyListState lazyListState) {
        return l2.m.b(lazyListState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryFocusState x(n1.b2<EntryFocusState> b2Var) {
        return (EntryFocusState) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.m0(g0Var, str);
        g3.d0.F0(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(final e9.b bVar, final ui0.a.b bVar2, final ui0.a.d dVar, final ui0.a.d dVar2, final AgentConfiguration agentConfiguration, final AttachmentConfiguration attachmentConfiguration, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function1 function5, final Function1 function6, final n1.b2 b2Var, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, "typingIndicator", (Object) null, v1.v.c(-293753847, true, new Function3() { // from class: ij0.b0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e0.A(dVar, dVar2, agentConfiguration, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        lazyListScope.items(bVar.g(), e9.a.b(bVar, new Function1() { // from class: ij0.c0
            public final Object invoke(Object obj) {
                return e0.C((ui0.a) obj);
            }
        }), e9.a.a(bVar, new Function1() { // from class: ij0.d0
            public final Object invoke(Object obj) {
                return e0.D((ui0.a) obj);
            }
        }), v1.v.c(1800846546, true, new Function4() { // from class: ij0.l
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return e0.E(bVar, attachmentConfiguration, agentConfiguration, function1, function2, function3, function4, function5, function6, b2Var, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }));
        LazyListScope.item$default(lazyListScope, bVar2.getKeyId(), (Object) null, v1.v.c(-1869038912, true, new Function3() { // from class: ij0.m
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e0.G(bVar2, function1, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        return Unit.INSTANCE;
    }
}
