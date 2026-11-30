package wi0;

import android.annotation.SuppressLint;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayloadExtKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001fBS\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0082@¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020#2\u0006\u0010\"\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J.\u0010/\u001a\u00020\u00192\u001c\u0010.\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0,\u0012\u0006\u0012\u0004\u0018\u00010-0+H\u0082@¢\u0006\u0004\b/\u00100J\u0018\u00102\u001a\u00020#2\u0006\u0010\"\u001a\u000201H\u0082@¢\u0006\u0004\b2\u00103J,\u00109\u001a\u00020#2\u0006\u00105\u001a\u0002042\b\b\u0002\u00106\u001a\u0002042\b\b\u0002\u00108\u001a\u000207H\u0082@¢\u0006\u0004\b9\u0010:J \u0010>\u001a\u00020#2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020#2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b@\u0010AJF\u0010H\u001a\u00020#2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020\u001e2\u001c\u0010G\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0,\u0012\u0006\u0012\u0004\u0018\u00010-0+H\u0082@¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010`\u001a\n ]*\u0004\u0018\u00010\\0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010b\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lwi0/b;", "Lyi0/a;", "Lek0/a$a;", "Lhk0/c;", "authorizationService", "Ljk0/e;", "conversationRestService", "Lxi0/g;", "conversationRepository", "Lxi0/d;", "conversationEntryRepository", "Lxi0/j;", "sessionContextRepository", "Lxi0/i;", "modalityConnectionRepository", "Llk0/b;", "serverSentEventsService", "Lcom/salesforce/android/smi/core/internal/a;", "coreEventFlow", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lhk0/c;Ljk0/e;Lxi0/g;Lxi0/d;Lxi0/j;Lxi0/i;Llk0/b;Lcom/salesforce/android/smi/core/internal/a;Lkotlinx/coroutines/l0;)V", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/f2;", "w", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;", "x", "()Lkotlinx/coroutines/f2;", "", "v", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lek0/a;", "serverSentEvent", "", "o", "(Lek0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "(Lek0/a$a;)V", "Lek0/a$c;", "s", "(Lek0/a$c;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "t", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lek0/a$b;", "q", "(Lek0/a$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "index", "cadence", "", "delay", "m", "(IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "eventId", "r", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "Ljava/util/UUID;", "conversationId", "", "isLocal", "id", "transactionBlock", "y", "(Ljava/util/UUID;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lhk0/c;", "d", "Ljk0/e;", "e", "Lxi0/g;", "f", "Lxi0/d;", "g", "Lxi0/j;", "h", "Lxi0/i;", "i", "Llk0/b;", "j", "Lcom/salesforce/android/smi/core/internal/a;", "k", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "l", "Ljava/util/logging/Logger;", "logger", "Lkotlinx/coroutines/p0;", "sseScope", "n", "Lkotlinx/coroutines/f2;", "sseJob", "a", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServerSentEventsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSentEventsManager.kt\ncom/salesforce/android/smi/core/internal/data/remote/ServerSentEventsManager\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,335:1\n375#2:336\n*S KotlinDebug\n*F\n+ 1 ServerSentEventsManager.kt\ncom/salesforce/android/smi/core/internal/data/remote/ServerSentEventsManager\n*L\n129#1:336\n*E\n"})
public final class b extends yi0.a<ek0.a.AbstractC0029a> {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String p;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final hk0.c authorizationService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final jk0.e conversationRestService;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.g conversationRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.d conversationEntryRepository;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.j sessionContextRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.i modalityConnectionRepository;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final p000lk0.b serverSentEventsService;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final com.salesforce.android.smi.core.internal.a coreEventFlow;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private p0 sseScope;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private f2 sseJob;

