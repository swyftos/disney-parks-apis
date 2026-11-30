package com.salesforce.android.smi.core.internal;

import android.content.Context;
import androidx.annotation.Keep;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.multimedia.common.api.MultimediaClient;
import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import ln0.h0;
import ln0.i;
import ln0.k;
import ln0.s0;
import p000vh0.g;
import p000vh0.j;
import rh0.e;
import wh0.d;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000 f2\u00020\u0001:\u0001/By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+J\u001a\u0010/\u001a\f\u0012\b\u0012\u00060-j\u0002`.0,H\u0096@¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\f\u0012\b\u0012\u000601j\u0002`20,H\u0096@¢\u0006\u0004\b3\u00100J\u000f\u00104\u001a\u00020'H\u0016¢\u0006\u0004\b4\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00105\u001a\u0004\b6\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010;R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010>R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR \u0010N\u001a\b\u0012\u0004\u0012\u00020J0I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b?\u0010MR&\u0010V\u001a\b\u0012\u0004\u0012\u00020P0O8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bQ\u0010R\u0012\u0004\bU\u0010+\u001a\u0004\bS\u0010TR \u0010[\u001a\b\u0012\u0004\u0012\u00020P0W8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\b8\u0010ZR \u0010_\u001a\b\u0012\u0004\u0012\u00020\\0I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010L\u001a\u0004\b^\u0010MR\u001a\u0010e\u001a\u00020`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lcom/salesforce/android/smi/core/internal/InternalCoreClient;", "Lrh0/e;", "Lrh0/c;", "configuration", "Lqh0/e;", "networkStateManager", "Lfj0/b;", "configService", "Lej0/c;", "authorizationService", "Lgj0/e;", "restService", "Luh0/b;", "serverSentEventsManager", "Lvh0/g;", "conversationRepository", "Lvh0/d;", "conversationEntryRepository", "Lvh0/j;", "sessionContextRepository", "Luh0/a;", "readAcknowledger", "Lwh0/b;", "conversationEntryFactory", "Laj0/e;", "install", "Lcom/salesforce/android/smi/core/internal/a;", "coreEventFlow", "Lcom/salesforce/android/smi/multimedia/common/api/MultimediaClient;", "multimediaClient", "<init>", "(Lrh0/c;Lqh0/e;Lfj0/b;Lej0/c;Lgj0/e;Luh0/b;Lvh0/g;Lvh0/d;Lvh0/j;Luh0/a;Lwh0/b;Laj0/e;Lcom/salesforce/android/smi/core/internal/a;Lcom/salesforce/android/smi/multimedia/common/api/MultimediaClient;)V", "Ljava/util/UUID;", "conversationId", "Lrh0/d;", "d", "(Ljava/util/UUID;)Lrh0/d;", "Lkotlinx/coroutines/p0;", "scope", "", "e", "(Lkotlinx/coroutines/p0;)V", "stop", "()V", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "Lcom/salesforce/android/smi/core/data/domain/businessHours/BusinessHoursInfo;", "b", "destroy", "Lrh0/c;", "g", "()Lrh0/c;", "c", "Lfj0/b;", "Lej0/c;", "Lgj0/e;", "f", "Luh0/b;", "Lvh0/g;", "h", "Lvh0/d;", "i", "Lvh0/j;", "j", "Luh0/a;", "k", "Lwh0/b;", "l", "Lcom/salesforce/android/smi/multimedia/common/api/MultimediaClient;", "Lln0/h0;", "Lsh0/a;", "m", "Lln0/h0;", "()Lln0/h0;", "events", "Lkotlinx/coroutines/flow/StateFlow;", "Lqh0/c;", "n", "Lkotlinx/coroutines/flow/StateFlow;", "getNetworkConnectivityState", "()Lkotlinx/coroutines/flow/StateFlow;", "getNetworkConnectivityState$annotations", "networkConnectivityState", "Lln0/i;", "o", "Lln0/i;", "()Lln0/i;", "networkConnectivityStatusFlow", "Lbj0/a$a;", "p", "getRealtimeConnectionState", "realtimeConnectionState", "", "q", "Ljava/lang/String;", "getSalesforceAuthenticationRequestPath", "()Ljava/lang/String;", "salesforceAuthenticationRequestPath", "r", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalCoreClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalCoreClient.kt\ncom/salesforce/android/smi/core/internal/InternalCoreClient\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n126#2:365\n153#2,3:366\n1#3:369\n*S KotlinDebug\n*F\n+ 1 InternalCoreClient.kt\ncom/salesforce/android/smi/core/internal/InternalCoreClient\n*L\n87#1:365\n87#1:366,3\n*E\n"})
public final class InternalCoreClient implements e {

    @Keep
    private static final d defaultLogger;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String s;
    private static final Logger t;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final rh0.c configuration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final fj0.b configService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ej0.c authorizationService;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final gj0.e restService;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final uh0.b serverSentEventsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final g conversationRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final p000vh0.d conversationEntryRepository;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final j sessionContextRepository;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final uh0.a readAcknowledger;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final wh0.b conversationEntryFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MultimediaClient multimediaClient;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final h0<sh0.a> events;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final StateFlow<kn0.c> networkConnectivityState;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final i<kn0.c> networkConnectivityStatusFlow;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final h0<bj0.a.AbstractC0004a> realtimeConnectionState;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final String salesforceAuthenticationRequestPath;

