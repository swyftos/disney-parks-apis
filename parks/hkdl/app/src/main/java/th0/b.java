package th0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ln0.h0;
import w8.i0;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0#0\u00190\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010%J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b&\u0010'J(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0004\b(\u0010\u001cJ*\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010)\u001a\u00020\u001a2\n\u0010,\u001a\u00060*j\u0002`+H\u0096@¢\u0006\u0004\b-\u0010.J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010)\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b/\u00100J\u001e\u00103\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00102\u001a\u000201H\u0096@¢\u0006\u0004\b3\u00104J\u001e\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00105\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b6\u00100J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00108\u001a\u000207H\u0096@¢\u0006\u0004\b9\u0010:J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H\u0096@¢\u0006\u0004\b;\u0010\u001fJ\u001e\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010)\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b<\u00100J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u0019H\u0096@¢\u0006\u0004\b>\u0010\u001fJ\u0012\u0010@\u001a\u0004\u0018\u00010?H\u0096@¢\u0006\u0004\b@\u0010\u001fJ2\u0010E\u001a\b\u0012\u0004\u0012\u00020?0\u00192\n\u0010,\u001a\u00060*j\u0002`+2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020CH\u0096@¢\u0006\u0004\bE\u0010FR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010OR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010PR&\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00190\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010Q\u001a\u0004\bG\u0010RR \u0010V\u001a\b\u0012\u0004\u0012\u00020T0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010Q\u001a\u0004\bU\u0010RR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020?0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010W¨\u0006Y"}, d2 = {"Lth0/b;", "Lrh0/d;", "Ljava/util/UUID;", "conversationId", "Lgj0/e;", "restService", "Lvh0/g;", "conversationRepository", "Lvh0/d;", "conversationEntryRepository", "Lvh0/j;", "sessionContextRepository", "Luh0/a;", "readAcknowledger", "Lwh0/b;", "conversationEntryFactory", "Lln0/h0;", "Lsh0/a;", "coreEvents", "<init>", "(Ljava/util/UUID;Lgj0/e;Lvh0/g;Lvh0/d;Lvh0/j;Luh0/a;Lwh0/b;Lln0/h0;)V", "Ljava/io/File;", "file", "", "message", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "s", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageSize", "Lln0/i;", "Lw8/i0;", "j", "(I)Lln0/i;", "m", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "conversationEntry", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "remoteConfiguration", "i", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "reply", "l", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "f", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "form", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "h", "Ljava/io/InputStream;", "e", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "q", "", "createConversationOnSubmit", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "modality", "k", "(Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;ZLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/util/UUID;", "r", "()Ljava/util/UUID;", "Lgj0/e;", "Lvh0/g;", "Lvh0/d;", "Lvh0/j;", "Luh0/a;", "Lwh0/b;", "Lln0/i;", "()Lln0/i;", "conversation", "Lsh0/a$b;", "o", "events", "Lcom/salesforce/android/smi/common/api/Result;", "cachedConversationResult", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalConversationClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationClient.kt\ncom/salesforce/android/smi/core/internal/InternalConversationClient\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,322:1\n315#1,4:332\n315#1,4:336\n315#1,4:340\n306#1,4:345\n315#1,4:349\n306#1,4:353\n32#2:323\n17#2:324\n19#2:328\n17#2,3:329\n46#3:325\n51#3:327\n105#4:326\n1#5:344\n*S KotlinDebug\n*F\n+ 1 InternalConversationClient.kt\ncom/salesforce/android/smi/core/internal/InternalConversationClient\n*L\n141#1:332,4\n160#1:336,4\n169#1:340,4\n193#1:345,4\n202#1:349,4\n203#1:353,4\n54#1:323\n54#1:324\n54#1:328\n54#1:329,3\n54#1:325\n54#1:327\n54#1:326\n*E\n"})
public final class b implements rh0.d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final UUID conversationId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final gj0.e restService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p000vh0.g conversationRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p000vh0.d conversationEntryRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final p000vh0.j sessionContextRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final uh0.a readAcknowledger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final wh0.b conversationEntryFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ln0.i<Result<Conversation>> conversation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ln0.i<sh0.a.b> events;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Result<? extends Conversation> cachedConversationResult;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {218}, m = "currentConversation", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return b.this.q(this);
        }
    }

    /* JADX INFO: renamed from: th0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {0}, l = {327, 204}, m = "markAsRead", n = {"conversationEntry"}, s = {"L$0"}, v = 1)
    static final class C0033b extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        C0033b(Continuation<? super C0033b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return b.this.h(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {0}, l = {161, 162}, m = "retryEntry", n = {"conversationEntry"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return b.this.i(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {286}, m = "sendAttachment", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return b.this.s(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {110}, m = "sendFile", n = {}, s = {}, v = 1)
    static final class e extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return b.this.n(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {97}, m = "sendMessage", n = {}, s = {}, v = 1)
    static final class f extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return b.this.m(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {323, 194}, m = "sendTypingEvent", n = {}, s = {}, v = 1)
    static final class g extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return b.this.c(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class h implements ln0.i<sh0.a.b> {
        final /* synthetic */ ln0.i a;
        final /* synthetic */ b b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 InternalConversationClient.kt\ncom/salesforce/android/smi/core/internal/InternalConversationClient\n*L\n1#1,49:1\n18#2:50\n19#2:52\n55#3:51\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;
            final /* synthetic */ b b;

            /* JADX INFO: renamed from: th0.b$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient$special$$inlined$filter$1$2", f = "InternalConversationClient.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0034a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0034a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(ln0.j jVar, b bVar) {
                this.a = jVar;
                this.b = bVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0034a c0034a;
                if (continuation instanceof C0034a) {
                    c0034a = (C0034a) continuation;
                    int i = c0034a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0034a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0034a = new C0034a(continuation);
                    }
                } else {
                    c0034a = new C0034a(continuation);
                }
                Object obj2 = c0034a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0034a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    if (Intrinsics.areEqual(((sh0.a.b) obj).getConversationId(), this.b.getConversationId())) {
                        c0034a.k = 1;
                        if (jVar.emit(obj, c0034a) == coroutine_suspended) {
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

        public h(ln0.i iVar, b bVar) {
            this.a = iVar;
            this.b = bVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class i implements ln0.i<Object> {
        final /* synthetic */ ln0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements ln0.j {
            final /* synthetic */ ln0.j a;

            /* JADX INFO: renamed from: th0.b$i$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient$special$$inlined$filterIsInstance$1$2", f = "InternalConversationClient.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0035a extends ContinuationImpl {
                /* synthetic */ Object j;
                int k;

                public C0035a(Continuation continuation) {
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
                C0035a c0035a;
                if (continuation instanceof C0035a) {
                    c0035a = (C0035a) continuation;
                    int i = c0035a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0035a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0035a = new C0035a(continuation);
                    }
                } else {
                    c0035a = new C0035a(continuation);
                }
                Object obj2 = c0035a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0035a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    if (obj instanceof sh0.a.b) {
                        c0035a.k = 1;
                        if (jVar.emit(obj, c0035a) == coroutine_suspended) {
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

        public i(ln0.i iVar) {
            this.a = iVar;
        }

        public Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {0, 0}, l = {262, 264, 265, 268}, m = "submitRemoteConfiguration", n = {"modality", "createConversationOnSubmit"}, s = {"L$0", "Z$0"}, v = 1)
    static final class j extends ContinuationImpl {
        boolean j;
        Object k;
        /* synthetic */ Object l;
        int n;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return b.this.k(null, false, null, this);
        }
    }

    public b(UUID uuid, gj0.e eVar, p000vh0.g gVar, p000vh0.d dVar, p000vh0.j jVar, uh0.a aVar, wh0.b bVar, h0<? extends sh0.a> h0Var) {
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(eVar, "restService");
        Intrinsics.checkNotNullParameter(gVar, "conversationRepository");
        Intrinsics.checkNotNullParameter(dVar, "conversationEntryRepository");
        Intrinsics.checkNotNullParameter(jVar, "sessionContextRepository");
        Intrinsics.checkNotNullParameter(aVar, "readAcknowledger");
        Intrinsics.checkNotNullParameter(bVar, "conversationEntryFactory");
        Intrinsics.checkNotNullParameter(h0Var, "coreEvents");
        this.conversationId = uuid;
        this.restService = eVar;
        this.conversationRepository = gVar;
        this.conversationEntryRepository = dVar;
        this.sessionContextRepository = jVar;
        this.readAcknowledger = aVar;
        this.conversationEntryFactory = bVar;
        this.conversation = p000vh0.g.l(gVar, getConversationId(), false, 2, null);
        this.events = new h(new i(h0Var), this);
        this.cachedConversationResult = Result.Empty.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(File file, String str, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.l = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objF = dVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objF);
            CoreConversationEntry coreConversationEntryB = wh0.b.b(this.conversationEntryFactory, getConversationId(), str, file, null, 8, null);
            p000vh0.d dVar2 = this.conversationEntryRepository;
            dVar.l = 1;
            objF = dVar2.f(coreConversationEntryB, dVar);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        this.restService.J();
        return objF;
    }

    @Override // rh0.d
    public ln0.i<Result<Conversation>> a() {
        return this.conversation;
    }

    @Override // rh0.d
    public Object b(Continuation<? super Result<Unit>> continuation) {
        return this.restService.x(getConversationId(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r6 == r1) goto L28;
     */
    @Override // rh0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(Continuation<? super Result<Unit>> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.l = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objQ = gVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.l;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objQ);
                gVar.l = 1;
                objQ = q(gVar);
                if (objQ == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                ResultKt.throwOnFailure(objQ);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objQ);
            }
            return (Result) objQ;
            if (((Conversation) objQ) == null) {
                return new Result.Error(new Exception("Conversation must be started first. Send a message to start a conversation."));
            }
            gj0.e eVar = this.restService;
            UUID conversationId = getConversationId();
            gVar.l = 2;
            objQ = eVar.P(conversationId, gVar);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // rh0.d
    public Object d(Message.FormMessage formMessage, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        Object objF = this.conversationEntryRepository.f(this.conversationEntryFactory.f(getConversationId(), formMessage), continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (Result) objF;
    }

    @Override // rh0.d
    public Object e(Continuation<? super Result<? extends InputStream>> continuation) {
        return this.restService.A(getConversationId(), continuation);
    }

    @Override // rh0.d
    public Object f(ConversationEntry conversationEntry, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        Object objF = this.conversationEntryRepository.f(this.conversationEntryFactory.c(getConversationId(), conversationEntry.getIdentifier()), continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (Result) objF;
    }

    @Override // rh0.d
    public Object g(ConversationEntry conversationEntry, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return !Intrinsics.areEqual(conversationEntry.getConversationId(), getConversationId()) ? new Result.Error(new Exception("Provided conversation entry belongs to a different conversation.")) : this.conversationEntryRepository.j(conversationEntry, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (r7 == r1) goto L33;
     */
    @Override // rh0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(ConversationEntry conversationEntry, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        C0033b c0033b;
        if (continuation instanceof C0033b) {
            c0033b = (C0033b) continuation;
            int i2 = c0033b.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0033b.m = i2 - Integer.MIN_VALUE;
            } else {
                c0033b = new C0033b(continuation);
            }
        } else {
            c0033b = new C0033b(continuation);
        }
        Object objQ = c0033b.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0033b.m;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    conversationEntry = (ConversationEntry) c0033b.j;
                    ResultKt.throwOnFailure(objQ);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objQ);
                }
                return (Result) objQ;
            }
            ResultKt.throwOnFailure(objQ);
            if (!Intrinsics.areEqual(conversationEntry.getConversationId(), getConversationId())) {
                return new Result.Error(new Exception("Provided conversation entry belongs to a different conversation."));
            }
            c0033b.j = conversationEntry;
            c0033b.m = 1;
            objQ = q(c0033b);
            if (objQ == coroutine_suspended) {
            }
            return coroutine_suspended;
            if (((Conversation) objQ) == null) {
                return new Result.Error(new Exception("Conversation must be started first. Send a message to start a conversation."));
            }
            uh0.a aVar = this.readAcknowledger;
            c0033b.j = null;
            c0033b.m = 2;
            objQ = aVar.f(conversationEntry, c0033b);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // rh0.d
    public Object i(ConversationEntry conversationEntry, RemoteConfiguration remoteConfiguration, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.m = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object obj = cVar2.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar2.m;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(conversationEntry.getConversationId(), getConversationId())) {
                    return new Result.Error(new Exception("Provided conversation entry belongs to a different conversation."));
                }
                p000vh0.g gVar = this.conversationRepository;
                UUID conversationId = getConversationId();
                cVar2.j = conversationEntry;
                cVar2.m = 1;
                if (p000vh0.g.q(gVar, conversationId, null, null, null, null, remoteConfiguration, cVar2, 30, null) == coroutine_suspended) {
                }
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            conversationEntry = (ConversationEntry) cVar2.j;
            ResultKt.throwOnFailure(obj);
            p000vh0.d dVar = this.conversationEntryRepository;
            cVar2.j = null;
            cVar2.m = 2;
            Object objJ = dVar.j(conversationEntry, cVar2);
            return objJ == coroutine_suspended ? coroutine_suspended : objJ;
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // rh0.d
    public ln0.i<Result<i0<ConversationEntry>>> j(int pageSize) {
        return this.conversationEntryRepository.h(getConversationId(), pageSize);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c6 A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:15:0x0035, B:61:0x00fc, B:20:0x0044, B:56:0x00e4, B:21:0x0049, B:44:0x00bf, B:46:0x00c6, B:49:0x00cd, B:51:0x00d5, B:24:0x0057, B:41:0x00ae, B:58:0x00e7, B:27:0x0060, B:29:0x006a, B:31:0x0070, B:34:0x0077, B:35:0x007e, B:36:0x007f), top: B:66:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f9, code lost:
    
        if (r1 == r2) goto L60;
     */
    @Override // rh0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k(RemoteConfiguration remoteConfiguration, boolean z, Modality modality, Continuation<? super Result<? extends Conversation>> continuation) {
        j jVar;
        j jVar2;
        Result.Success success;
        boolean z2;
        Modality modality2;
        TermsAndConditions termsAndConditions;
        Object objV;
        Result result;
        Result.Success success2;
        Conversation conversation;
        p000vh0.g gVar;
        Object obj;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.n = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        j jVar3 = jVar;
        Object objI = jVar3.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar3.n;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objI);
                if (remoteConfiguration.getForms().isEmpty() && (termsAndConditions = remoteConfiguration.getTermsAndConditions()) != null && !termsAndConditions.isTermsAndConditionsEnabled()) {
                    throw new Exception("Submitting the remote configuration when pre-chat is disabled will have no effect.");
                }
                p000vh0.g gVar2 = this.conversationRepository;
                UUID conversationId = getConversationId();
                List listListOf = CollectionsKt.listOf(modality);
                jVar3.k = modality;
                jVar3.j = z;
                jVar3.n = 1;
                jVar2 = jVar3;
                success = null;
                if (p000vh0.g.q(gVar2, conversationId, listListOf, null, null, null, remoteConfiguration, jVar2, 28, null) != coroutine_suspended) {
                    z2 = z;
                    modality2 = modality;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    ResultKt.throwOnFailure(objI);
                    objV = objI;
                    success = null;
                    jVar2 = jVar3;
                    result = (Result) objV;
                    if (result instanceof Result.Success) {
                        success2 = (Result.Success) result;
                    } else {
                        success2 = success;
                    }
                    if (success2 != null && (conversation = (Conversation) success2.getData()) != null) {
                        gVar = this.conversationRepository;
                        jVar2.k = objV;
                        jVar2.n = 3;
                        if (gVar.n(conversation, jVar2) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objV;
                    }
                    return (Result) objV;
                }
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objI);
                    return (Result) objI;
                }
                obj = jVar3.k;
                ResultKt.throwOnFailure(objI);
                objV = obj;
                return (Result) objV;
            }
            z2 = jVar3.j;
            modality2 = (Modality) jVar3.k;
            ResultKt.throwOnFailure(objI);
            success = null;
            jVar2 = jVar3;
            if (z2) {
                gj0.e eVar = this.restService;
                UUID conversationId2 = getConversationId();
                jVar2.k = success;
                jVar2.n = 2;
                objV = eVar.v(conversationId2, modality2, jVar2);
                if (objV != coroutine_suspended) {
                    result = (Result) objV;
                    if (result instanceof Result.Success) {
                        success2 = (Result.Success) result;
                    } else {
                        success2 = success;
                    }
                    if (success2 != null) {
                        gVar = this.conversationRepository;
                        jVar2.k = objV;
                        jVar2.n = 3;
                        if (gVar.n(conversation, jVar2) != coroutine_suspended) {
                            obj = objV;
                            objV = obj;
                        }
                    }
                    return (Result) objV;
                }
            } else {
                p000vh0.g gVar3 = this.conversationRepository;
                UUID conversationId3 = getConversationId();
                jVar2.k = success;
                jVar2.n = 4;
                objI = p000vh0.g.i(gVar3, conversationId3, false, jVar2, 2, null);
            }
            return coroutine_suspended;
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // rh0.d
    public Object l(OptionItem optionItem, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        Object objF = this.conversationEntryRepository.f(this.conversationEntryFactory.d(getConversationId(), optionItem, optionItem.getParentMessageId()), continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (Result) objF;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // rh0.d
    public Object m(String str, Continuation<? super Result<? extends ConversationEntry>> continuation) throws NoWhenBranchMatchedException {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.l = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objF = fVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objF);
            boolean zIsBlank = StringsKt.isBlank(str);
            if (!(!zIsBlank)) {
                if (zIsBlank) {
                    return new Result.Error(new Exception("Message cannot be blank"));
                }
                throw new NoWhenBranchMatchedException();
            }
            CoreConversationEntry coreConversationEntryH = wh0.b.h(this.conversationEntryFactory, getConversationId(), str, null, null, null, 28, null);
            p000vh0.d dVar = this.conversationEntryRepository;
            fVar.l = 1;
            objF = dVar.f(coreConversationEntryH, fVar);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        Result result = (Result) objF;
        this.restService.J();
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // rh0.d
    public Object n(File file, String str, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.l = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objS = eVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.l;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objS);
                eVar.l = 1;
                objS = s(file, str, eVar);
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objS);
            }
            return (Result) objS;
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // rh0.d
    public ln0.i<sh0.a.b> o() {
        return this.events;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object q(Continuation<? super Conversation> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.l = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object objI = aVar2.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar2.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objI);
            Result<? extends Conversation> result = this.cachedConversationResult;
            if (result instanceof Result.Success) {
                return (Conversation) ((Result.Success) result).getData();
            }
            p000vh0.g gVar = this.conversationRepository;
            UUID conversationId = getConversationId();
            aVar2.l = 1;
            objI = p000vh0.g.i(gVar, conversationId, false, aVar2, 2, null);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objI);
        }
        Result<? extends Conversation> result2 = (Result) objI;
        this.cachedConversationResult = result2;
        Result.Success success = result2 instanceof Result.Success ? (Result.Success) result2 : null;
        if (success != null) {
            return (Conversation) success.getData();
        }
        return null;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public UUID getConversationId() {
        return this.conversationId;
    }
}