    /* JADX INFO: renamed from: wi0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lwi0/b$a;", "", "<init>", "()V", "Lti0/c;", "coreConfiguration", "Lhk0/c;", "authorizationService", "Ljk0/e;", "restService", "Lxi0/g;", "conversationRepository", "Lxi0/d;", "conversationEntryRepository", "Lxi0/j;", "sessionContextRepository", "Lxi0/i;", "modalityConnectionRepository", "Lcom/salesforce/android/smi/core/internal/a;", "coreEventFlow", "Llk0/b;", "serverSentEventsService", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lwi0/b;", "a", "(Lti0/c;Lhk0/c;Ljk0/e;Lxi0/g;Lxi0/d;Lxi0/j;Lxi0/i;Lcom/salesforce/android/smi/core/internal/a;Llk0/b;Lkotlinx/coroutines/l0;)Lwi0/b;", "", "STREAMING_BACKPRESSURE_DELAY_MS", "J", "", "STREAMING_BACKPRESSURE_CADENCE", "I", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ b b(Companion companion, ti0.c cVar, hk0.c cVar2, jk0.e eVar, p001xi0.g gVar, p001xi0.d dVar, p001xi0.j jVar, p001xi0.i iVar, com.salesforce.android.smi.core.internal.a aVar, p000lk0.b bVar, l0 l0Var, int i, Object obj) {
            p000lk0.b bVar2;
            if ((i & 256) != 0) {
                bVar2 = new p000lk0.b(cVar.getServiceAPI(), cVar.getOrganizationId(), cVar2, 0, 8, null);
            } else {
                bVar2 = bVar;
            }
            return companion.a(cVar, cVar2, eVar, gVar, dVar, jVar, iVar, aVar, bVar2, (i & 512) != 0 ? g1.b() : l0Var);
        }

        @NotNull
        public final b a(@NotNull ti0.c coreConfiguration, @NotNull hk0.c authorizationService, @NotNull jk0.e restService, @NotNull p001xi0.g conversationRepository, @NotNull p001xi0.d conversationEntryRepository, @NotNull p001xi0.j sessionContextRepository, @NotNull p001xi0.i modalityConnectionRepository, @NotNull com.salesforce.android.smi.core.internal.a coreEventFlow, @NotNull p000lk0.b serverSentEventsService, @NotNull l0 ioDispatcher) {
            Intrinsics.checkNotNullParameter(coreConfiguration, "coreConfiguration");
            Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
            Intrinsics.checkNotNullParameter(restService, "restService");
            Intrinsics.checkNotNullParameter(conversationRepository, "conversationRepository");
            Intrinsics.checkNotNullParameter(conversationEntryRepository, "conversationEntryRepository");
            Intrinsics.checkNotNullParameter(sessionContextRepository, "sessionContextRepository");
            Intrinsics.checkNotNullParameter(modalityConnectionRepository, "modalityConnectionRepository");
            Intrinsics.checkNotNullParameter(coreEventFlow, "coreEventFlow");
            Intrinsics.checkNotNullParameter(serverSentEventsService, "serverSentEventsService");
            Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
            return new b(authorizationService, restService, conversationRepository, conversationEntryRepository, sessionContextRepository, modalityConnectionRepository, serverSentEventsService, coreEventFlow, ioDispatcher, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: wi0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager", f = "ServerSentEventsManager.kt", i = {}, l = {85}, m = "collector", n = {}, s = {}, v = 1)
    static final class C0058b extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        C0058b(Continuation<? super C0058b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.o(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager", f = "ServerSentEventsManager.kt", i = {0, 0, 1, 2, 3, 7, OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE, OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED, OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY, OTResponseCode.MULTI_PROFILE_PROFILE_RENAME_FAILED, OTResponseCode.FETCH_API_FAILED}, l = {141, 144, 151, 156, 163, 170, 181, 192, 193, 200, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 214, 223, 228, 235, 236, 242, 244}, m = "conversationEntryEventHandler", n = {"serverSentEvent", "conversationEntry", "conversationEntry", "conversationEntry", "conversationEntry", "serverSentEvent", "serverSentEvent", "conversationEntry", "conversationEntry", "conversationEntry", "conversationEntry", "conversationEntry", "conversationEntry"}, s = {"L$0", "L$1", "L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$0", "L$0", "L$0", "L$0", "L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return b.this.q(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$conversationEntryEventHandler$2", f = "ServerSentEventsManager.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ConversationEntry q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ConversationEntry conversationEntry, Continuation<? super d> continuation) {
            super(1, continuation);
            this.q = conversationEntry;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return b.this.new d(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p001xi0.d dVar = b.this.conversationEntryRepository;
                ConversationEntry conversationEntry = this.q;
                Intrinsics.checkNotNull(conversationEntry, "null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry");
                this.o = 1;
                if (dVar.m((CoreConversationEntry) conversationEntry, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$conversationEntryEventHandler$3", f = "ServerSentEventsManager.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ek0.a.ConversationEntryEvent q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ek0.a.ConversationEntryEvent conversationEntryEvent, Continuation<? super e> continuation) {
            super(1, continuation);
            this.q = conversationEntryEvent;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return b.this.new e(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                hk0.c cVar = b.this.authorizationService;
                String eventId = this.q.getEventId();
                this.o = 1;
                if (cVar.E(eventId, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$conversationEntryEventHandler$4", f = "ServerSentEventsManager.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ek0.a.ConversationEntryEvent q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ek0.a.ConversationEntryEvent conversationEntryEvent, Continuation<? super f> continuation) {
            super(1, continuation);
            this.q = conversationEntryEvent;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return b.this.new f(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                hk0.c cVar = b.this.authorizationService;
                String eventId = this.q.getEventId();
                this.o = 1;
                if (cVar.E(eventId, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$conversationEntryEventHandler$5", f = "ServerSentEventsManager.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ek0.a.ConversationEntryEvent q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ek0.a.ConversationEntryEvent conversationEntryEvent, Continuation<? super g> continuation) {
            super(1, continuation);
            this.q = conversationEntryEvent;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return b.this.new g(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                hk0.c cVar = b.this.authorizationService;
                String eventId = this.q.getEventId();
                this.o = 1;
                if (cVar.E(eventId, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$conversationEntryEventHandler$7", f = "ServerSentEventsManager.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ConversationEntry q;
        final /* synthetic */ ek0.a.ConversationEntryEvent r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ConversationEntry conversationEntry, ek0.a.ConversationEntryEvent conversationEntryEvent, Continuation<? super h> continuation) {
            super(1, continuation);
            this.q = conversationEntry;
            this.r = conversationEntryEvent;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return b.this.new h(this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                ConversationEntry conversationEntry = this.q;
                String eventId = this.r.getEventId();
                this.o = 1;
                if (bVar.r(conversationEntry, eventId, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$conversationEntryEventHandler$8", f = "ServerSentEventsManager.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ConversationEntry q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(ConversationEntry conversationEntry, Continuation<? super i> continuation) {
            super(1, continuation);
            this.q = conversationEntry;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return b.this.new i(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p001xi0.i iVar = b.this.modalityConnectionRepository;
                ConversationEntry conversationEntry = this.q;
                this.o = 1;
                if (iVar.c(conversationEntry, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$conversationEntryEventHandler$9", f = "ServerSentEventsManager.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ConversationEntry q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ConversationEntry conversationEntry, Continuation<? super j> continuation) {
            super(1, continuation);
            this.q = conversationEntry;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return b.this.new j(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p001xi0.i iVar = b.this.modalityConnectionRepository;
                ConversationEntry conversationEntry = this.q;
                this.o = 1;
                if (iVar.c(conversationEntry, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$emitAndSave$2", f = "ServerSentEventsManager.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, Continuation<? super k> continuation) {
            super(1, continuation);
            this.q = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return b.this.new k(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                hk0.c cVar = b.this.authorizationService;
                String str = this.q;
                this.o = 1;
                if (cVar.E(str, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$handleAsynchronously$2", f = "ServerSentEventsManager.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super l> continuation) {
            super(2, continuation);
            this.p = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.p;
                this.o = 1;
                if (function1.invoke(this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$handleMessage$1", f = "ServerSentEventsManager.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ ConversationEntry q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(ConversationEntry conversationEntry, Continuation<? super m> continuation) {
            super(2, continuation);
            this.q = conversationEntry;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new m(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                jk0.e eVar = b.this.conversationRestService;
                UUID conversationId = this.q.getConversationId();
                String identifier = this.q.getIdentifier();
                this.o = 1;
                if (eVar.M(conversationId, identifier, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$readLastEvent$2", f = "ServerSentEventsManager.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class n extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        int o;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new n(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String lastEventId;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                hk0.c cVar = b.this.authorizationService;
                this.o = 1;
                obj = hk0.c.n(cVar, false, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Auth auth = (Auth) com.salesforce.android.smi.common.api.ResultKt.getData((Result) obj);
            if (auth == null || (lastEventId = auth.getLastEventId()) == null) {
                lastEventId = "0";
            }
            b.this.logger.log(Level.INFO, "Stored lastEventId: " + lastEventId);
            return lastEventId;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ServerSentEventsManager$start$1", f = "ServerSentEventsManager.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class o extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Continuation<? super String>, Object>, SuspendFunction {
            a(Object obj) {
                super(1, obj, b.class, "readLastEvent", "readLastEvent(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Continuation<? super String> continuation) {
                return ((b) ((CallableReference) this).receiver).v(continuation);
            }
        }

        /* JADX INFO: renamed from: wi0.b$o$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0059b<T> implements po0.j {
            final /* synthetic */ b a;

            C0059b(b bVar) {
                this.a = bVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(ek0.a aVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                Object objO = this.a.o(aVar, continuation);
                return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Unit.INSTANCE;
            }
        }

        o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new o(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.i<ek0.a> iVarT = b.this.serverSentEventsService.t(new a(b.this));
                C0059b c0059b = new C0059b(b.this);
                this.o = 1;
                if (iVarT.collect(c0059b, this) == coroutine_suspended) {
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

    static {
        String name = b.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        p = name;
    }

    public /* synthetic */ b(hk0.c cVar, jk0.e eVar, p001xi0.g gVar, p001xi0.d dVar, p001xi0.j jVar, p001xi0.i iVar, p000lk0.b bVar, com.salesforce.android.smi.core.internal.a aVar, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, eVar, gVar, dVar, jVar, iVar, bVar, aVar, l0Var);
    }

    private final Object m(int i2, int i3, long j2, Continuation<? super Unit> continuation) {
        if (i2 > 0) {
            int i4 = i2 % i3;
            if (i4 + (i3 & (((i4 ^ i3) & ((-i4) | i4)) >> 31)) == 0) {
                this.logger.log(Level.INFO, "[" + i2 + "] applying backpressure to allow other DB operations to catch up if needed.");
                Object objB = z0.b(j2, continuation);
                return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object n(b bVar, int i2, int i3, long j2, Continuation continuation, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 10;
        }
        int i5 = i3;
        if ((i4 & 4) != 0) {
            j2 = 500;
        }
        return bVar.m(i2, i5, j2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(ek0.a aVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C0058b c0058b;
        if (continuation instanceof C0058b) {
            c0058b = (C0058b) continuation;
            int i2 = c0058b.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0058b.q = i2 - Integer.MIN_VALUE;
            } else {
                c0058b = new C0058b(continuation);
            }
        } else {
            c0058b = new C0058b(continuation);
        }
        Object obj = c0058b.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0058b.q;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                if (aVar instanceof ek0.a.ConversationEntryEvent) {
                    c0058b.q = 1;
                    if (q((ek0.a.ConversationEntryEvent) aVar, c0058b) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (aVar instanceof ek0.a.c) {
                    s((ek0.a.c) aVar);
                } else {
                    if (!(aVar instanceof ek0.a.AbstractC0029a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ek0.a.AbstractC0029a abstractC0029a = (ek0.a.AbstractC0029a) aVar;
                    if (!Intrinsics.areEqual(abstractC0029a, ek0.a.AbstractC0029a.C0030a.a) && !Intrinsics.areEqual(abstractC0029a, ek0.a.AbstractC0029a.b.a) && !Intrinsics.areEqual(abstractC0029a, ek0.a.AbstractC0029a.c.a) && !Intrinsics.areEqual(abstractC0029a, ek0.a.AbstractC0029a.d.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    p((ek0.a.AbstractC0029a) aVar);
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e2) {
            s(new ek0.a.c("SSE Manager Collector", e2));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void p(ek0.a.AbstractC0029a serverSentEvent) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(serverSentEvent, ek0.a.AbstractC0029a.C0030a.a) || Intrinsics.areEqual(serverSentEvent, ek0.a.AbstractC0029a.b.a) || Intrinsics.areEqual(serverSentEvent, ek0.a.AbstractC0029a.c.a)) {
            b(serverSentEvent);
        } else if (!Intrinsics.areEqual(serverSentEvent, ek0.a.AbstractC0029a.d.a)) {
            throw new NoWhenBranchMatchedException();
        }
        this.coreEventFlow.b(new ui0.a.Connection(serverSentEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:162:0x0374  */
    /* JADX WARN: Code duplicated, block: B:164:0x0377  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0280, code lost:
    
        if (r1.t(r13, r6) == r0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0312, code lost:
    
        if (r1.t(r11, r6) == r0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x034a, code lost:
    
        if (r1.t(r11, r6) == r0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x039e, code lost:
    
        if (r1.r(r13, r11, r6) == r0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0123, code lost:
    
        if (r(r12, r13, r6) == r0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0196, code lost:
    
        if (p001xi0.g.u(r1, r2, 0, r5, r6, 2, null) == r0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01cd, code lost:
    
        if (y(r2, r13, r4, r5, r6) == r0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fa, code lost:
    
        if (r11.o(r13, r2, r3, r6) == r0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x021c, code lost:
    
        if (r1.r(r13, r11, r6) == r0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0230, code lost:
    
        if (r11.E(r12, r6) == r0) goto L169;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(ek0.a.ConversationEntryEvent conversationEntryEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        b bVar;
        ConversationEntry conversationEntry;
        ConversationEntry conversationEntry2;
        ConversationEntry conversationEntry3;
        ConversationEntry conversationEntry4;
        ConversationEntry conversationEntry5;
        ek0.a.ConversationEntryEvent conversationEntryEvent2;
        ConversationEntry conversationEntry6;
        ConversationEntry conversationEntry7;
        ConversationEntry conversationEntry8;
        ek0.a.ConversationEntryEvent conversationEntryEvent3;
        ConversationEntry conversationEntry9;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.s = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object obj = cVar2.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (cVar2.s) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ConversationEntry conversationEntry10 = conversationEntryEvent.getConversationEntry();
                this.logger.log(Level.INFO, "Conversation entry event payload: " + conversationEntry10.getEntryType() + " - " + conversationEntry10.getPayload());
                EntryPayload payload = conversationEntry10.getPayload();
                if (!(payload instanceof EntryPayload.MessagePayload)) {
                    if (!(payload instanceof EntryPayload.MessageUpdatedPayload)) {
                        if (payload instanceof EntryPayload.CloseConversationPayload) {
                            this.coreEventFlow.b(new ui0.a.b.Entry(conversationEntry10));
                            p001xi0.g gVar = this.conversationRepository;
                            UUID conversationId = ((EntryPayload.CloseConversationPayload) payload).getConversationId();
                            e eVar = new e(conversationEntryEvent, null);
                            cVar2.s = 5;
                        } else if (payload instanceof EntryPayload.AcknowledgeReadPayload) {
                            this.coreEventFlow.b(new ui0.a.b.Entry(conversationEntry10));
                            UUID conversationId2 = conversationEntry10.getConversationId();
                            boolean zIsLocal = conversationEntry10.getSender().isLocal();
                            String acknowledgedConversationEntryIdentifier = ((EntryPayload.AcknowledgeReadPayload) payload).getAcknowledgedConversationEntryIdentifier();
                            f fVar = new f(conversationEntryEvent, null);
                            cVar2.s = 6;
                        } else {
                            bVar = this;
                            if (payload instanceof EntryPayload.AcknowledgeDeliveryPayload) {
                                bVar.coreEventFlow.b(new ui0.a.b.Entry(conversationEntry10));
                                p001xi0.d dVar = bVar.conversationEntryRepository;
                                String acknowledgedConversationEntryIdentifier2 = ((EntryPayload.AcknowledgeDeliveryPayload) payload).getAcknowledgedConversationEntryIdentifier();
                                ConversationEntryStatus conversationEntryStatus = ConversationEntryStatus.Delivered;
                                g gVar2 = bVar.new g(conversationEntryEvent, null);
                                cVar2.s = 7;
                            } else if (payload instanceof EntryPayload.ParticipantChangedPayload) {
                                if (EntryPayloadExtKt.filterInvalid((EntryPayload.ParticipantChangedPayload) payload) == null) {
                                    hk0.c cVar3 = bVar.authorizationService;
                                    String eventId = conversationEntryEvent.getEventId();
                                    cVar2.o = null;
                                    cVar2.s = 9;
                                } else {
                                    String eventId2 = conversationEntryEvent.getEventId();
                                    cVar2.o = conversationEntryEvent;
                                    cVar2.s = 8;
                                }
                            } else if ((payload instanceof EntryPayload.SessionStatusChangedPayload) || (payload instanceof EntryPayload.RoutingResultPayload) || (payload instanceof EntryPayload.RoutingWorkResultPayload) || (payload instanceof EntryPayload.UnknownEntryPayload)) {
                                String eventId3 = conversationEntryEvent.getEventId();
                                cVar2.s = 10;
                            } else if (payload instanceof EntryPayload.StreamingTokenPayload) {
                                int sequenceNumber = ((EntryPayload.StreamingTokenPayload) payload).getStreamingToken().getSequenceNumber();
                                cVar2.o = conversationEntryEvent;
                                cVar2.p = conversationEntry10;
                                cVar2.s = 11;
                                if (n(bVar, sequenceNumber, 0, 0L, cVar2, 6, null) != coroutine_suspended) {
                                    conversationEntryEvent2 = conversationEntryEvent;
                                    conversationEntry6 = conversationEntry10;
                                    h hVar = bVar.new h(conversationEntry6, conversationEntryEvent2, null);
                                    cVar2.o = null;
                                    cVar2.p = null;
                                    cVar2.s = 12;
                                }
                            } else if ((payload instanceof EntryPayload.ProgressIndicatorPayload) || (payload instanceof EntryPayload.TypingIndicatorPayload) || (payload instanceof EntryPayload.TypingStartedIndicatorPayload) || (payload instanceof EntryPayload.TypingStoppedIndicatorPayload)) {
                                hk0.c cVar4 = bVar.authorizationService;
                                String eventId4 = conversationEntryEvent.getEventId();
                                cVar2.o = conversationEntry10;
                                cVar2.s = 13;
                                if (cVar4.E(eventId4, cVar2) != coroutine_suspended) {
                                    conversationEntry = conversationEntry10;
                                    if (conversationEntry.getSender().isLocal()) {
                                        return Unit.INSTANCE;
                                    }
                                    bVar.coreEventFlow.b(new ui0.a.b.TypingIndicator(conversationEntry, null, 2, null));
                                    Boxing.boxBoolean(bVar.coreEventFlow.b(new ui0.a.b.ProgressIndicator(conversationEntry)));
                                    return Unit.INSTANCE;
                                }
                            } else if (payload instanceof EntryPayload.QueuePositionPayload) {
                                hk0.c cVar5 = bVar.authorizationService;
                                String eventId5 = conversationEntryEvent.getEventId();
                                cVar2.o = conversationEntry10;
                                cVar2.s = 14;
                                if (cVar5.E(eventId5, cVar2) != coroutine_suspended) {
                                    conversationEntry5 = conversationEntry10;
                                    Boxing.boxBoolean(bVar.coreEventFlow.b(new ui0.a.b.QueuePosition(conversationEntry5)));
                                    return Unit.INSTANCE;
                                }
                            } else if (payload instanceof EntryPayload.SessionContextPayload) {
                                hk0.c cVar6 = bVar.authorizationService;
                                String eventId6 = conversationEntryEvent.getEventId();
                                cVar2.o = conversationEntry10;
                                cVar2.s = 15;
                                if (cVar6.E(eventId6, cVar2) != coroutine_suspended) {
                                    conversationEntry4 = conversationEntry10;
                                    bVar.coreEventFlow.b(new ui0.a.b.Entry(conversationEntry4));
                                    bVar.sessionContextRepository.g(conversationEntry4);
                                    return Unit.INSTANCE;
                                }
                            } else if (payload instanceof EntryPayload.ConversationUpdatedPayload) {
                                String eventId7 = conversationEntryEvent.getEventId();
                                cVar2.o = conversationEntry10;
                                cVar2.s = 16;
                                if (bVar.r(conversationEntry10, eventId7, cVar2) != coroutine_suspended) {
                                    conversationEntry3 = conversationEntry10;
                                    i iVar = bVar.new i(conversationEntry3, null);
                                    cVar2.o = null;
                                    cVar2.s = 17;
                                }
                            } else {
                                if (!(payload instanceof EntryPayload.ModalityConnectionPayload)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hk0.c cVar7 = bVar.authorizationService;
                                String eventId8 = conversationEntryEvent.getEventId();
                                cVar2.o = conversationEntry10;
                                cVar2.s = 18;
                                if (cVar7.E(eventId8, cVar2) != coroutine_suspended) {
                                    conversationEntry2 = conversationEntry10;
                                    bVar.coreEventFlow.b(new ui0.a.b.Entry(conversationEntry2));
                                    j jVar = bVar.new j(conversationEntry2, null);
                                    cVar2.o = null;
                                    cVar2.s = 19;
                                }
                            }
                        }
                        break;
                    } else if (((EntryPayload.MessageUpdatedPayload) payload).getUpdatedMessage().getContent() instanceof StaticContentFormat.AttachmentsFormat) {
                        String eventId9 = conversationEntryEvent.getEventId();
                        cVar2.o = conversationEntry10;
                        cVar2.s = 3;
                        if (r(conversationEntry10, eventId9, cVar2) != coroutine_suspended) {
                            conversationEntry8 = conversationEntry10;
                            u(conversationEntry8);
                            return Unit.INSTANCE;
                        }
                    } else {
                        hk0.c cVar8 = this.authorizationService;
                        String eventId10 = conversationEntryEvent.getEventId();
                        cVar2.o = conversationEntry10;
                        cVar2.s = 4;
                        if (cVar8.E(eventId10, cVar2) != coroutine_suspended) {
                            conversationEntry7 = conversationEntry10;
                            u(conversationEntry7);
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    d dVar2 = new d(conversationEntry10, null);
                    cVar2.o = conversationEntryEvent;
                    cVar2.p = conversationEntry10;
                    cVar2.s = 1;
                    if (t(dVar2, cVar2) != coroutine_suspended) {
                        conversationEntryEvent3 = conversationEntryEvent;
                        conversationEntry9 = conversationEntry10;
                        String eventId11 = conversationEntryEvent3.getEventId();
                        cVar2.o = conversationEntry9;
                        cVar2.p = null;
                        cVar2.s = 2;
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                conversationEntry9 = (ConversationEntry) cVar2.p;
                conversationEntryEvent3 = (ek0.a.ConversationEntryEvent) cVar2.o;
                ResultKt.throwOnFailure(obj);
                String eventId12 = conversationEntryEvent3.getEventId();
                cVar2.o = conversationEntry9;
                cVar2.p = null;
                cVar2.s = 2;
                break;
            case 2:
                conversationEntry9 = (ConversationEntry) cVar2.o;
                ResultKt.throwOnFailure(obj);
                u(conversationEntry9);
                return Unit.INSTANCE;
            case 3:
                conversationEntry8 = (ConversationEntry) cVar2.o;
                ResultKt.throwOnFailure(obj);
                u(conversationEntry8);
                return Unit.INSTANCE;
            case 4:
                conversationEntry7 = (ConversationEntry) cVar2.o;
                ResultKt.throwOnFailure(obj);
                u(conversationEntry7);
                return Unit.INSTANCE;
            case 5:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 7:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 8:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE /* 10 */:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED /* 11 */:
                conversationEntry6 = (ConversationEntry) cVar2.p;
                ek0.a.ConversationEntryEvent conversationEntryEvent4 = (ek0.a.ConversationEntryEvent) cVar2.o;
                ResultKt.throwOnFailure(obj);
                bVar = this;
                conversationEntryEvent2 = conversationEntryEvent4;
                h hVar2 = bVar.new h(conversationEntry6, conversationEntryEvent2, null);
                cVar2.o = null;
                cVar2.p = null;
                cVar2.s = 12;
                break;
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED /* 13 */:
                conversationEntry = (ConversationEntry) cVar2.o;
                ResultKt.throwOnFailure(obj);
                bVar = this;
                if (conversationEntry.getSender().isLocal()) {
                    return Unit.INSTANCE;
                }
                bVar.coreEventFlow.b(new ui0.a.b.TypingIndicator(conversationEntry, null, 2, null));
                Boxing.boxBoolean(bVar.coreEventFlow.b(new ui0.a.b.ProgressIndicator(conversationEntry)));
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                conversationEntry5 = (ConversationEntry) cVar2.o;
                ResultKt.throwOnFailure(obj);
                bVar = this;
                Boxing.boxBoolean(bVar.coreEventFlow.b(new ui0.a.b.QueuePosition(conversationEntry5)));
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAME_FAILED /* 15 */:
                conversationEntry4 = (ConversationEntry) cVar2.o;
                ResultKt.throwOnFailure(obj);
                bVar = this;
                bVar.coreEventFlow.b(new ui0.a.b.Entry(conversationEntry4));
                bVar.sessionContextRepository.g(conversationEntry4);
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY /* 16 */:
                conversationEntry3 = (ConversationEntry) cVar2.o;
                ResultKt.throwOnFailure(obj);
                bVar = this;
                i iVar2 = bVar.new i(conversationEntry3, null);
                cVar2.o = null;
                cVar2.s = 17;
                break;
            case OTResponseCode.FETCH_API_FAILED /* 17 */:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case OTResponseCode.UCP_NETWORK_CALL_FAILURE /* 18 */:
                conversationEntry2 = (ConversationEntry) cVar2.o;
                ResultKt.throwOnFailure(obj);
                bVar = this;
                bVar.coreEventFlow.b(new ui0.a.b.Entry(conversationEntry2));
                j jVar2 = bVar.new j(conversationEntry2, null);
                cVar2.o = null;
                cVar2.s = 19;
                break;
            case 19:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object r(ConversationEntry conversationEntry, String str, Continuation<? super Unit> continuation) {
        this.coreEventFlow.b(new ui0.a.b.Entry(conversationEntry));
        Object objL = p001xi0.d.l(this.conversationEntryRepository, conversationEntry, false, false, new k(str, null), continuation, 6, null);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
    }

    private final void s(ek0.a.c serverSentEvent) {
        Logger logger = this.logger;
        Level level = Level.WARNING;
        String message = serverSentEvent.getMessage();
        Throwable cause = serverSentEvent.getCause();
        logger.log(level, "Error server sent event handler: " + message + " - " + (cause != null ? ExceptionsKt.stackTraceToString(cause) : null));
        Throwable cause2 = serverSentEvent.getCause();
        if (cause2 != null) {
            this.coreEventFlow.b(new ui0.a.Error(serverSentEvent.getMessage(), new Exception(cause2)));
        } else {
            this.coreEventFlow.b(new ui0.a.Error(serverSentEvent.getMessage(), null, 2, null));
        }
    }

    private final Object t(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super f2> continuation) {
        return kotlinx.coroutines.i.d(q0.a(continuation.getContext()), this.ioDispatcher, (r0) null, new l(function1, null), 2, (Object) null);
    }

    private final void u(ConversationEntry conversationEntry) {
        p0 p0Var;
        if (conversationEntry.getSender().isLocal() || (p0Var = this.sseScope) == null) {
            return;
        }
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new m(conversationEntry, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object v(Continuation<? super String> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new n(null), continuation);
    }

    private final Object y(UUID uuid, boolean z, String str, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        if (z) {
            Object objV = this.conversationRepository.v(uuid, str, function1, continuation);
            return objV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objV : Unit.INSTANCE;
        }
        Object objW = this.conversationRepository.w(uuid, str, function1, continuation);
        return objW == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objW : Unit.INSTANCE;
    }

    @SuppressLint({"VisibleForTests"})
    @Nullable
    public final f2 w(@NotNull p0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        f2 f2Var = this.sseJob;
        if (f2Var == null || (f2Var != null && !f2Var.isActive())) {
            this.sseScope = scope;
            this.sseJob = kotlinx.coroutines.i.d(scope, (CoroutineContext) null, (r0) null, new o(null), 3, (Object) null);
        }
        return this.sseJob;
    }

    @SuppressLint({"VisibleForTests"})
    @Nullable
    public final f2 x() {
        f2 f2Var = this.sseJob;
        if (f2Var != null) {
            i2.f(f2Var, "SSE stream cancelled", (Throwable) null, 2, (Object) null);
        }
        return this.sseJob;
    }

    private b(hk0.c cVar, jk0.e eVar, p001xi0.g gVar, p001xi0.d dVar, p001xi0.j jVar, p001xi0.i iVar, p000lk0.b bVar, com.salesforce.android.smi.core.internal.a aVar, l0 l0Var) {
        super(0, null, 3, null);
        this.authorizationService = cVar;
        this.conversationRestService = eVar;
        this.conversationRepository = gVar;
        this.conversationEntryRepository = dVar;
        this.sessionContextRepository = jVar;
        this.modalityConnectionRepository = iVar;
        this.serverSentEventsService = bVar;
        this.coreEventFlow = aVar;
        this.ioDispatcher = l0Var;
        this.logger = Logger.getLogger(p);
    }
}