    /* JADX INFO: renamed from: com.salesforce.android.smi.core.internal.InternalCoreClient$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/salesforce/android/smi/core/internal/InternalCoreClient$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lrh0/c;", "coreConfiguration", "Lrh0/e;", "a", "(Landroid/content/Context;Lrh0/c;)Lrh0/e;", "", "TAG", "Ljava/lang/String;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "logger", "Ljava/util/logging/Logger;", "SALESFORCE_AUTH_ENDPOINT", "SALESFORCE_AUTH_API_VERSION", "Lwh0/d;", "defaultLogger", "Lwh0/d;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(Context context, rh0.c coreConfiguration) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(coreConfiguration, "coreConfiguration");
            InternalCoreClient.t.log(Level.INFO, "Creating new CoreClient instance\n" + coreConfiguration);
            c.Companion aVar = c.INSTANCE;
            aVar.e();
            c cVarH = aVar.h(new Pair(context, coreConfiguration));
            MultimediaCoreExtension multimediaExtension = coreConfiguration.getMultimediaExtension();
            MultimediaClient multimediaClient = null;
            if (multimediaExtension != null) {
                if (Intrinsics.areEqual(multimediaExtension.getVersion(), "1.11.0")) {
                    multimediaClient = multimediaExtension.multimediaClient(context);
                } else {
                    InternalCoreClient.t.log(Level.WARNING, "Multimedia version mismatch. Multimedia: " + multimediaExtension.getVersion() + ", Core: 1.11.0");
                }
            }
            return new InternalCoreClient(coreConfiguration, cVarH.T(), cVarH.V(), cVarH.G(), cVarH.W(), cVarH.X(), cVarH.L(), cVarH.J(), cVarH.Y(), cVarH.U(), cVarH.I(), cVarH.R(), cVarH.O(), multimediaClient);
        }

        private Companion() {
        }
    }

    static {
        String name = InternalCoreClient.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        s = name;
        t = Logger.getLogger(name);
        defaultLogger = d.a;
    }

    public InternalCoreClient(rh0.c cVar, kn0.e eVar, fj0.b bVar, ej0.c cVar2, gj0.e eVar2, uh0.b bVar2, g gVar, p000vh0.d dVar, j jVar, uh0.a aVar, wh0.b bVar3, aj0.e eVar3, a aVar2, MultimediaClient multimediaClient) throws UnsupportedEncodingException {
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
        Intrinsics.checkNotNullParameter(eVar3, "install");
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
        this.networkConnectivityState = k.c(s0.a(kn0.c.Unknown));
        this.networkConnectivityStatusFlow = eVar.g();
        this.realtimeConnectionState = bVar2.a();
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("developerName", getConfiguration().getDeveloperName()), TuplesKt.to(Auth.CAPABILITIES_KEY, eVar3.getCapabilitiesVersion()), TuplesKt.to("deviceId", eVar3.getDeviceId()), TuplesKt.to("platformType", "Mobile"), TuplesKt.to("appName", StringsKt.substring(new Regex("\\s|-").replace(eVar3.getAppName(), "_"), RangesKt.until(0, Math.min(eVar3.getAppName().length(), 40)))), TuplesKt.to("os", eVar3.d()), TuplesKt.to("osVersion", eVar3.e()), TuplesKt.to("clientVersion", eVar3.c()), TuplesKt.to("deviceType", eVar3.a()), TuplesKt.to("apiVersion", "v1")});
        ArrayList arrayList = new ArrayList(mapMapOf.size());
        for (Map.Entry entry : mapMapOf.entrySet()) {
            arrayList.add(entry.getKey() + "=" + URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        this.salesforceAuthenticationRequestPath = "/miaw/auth/accesstoken?" + CollectionsKt.joinToString$default(arrayList, "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @Override // rh0.e
    public Object a(Continuation<? super Result<RemoteConfiguration>> continuation) {
        return this.configService.g(continuation);
    }

    @Override // rh0.e
    public Object b(Continuation<? super Result<BusinessHoursInfo>> continuation) {
        return this.configService.f(continuation);
    }

    @Override // rh0.e
    public i<kn0.c> c() {
        return this.networkConnectivityStatusFlow;
    }

    @Override // rh0.e
    public rh0.d d(UUID conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new th0.b(conversationId, this.restService, this.conversationRepository, this.conversationEntryRepository, this.sessionContextRepository, this.readAcknowledger, this.conversationEntryFactory, h());
    }

    @Override // rh0.e
    public void destroy() {
        stop();
        c.INSTANCE.e();
    }

    @Override // rh0.e
    public void e(p0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.serverSentEventsManager.w(scope);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public rh0.c getConfiguration() {
        return this.configuration;
    }

    public h0<sh0.a> h() {
        return this.events;
    }

    @Override // rh0.e
    public void stop() {
        this.serverSentEventsManager.x();
    }
}
