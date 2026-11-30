package ll0;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantClientMenu;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import d9.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.jetbrains.annotations.NotNull;
import po0.d0;
import po0.n0;
import po0.s0;
import rk0.ChatFeedPagingState;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 92\u00020\u0001:\u0001!BV\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R/\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0&0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R#\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0&0%8\u0006¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u001d008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0%8\u0006¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b5\u0010*R#\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150&0%8\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u0010*¨\u0006:"}, d2 = {"Lll0/o;", "Landroidx/lifecycle/r1;", "Lpo0/i;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "conversation", "Lrk0/b;", "pagedItems", "Lkotlin/Function1;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "Lkotlin/ParameterName;", "name", "optionItem", "", "sendReply", "Lrk0/h;", "recentSearchHistoryRepository", "<init>", "(Lpo0/i;Lpo0/i;Lkotlin/jvm/functions/Function1;Lrk0/h;)V", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;)V", "Lnk0/a$a;", "entry", "x", "(Lnk0/a$a;)V", "", "index", "v", "(I)V", "", "query", "y", "(Ljava/lang/String;)V", "a", "Lkotlin/jvm/functions/Function1;", "b", "Lrk0/h;", "Lkotlinx/coroutines/flow/StateFlow;", "", "c", "Lkotlinx/coroutines/flow/StateFlow;", "t", "()Lkotlinx/coroutines/flow/StateFlow;", "recentQueries", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ParticipantClientMenuOptionItem;", "d", "r", "menuItems", "Lpo0/d0;", "e", "Lpo0/d0;", "_query", "f", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "g", "u", "searchResults", "h", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationOptionsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationOptionsViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,88:1\n32#2:89\n17#2:90\n19#2:94\n49#2:95\n51#2:99\n46#3:91\n51#3:93\n46#3:96\n51#3:98\n105#4:92\n105#4:97\n*S KotlinDebug\n*F\n+ 1 ConversationOptionsViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsViewModel\n*L\n49#1:89\n49#1:90\n49#1:94\n50#1:95\n50#1:99\n49#1:91\n49#1:93\n50#1:96\n50#1:98\n49#1:92\n50#1:97\n*E\n"})
public final class o extends r1 {
    public static final int i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Function1<OptionItem, Unit> sendReply;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final rk0.h recentSearchHistoryRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<List<String>> recentQueries;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem>> menuItems;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final d0<String> _query;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<String> query;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<List<nk0.a.a>> searchResults;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "query", "Lrk0/b;", "pagedItems", "", "Lok0/a$b;", "Lkotlin/internal/NoInfer;", "<anonymous>", "(Ljava/lang/String;Lrk0/b;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.options.ConversationOptionsViewModel$searchResults$1", f = "ConversationOptionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nConversationOptionsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationOptionsViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsViewModel$searchResults$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n808#2,11:89\n774#2:100\n865#2,2:101\n*S KotlinDebug\n*F\n+ 1 ConversationOptionsViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsViewModel$searchResults$1\n*L\n62#1:89,11\n62#1:100\n62#1:101,2\n*E\n"})
    static final class b extends SuspendLambda implements Function3<String, ChatFeedPagingState, Continuation<? super List<? extends ok0.a.b>>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;

        b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, ChatFeedPagingState chatFeedPagingState, Continuation<? super List<ok0.a.b>> continuation) {
            b bVar = new b(continuation);
            bVar.p = str;
            bVar.q = chatFeedPagingState;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            List listE;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.p;
            t<nk0.a> tVarB = ((ChatFeedPagingState) this.q).b();
            if (tVarB == null || (listE = tVarB.e()) == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listE) {
                if (obj2 instanceof ok0.a.b) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                ok0.a.b bVar = (ok0.a.b) obj3;
                boolean z = false;
                if (Intrinsics.areEqual(bVar.getContentType(), "Message") && bVar.getSender().getRoleType() != ParticipantRoleType.System) {
                    String strI = l2.g.i(bVar);
                    if (strI != null ? StringsKt.contains(strI, str, true) : false) {
                        z = true;
                    }
                }
                if (z) {
                    arrayList2.add(obj3);
                }
            }
            return arrayList2;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class c implements po0.i<Object> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: ll0.o$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.options.ConversationOptionsViewModel$special$$inlined$filterIsInstance$1$2", f = "ConversationOptionsViewModel.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0033a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0033a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0033a c0033a;
                if (continuation instanceof C0033a) {
                    c0033a = (C0033a) continuation;
                    int i = c0033a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0033a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0033a = new C0033a(continuation);
                    }
                } else {
                    c0033a = new C0033a(continuation);
                }
                Object obj2 = c0033a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0033a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    if (obj instanceof Result.Success) {
                        c0033a.p = 1;
                        if (jVar.emit(obj, c0033a) == coroutine_suspended) {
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

        public c(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements po0.i<List<? extends OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem>> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ConversationOptionsViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsViewModel\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n51#3:51\n52#3:55\n53#3:59\n1374#4:52\n1460#4,2:53\n1462#4,3:56\n*S KotlinDebug\n*F\n+ 1 ConversationOptionsViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsViewModel\n*L\n51#1:52\n51#1:53,2\n51#1:56,3\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: ll0.o$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.options.ConversationOptionsViewModel$special$$inlined$map$1$2", f = "ConversationOptionsViewModel.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0034a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0034a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0034a c0034a;
                List listEmptyList;
                if (continuation instanceof C0034a) {
                    c0034a = (C0034a) continuation;
                    int i = c0034a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0034a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0034a = new C0034a(continuation);
                    }
                } else {
                    c0034a = new C0034a(continuation);
                }
                Object obj2 = c0034a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0034a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    List activeParticipants = ((Conversation) ((Result.Success) obj).getData()).getActiveParticipants();
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = activeParticipants.iterator();
                    while (it.hasNext()) {
                        ParticipantClientMenu clientMenu = ((Participant) it.next()).getClientMenu();
                        if (clientMenu == null || (listEmptyList = clientMenu.getOptionItems()) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        CollectionsKt.addAll(arrayList, listEmptyList);
                    }
                    c0034a.p = 1;
                    if (jVar.emit(arrayList, c0034a) == coroutine_suspended) {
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

        public d(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public o(@NotNull po0.i<? extends Result<? extends Conversation>> iVar, @NotNull po0.i<ChatFeedPagingState> iVar2, @NotNull Function1<? super OptionItem, Unit> function1, @NotNull rk0.h hVar) {
        Intrinsics.checkNotNullParameter(iVar, "conversation");
        Intrinsics.checkNotNullParameter(iVar2, "pagedItems");
        Intrinsics.checkNotNullParameter(function1, "sendReply");
        Intrinsics.checkNotNullParameter(hVar, "recentSearchHistoryRepository");
        this.sendReply = function1;
        this.recentSearchHistoryRepository = hVar;
        StateFlow<List<String>> stateFlowB = hVar.b();
        p0 p0VarA = s1.a(this);
        n0.a aVar = n0.a;
        this.recentQueries = po0.k.e0(stateFlowB, p0VarA, aVar.d(), CollectionsKt.emptyList());
        this.menuItems = po0.k.e0(new d(new c(iVar)), s1.a(this), aVar.d(), CollectionsKt.emptyList());
        d0<String> d0VarA = s0.a(l2.k.a(StringCompanionObject.INSTANCE));
        this._query = d0VarA;
        StateFlow<String> stateFlowC = po0.k.c(d0VarA);
        this.query = stateFlowC;
        this.searchResults = po0.k.e0(po0.k.L(stateFlowC, iVar2, new b(null)), s1.a(this), aVar.d(), CollectionsKt.emptyList());
    }

    @NotNull
    public final StateFlow<List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem>> r() {
        return this.menuItems;
    }

    @NotNull
    public final StateFlow<String> s() {
        return this.query;
    }

    @NotNull
    public final StateFlow<List<String>> t() {
        return this.recentQueries;
    }

    @NotNull
    public final StateFlow<List<nk0.a.a>> u() {
        return this.searchResults;
    }

    public final void v(int index) {
        this.recentSearchHistoryRepository.c(index);
    }

    public final void w(@NotNull OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "optionItem");
        this.sendReply.invoke(optionItem);
    }

    public final void x(@NotNull nk0.a.a entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.recentSearchHistoryRepository.a((String) this.query.getValue());
    }

    public final void y(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        this._query.setValue(query);
    }

    public /* synthetic */ o(po0.i iVar, po0.i iVar2, Function1 function1, rk0.h hVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, iVar2, function1, (i2 & 8) != 0 ? (rk0.h) rk0.h.INSTANCE.j(Unit.INSTANCE) : hVar);
    }
}
