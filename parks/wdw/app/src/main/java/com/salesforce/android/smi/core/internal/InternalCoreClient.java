package com.salesforce.android.smi.core.internal;

import android.content.Context;
import androidx.annotation.Keep;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.multimedia.common.api.MultimediaClient;
import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import com.salesforce.android.smi.network.api.auth.UserVerificationProvider;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import jk0.e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001xi0.g;
import p001xi0.j;
import po0.h0;
import po0.i;
import po0.k;
import po0.s0;
import ti0.f;
import ti0.h;
import yi0.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000 w2\u00020\u0001:\u0001IBy\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J@\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0,0+2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010*\u001a\u00020)H\u0096@¢\u0006\u0004\b-\u0010.J6\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0,0+2\u0006\u0010&\u001a\u00020%2\u0006\u0010/\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'H\u0096@¢\u0006\u0004\b0\u00101J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u001a\u0010;\u001a\f\u0012\b\u0012\u000609j\u0002`:0+H\u0096@¢\u0006\u0004\b;\u0010<J\u001a\u0010?\u001a\f\u0012\b\u0012\u00060=j\u0002`>0+H\u0096@¢\u0006\u0004\b?\u0010<J\u0017\u0010B\u001a\u0002042\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u0002042\u0006\u0010A\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0016\u0010G\u001a\b\u0012\u0004\u0012\u0002040+H\u0096@¢\u0006\u0004\bG\u0010<J\u001e\u0010I\u001a\b\u0012\u0004\u0012\u0002040+2\u0006\u0010H\u001a\u00020)H\u0096@¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u000204H\u0016¢\u0006\u0004\bK\u00108R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010PR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010UR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010VR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010WR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R \u0010a\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010^\u001a\u0004\b_\u0010`R&\u0010h\u001a\b\u0012\u0004\u0012\u00020c0b8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bM\u0010d\u0012\u0004\bg\u00108\u001a\u0004\be\u0010fR \u0010l\u001a\b\u0012\u0004\u0012\u00020c0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010j\u001a\u0004\bS\u0010kR \u0010p\u001a\b\u0012\u0004\u0012\u00020m0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bn\u0010^\u001a\u0004\bo\u0010`R\u001a\u0010v\u001a\u00020q8\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010u¨\u0006x"}, d2 = {"Lcom/salesforce/android/smi/core/internal/InternalCoreClient;", "Lti0/f;", "Lti0/c;", "configuration", "Lsi0/e;", "networkStateManager", "Lik0/b;", "configService", "Lhk0/c;", "authorizationService", "Ljk0/e;", "restService", "Lwi0/b;", "serverSentEventsManager", "Lxi0/g;", "conversationRepository", "Lxi0/d;", "conversationEntryRepository", "Lxi0/j;", "sessionContextRepository", "Lwi0/a;", "readAcknowledger", "Lyi0/b;", "conversationEntryFactory", "Ldk0/f;", "install", "Lcom/salesforce/android/smi/core/internal/a;", "coreEventFlow", "Lcom/salesforce/android/smi/multimedia/common/api/MultimediaClient;", "multimediaClient", "<init>", "(Lti0/c;Lsi0/e;Lik0/b;Lhk0/c;Ljk0/e;Lwi0/b;Lxi0/g;Lxi0/d;Lxi0/j;Lwi0/a;Lyi0/b;Ldk0/f;Lcom/salesforce/android/smi/core/internal/a;Lcom/salesforce/android/smi/multimedia/common/api/MultimediaClient;)V", "Ljava/util/UUID;", "conversationId", "Lti0/d;", "i", "(Ljava/util/UUID;)Lti0/d;", "", "limit", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "olderThanConversation", "", "forceRefresh", "Lcom/salesforce/android/smi/common/api/Result;", "", "c", "(ILcom/salesforce/android/smi/network/data/domain/conversation/Conversation;Ljava/util/UUID;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sortedByActivityDescending", "f", "(IZLcom/salesforce/android/smi/network/data/domain/conversation/Conversation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/p0;", "scope", "", "j", "(Lkotlinx/coroutines/p0;)V", "stop", "()V", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "Lcom/salesforce/android/smi/core/data/domain/businessHours/BusinessHoursInfo;", "d", "Lti0/i;", "provider", "h", "(Lti0/i;)V", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "e", "(Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;)V", "m", "deregisterDevice", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destroy", "Lti0/c;", "n", "()Lti0/c;", "Lik0/b;", "Lhk0/c;", "Ljk0/e;", "Lwi0/b;", "g", "Lxi0/g;", "Lxi0/d;", "Lxi0/j;", "Lwi0/a;", "k", "Lyi0/b;", "l", "Lcom/salesforce/android/smi/multimedia/common/api/MultimediaClient;", "Lpo0/h0;", "Lui0/a;", "Lpo0/h0;", "o", "()Lpo0/h0;", "events", "Lkotlinx/coroutines/flow/StateFlow;", "Lsi0/c;", "Lkotlinx/coroutines/flow/StateFlow;", "getNetworkConnectivityState", "()Lkotlinx/coroutines/flow/StateFlow;", "getNetworkConnectivityState$annotations", "networkConnectivityState", "Lpo0/i;", "Lpo0/i;", "()Lpo0/i;", "networkConnectivityStatusFlow", "Lek0/a$a;", "p", "getRealtimeConnectionState", "realtimeConnectionState", "", "q", "Ljava/lang/String;", "getSalesforceAuthenticationRequestPath", "()Ljava/lang/String;", "salesforceAuthenticationRequestPath", "r", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalCoreClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalCoreClient.kt\ncom/salesforce/android/smi/core/internal/InternalCoreClient\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n126#2:365\n153#2,3:366\n1#3:369\n*S KotlinDebug\n*F\n+ 1 InternalCoreClient.kt\ncom/salesforce/android/smi/core/internal/InternalCoreClient\n*L\n87#1:365\n87#1:366,3\n*E\n"})
public final class InternalCoreClient implements f {

