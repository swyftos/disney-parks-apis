package p001xi0;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.PreChatConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jk0.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wo0.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001BB!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014JF\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\n0\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 J(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0#2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b$\u0010%J8\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\n0\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u001b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b'\u0010(Jj\u0010-\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00192\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\n2\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011H\u0086@¢\u0006\u0004\b-\u0010.J\u001e\u00101\u001a\u0002002\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\nH\u0086@¢\u0006\u0004\b1\u00102J\u0018\u00104\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b4\u00105J>\u0010<\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u00192\u0006\u00108\u001a\u0002072\u001c\u0010;\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002000:\u0012\u0006\u0012\u0004\u0018\u00010\u000109H\u0086@¢\u0006\u0004\b<\u0010=J>\u0010>\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u00192\u0006\u00108\u001a\u0002072\u001c\u0010;\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002000:\u0012\u0006\u0012\u0004\u0018\u00010\u000109H\u0086@¢\u0006\u0004\b>\u0010=J@\u0010@\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u00192\b\b\u0002\u0010?\u001a\u00020\u00172\u001c\u0010;\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002000:\u0012\u0006\u0012\u0004\u0018\u00010\u000109H\u0086@¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR$\u0010S\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lxi0/g;", "", "Ljk0/e;", "restService", "Lzi0/d;", "conversationStore", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Ljk0/e;Lzi0/d;Lkotlinx/coroutines/l0;)V", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatFields", "hiddenPreChatFields", "g", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "remoteConfiguration", "f", "(Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "", "timestamp", "Ljava/util/UUID;", "conversationId", "", "forceRefresh", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "m", "(ILjava/lang/Long;Ljava/util/UUID;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Ljava/util/UUID;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpo0/i;", "k", "(Ljava/util/UUID;Z)Lpo0/i;", "sortedByActivityDescending", "n", "(IZLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "participants", "q", "(Ljava/util/UUID;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "conversations", "", "p", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "conversation", "o", "(Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "", "entryId", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "transactionBlock", "v", "(Ljava/util/UUID;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "endedAt", "t", "(Ljava/util/UUID;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljk0/e;", "b", "Lzi0/d;", "c", "Lkotlinx/coroutines/l0;", "Lwo0/a;", "d", "Lwo0/a;", "mutex", "Lti0/i;", "e", "Lti0/i;", "getPreChatValuesProvider", "()Lti0/i;", "s", "(Lti0/i;)V", "preChatValuesProvider", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationRepository\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n116#2,11:251\n1869#3,2:262\n774#3:265\n865#3,2:266\n1#4:264\n*S KotlinDebug\n*F\n+ 1 ConversationRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationRepository\n*L\n72#1:251,11\n185#1:262,2\n239#1:265\n239#1:266,2\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final e restService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final zi0.d conversationStore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final a mutex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private ti0.i preChatValuesProvider;

    /* JADX INFO: renamed from: xi0.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lxi0/g$a;", "", "<init>", "()V", "Ljk0/e;", "restService", "Lzi0/d;", "conversationStore", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lxi0/g;", "a", "(Ljk0/e;Lzi0/d;Lkotlinx/coroutines/l0;)Lxi0/g;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ g b(Companion companion, e eVar, zi0.d dVar, l0 l0Var, int i, Object obj) {
            if ((i & 4) != 0) {
                l0Var = g1.b();
            }
            return companion.a(eVar, dVar, l0Var);
        }

        @NotNull
        public final g a(@NotNull e restService, @NotNull zi0.d conversationStore, @NotNull l0 ioDispatcher) {
            Intrinsics.checkNotNullParameter(restService, "restService");
            Intrinsics.checkNotNullParameter(conversationStore, "conversationStore");
            Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
            return new g(restService, conversationStore, ioDispatcher, null);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository", f = "ConversationRepository.kt", i = {0, 0}, l = {228}, m = "getCombinedPreChatFields", n = {"preChatFields", "hiddenPreChatFields"}, s = {"L$0", "L$1"}, v = 1)
    static final class b extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return g.this.g(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository", f = "ConversationRepository.kt", i = {}, l = {236}, m = "getCombinedPreChatFields", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return g.this.f(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository", f = "ConversationRepository.kt", i = {0, 0, 0, 1}, l = {256, 73}, m = "getConversation", n = {"conversationId", "$this$withLock_u24default$iv", "forceRefresh", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "Z$0", "L$0"}, v = 1)
    static final class d extends ContinuationImpl {
        Object o;
        Object p;
        boolean q;
        /* synthetic */ Object r;
        int t;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return g.this.h(null, false, this);
        }
    }

    /* JADX INFO: renamed from: xi0.g$e, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lpo0/j;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository$getConversationFlow$1", f = "ConversationRepository.kt", i = {0, 1, 2}, l = {103, 104, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_MOVED_REGION}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow"}, s = {"L$0", "L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nConversationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationRepository$getConversationFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,250:1\n49#2:251\n51#2:255\n46#3:252\n51#3:254\n105#4:253\n*S KotlinDebug\n*F\n+ 1 ConversationRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationRepository$getConversationFlow$1\n*L\n110#1:251\n110#1:255\n110#1:252\n110#1:254\n110#1:253\n*E\n"})
    static final class j extends SuspendLambda implements Function2<po0.j<? super Result<? extends Conversation>>, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        private /* synthetic */ Object q;
        final /* synthetic */ UUID s;
        final /* synthetic */ boolean t;

        /* JADX INFO: renamed from: xi0.g$e$a */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
        public static final class a implements po0.i<Result<? extends Conversation>> {
            final /* synthetic */ po0.i a;

            /* JADX INFO: renamed from: xi0.g$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ConversationRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationRepository$getConversationFlow$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n50#2:50\n111#3:51\n1#4:52\n*E\n"})
            public static final class C0064a<T> implements po0.j {
                final /* synthetic */ po0.j a;

                /* JADX INFO: renamed from: xi0.g$e$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository$getConversationFlow$1$invokeSuspend$$inlined$map$1$2", f = "ConversationRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
                public static final class C0065a extends ContinuationImpl {
                    /* synthetic */ Object o;
                    int p;

                    public C0065a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.o = obj;
                        this.p |= Integer.MIN_VALUE;
                        return C0064a.this.emit(null, this);
                    }
                }

                public C0064a(po0.j jVar) {
                    this.a = jVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    C0065a c0065a;
                    if (continuation instanceof C0065a) {
                        c0065a = (C0065a) continuation;
                        int i = c0065a.p;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0065a.p = i - Integer.MIN_VALUE;
                        } else {
                            c0065a = new C0065a(continuation);
                        }
                    } else {
                        c0065a = new C0065a(continuation);
                    }
                    Object obj2 = c0065a.o;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = c0065a.p;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        po0.j jVar = this.a;
                        Conversation conversation = (Conversation) CollectionsKt.firstOrNull((List) obj);
                        Object success = conversation != null ? new Result.Success(conversation) : Result.Empty.INSTANCE;
                        c0065a.p = 1;
                        if (jVar.emit(success, c0065a) == coroutine_suspended) {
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

            public a(po0.i iVar) {
                this.a = iVar;
            }

            public Object collect(po0.j jVar, Continuation continuation) {
                Object objCollect = this.a.collect(new C0064a(jVar), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(UUID uuid, boolean z, Continuation<? super j> continuation) {
            super(2, continuation);
            this.s = uuid;
            this.t = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = g.this.new j(this.s, this.t, continuation);
            jVar.q = obj;
            return jVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0066  */
        /* JADX WARN: Code duplicated, block: B:25:0x0073 A[PHI: r1
  0x0073: PHI (r1v5 po0.j) = (r1v4 po0.j), (r1v4 po0.j), (r1v11 po0.j) binds: [B:21:0x0064, B:23:0x0070, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
        
            if (po0.k.x(r1, r3, r10) == r0) goto L27;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            po0.j jVar;
            Result result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                jVar = (po0.j) this.q;
                Result.Loading loading = Result.Loading.INSTANCE;
                this.q = jVar;
                this.p = 1;
                if (jVar.emit(loading, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                jVar = (po0.j) this.q;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    jVar = (po0.j) this.q;
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                    if (result instanceof Result.Success) {
                        a aVar = new a(zi0.d.a.b(g.this.conversationStore, 1, this.s, null, false, 8, null));
                        this.q = null;
                        this.o = null;
                        this.p = 4;
                    } else {
                        this.q = jVar;
                        this.o = obj;
                        this.p = 3;
                        if (jVar.emit(result, this) != coroutine_suspended) {
                            a aVar2 = new a(zi0.d.a.b(g.this.conversationStore, 1, this.s, null, false, 8, null));
                            this.q = null;
                            this.o = null;
                            this.p = 4;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    jVar = (po0.j) this.q;
                    ResultKt.throwOnFailure(obj);
                    a aVar3 = new a(zi0.d.a.b(g.this.conversationStore, 1, this.s, null, false, 8, null));
                    this.q = null;
                    this.o = null;
                    this.p = 4;
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            return Unit.INSTANCE;
            g gVar = g.this;
            UUID uuid = this.s;
            boolean z = this.t;
            this.q = jVar;
            this.p = 2;
            obj = gVar.h(uuid, z, this);
            if (obj != coroutine_suspended) {
                result = (Result) obj;
                if (result instanceof Result.Success) {
                    this.q = jVar;
                    this.o = obj;
                    this.p = 3;
                    if (jVar.emit(result, this) != coroutine_suspended) {
                        a aVar4 = new a(zi0.d.a.b(g.this.conversationStore, 1, this.s, null, false, 8, null));
                        this.q = null;
                        this.o = null;
                        this.p = 4;
                    }
                } else {
                    a aVar5 = new a(zi0.d.a.b(g.this.conversationStore, 1, this.s, null, false, 8, null));
                    this.q = null;
                    this.o = null;
                    this.p = 4;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(po0.j<? super Result<? extends Conversation>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: xi0.g$f, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lpo0/j;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "", "throwable", "", "<anonymous>", "(Lpo0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository$getConversationFlow$2", f = "ConversationRepository.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0102f extends SuspendLambda implements Function3<po0.j<? super Result<? extends Conversation>>, Throwable, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        /* synthetic */ Object q;

        C0102f(Continuation<? super C0102f> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(po0.j<? super Result<? extends Conversation>> jVar, Throwable th, Continuation<? super Unit> continuation) {
            C0102f c0102f = new C0102f(continuation);
            c0102f.p = jVar;
            c0102f.q = th;
            return c0102f.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.j jVar = (po0.j) this.p;
                Throwable th = (Throwable) this.q;
                Result.Error error = new Result.Error(new Exception(th.getMessage(), th));
                this.p = null;
                this.o = 1;
                if (jVar.emit(error, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: xi0.g$g, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\f\u0010\u000bJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"xi0/g$g", "Lxi0/b;", "", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "", "d", "()Z", "cachedResult", "q", "(Ljava/util/List;)Z", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "response", "r", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "s", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConversationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/ConversationRepository$getConversations$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n1#2:251\n*E\n"})
    public static final class C0066g extends p001xi0.b<List<? extends Conversation>, List<? extends Conversation>> {
        final /* synthetic */ boolean e;
        final /* synthetic */ g f;
        final /* synthetic */ int g;
        final /* synthetic */ UUID h;
        final /* synthetic */ Long i;

        /* JADX INFO: renamed from: xi0.g$g$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository$getConversations$2", f = "ConversationRepository.kt", i = {0}, l = {65}, m = "saveProcessedResult", n = {"result"}, s = {"L$0"}, v = 1)
        static final class a extends ContinuationImpl {
            Object o;
            /* synthetic */ Object p;
            int r;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.p = obj;
                this.r |= Integer.MIN_VALUE;
                return C0066g.this.o(null, this);
            }
        }

        /* JADX INFO: renamed from: xi0.g$g$b */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository$getConversations$2", f = "ConversationRepository.kt", i = {}, l = {51}, m = "sendRequest", n = {}, s = {}, v = 1)
        static final class b extends ContinuationImpl {
            /* synthetic */ Object o;
            int q;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.q |= Integer.MIN_VALUE;
                return C0066g.this.p(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0066g(boolean z, g gVar, int i, UUID uuid, Long l, l0 l0Var) {
            super(l0Var);
            this.e = z;
            this.f = gVar;
            this.g = i;
            this.h = uuid;
            this.i = l;
        }

        @Override // p001xi0.b
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getE() {
            return this.e;
        }

        @Override // p001xi0.b
        public Object l(Continuation<? super List<? extends Conversation>> continuation) {
            return zi0.d.a.a(this.f.conversationStore, this.g, this.h, this.i, false, continuation, 8, null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p001xi0.b
        public Object p(Continuation<? super List<? extends Conversation>> continuation) throws Exception {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i = bVar.q;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bVar.q = i - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            } else {
                bVar = new b(continuation);
            }
            Object objF = bVar.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = bVar.q;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objF);
                e eVar = this.f.restService;
                UUID uuid = this.h;
                int i3 = this.g;
                Long l = this.i;
                bVar.q = 1;
                objF = eVar.F(uuid, i3, l, bVar);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objF);
            }
            Result result = (Result) objF;
            if (result instanceof Result.Success) {
                return (List) ((Result.Success) result).getData();
            }
            if (result instanceof Result.Error) {
                throw ((Result.Error) result).getException();
            }
            if (result instanceof Result.Empty) {
                return CollectionsKt.emptyList();
            }
            throw new Exception("Unknown error");
        }

        @Override // p001xi0.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public boolean k(List<? extends Conversation> cachedResult) {
            if (cachedResult != null) {
                return cachedResult.isEmpty();
            }
            return true;
        }

        @Override // p001xi0.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Object n(List<? extends Conversation> list, Continuation<? super List<? extends Conversation>> continuation) {
            return list;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p001xi0.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Object o(List<? extends Conversation> list, Continuation<? super List<? extends Conversation>> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.r;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.r = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.r;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list2 = (List) aVar.o;
                ResultKt.throwOnFailure(obj);
                return list2;
            }
            ResultKt.throwOnFailure(obj);
            g gVar = this.f;
            aVar.o = list;
            aVar.r = 1;
            return gVar.p(list, aVar) == coroutine_suspended ? coroutine_suspended : list;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository", f = "ConversationRepository.kt", i = {}, l = {142}, m = "getConversations", n = {}, s = {}, v = 1)
    static final class h extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return g.this.n(0, false, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository$save$2", f = "ConversationRepository.kt", i = {}, l = {173, 174, 176}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Conversation>, Object> {
        int o;
        final /* synthetic */ RemoteConfiguration p;
        final /* synthetic */ g q;
        final /* synthetic */ List<PreChatField> r;
        final /* synthetic */ List<PreChatField> s;
        final /* synthetic */ UUID t;
        final /* synthetic */ List<Modality> u;
        final /* synthetic */ List<CoreParticipant> v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(RemoteConfiguration remoteConfiguration, g gVar, List<? extends PreChatField> list, List<? extends PreChatField> list2, UUID uuid, List<? extends Modality> list3, List<CoreParticipant> list4, Continuation<? super i> continuation) {
            super(2, continuation);
            this.p = remoteConfiguration;
            this.q = gVar;
            this.r = list;
            this.s = list2;
            this.t = uuid;
            this.u = list3;
            this.v = list4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.p, this.q, this.r, this.s, this.t, this.u, this.v, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005d  */
        /* JADX WARN: Code duplicated, block: B:28:0x0063  */
        /* JADX WARN: Code duplicated, block: B:32:0x006f A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
        
            if (r11 == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        
            if (r11 == r0) goto L31;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List<? extends PreChatField> list;
            RemoteConfiguration remoteConfiguration;
            TermsAndConditions termsAndConditions;
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RemoteConfiguration remoteConfiguration2 = this.p;
                if (remoteConfiguration2 != null) {
                    g gVar = this.q;
                    this.o = 1;
                    obj = gVar.f(remoteConfiguration2, this);
                } else {
                    g gVar2 = this.q;
                    List<PreChatField> list2 = this.r;
                    List<PreChatField> list3 = this.s;
                    this.o = 2;
                    obj = gVar2.g(list2, list3, this);
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                list = (List) obj;
                List<? extends PreChatField> list4 = list;
                zi0.d dVar = this.q.conversationStore;
                UUID uuid = this.t;
                List<Modality> list5 = this.u;
                List<CoreParticipant> list6 = this.v;
                remoteConfiguration = this.p;
                if (remoteConfiguration != null) {
                    termsAndConditions = remoteConfiguration.getTermsAndConditions();
                } else {
                    termsAndConditions = null;
                }
                TermsAndConditions termsAndConditions2 = termsAndConditions;
                this.o = 3;
                objA = dVar.a(uuid, list5, list6, list4, termsAndConditions2, this);
                if (objA == coroutine_suspended) {
                    return objA;
                }
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                list = (List) obj;
                List<? extends PreChatField> list7 = list;
                zi0.d dVar2 = this.q.conversationStore;
                UUID uuid2 = this.t;
                List<Modality> list8 = this.u;
                List<CoreParticipant> list9 = this.v;
                remoteConfiguration = this.p;
                if (remoteConfiguration != null) {
                    termsAndConditions = remoteConfiguration.getTermsAndConditions();
                } else {
                    termsAndConditions = null;
                }
                TermsAndConditions termsAndConditions3 = termsAndConditions;
                this.o = 3;
                objA = dVar2.a(uuid2, list8, list9, list7, termsAndConditions3, this);
                if (objA == coroutine_suspended) {
                    return objA;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Conversation> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: xi0.g$j, reason: case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository", f = "ConversationRepository.kt", i = {}, l = {185}, m = "save", n = {}, s = {}, v = 1)
    static final class C0103j extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        C0103j(Continuation<? super C0103j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return g.this.p(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/util/UUID;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/UUID;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.ConversationRepository$save$6", f = "ConversationRepository.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super UUID>, Object> {
        int o;
        final /* synthetic */ Conversation q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Conversation conversation, Continuation<? super k> continuation) {
            super(2, continuation);
            this.q = conversation;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new k(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            zi0.d dVar = g.this.conversationStore;
            Conversation conversation = this.q;
            this.o = 1;
            Object objI = dVar.i(conversation, this);
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        }

        public final Object invoke(p0 p0Var, Continuation<? super UUID> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ g(e eVar, zi0.d dVar, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, dVar, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(RemoteConfiguration remoteConfiguration, Continuation<? super List<? extends PreChatField>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.q = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objG = cVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objG);
            PreChatConfiguration preChatConfiguration = (PreChatConfiguration) CollectionsKt.firstOrNull(remoteConfiguration.getForms());
            if (preChatConfiguration == null) {
                return CollectionsKt.emptyList();
            }
            List<PreChatField> formFields = preChatConfiguration.getFormFields();
            List<PreChatField> hiddenFormFields = preChatConfiguration.getHiddenFormFields();
            cVar.q = 1;
            objG = g(formFields, hiddenFormFields, cVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objG) {
            if (((PreChatField) obj).getUserInput().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[PHI: r5 r6
  0x0064: PHI (r5v3 java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>) = 
  (r5v0 java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>)
  (r5v4 java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>)
 binds: [B:18:0x004b, B:25:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0064: PHI (r6v1 java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>) = 
  (r6v0 java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>)
  (r6v2 java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>)
 binds: [B:18:0x004b, B:25:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(List<? extends PreChatField> list, List<? extends PreChatField> list2, Continuation<? super List<? extends PreChatField>> continuation) {
        b bVar;
        List<? extends PreChatField> list3;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.s = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objA = bVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.s;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            list3 = null;
            if ((!list2.isEmpty() ? list2 : null) == null) {
                list3 = list2;
            } else {
                ti0.i iVar = this.preChatValuesProvider;
                if (iVar != null) {
                    bVar.o = list;
                    bVar.p = list2;
                    bVar.s = 1;
                    objA = iVar.a(list2, bVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (list3 == null) {
                    list3 = list2;
                }
            }
            return CollectionsKt.plus(list, list3);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list2 = (List) bVar.p;
        list = (List) bVar.o;
        ResultKt.throwOnFailure(objA);
        list3 = (List) objA;
        if (list3 == null) {
            list3 = list2;
        }
        return CollectionsKt.plus(list, list3);
    }

    public static /* synthetic */ Object i(g gVar, UUID uuid, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return gVar.h(uuid, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result j(List list) {
        Intrinsics.checkNotNullParameter(list, "data");
        Conversation conversation = (Conversation) CollectionsKt.firstOrNull(list);
        return conversation != null ? new Result.Success(conversation) : Result.Empty.INSTANCE;
    }

    public static /* synthetic */ po0.i l(g gVar, UUID uuid, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return gVar.k(uuid, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object r(g gVar, UUID uuid, List list, List list2, List list3, List list4, RemoteConfiguration remoteConfiguration, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        List list5 = list;
        if ((i2 & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        List list6 = list2;
        if ((i2 & 8) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        List list7 = list3;
        if ((i2 & 16) != 0) {
            list4 = CollectionsKt.emptyList();
        }
        List list8 = list4;
        if ((i2 & 32) != 0) {
            remoteConfiguration = null;
        }
        return gVar.q(uuid, list5, list6, list7, list8, remoteConfiguration, continuation);
    }

    public static /* synthetic */ Object u(g gVar, UUID uuid, long j2, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = new Date().getTime();
        }
        return gVar.t(uuid, j2, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object h(@NotNull UUID uuid, boolean z, @NotNull Continuation<? super Result<? extends Conversation>> continuation) throws Throwable {
        d dVar;
        UUID uuid2;
        a aVar;
        boolean z2;
        Throwable th;
        a aVar2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.t = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objM = dVar2.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar2.t;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objM);
                a aVar3 = this.mutex;
                dVar2.o = uuid;
                dVar2.p = aVar3;
                dVar2.q = z;
                dVar2.t = 1;
                if (aVar3.q((Object) null, dVar2) != coroutine_suspended) {
                    uuid2 = uuid;
                    aVar = aVar3;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (a) dVar2.o;
                try {
                    ResultKt.throwOnFailure(objM);
                    Result map = com.salesforce.android.smi.common.api.ResultKt.map((Result) objM, new Function1() { // from class: xi0.f
                        public final Object invoke(Object obj) {
                            return g.j((List) obj);
                        }
                    });
                    aVar2.E((Object) null);
                    return map;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.E((Object) null);
                    throw th;
                }
            }
            z = dVar2.q;
            aVar = (a) dVar2.p;
            UUID uuid3 = (UUID) dVar2.o;
            ResultKt.throwOnFailure(objM);
            uuid2 = uuid3;
            dVar2.o = aVar;
            dVar2.p = null;
            dVar2.t = 2;
            objM = m(1, null, uuid2, z2, dVar2);
            if (objM != coroutine_suspended) {
                aVar2 = aVar;
                Result map2 = com.salesforce.android.smi.common.api.ResultKt.map((Result) objM, new Function1() { // from class: xi0.f
                    public final Object invoke(Object obj) {
                        return g.j((List) obj);
                    }
                });
                aVar2.E((Object) null);
                return map2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            a aVar4 = aVar;
            th = th3;
            aVar2 = aVar4;
            aVar2.E((Object) null);
            throw th;
        }
        z2 = z;
    }

    @NotNull
    public final po0.i<Result<Conversation>> k(@NotNull UUID conversationId, boolean forceRefresh) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return po0.k.h(po0.k.K(new j(conversationId, forceRefresh, null)), new C0102f(null));
    }

    @Nullable
    public final Object m(int i2, @Nullable Long l, @Nullable UUID uuid, boolean z, @NotNull Continuation<? super Result<? extends List<? extends Conversation>>> continuation) {
        return new C0066g(z, this, i2, uuid, l, this.ioDispatcher).i(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object n(int i2, boolean z, @Nullable Long l, @NotNull Continuation<? super Result<? extends List<? extends Conversation>>> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i3 = hVar.q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hVar.q = i3 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        h hVar2 = hVar;
        Object objL = hVar2.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = hVar2.q;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objL);
                zi0.d dVar = this.conversationStore;
                hVar2.q = 1;
                objL = dVar.l(i2, null, l, z, hVar2);
                if (objL == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objL);
            }
            return new Result.Success(objL);
        } catch (Exception e) {
            return new Result.Error(e);
        }
    }

    @Nullable
    public final Object o(@NotNull Conversation conversation, @NotNull Continuation<? super UUID> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new k(conversation, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object p(@NotNull List<? extends Conversation> list, @NotNull Continuation<? super Unit> continuation) {
        C0103j c0103j;
        Iterator it;
        if (continuation instanceof C0103j) {
            c0103j = (C0103j) continuation;
            int i2 = c0103j.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0103j.r = i2 - Integer.MIN_VALUE;
            } else {
                c0103j = new C0103j(continuation);
            }
        } else {
            c0103j = new C0103j(continuation);
        }
        Object obj = c0103j.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0103j.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            it = list.iterator();
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c0103j.o;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            Conversation conversation = (Conversation) it.next();
            c0103j.o = it;
            c0103j.r = 1;
            if (o(conversation, c0103j) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object q(@NotNull UUID uuid, @NotNull List<? extends Modality> list, @NotNull List<CoreParticipant> list2, @NotNull List<? extends PreChatField> list3, @NotNull List<? extends PreChatField> list4, @Nullable RemoteConfiguration remoteConfiguration, @NotNull Continuation<? super Conversation> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new i(remoteConfiguration, this, list3, list4, uuid, list, list2, null), continuation);
    }

    public final void s(@Nullable ti0.i iVar) {
        this.preChatValuesProvider = iVar;
    }

    @Nullable
    public final Object t(@NotNull UUID uuid, long j2, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation) {
        return this.conversationStore.g(uuid, j2, function1, continuation);
    }

    @Nullable
    public final Object v(@NotNull UUID uuid, @NotNull String str, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation) {
        return this.conversationStore.f(uuid, str, function1, continuation);
    }

    @Nullable
    public final Object w(@NotNull UUID uuid, @NotNull String str, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation) {
        return this.conversationStore.b(uuid, str, function1, continuation);
    }

    private g(e eVar, zi0.d dVar, l0 l0Var) {
        this.restService = eVar;
        this.conversationStore = dVar;
        this.ioDispatcher = l0Var;
        this.mutex = wo0.g.b(false, 1, (Object) null);
    }
}
