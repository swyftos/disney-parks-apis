package ch0;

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
import zm0.h0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0#0\u00190\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010%J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b&\u0010'J(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0004\b(\u0010\u001cJ*\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010)\u001a\u00020\u001a2\n\u0010,\u001a\u00060*j\u0002`+H\u0096@¢\u0006\u0004\b-\u0010.J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010)\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b/\u00100J\u001e\u00103\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00102\u001a\u000201H\u0096@¢\u0006\u0004\b3\u00104J\u001e\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00105\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b6\u00100J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00108\u001a\u000207H\u0096@¢\u0006\u0004\b9\u0010:J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H\u0096@¢\u0006\u0004\b;\u0010\u001fJ\u001e\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010)\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b<\u00100J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u0019H\u0096@¢\u0006\u0004\b>\u0010\u001fJ\u0012\u0010@\u001a\u0004\u0018\u00010?H\u0096@¢\u0006\u0004\b@\u0010\u001fJ2\u0010E\u001a\b\u0012\u0004\u0012\u00020?0\u00192\n\u0010,\u001a\u00060*j\u0002`+2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020CH\u0096@¢\u0006\u0004\bE\u0010FR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010OR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010PR&\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00190\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010Q\u001a\u0004\bG\u0010RR \u0010V\u001a\b\u0012\u0004\u0012\u00020T0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010Q\u001a\u0004\bU\u0010RR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020?0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010W¨\u0006Y"}, d2 = {"Lch0/b;", "Lah0/d;", "Ljava/util/UUID;", "conversationId", "Lqi0/e;", "restService", "Leh0/g;", "conversationRepository", "Leh0/d;", "conversationEntryRepository", "Leh0/j;", "sessionContextRepository", "Ldh0/a;", "readAcknowledger", "Lfh0/b;", "conversationEntryFactory", "Lzm0/h0;", "Lbh0/a;", "coreEvents", "<init>", "(Ljava/util/UUID;Lqi0/e;Leh0/g;Leh0/d;Leh0/j;Ldh0/a;Lfh0/b;Lzm0/h0;)V", "Ljava/io/File;", "file", "", "message", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "s", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageSize", "Lzm0/i;", "Ld9/i0;", "j", "(I)Lzm0/i;", "m", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "conversationEntry", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "remoteConfiguration", "i", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "reply", "l", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "f", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "form", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "h", "Ljava/io/InputStream;", "e", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "q", "", "createConversationOnSubmit", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "modality", "k", "(Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;ZLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/util/UUID;", "r", "()Ljava/util/UUID;", "Lqi0/e;", "Leh0/g;", "Leh0/d;", "Leh0/j;", "Ldh0/a;", "Lfh0/b;", "Lzm0/i;", "()Lzm0/i;", "conversation", "Lbh0/a$b;", "o", "events", "Lcom/salesforce/android/smi/common/api/Result;", "cachedConversationResult", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalConversationClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalConversationClient.kt\ncom/salesforce/android/smi/core/internal/InternalConversationClient\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,322:1\n315#1,4:332\n315#1,4:336\n315#1,4:340\n306#1,4:345\n315#1,4:349\n306#1,4:353\n32#2:323\n17#2:324\n19#2:328\n17#2,3:329\n46#3:325\n51#3:327\n105#4:326\n1#5:344\n*S KotlinDebug\n*F\n+ 1 InternalConversationClient.kt\ncom/salesforce/android/smi/core/internal/InternalConversationClient\n*L\n141#1:332,4\n160#1:336,4\n169#1:340,4\n193#1:345,4\n202#1:349,4\n203#1:353,4\n54#1:323\n54#1:324\n54#1:328\n54#1:329,3\n54#1:325\n54#1:327\n54#1:326\n*E\n"})
public final class b implements ah0.d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final UUID conversationId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final qi0.e restService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final zm0.g conversationRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final zm0.d conversationEntryRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final zm0.j sessionContextRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final dh0.a readAcknowledger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final fh0.b conversationEntryFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final zm0.i<Result<Conversation>> conversation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final zm0.i<bh0.a.b> events;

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

    /* JADX INFO: renamed from: ch0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient", f = "InternalConversationClient.kt", i = {0}, l = {327, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m = "markAsRead", n = {"conversationEntry"}, s = {"L$0"}, v = 1)
    static final class C0007b extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        C0007b(Continuation<? super C0007b> continuation) {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class h implements zm0.i<bh0.a.b> {
        final /* synthetic */ zm0.i a;
        final /* synthetic */ b b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 InternalConversationClient.kt\ncom/salesforce/android/smi/core/internal/InternalConversationClient\n*L\n1#1,49:1\n18#2:50\n19#2:52\n55#3:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;
            final /* synthetic */ b b;

            /* JADX INFO: renamed from: ch0.b$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient$special$$inlined$filter$1$2", f = "InternalConversationClient.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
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

            public a(zm0.j jVar, b bVar) {
                this.a = jVar;
                this.b = bVar;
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
                    if (Intrinsics.areEqual(((bh0.a.b) obj).getConversationId(), this.b.getConversationId())) {
                        c0008a.p = 1;
                        if (jVar.emit(obj, c0008a) == coroutine_suspended) {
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

        public h(zm0.i iVar, b bVar) {
            this.a = iVar;
            this.b = bVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class i implements zm0.i<Object> {
        final /* synthetic */ zm0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;

            /* JADX INFO: renamed from: ch0.b$i$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalConversationClient$special$$inlined$filterIsInstance$1$2", f = "InternalConversationClient.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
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
                    if (obj instanceof bh0.a.b) {
                        c0009a.p = 1;
                        if (jVar.emit(obj, c0009a) == coroutine_suspended) {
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

        public i(zm0.i iVar) {
            this.a = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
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

    public b(@NotNull UUID uuid, @NotNull qi0.e eVar, @NotNull zm0.g gVar, @NotNull zm0.d dVar, @NotNull zm0.j jVar, @NotNull dh0.a aVar, @NotNull fh0.b bVar, @NotNull h0<? extends bh0.a> h0Var) {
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
        this.conversation = zm0.g.l(gVar, getConversationId(), false, 2, null);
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
            CoreConversationEntry coreConversationEntryB = fh0.b.b(this.conversationEntryFactory, getConversationId(), str, file, null, 8, null);
            zm0.d dVar2 = this.conversationEntryRepository;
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

    @Override // ah0.d
    @NotNull
    public zm0.i<Result<Conversation>> a() {
        return this.conversation;
    }

    @Override // ah0.d
    @Nullable
    public Object b(@NotNull Continuation<? super Result<Unit>> continuation) {
        return this.restService.z(getConversationId(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r6 == r1) goto L28;
     */
    @Override // ah0.d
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
            qi0.e eVar = this.restService;
            UUID conversationId = getConversationId();
            gVar.q = 2;
            objQ = eVar.R(conversationId, gVar);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // ah0.d
    @Nullable
    public Object d(@NotNull Message.FormMessage formMessage, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        Object objF = this.conversationEntryRepository.f(this.conversationEntryFactory.f(getConversationId(), formMessage), continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (Result) objF;
    }

    @Override // ah0.d
    @Nullable
    public Object e(@NotNull Continuation<? super Result<? extends InputStream>> continuation) {
        return this.restService.C(getConversationId(), continuation);
    }

    @Override // ah0.d
    @Nullable
    public Object f(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        Object objF = this.conversationEntryRepository.f(this.conversationEntryFactory.c(getConversationId(), conversationEntry.getIdentifier()), continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (Result) objF;
    }

    @Override // ah0.d
    @Nullable
    public Object g(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return !Intrinsics.areEqual(conversationEntry.getConversationId(), getConversationId()) ? new Result.Error(new Exception("Provided conversation entry belongs to a different conversation.")) : this.conversationEntryRepository.j(conversationEntry, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (r7 == r1) goto L33;
     */
    @Override // ah0.d
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        C0007b c0007b;
        if (continuation instanceof C0007b) {
            c0007b = (C0007b) continuation;
            int i2 = c0007b.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0007b.r = i2 - Integer.MIN_VALUE;
            } else {
                c0007b = new C0007b(continuation);
            }
        } else {
            c0007b = new C0007b(continuation);
        }
        Object objQ = c0007b.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0007b.r;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    conversationEntry = (ConversationEntry) c0007b.o;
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
            c0007b.o = conversationEntry;
            c0007b.r = 1;
            objQ = q(c0007b);
            if (objQ == coroutine_suspended) {
            }
            return coroutine_suspended;
            if (((Conversation) objQ) == null) {
                return new Result.Error(new Exception("Conversation must be started first. Send a message to start a conversation."));
            }
            dh0.a aVar = this.readAcknowledger;
            c0007b.o = null;
            c0007b.r = 2;
            objQ = aVar.f(conversationEntry, c0007b);
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // ah0.d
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
                zm0.g gVar = this.conversationRepository;
                UUID conversationId = getConversationId();
                cVar2.o = conversationEntry;
                cVar2.r = 1;
                if (zm0.g.r(gVar, conversationId, null, null, null, null, remoteConfiguration, cVar2, 30, null) == coroutine_suspended) {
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
            zm0.d dVar = this.conversationEntryRepository;
            cVar2.o = null;
            cVar2.r = 2;
            Object objJ = dVar.j(conversationEntry, cVar2);
            return objJ == coroutine_suspended ? coroutine_suspended : objJ;
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // ah0.d
    @NotNull
    public zm0.i<Result<i0<ConversationEntry>>> j(int pageSize) {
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
    @Override // ah0.d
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
        zm0.g gVar;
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
                zm0.g gVar2 = this.conversationRepository;
                UUID conversationId = getConversationId();
                List listListOf = CollectionsKt.listOf(modality);
                jVar3.p = modality;
                jVar3.o = z;
                jVar3.s = 1;
                jVar2 = jVar3;
                success = null;
                if (zm0.g.r(gVar2, conversationId, listListOf, null, null, null, remoteConfiguration, jVar2, 28, null) != coroutine_suspended) {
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
                qi0.e eVar = this.restService;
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
                zm0.g gVar3 = this.conversationRepository;
                UUID conversationId3 = getConversationId();
                jVar2.p = success;
                jVar2.s = 4;
                objI = zm0.g.i(gVar3, conversationId3, false, jVar2, 2, null);
            }
            return coroutine_suspended;
        } catch (Exception e2) {
            return new Result.Error(e2);
        }
    }

    @Override // ah0.d
    @Nullable
    public Object l(@NotNull OptionItem optionItem, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        Object objF = this.conversationEntryRepository.f(this.conversationEntryFactory.d(getConversationId(), optionItem, optionItem.getParentMessageId()), continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (Result) objF;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ah0.d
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
            CoreConversationEntry coreConversationEntryH = fh0.b.h(this.conversationEntryFactory, getConversationId(), str, null, null, null, 28, null);
            zm0.d dVar = this.conversationEntryRepository;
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
    @Override // ah0.d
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

    @Override // ah0.d
    @NotNull
    public zm0.i<bh0.a.b> o() {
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
            zm0.g gVar = this.conversationRepository;
            UUID conversationId = getConversationId();
            aVar2.q = 1;
            objI = zm0.g.i(gVar, conversationId, false, aVar2, 2, null);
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