    @Keep
    @NotNull
    private static final d defaultLogger;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String s;
    private static final Logger t;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ti0.c configuration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ik0.b configService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final hk0.c authorizationService;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final e restService;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final wi0.b serverSentEventsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final g conversationRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final p001xi0.d conversationEntryRepository;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final j sessionContextRepository;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final wi0.a readAcknowledger;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final yi0.b conversationEntryFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private final MultimediaClient multimediaClient;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final h0<ui0.a> events;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<oo0.c> networkConnectivityState;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final i<oo0.c> networkConnectivityStatusFlow;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final h0<ek0.a.AbstractC0029a> realtimeConnectionState;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private final String salesforceAuthenticationRequestPath;

    /* JADX INFO: renamed from: com.salesforce.android.smi.core.internal.InternalCoreClient$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001f\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010$\u001a\u00020#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/salesforce/android/smi/core/internal/InternalCoreClient$a;", "Lti0/e;", "<init>", "()V", "Landroid/content/Context;", "context", "Lti0/c;", "coreConfiguration", "Lti0/f;", "c", "(Landroid/content/Context;Lti0/c;)Lti0/f;", "", "token", "Lcom/salesforce/android/smi/common/api/Result;", "d", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clearAuthorization", "", "b", "(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/logging/Level;", "level", "Lti0/h;", "logCategory", "a", "(Ljava/util/logging/Level;Lti0/h;)V", "TAG", "Ljava/lang/String;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "logger", "Ljava/util/logging/Logger;", "SALESFORCE_AUTH_ENDPOINT", "SALESFORCE_AUTH_API_VERSION", "Lyi0/d;", "defaultLogger", "Lyi0/d;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements ti0.e {

        /* JADX INFO: renamed from: com.salesforce.android.smi.core.internal.InternalCoreClient$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalCoreClient$Companion", f = "InternalCoreClient.kt", i = {0}, l = {324}, m = "clearStorage", n = {"context"}, s = {"L$0"}, v = 1)
        static final class C0022a extends ContinuationImpl {
            Object o;
            /* synthetic */ Object p;
            int r;

