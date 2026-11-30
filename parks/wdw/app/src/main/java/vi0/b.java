package vi0;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import d9.i0;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.h0;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0#0\u00190\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010%J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b&\u0010'J(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0004\b(\u0010\u001cJ*\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010)\u001a\u00020\u001a2\n\u0010,\u001a\u00060*j\u0002`+H\u0096@¢\u0006\u0004\b-\u0010.J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010)\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b/\u00100J\u001e\u00103\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00102\u001a\u000201H\u0096@¢\u0006\u0004\b3\u00104J\u001e\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00105\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b6\u00100J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00108\u001a\u000207H\u0096@¢\u0006\u0004\b9\u0010:J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H\u0096@¢\u0006\u0004\b;\u0010\u001fJ\u001e\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010)\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b<\u00100J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u0019H\u0096@¢\u0006\u0004\b>\u0010\u001fJ\u0012\u0010@\u001a\u0004\u0018\u00010?H\u0096@¢\u0006\u0004\b@\u0010\u001fJ2\u0010E\u001a\b\u0012\u0004\u0012\u00020?0\u00192\n\u0010,\u001a\u00060*j\u0002`+2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020CH\u0096@¢\u0006\u0004\bE\u0010FR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010OR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010PR&\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00190\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010Q\u001a\u0004\bG\u0010RR \u0010V\u001a\b\u0012\u0004\u0012\u00020T0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010Q\u001a\u0004\bU\u0010RR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020?0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010W¨\u0006Y"}, d2 = {"Lvi0/b;", "Lti0/d;", "Ljava/util/UUID;", "conversationId", "Ljk0/e;", "restService", "Lxi0/g;", "conversationRepository", "Lxi0/d;", "conversationEntryRepository", "Lxi0/j;", "sessionContextRepository", "Lwi0/a;", "readAcknowledger", "Lyi0/b;", "conversationEntryFactory", "Lpo0/h0;", "Lui0/a;", "coreEvents", "<init>", "(Ljava/util/UUID;Ljk0/e;Lxi0/g;Lxi0/d;Lxi0/j;Lwi0/a;Lyi0/b;Lpo0/h0;)V", "Ljava/io/File;", "file", "", "message", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "s", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageSize", "Lpo0/i;", "Ld9/i0;", "j", "(I)Lpo0/i;", "m", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "conversationEntry", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "remoteConfiguration", "i", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "reply", "l", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "f", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "form", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "h", "Ljava/io/InputStream;", "e", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "q", "", "createConversationOnSubmit", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "modality", "k", "(Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;ZLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/util/UUID;", "r", "()Ljava/util/UUID;", "Ljk0/e;", "Lxi0/g;", "Lxi0/d;", "Lxi0/j;", "Lwi0/a;", "Lyi0/b;", "Lpo0/i;", "()Lpo0/i;", "conversation", "Lui0/a$b;", "o", "events", "Lcom/salesforce/android/smi/common/api/Result;", "cachedConversationResult", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalConversationClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationClient.kt\ncom/salesforce/android/smi/core/internal/InternalConversationClient\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,322:1\n315#1,4:332\n315#1,4:336\n315#1,4:340\n306#1,4:345\n315#1,4:349\n306#1,4:353\n32#2:323\n17#2:324\n19#2:328\n17#2,3:329\n46#3:325\n51#3:327\n105#4:326\n1#5:344\n*S KotlinDebug\n*F\n+ 1 InternalConversationClient.kt\ncom/salesforce/android/smi/core/internal/InternalConversationClient\n*L\n141#1:332,4\n160#1:336,4\n169#1:340,4\n193#1:345,4\n202#1:349,4\n203#1:353,4\n54#1:323\n54#1:324\n54#1:328\n54#1:329,3\n54#1:325\n54#1:327\n54#1:326\n*E\n"})
public final class b implements ti0.d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final UUID conversationId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final jk0.e restService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.g conversationRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.d conversationEntryRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.j sessionContextRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final wi0.a readAcknowledger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final yi0.b conversationEntryFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final po0.i<Result<Conversation>> conversation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final po0.i<ui0.a.b> events;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private Result<? extends Conversation> cachedConversationResult;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {218}, m = "currentConversation", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.q(this);
        }
    }

    /* JADX INFO: renamed from: vi0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {0}, l = {327, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m = "markAsRead", n = {"conversationEntry"}, s = {"L$0"}, v = 1)
    static final class C0052b extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        C0052b(Continuation<? super C0052b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return b.this.h(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {0}, l = {161, 162}, m = "retryEntry", n = {"conversationEntry"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return b.this.i(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {286}, m = "sendAttachment", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.s(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SHOW_BANNER_CALLED}, m = "sendFile", n = {}, s = {}, v = 1)
    static final class e extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.n(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {97}, m = "sendMessage", n = {}, s = {}, v = 1)
    static final class f extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.m(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {}, l = {323, 194}, m = "sendTypingEvent", n = {}, s = {}, v = 1)
    static final class g extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.c(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class h implements po0.i<ui0.a.b> {
        final /* synthetic */ po0.i a;
        final /* synthetic */ b b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 InternalConversationClient.kt\ncom/salesforce/android/smi/core/internal/InternalConversationClient\n*L\n1#1,49:1\n18#2:50\n19#2:52\n55#3:51\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;
            final /* synthetic */ b b;

            /* JADX INFO: renamed from: vi0.b$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient$special$$inlined$filter$1$2", f = "InternalConversationClient.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0053a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0053a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar, b bVar) {
                this.a = jVar;
                this.b = bVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0053a c0053a;
                if (continuation instanceof C0053a) {
                    c0053a = (C0053a) continuation;
                    int i = c0053a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0053a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0053a = new C0053a(continuation);
                    }
                } else {
                    c0053a = new C0053a(continuation);
                }
                Object obj2 = c0053a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0053a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    if (Intrinsics.areEqual(((ui0.a.b) obj).getConversationId(), this.b.getConversationId())) {
                        c0053a.p = 1;
                        if (jVar.emit(obj, c0053a) == coroutine_suspended) {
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

        public h(po0.i iVar, b bVar) {
            this.a = iVar;
            this.b = bVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class i implements po0.i<Object> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: vi0.b$i$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient$special$$inlined$filterIsInstance$1$2", f = "InternalConversationClient.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0054a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0054a(Continuation continuation) {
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
                C0054a c0054a;
                if (continuation instanceof C0054a) {
                    c0054a = (C0054a) continuation;
                    int i = c0054a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0054a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0054a = new C0054a(continuation);
                    }
                } else {
                    c0054a = new C0054a(continuation);
                }
                Object obj2 = c0054a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0054a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    if (obj instanceof ui0.a.b) {
                        c0054a.p = 1;
                        if (jVar.emit(obj, c0054a) == coroutine_suspended) {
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

        public i(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {0, 0}, l = {262, 264, 265, 268}, m = "submitRemoteConfiguration", n = {"modality", "createConversationOnSubmit"}, s = {"L$0", "Z$0"}, v = 1)
    static final class j extends ContinuationImpl {
        boolean o;
        Object p;
        /* synthetic */ Object q;
        int s;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return b.this.k(null, false, null, this);
        }
    }

    public b(@NotNull UUID uuid, @NotNull jk0.e eVar, @NotNull p001xi0.g gVar, @NotNull p001xi0.d dVar, @NotNull p001xi0.j jVar, @NotNull wi0.a aVar, @NotNull yi0.b bVar, @NotNull h0<? extends ui0.a> h0Var) {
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
        this.conversation = p001xi0.g.l(gVar, getConversationId(), false, 2, null);
        this.events = new h(new i(h0Var), this);
        this.cachedConversationResult = Result.Empty.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(File file, String str, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.q = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objF = dVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objF);
            CoreConversationEntry coreConversationEntryB = yi0.b.b(this.conversationEntryFactory, getConversationId(), str, file, null, 8, null);
            p001xi0.d dVar2 = this.conversationEntryRepository;
            dVar.q = 1;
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
        this.restService.L();
        return objF;
    }

    @Override // ti0.d
    @NotNull
    public po0.i<Result<Conversation>> a() {
        return this.conversation;
    }

    @Override // ti0.d
    @Nullable
    public Object b(@NotNull Continuation<? super Result<Unit>> continuation) {
        return this.restService.z(getConversationId(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r6 == r1) goto L28;
     */
    @Override // ti0.d
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(@NotNull Continuation<? super Result<Unit>> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.q = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objQ = gVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.q;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objQ);
                gVar.q = 1;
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
            jk0.e eVar = this.restService;
            UUID conversationId = getConversationId();
            gVar.q = 2;
            objQ = eVar.R(conversationId, gVar);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // ti0.d
    @Nullable
    public Object d(@NotNull Message.FormMessage formMessage, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        Object objF = this.conversationEntryRepository.f(this.conversationEntryFactory.f(getConversationId(), formMessage), continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (Result) objF;
    }

    @Override // ti0.d
    @Nullable
    public Object e(@NotNull Continuation<? super Result<? extends InputStream>> continuation) {
        return this.restService.C(getConversationId(), continuation);
    }

    @Override // ti0.d
    @Nullable
    public Object f(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        Object objF = this.conversationEntryRepository.f(this.conversationEntryFactory.c(getConversationId(), conversationEntry.getIdentifier()), continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (Result) objF;
    }

    @Override // ti0.d
    @Nullable
    public Object g(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return !Intrinsics.areEqual(conversationEntry.getConversationId(), getConversationId()) ? new Result.Error(new Exception("Provided conversation entry belongs to a different conversation.")) : this.conversationEntryRepository.j(conversationEntry, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (r7 == r1) goto L33;
     */
    @Override // ti0.d
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        C0052b c0052b;
        if (continuation instanceof C0052b) {
            c0052b = (C0052b) continuation;
            int i2 = c0052b.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0052b.r = i2 - Integer.MIN_VALUE;
            } else {
                c0052b = new C0052b(continuation);
            }
        } else {
            c0052b = new C0052b(continuation);
        }
        Object objQ = c0052b.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0052b.r;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    conversationEntry = (ConversationEntry) c0052b.o;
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
            c0052b.o = conversationEntry;
            c0052b.r = 1;
            objQ = q(c0052b);
            if (objQ == coroutine_suspended) {
            }
            return coroutine_suspended;
            if (((Conversation) objQ) == null) {
                return new Result.Error(new Exception("Conversation must be started first. Send a message to start a conversation."));
            }
            wi0.a aVar = this.readAcknowledger;
            c0052b.o = null;
            c0052b.r = 2;
            objQ = aVar.f(conversationEntry, c0052b);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // ti0.d
    @Nullable
    public Object i(@NotNull ConversationEntry conversationEntry, @NotNull RemoteConfiguration remoteConfiguration, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.r = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object obj = cVar2.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar2.r;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(conversationEntry.getConversationId(), getConversationId())) {
                    return new Result.Error(new Exception("Provided conversation entry belongs to a different conversation."));
                }
                p001xi0.g gVar = this.conversationRepository;
                UUID conversationId = getConversationId();
                cVar2.o = conversationEntry;
                cVar2.r = 1;
                if (p001xi0.g.r(gVar, conversationId, null, null, null, null, remoteConfiguration, cVar2, 30, null) == coroutine_suspended) {
                }
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            conversationEntry = (ConversationEntry) cVar2.o;
            ResultKt.throwOnFailure(obj);
            p001xi0.d dVar = this.conversationEntryRepository;
            cVar2.o = null;
            cVar2.r = 2;
            Object objJ = dVar.j(conversationEntry, cVar2);
            return objJ == coroutine_suspended ? coroutine_suspended : objJ;
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // ti0.d
    @NotNull
    public po0.i<Result<i0<ConversationEntry>>> j(int pageSize) {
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
    @Override // ti0.d
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k(@NotNull RemoteConfiguration remoteConfiguration, boolean z, @NotNull Modality modality, @NotNull Continuation<? super Result<? extends Conversation>> continuation) {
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
        p001xi0.g gVar;
        Object obj;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.s = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        j jVar3 = jVar;
        Object objI = jVar3.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar3.s;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objI);
                if (remoteConfiguration.getForms().isEmpty() && (termsAndConditions = remoteConfiguration.getTermsAndConditions()) != null && !termsAndConditions.isTermsAndConditionsEnabled()) {
                    throw new Exception("Submitting the remote configuration when pre-chat is disabled will have no effect.");
                }
                p001xi0.g gVar2 = this.conversationRepository;
                UUID conversationId = getConversationId();
                List listListOf = CollectionsKt.listOf(modality);
                jVar3.p = modality;
                jVar3.o = z;
                jVar3.s = 1;
                jVar2 = jVar3;
                success = null;
                if (p001xi0.g.r(gVar2, conversationId, listListOf, null, null, null, remoteConfiguration, jVar2, 28, null) != coroutine_suspended) {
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
                        jVar2.p = objV;
                        jVar2.s = 3;
                        if (gVar.o(conversation, jVar2) != coroutine_suspended) {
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
                obj = jVar3.p;
                ResultKt.throwOnFailure(objI);
                objV = obj;
                return (Result) objV;
            }
            z2 = jVar3.o;
            modality2 = (Modality) jVar3.p;
            ResultKt.throwOnFailure(objI);
            success = null;
            jVar2 = jVar3;
            if (z2) {
                jk0.e eVar = this.restService;
                UUID conversationId2 = getConversationId();
                jVar2.p = success;
                jVar2.s = 2;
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
                        jVar2.p = objV;
                        jVar2.s = 3;
                        if (gVar.o(conversation, jVar2) != coroutine_suspended) {
                            obj = objV;
                            objV = obj;
                        }
                    }
                    return (Result) objV;
                }
            } else {
                p001xi0.g gVar3 = this.conversationRepository;
                UUID conversationId3 = getConversationId();
                jVar2.p = success;
                jVar2.s = 4;
                objI = p001xi0.g.i(gVar3, conversationId3, false, jVar2, 2, null);
            }
            return coroutine_suspended;
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // ti0.d
    @Nullable
    public Object l(@NotNull OptionItem optionItem, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        Object objF = this.conversationEntryRepository.f(this.conversationEntryFactory.d(getConversationId(), optionItem, optionItem.getParentMessageId()), continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (Result) objF;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ti0.d
    @Nullable
    public Object m(@NotNull String str, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) throws NoWhenBranchMatchedException {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.q = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objF = fVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objF);
            boolean zIsBlank = StringsKt.isBlank(str);
            if (!(!zIsBlank)) {
                if (zIsBlank) {
                    return new Result.Error(new Exception("Message cannot be blank"));
                }
                throw new NoWhenBranchMatchedException();
            }
            CoreConversationEntry coreConversationEntryH = yi0.b.h(this.conversationEntryFactory, getConversationId(), str, null, null, null, 28, null);
            p001xi0.d dVar = this.conversationEntryRepository;
            fVar.q = 1;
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
        this.restService.L();
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ti0.d
    @Nullable
    public Object n(@NotNull File file, @Nullable String str, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.q = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objS = eVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.q;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objS);
                eVar.q = 1;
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

    @Override // ti0.d
    @NotNull
    public po0.i<ui0.a.b> o() {
        return this.events;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public Object q(@NotNull Continuation<? super Conversation> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.q = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object objI = aVar2.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar2.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objI);
            Result<? extends Conversation> result = this.cachedConversationResult;
            if (result instanceof Result.Success) {
                return (Conversation) ((Result.Success) result).getData();
            }
            p001xi0.g gVar = this.conversationRepository;
            UUID conversationId = getConversationId();
            aVar2.q = 1;
            objI = p001xi0.g.i(gVar, conversationId, false, aVar2, 2, null);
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

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public UUID getConversationId() {
        return this.conversationId;
    }
}
