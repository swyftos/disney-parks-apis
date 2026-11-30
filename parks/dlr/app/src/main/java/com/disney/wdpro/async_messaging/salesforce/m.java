package com.disney.wdpro.async_messaging.salesforce;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.core.CoreConfiguration;
import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import com.salesforce.android.smi.network.api.auth.UserVerificationProvider;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversation.ConversationStatus;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AgentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AllowedFileTypes;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.ConversationOptionsConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.TranscriptConfiguration;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001SB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00152\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u001cH\u0086@¢\u0006\u0004\b\u001f\u0010\fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b#\u0010\fJ\u0015\u0010&\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0018\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020(H\u0086@¢\u0006\u0004\b*\u0010+J\u001a\u0010,\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b,\u0010\u0012J\u001f\u0010.\u001a\u0004\u0018\u00010\u00102\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0000¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\"\u00102\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010D\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010%\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010NR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006T"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/m;", "", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/async_messaging/auth/d;", "jwt", "Lil/b;", "environment", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/async_messaging/auth/d;Lil/b;)V", "Ljava/util/UUID;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lah0/f;", "coreClient", "", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "f", "(Lah0/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "count", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "o", "(Lah0/f;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "phase", "Lcom/salesforce/android/smi/common/api/Result;", UXProxyConstants.Telemetry.RESULT_KEY, "", "n", "(Ljava/lang/String;Lcom/salesforce/android/smi/common/api/Result;)V", "l", "Lah0/d;", "d", "()Lah0/d;", "u", "Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;", "hiddenPreChat", "p", "(Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;)V", "", "clearStorage", "q", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "conversations", "h", "(Ljava/util/List;)Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "Landroid/content/Context;", "Lcom/disney/wdpro/async_messaging/auth/d;", "isSdkInitialized", "Z", "m", "()Z", "setSdkInitialized", "(Z)V", "Lcom/salesforce/android/smi/ui/a;", "uiClient", "Lcom/salesforce/android/smi/ui/a;", "k", "()Lcom/salesforce/android/smi/ui/a;", "t", "(Lcom/salesforce/android/smi/ui/a;)V", "Lah0/f;", "j", "()Lah0/f;", "s", "(Lah0/f;)V", IdentityBridge.CONVERSATION_ID, "Ljava/util/UUID;", "i", "()Ljava/util/UUID;", "r", "(Ljava/util/UUID;)V", "Lah0/c;", "configuration", "Lah0/c;", "Lah0/i;", "Lah0/i;", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "userVerification", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "Companion", "a", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSalesForceMessaging.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SalesForceMessaging.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceMessaging\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,240:1\n1878#2,3:241\n295#2,2:244\n295#2,2:246\n*S KotlinDebug\n*F\n+ 1 SalesForceMessaging.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceMessaging\n*L\n202#1:241,3\n209#1:244,2\n220#1:246,2\n*E\n"})
public final class m {
    private static final int CONVERSATIONS_REFRESH_LIMIT = 10;

    @NotNull
    private final ah0.c configuration;

    @NotNull
    private final Context context;
    public UUID conversationId;
    public ah0.f coreClient;
    private ah0.i hiddenPreChat;
    private boolean isSdkInitialized;

    @NotNull
    private final com.disney.wdpro.async_messaging.auth.d jwt;
    public com.salesforce.android.smi.ui.a uiClient;

    @NotNull
    private final UserVerificationProvider userVerification;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceMessaging", f = "SalesForceMessaging.kt", i = {0}, l = {RecyclerViewConstants.UNAVAILABLE_SECTION}, m = "fetchConversationId", n = {"coreClient"}, s = {"L$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return m.this.e(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceMessaging", f = "SalesForceMessaging.kt", i = {0, 1, 1, 1, 2, 3}, l = {147, 154, 160, 171}, m = "fetchConversationsForSelection", n = {"coreClient", "coreClient", "refreshResult", "count", "coreClient", "coreClient"}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return m.this.f(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceMessaging", f = "SalesForceMessaging.kt", i = {0}, l = {137}, m = "fetchLastConversation", n = {"coreClient"}, s = {"L$0"}, v = 1)
    static final class d extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return m.this.g(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceMessaging", f = "SalesForceMessaging.kt", i = {}, l = {60}, m = "initialize", n = {}, s = {}, v = 1)
    static final class e extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return m.this.l(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceMessaging", f = "SalesForceMessaging.kt", i = {0, 0, 0}, l = {188}, m = "querySortedConversations", n = {"coreClient", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "count"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class f extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return m.this.o(null, 0, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceMessaging", f = "SalesForceMessaging.kt", i = {0}, l = {113}, m = "reset", n = {"clearStorage"}, s = {"Z$0"}, v = 1)
    static final class g extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return m.this.q(false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceMessaging", f = "SalesForceMessaging.kt", i = {}, l = {93}, m = "unreadMessageCountForCurrentConversation", n = {}, s = {}, v = 1)
    static final class h extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return m.this.u(this);
        }
    }