            C0022a(Continuation<? super C0022a> continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.p = obj;
                this.r |= Integer.MIN_VALUE;
                return Companion.this.b(null, false, this);
            }
        }

        /* JADX INFO: renamed from: com.salesforce.android.smi.core.internal.InternalCoreClient$a$b */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalCoreClient$Companion", f = "InternalCoreClient.kt", i = {}, l = {312}, m = "provideDeviceToken", n = {}, s = {}, v = 1)
        static final class b extends ContinuationImpl {
            /* synthetic */ Object o;
            int q;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.o = obj;
                this.q |= Integer.MIN_VALUE;
                return Companion.this.d(null, null, this);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // ti0.e
        public void a(@NotNull Level level, @NotNull h logCategory) {
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(logCategory, "logCategory");
            InternalCoreClient.defaultLogger.b(level, logCategory);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public Object b(@NotNull Context context, boolean z, @NotNull Continuation<? super Result<Unit>> continuation) {
            C0022a c0022a;
            if (continuation instanceof C0022a) {
                c0022a = (C0022a) continuation;
                int i = c0022a.r;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0022a.r = i - Integer.MIN_VALUE;
                } else {
                    c0022a = new C0022a(continuation);
                }
            } else {
                c0022a = new C0022a(continuation);
            }
            Object obj = c0022a.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0022a.r;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    zi0.f fVarA = zi0.f.INSTANCE.a(context);
                    c0022a.o = context;
                    c0022a.r = 1;
                    if (fVarA.c(z, c0022a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    context = (Context) c0022a.o;
                    ResultKt.throwOnFailure(obj);
                }
                f.INSTANCE.c().b(context);
                return new Result.Success(Unit.INSTANCE);
            } catch (Exception e) {
                InternalCoreClient.t.log(Level.WARNING, "Failed to clearStorage", (Throwable) e);
                return new Result.Error(e);
            }
        }

        @NotNull
        public final f c(@NotNull Context context, @NotNull ti0.c coreConfiguration) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(coreConfiguration, "coreConfiguration");
            InternalCoreClient.t.log(Level.INFO, "Creating new CoreClient instance\n" + coreConfiguration);
            c.Companion aVar = c.INSTANCE;
            aVar.g();
            c cVarJ = aVar.j(new Pair(context, coreConfiguration));
            MultimediaCoreExtension multimediaExtension = coreConfiguration.getMultimediaExtension();
            MultimediaClient multimediaClient = null;
            if (multimediaExtension != null) {
                if (Intrinsics.areEqual(multimediaExtension.getVersion(), "1.11.0")) {
                    multimediaClient = multimediaExtension.multimediaClient(context);
                } else {
                    InternalCoreClient.t.log(Level.WARNING, "Multimedia version mismatch. Multimedia: " + multimediaExtension.getVersion() + ", Core: 1.11.0");
                }
            }
            return new InternalCoreClient(coreConfiguration, cVarJ.T(), cVarJ.V(), cVarJ.G(), cVarJ.W(), cVarJ.X(), cVarJ.L(), cVarJ.J(), cVarJ.Y(), cVarJ.U(), cVarJ.I(), cVarJ.R(), cVarJ.O(), multimediaClient);
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        @Nullable
        public Object d(@NotNull Context context, @NotNull String str, @NotNull Continuation<? super Result<String>> continuation) {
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
            b bVar2 = bVar;
            Object objA = bVar2.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = bVar2.q;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objA);
                    if (StringsKt.isBlank(str)) {
                        return new Result.Error(new Exception("Provided token must not be blank"));
                    }
                    zi0.e eVarB = zi0.f.INSTANCE.a(context).getDeviceRegistrationStore();
                    bVar2.q = 1;
                    objA = zi0.e.b.a(eVarB, str, false, bVar2, 2, null);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objA);
                }
                return new Result.Success(objA);
            } catch (Exception e) {
                InternalCoreClient.t.log(Level.WARNING, "Failed to save device token", (Throwable) e);
                return new Result.Error(e);
            }
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.InternalCoreClient", f = "InternalCoreClient.kt", i = {}, l = {219, 222}, m = "revokeToken", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return InternalCoreClient.this.a(false, this);
        }
    }

    static {
        String name = InternalCoreClient.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        s = name;
        t = Logger.getLogger(name);
        defaultLogger = d.a;
    }

    public InternalCoreClient(@NotNull ti0.c cVar, @NotNull oo0.e eVar, @NotNull ik0.b bVar, @NotNull hk0.c cVar2, @NotNull e eVar2, @NotNull wi0.b bVar2, @NotNull g gVar, @NotNull p001xi0.d dVar, @NotNull j jVar, @NotNull wi0.a aVar, @NotNull yi0.b bVar3, @NotNull dk0.f fVar, @NotNull a aVar2, @Nullable MultimediaClient multimediaClient) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(cVar, "configuration");
        Intrinsics.checkNotNullParameter(eVar, "networkStateManager");
        Intrinsics.checkNotNullParameter(bVar, "configService");
        Intrinsics.checkNotNullParameter(cVar2, "authorizationService");
        Intrinsics.checkNotNullParameter(eVar2, "restService");
        Intrinsics.checkNotNullParameter(bVar2, "serverSentEventsManager");
        Intrinsics.checkNotNullParameter(gVar, "conversationRepository");
        Intrinsics.checkNotNullParameter(dVar, "conversationEntryRepository");
        Intrinsics.checkNotNullParameter(jVar, "sessionContextRepository");
        Intrinsics.checkNotNullParameter(aVar, "readAcknowledger");
        Intrinsics.checkNotNullParameter(bVar3, "conversationEntryFactory");
        Intrinsics.checkNotNullParameter(fVar, "install");
        Intrinsics.checkNotNullParameter(aVar2, "coreEventFlow");
        this.configuration = cVar;
        this.configService = bVar;
        this.authorizationService = cVar2;
        this.restService = eVar2;
        this.serverSentEventsManager = bVar2;
        this.conversationRepository = gVar;
        this.conversationEntryRepository = dVar;
        this.sessionContextRepository = jVar;
        this.readAcknowledger = aVar;
        this.conversationEntryFactory = bVar3;
        this.multimediaClient = multimediaClient;
        this.events = aVar2.a();
        this.networkConnectivityState = k.c(s0.a(oo0.c.Unknown));
        this.networkConnectivityStatusFlow = eVar.g();
        this.realtimeConnectionState = bVar2.a();
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("developerName", getConfiguration().getDeveloperName()), TuplesKt.to(Auth.CAPABILITIES_KEY, fVar.getCapabilitiesVersion()), TuplesKt.to("deviceId", fVar.getDeviceId()), TuplesKt.to("platformType", "Mobile"), TuplesKt.to("appName", StringsKt.substring(new Regex("\\s|-").replace(fVar.getAppName(), "_"), RangesKt.until(0, Math.min(fVar.getAppName().length(), 40)))), TuplesKt.to("os", fVar.c()), TuplesKt.to("osVersion", fVar.getOsVersion()), TuplesKt.to("clientVersion", fVar.b()), TuplesKt.to("deviceType", fVar.getDeviceType()), TuplesKt.to("apiVersion", "v1")});
        ArrayList arrayList = new ArrayList(mapMapOf.size());
        for (Map.Entry entry : mapMapOf.entrySet()) {
            arrayList.add(entry.getKey() + "=" + URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        this.salesforceAuthenticationRequestPath = "/miaw/auth/accesstoken?" + CollectionsKt.joinToString$default(arrayList, "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ti0.f
    @Nullable
    public Object a(boolean z, @NotNull Continuation<? super Result<Unit>> continuation) {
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
        Object obj = bVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!getConfiguration().isUserVerificationRequired()) {
                return new Result.Error(new Exception("Revoke token is not currently supported for unauthenticated users"));
            }
            if (z) {
                bVar.q = 1;
                if (m(bVar) != coroutine_suspended) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        hk0.c cVar = this.authorizationService;
        bVar.q = 2;
        Object objZ = cVar.z(bVar);
        return objZ == coroutine_suspended ? coroutine_suspended : objZ;
    }

    @Override // ti0.f
    @Nullable
    public Object b(@NotNull Continuation<? super Result<RemoteConfiguration>> continuation) {
        return this.configService.g(continuation);
    }

    @Override // ti0.f
    @Nullable
    public Object c(int i, @Nullable Conversation conversation, @Nullable UUID uuid, boolean z, @NotNull Continuation<? super Result<? extends List<? extends Conversation>>> continuation) {
        return this.conversationRepository.m(i, conversation != null ? conversation.getCreatedAt() : null, uuid, z, continuation);
    }

    @Override // ti0.f
    @Nullable
    public Object d(@NotNull Continuation<? super Result<BusinessHoursInfo>> continuation) {
        return this.configService.f(continuation);
    }

    @Override // ti0.f
    public void destroy() {
        stop();
        c.INSTANCE.g();
    }

    @Override // ti0.f
    public void e(@NotNull UserVerificationProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.authorizationService.A(provider);
    }

    @Override // ti0.f
    @Nullable
    public Object f(int i, boolean z, @Nullable Conversation conversation, @NotNull Continuation<? super Result<? extends List<? extends Conversation>>> continuation) {
        return this.conversationRepository.n(i, z, conversation != null ? conversation.getCreatedAt() : null, continuation);
    }

    @Override // ti0.f
    @NotNull
    public i<oo0.c> g() {
        return this.networkConnectivityStatusFlow;
    }

    @Override // ti0.f
    public void h(@NotNull ti0.i provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.conversationRepository.s(provider);
    }

    @Override // ti0.f
    @NotNull
    public ti0.d i(@NotNull UUID conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new vi0.b(conversationId, this.restService, this.conversationRepository, this.conversationEntryRepository, this.sessionContextRepository, this.readAcknowledger, this.conversationEntryFactory, o());
    }

    @Override // ti0.f
    public void j(@NotNull p0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.serverSentEventsManager.w(scope);
    }

    @Nullable
    public Object m(@NotNull Continuation<? super Result<Unit>> continuation) {
        return this.restService.x(continuation);
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public ti0.c getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public h0<ui0.a> o() {
        return this.events;
    }

    @Override // ti0.f
    public void stop() {
        this.serverSentEventsManager.x();
    }
}
