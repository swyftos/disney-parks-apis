package com.salesforce.android.smi.ui.internal.screens.chatfeed;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversation.ConversationStatus;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import com.salesforce.android.smi.ui.navigation.SMIDestination;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.jetbrains.annotations.NotNull;
import rk0.ChatFeedPagingState;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001d!B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u009e\u0001\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\u0016\u0010\n\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\bj\u0002`\t0\u00070\u00062\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00062\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000621\u0010\u001a\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y;", "", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "Lpo0/i;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "remoteConfigFlow", "", "fallbackMessageFlow", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "conversationFlow", "Lnl0/i$a;", "preChatSubmissionStatusFlow", "Lrk0/b;", "pagingStateFlow", "Lkotlin/Function2;", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "Lkotlin/ParameterName;", "name", "currentState", "Lkotlin/coroutines/Continuation;", "", "stateAction", "c", "(Lpo0/i;Lpo0/i;Lpo0/i;Lpo0/i;Lpo0/i;Lkotlin/jvm/functions/Function2;)Lpo0/i;", "a", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "b", "Ljava/util/logging/Logger;", "logger", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedStateManager.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedStateManager\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,150:1\n49#2:151\n51#2:155\n46#3:152\n51#3:154\n105#4:153\n*S KotlinDebug\n*F\n+ 1 ChatFeedStateManager.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedStateManager\n*L\n138#1:151\n138#1:155\n138#1:152\n138#1:154\n138#1:153\n*E\n"})
public final class y {
    public static final int d = 8;
    private static final String e = y.class.getName();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Logger logger;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "", "Lcom/salesforce/android/smi/ui/navigation/SMIDestination;", "destination", "<init>", "(Ljava/lang/String;ILcom/salesforce/android/smi/ui/navigation/SMIDestination;)V", "Lcom/salesforce/android/smi/ui/navigation/SMIDestination;", "getDestination", "()Lcom/salesforce/android/smi/ui/navigation/SMIDestination;", "Loading", "FallbackMessage", "PreChat", "PreChatSubmitted", "MidSessionPreChatRequired", "MidSessionPreChatSubmitted", "ChatFeed", "Closed", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum a {
        Loading(null, 1, null),
        FallbackMessage(null, 1, null),
        PreChat(new SMIDestination.PreChat((p001vl0.a) null, 1, (DefaultConstructorMarker) null)),
        PreChatSubmitted(null, 1, null),
        MidSessionPreChatRequired(null, 1, null),
        MidSessionPreChatSubmitted(null, 1, null),
        ChatFeed(null, 1, null),
        Closed(null, 1, null);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final SMIDestination destination;

        a(SMIDestination sMIDestination) {
            this.destination = sMIDestination;
        }

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final SMIDestination getDestination() {
            return this.destination;
        }

        /* synthetic */ a(SMIDestination sMIDestination, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new SMIDestination.ChatFeed(null) : sMIDestination);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class c implements po0.i<a> {
        final /* synthetic */ po0.i a;
        final /* synthetic */ y b;
        final /* synthetic */ Function2 c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatFeedStateManager.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedStateManager\n*L\n1#1,49:1\n50#2:50\n139#3,5:51\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;
            final /* synthetic */ y b;
            final /* synthetic */ Function2 c;

            /* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.y$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedStateManager$chatFeedStateFlow$$inlined$map$1$2", f = "ChatFeedStateManager.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0001a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0001a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar, y yVar, Function2 function2) {
                this.a = jVar;
                this.b = yVar;
                this.c = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0001a c0001a;
                if (continuation instanceof C0001a) {
                    c0001a = (C0001a) continuation;
                    int i = c0001a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0001a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0001a = new C0001a(continuation);
                    }
                } else {
                    c0001a = new C0001a(continuation);
                }
                Object obj2 = c0001a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0001a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    a aVar = (a) obj;
                    kotlinx.coroutines.i.d(q0.a(this.b.ioDispatcher), (CoroutineContext) null, (r0) null, this.b.new e(aVar, this.c, null), 3, (Object) null);
                    c0001a.p = 1;
                    if (jVar.emit(aVar, c0001a) == coroutine_suspended) {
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

        public c(po0.i iVar, y yVar, Function2 function2) {
            this.a = iVar;
            this.b = yVar;
            this.c = function2;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b, this.c), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\r\u001a\u00020\f2\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\n¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "configResult", "", "fallbackMessage", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "conversationResult", "Lnl0/i$a;", "preChatSubmissionStatus", "Lrk0/b;", "pagingState", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "<anonymous>", "(Lcom/salesforce/android/smi/common/api/Result;Ljava/lang/String;Lcom/salesforce/android/smi/common/api/Result;Lnl0/i$a;Lrk0/b;)Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedStateManager$chatFeedStateFlow$1", f = "ChatFeedStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nChatFeedStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedStateManager.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedStateManager$chatFeedStateFlow$1\n+ 2 GeneralUtilsExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/GeneralUtilsExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n28#2,4:151\n32#2:156\n28#2,4:157\n32#2:162\n1#3:155\n1#3:161\n*S KotlinDebug\n*F\n+ 1 ChatFeedStateManager.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedStateManager$chatFeedStateFlow$1\n*L\n55#1:151,4\n55#1:156\n56#1:157,4\n56#1:162\n55#1:155\n56#1:161\n*E\n"})
    static final class d extends SuspendLambda implements Function6<Result<? extends RemoteConfiguration>, String, Result<? extends Conversation>, nl0.i.a, ChatFeedPagingState, Continuation<? super a>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;
        /* synthetic */ Object r;
        /* synthetic */ Object s;
        /* synthetic */ Object t;

        d(Continuation<? super d> continuation) {
            super(6, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Result<RemoteConfiguration> result, String str, Result<? extends Conversation> result2, nl0.i.a aVar, ChatFeedPagingState chatFeedPagingState, Continuation<? super a> continuation) {
            d dVar = y.this.new d(continuation);
            dVar.p = result;
            dVar.q = str;
            dVar.r = result2;
            dVar.s = aVar;
            dVar.t = chatFeedPagingState;
            return dVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0063  */
        /* JADX WARN: Code duplicated, block: B:58:0x019b  */
        /* JADX WARN: Code duplicated, block: B:64:0x01be  */
        /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:69:0x01d4  */
        public final Object invokeSuspend(Object obj) {
            String str;
            ChatFeedPagingState chatFeedPagingState;
            a aVar;
            Conversation conversation;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Result.Success success = (Result) this.p;
            String str2 = (String) this.q;
            Result.Success success2 = (Result) this.r;
            nl0.i.a aVar2 = (nl0.i.a) this.s;
            ChatFeedPagingState chatFeedPagingState2 = (ChatFeedPagingState) this.t;
            Logger logger = y.this.logger;
            Intrinsics.checkNotNullExpressionValue(logger, "access$getLogger$p(...)");
            Level level = Level.INFO;
            String simpleName = success.getClass().getSimpleName();
            String simpleName2 = RemoteConfiguration.class.getSimpleName();
            boolean z = success instanceof Result.Error;
            Result.Error error = z ? (Result.Error) success : null;
            String str3 = "";
            if (error != null) {
                str = ": " + error.getException().getMessage();
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            logger.log(level, simpleName + "<" + simpleName2 + ">" + str);
            Logger logger2 = y.this.logger;
            Intrinsics.checkNotNullExpressionValue(logger2, "access$getLogger$p(...)");
            String simpleName3 = success2.getClass().getSimpleName();
            String simpleName4 = Conversation.class.getSimpleName();
            Result.Error error2 = success2 instanceof Result.Error ? (Result.Error) success2 : null;
            if (error2 != null) {
                chatFeedPagingState = chatFeedPagingState2;
                String str4 = ": " + error2.getException().getMessage();
                if (str4 != null) {
                    str3 = str4;
                }
            } else {
                chatFeedPagingState = chatFeedPagingState2;
            }
            logger2.log(level, simpleName3 + "<" + simpleName4 + ">" + str3);
            if (success instanceof Result.Loading) {
                y.this.logger.log(level, "Remote Configuration loading");
                aVar = a.Loading;
            } else if (success2 instanceof Result.Loading) {
                y.this.logger.log(level, "Display loading screen while we attempt to fetch the conversation");
                aVar = a.Loading;
            } else if (str2 != null) {
                y.this.logger.log(level, "FallbackMessage is enabled " + str2);
                aVar = a.FallbackMessage;
            } else if ((success instanceof Result.Empty) || z) {
                y.this.logger.log(level, "Remote Configuration missing or failed");
                aVar = a.ChatFeed;
            } else {
                boolean z2 = success2 instanceof Result.Success;
                Result.Success success3 = z2 ? success2 : null;
                if (((success3 == null || (conversation = (Conversation) success3.getData()) == null) ? null : conversation.getStatus()) == ConversationStatus.Closed) {
                    y.this.logger.log(level, "Conversation closed. Proceed to the chat feed and disable the input.");
                    aVar = a.Closed;
                } else if (z2) {
                    y.this.logger.log(level, "Conversation exists. Proceed to the chat feed");
                    aVar = a.ChatFeed;
                } else {
                    nl0.i.a aVar3 = nl0.i.a.Unsubmitted;
                    if (aVar2 == aVar3 && (success instanceof Result.Success)) {
                        Result.Success success4 = success;
                        if (l2.z.d((RemoteConfiguration) success4.getData()) || l2.z.f((RemoteConfiguration) success4.getData())) {
                            y.this.logger.log(level, "Conversation missing and remote configuration should load pre-chat.");
                            aVar = a.PreChat;
                        } else if (aVar2 != aVar3) {
                            if (aVar2 == nl0.i.a.Submitted) {
                                y.this.logger.log(level, "Otherwise, open chat feed");
                                aVar = a.ChatFeed;
                            } else {
                                y.this.logger.log(level, "Otherwise, open chat feed");
                                aVar = a.ChatFeed;
                            }
                        } else if (aVar2 == nl0.i.a.Submitted) {
                            y.this.logger.log(level, "Otherwise, open chat feed");
                            aVar = a.ChatFeed;
                        } else {
                            y.this.logger.log(level, "Otherwise, open chat feed");
                            aVar = a.ChatFeed;
                        }
                    } else if (aVar2 != aVar3 && (success instanceof Result.Success) && l2.z.b((RemoteConfiguration) success.getData())) {
                        y.this.logger.log(level, "Only Hidden pre-chat is enabled.");
                        aVar = a.PreChatSubmitted;
                    } else if (aVar2 == nl0.i.a.Submitted || !(success instanceof Result.Success)) {
                        y.this.logger.log(level, "Otherwise, open chat feed");
                        aVar = a.ChatFeed;
                    } else {
                        y.this.logger.log(level, "Pre-Chat was submitted and no existing conversation found.");
                        aVar = a.PreChatSubmitted;
                    }
                }
            }
            y yVar = y.this;
            yVar.logger.log(level, "Post computeState " + aVar);
            a aVar4 = a.ChatFeed;
            if (aVar == aVar4 && Intrinsics.areEqual(chatFeedPagingState.getRefreshState(), d9.u.b.b)) {
                yVar.logger.log(level, "Launching ChatFeed. Paging refresh state loading");
                return a.Loading;
            }
            if (aVar == aVar4 && chatFeedPagingState.e() && aVar2 == nl0.i.a.Submitted) {
                yVar.logger.log(level, "Mid-session pre-chat submitted");
                return a.MidSessionPreChatSubmitted;
            }
            if (aVar != aVar4 || !chatFeedPagingState.e() || aVar2 != nl0.i.a.Unsubmitted) {
                return aVar;
            }
            yVar.logger.log(level, "Mid-session pre-chat required");
            return a.MidSessionPreChatRequired;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.ChatFeedStateManager$chatFeedStateFlow$2$1", f = "ChatFeedStateManager.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ a q;
        final /* synthetic */ Function2<a, Continuation<? super Unit>, Object> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(a aVar, Function2<? super a, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.q = aVar;
            this.r = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y.this.new e(this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                y.this.logger.log(Level.INFO, "Launch state action: " + this.q);
                Function2<a, Continuation<? super Unit>, Object> function2 = this.r;
                a aVar = this.q;
                this.o = 1;
                if (function2.invoke(aVar, this) == coroutine_suspended) {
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

    /* JADX WARN: Illegal instructions before constructor call */
    public y() {
        l0 l0Var = null;
        this(l0Var, 1, l0Var);
    }

    @NotNull
    public final po0.i<a> c(@NotNull po0.i<? extends Result<RemoteConfiguration>> remoteConfigFlow, @NotNull po0.i<String> fallbackMessageFlow, @NotNull po0.i<? extends Result<? extends Conversation>> conversationFlow, @NotNull po0.i<? extends nl0.i.a> preChatSubmissionStatusFlow, @NotNull po0.i<ChatFeedPagingState> pagingStateFlow, @NotNull Function2<? super a, ? super Continuation<? super Unit>, ? extends Object> stateAction) {
        Intrinsics.checkNotNullParameter(remoteConfigFlow, "remoteConfigFlow");
        Intrinsics.checkNotNullParameter(fallbackMessageFlow, "fallbackMessageFlow");
        Intrinsics.checkNotNullParameter(conversationFlow, "conversationFlow");
        Intrinsics.checkNotNullParameter(preChatSubmissionStatusFlow, "preChatSubmissionStatusFlow");
        Intrinsics.checkNotNullParameter(pagingStateFlow, "pagingStateFlow");
        Intrinsics.checkNotNullParameter(stateAction, "stateAction");
        return new c(po0.k.t(po0.k.o(remoteConfigFlow, fallbackMessageFlow, conversationFlow, preChatSubmissionStatusFlow, pagingStateFlow, new d(null))), this, stateAction);
    }

    public y(@NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.ioDispatcher = l0Var;
        this.logger = Logger.getLogger(e);
    }

    public /* synthetic */ y(l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? g1.b() : l0Var);
    }
}