    public m(@NotNull Context context, @NotNull com.disney.wdpro.async_messaging.auth.d dVar, @NotNull il.b bVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(dVar, "jwt");
        Intrinsics.checkNotNullParameter(bVar, "environment");
        this.context = context;
        this.jwt = dVar;
        this.configuration = new CoreConfiguration(bVar.getSalesforceUrl(), bVar.getOrganizationId(), bVar.getDeveloperName(), true, MapsKt.mapOf(new Pair[]{TuplesKt.to("en-CA", "en"), TuplesKt.to("fr-Fr", "fr"), TuplesKt.to("fr-CH", "fr"), TuplesKt.to("default", "en")}), (MultimediaCoreExtension) null, (ah0.b) null, (ah0.a) null, 224, (DefaultConstructorMarker) null);
        this.userVerification = new com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.c(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Continuation<? super UUID> continuation) {
        b bVar;
        UUID identifier;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objG = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            ah0.f fVarB = ah0.f.a.c().b(this.context, this.configuration);
            if (this.configuration.isUserVerificationRequired()) {
                fVarB.e(this.userVerification);
            }
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(fVarB);
            bVar.label = 1;
            objG = g(fVarB, bVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        Conversation conversation = (Conversation) objG;
        if (conversation != null && (identifier = conversation.getIdentifier()) != null) {
            return identifier;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "run(...)");
        return uuidRandomUUID;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f1, code lost:
    
        if (r14 == r0) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ah0.f fVar, Continuation<? super List<? extends Conversation>> continuation) {
        c cVar;
        ah0.f fVar2;
        Result.Success success;
        Result.Success success2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object objC = cVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            cVar2.L$0 = fVar;
            cVar2.label = 1;
            objC = fVar.c(10, (Conversation) null, (UUID) null, true, cVar2);
            if (objC != coroutine_suspended) {
                fVar2 = fVar;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            fVar2 = (ah0.f) cVar2.L$0;
            ResultKt.throwOnFailure(objC);
        } else {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objC);
                return objC;
            }
            if (i2 == 3) {
                fVar2 = (ah0.f) cVar2.L$0;
                ResultKt.throwOnFailure(objC);
                ah0.f fVar3 = fVar2;
                success = (Result) objC;
                if (success instanceof Result.Success) {
                    success2 = success;
                    ((List) success2.getData()).size();
                    if (!((Collection) success2.getData()).isEmpty()) {
                        return success2.getData();
                    }
                } else {
                    n("cache-only", success);
                }
                cVar2.L$0 = SpillingKt.nullOutSpilledVariable(fVar3);
                cVar2.label = 4;
                objC = fVar3.c(1, (Conversation) null, (UUID) null, false, cVar2);
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objC);
            }
        }
        Result.Success success3 = (Result) objC;
        if (!(success3 instanceof Result.Success)) {
            n("legacy", success3);
            return null;
        }
        Result.Success success4 = success3;
        ((List) success4.getData()).size();
        return success4.getData();
        Result.Success success5 = (Result) objC;
        if (success5 instanceof Result.Success) {
            int size = ((List) success5.getData()).size();
            if (size == 0) {
                return CollectionsKt.emptyList();
            }
            cVar2.L$0 = SpillingKt.nullOutSpilledVariable(fVar2);
            cVar2.L$1 = SpillingKt.nullOutSpilledVariable(success5);
            cVar2.I$0 = size;
            cVar2.label = 2;
            Object objO = o(fVar2, size, "refresh", cVar2);
            if (objO != coroutine_suspended) {
                return objO;
            }
        } else {
            n("refresh", success5);
            cVar2.L$0 = fVar2;
            cVar2.label = 3;
            objC = fVar2.f(10, true, (Conversation) null, cVar2);
            if (objC != coroutine_suspended) {
                ah0.f fVar4 = fVar2;
                success = (Result) objC;
                if (success instanceof Result.Success) {
                    success2 = success;
                    ((List) success2.getData()).size();
                    if (!((Collection) success2.getData()).isEmpty()) {
                        return success2.getData();
                    }
                } else {
                    n("cache-only", success);
                }
                cVar2.L$0 = SpillingKt.nullOutSpilledVariable(fVar4);
                cVar2.label = 4;
                objC = fVar4.c(1, (Conversation) null, (UUID) null, false, cVar2);
            }
        }
        return coroutine_suspended;
    }

    private final void n(String phase, Result<?> result) {
        Reflection.getOrCreateKotlinClass(result.getClass()).getSimpleName();
        result.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(ah0.f fVar, int i, String str, Continuation<? super List<? extends Conversation>> continuation) {
        f fVar2;
        if (continuation instanceof f) {
            fVar2 = (f) continuation;
            int i2 = fVar2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar2.label = i2 - Integer.MIN_VALUE;
            } else {
                fVar2 = new f(continuation);
            }
        } else {
            fVar2 = new f(continuation);
        }
        Object objF = fVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar2.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objF);
            fVar2.L$0 = SpillingKt.nullOutSpilledVariable(fVar);
            fVar2.L$1 = str;
            fVar2.I$0 = i;
            fVar2.label = 1;
            objF = fVar.f(i, true, (Conversation) null, fVar2);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) fVar2.L$1;
            ResultKt.throwOnFailure(objF);
        }
        Result.Success success = (Result) objF;
        if (success instanceof Result.Success) {
            return success.getData();
        }
        n("sorted (" + str + ")", success);
        return null;
    }

    @NotNull
    public final ah0.d d() {
        return j().h(i());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object g(@NotNull ah0.f fVar, @NotNull Continuation<? super Conversation> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.label = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objF = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            dVar.L$0 = SpillingKt.nullOutSpilledVariable(fVar);
            dVar.label = 1;
            objF = f(fVar, dVar);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        List<? extends Conversation> list = (List) objF;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return h(list);
    }

    @Nullable
    public final Conversation h(@NotNull List<? extends Conversation> conversations) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        List<? extends Conversation> list = conversations;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Conversation conversation = (Conversation) obj;
            UUID identifier = conversation.getIdentifier();
            ConversationStatus status = conversation.getStatus();
            Objects.toString(identifier);
            Objects.toString(status);
            i = i2;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Conversation) next).getStatus() != ConversationStatus.Open);
        Conversation conversation2 = (Conversation) next;
        if (conversation2 != null) {
            Objects.toString(conversation2.getIdentifier());
            return conversation2;
        }
        Iterator<T> it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((Conversation) next2).getStatus() == ConversationStatus.Closed);
        Conversation conversation3 = (Conversation) next2;
        if (conversation3 == null) {
            if (!conversations.isEmpty()) {
                conversations.size();
            }
            return null;
        }
        UUID identifier2 = conversation3.getIdentifier();
        ConversationStatus status2 = conversation3.getStatus();
        Objects.toString(identifier2);
        Objects.toString(status2);
        return conversation3;
    }

    @NotNull
    public final UUID i() {
        UUID uuid = this.conversationId;
        if (uuid != null) {
            return uuid;
        }
        Intrinsics.throwUninitializedPropertyAccessException(IdentityBridge.CONVERSATION_ID);
        return null;
    }

    @NotNull
    public final ah0.f j() {
        ah0.f fVar = this.coreClient;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coreClient");
        return null;
    }

    @NotNull
    public final com.salesforce.android.smi.ui.a k() {
        com.salesforce.android.smi.ui.a aVar = this.uiClient;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiClient");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object l(@NotNull Continuation<? super Unit> continuation) {
        e eVar;
        m mVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.label = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objE = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            ah0.f.a aVar = ah0.f.a;
            Level level = Level.WARNING;
            Intrinsics.checkNotNullExpressionValue(level, "WARNING");
            ah0.e.a.a(aVar, level, (ah0.h) null, 2, (Object) null);
            if (!this.isSdkInitialized) {
                eVar.L$0 = this;
                eVar.label = 1;
                objE = e(eVar);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mVar = this;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mVar = (m) eVar.L$0;
        ResultKt.throwOnFailure(objE);
        mVar.r((UUID) objE);
        Objects.toString(i());
        t(com.salesforce.android.smi.ui.a.a.a().d(new ui0.j(this.configuration, i(), false, (ui0.k) null, new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 6, (DefaultConstructorMarker) null), new TranscriptConfiguration(false), (AgentConfiguration) null, new ConversationOptionsConfiguration(true), 76, (DefaultConstructorMarker) null)));
        com.salesforce.android.smi.ui.a aVarK = k();
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ah0.f fVarD = aVarK.d(applicationContext);
        if (k().getConfiguration().isUserVerificationRequired()) {
            fVarD.e(this.userVerification);
        }
        s(fVarD);
        this.isSdkInitialized = true;
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsSdkInitialized() {
        return this.isSdkInitialized;
    }

    public final void p(@NotNull com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a hiddenPreChat) {
        Intrinsics.checkNotNullParameter(hiddenPreChat, "hiddenPreChat");
        this.hiddenPreChat = hiddenPreChat;
        j().i(hiddenPreChat);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object q(boolean z, @NotNull Continuation<? super Unit> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i = gVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar.label = i - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object obj = gVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                ah0.f.a aVar = ah0.f.a;
                Context context = this.context;
                gVar.Z$0 = z;
                gVar.label = 1;
                if (aVar.b(context, true, gVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.isSdkInitialized = false;
        return Unit.INSTANCE;
    }

    public final void r(@NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<set-?>");
        this.conversationId = uuid;
    }

    public final void s(@NotNull ah0.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.coreClient = fVar;
    }

    public final void t(@NotNull com.salesforce.android.smi.ui.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.uiClient = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object u(@NotNull Continuation<? super Integer> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i = hVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                hVar.label = i - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objB = hVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = hVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            if (!this.isSdkInitialized) {
                return Boxing.boxInt(0);
            }
            zm0.i iVarA = d().a();
            hVar.label = 1;
            objB = zm0.k.B(iVarA, hVar);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        Result.Success success = (Result) objB;
        return Boxing.boxInt(success instanceof Result.Success ? ((Conversation) success.getData()).getUnreadMessageCount() : 0);
    }
}
