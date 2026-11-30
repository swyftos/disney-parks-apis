package com.disney.id.android.core.scalp;

import android.content.Context;
import androidx.work.s0;
import androidx.work.t0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.SiteConfigExtensionsKt;
import com.disney.id.android.model.GetSiteConfigResponse;
import com.disney.id.android.model.Recaptcha;
import com.disney.id.android.model.Security;
import com.disney.id.android.model.SiteConfig;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.NetworkResponse;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.network.OrchestrationResponse;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.google.gson.JsonSyntaxException;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0001\u0018\u0000 N2\u00020\u0001:\u0001NBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020$2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020!2\u0006\u0010'\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020!H\u0016¢\u0006\u0004\b,\u0010#J\u001a\u0010.\u001a\u00020$2\b\u0010-\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0004\b.\u0010&J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u0011\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020/H\u0016¢\u0006\u0004\b5\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010=R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010>R\"\u0010?\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u00101\"\u0004\bB\u0010CR$\u0010D\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0014\u0010K\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u00104R\u0014\u0010M\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u00101¨\u0006O"}, d2 = {"Lcom/disney/id/android/core/scalp/SCALPController;", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "Landroid/content/Context;", "appContext", "Lcom/disney/id/android/storage/LocalStorage;", "unsecureStorage", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lcom/disney/id/android/network/OrchestrationGraphService;", "graphService", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "siteConfigHolder", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lkotlinx/coroutines/p0;", "defaultScope", "Lcom/disney/id/android/network/ConnectivityMonitor;", "connectivityMonitor", "<init>", "(Landroid/content/Context;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/core/configuration/IdentityConfig;Lcom/disney/id/android/network/OrchestrationGraphService;Lcom/disney/id/android/core/scalp/SiteConfigHolder;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/logging/Stumper;Lkotlinx/coroutines/p0;Lcom/disney/id/android/network/ConnectivityMonitor;)V", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "Lkotlinx/coroutines/f2;", "refreshSiteConfigAsync", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lkotlinx/coroutines/f2;", "Lcom/disney/id/android/network/NetworkResponse$Success;", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/GetSiteConfigResponse;", "Lcom/disney/id/android/model/SiteConfig;", "parseData", "(Lcom/disney/id/android/network/NetworkResponse$Success;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/model/SiteConfig;", "", "cancelPeriodicWorker", "()V", "Lcom/disney/id/android/core/scalp/SiteConfigResult;", "initializeSiteConfigHolder", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "siteConfig", "cacheConfig", "(Lcom/disney/id/android/model/SiteConfig;Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "readCachedConfig", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/model/SiteConfig;", "removeCachedConfig", "passedInTelemetryEventKey", "fetchSiteConfig", "", "isBiometricEnabledForClient", "()Z", "", "recaptchaSiteKey", "()Ljava/lang/String;", "isRecaptchaEnabled", "Landroid/content/Context;", "Lcom/disney/id/android/storage/LocalStorage;", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "Lcom/disney/id/android/network/OrchestrationGraphService;", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "Lcom/disney/id/android/telemetry/Telemetry;", "Lcom/disney/id/android/core/logging/Stumper;", "Lkotlinx/coroutines/p0;", "Lcom/disney/id/android/network/ConnectivityMonitor;", "needsRefresh", "Z", "getNeedsRefresh$IdentitySDK_release", "setNeedsRefresh$IdentitySDK_release", "(Z)V", "refreshJob", "Lkotlinx/coroutines/f2;", "getRefreshJob$IdentitySDK_release", "()Lkotlinx/coroutines/f2;", "setRefreshJob$IdentitySDK_release", "(Lkotlinx/coroutines/f2;)V", "getConfigKey", "configKey", "getCachedConfigExists", "cachedConfigExists", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSiteConfigController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SiteConfigController.kt\ncom/disney/id/android/core/scalp/SCALPController\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 3 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 4 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 5 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n91#2:296\n111#2:297\n277#3,9:298\n15#4,3:307\n18#4,6:311\n282#5:310\n1869#6,2:317\n*S KotlinDebug\n*F\n+ 1 SiteConfigController.kt\ncom/disney/id/android/core/scalp/SCALPController\n*L\n164#1:296\n168#1:297\n186#1:298,9\n186#1:307,3\n186#1:311,6\n186#1:310\n285#1:317,2\n*E\n"})
public final class SCALPController implements SiteConfigController {

    @NotNull
    private static final String CONFIG_PREFIX = "SCALP";

    @NotNull
    private static final String TAG = "SiteConfigController";

    @NotNull
    private final Context appContext;

    @NotNull
    private final ConnectivityMonitor connectivityMonitor;

    @NotNull
    private final p0 defaultScope;

    @NotNull
    private final OrchestrationGraphService graphService;

    @NotNull
    private final IdentityConfig identityConfig;
    private boolean needsRefresh;

    @Nullable
    private f2 refreshJob;

    @NotNull
    private final SiteConfigHolder siteConfigHolder;

    @NotNull
    private final Stumper stumper;

    @NotNull
    private final Telemetry telemetry;

    @NotNull
    private final LocalStorage unsecureStorage;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.core.scalp.SCALPController$fetchSiteConfig$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.scalp.SCALPController", f = "SiteConfigController.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {187, 309, 187}, m = "fetchSiteConfig", n = {"passedInTelemetryEventKey", "serviceTelemetryEventKey", "query", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-SCALPController$fetchSiteConfig$siteConfigGraphResponse$1", "passedInTelemetryEventKey", "serviceTelemetryEventKey", "query", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "passedInTelemetryEventKey", "serviceTelemetryEventKey", "query", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-SCALPController$fetchSiteConfig$siteConfigGraphResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SCALPController.this.fetchSiteConfig(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.scalp.SCALPController$initializeSiteConfigHolder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.scalp.SCALPController", f = "SiteConfigController.kt", i = {0}, l = {154}, m = "initializeSiteConfigHolder", n = {"telemetryEventKey"}, s = {"L$0"})
    static final class C01121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01121(Continuation<? super C01121> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SCALPController.this.initializeSiteConfigHolder(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.scalp.SCALPController$refreshSiteConfigAsync$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.core.scalp.SCALPController$refreshSiteConfigAsync$1", f = "SiteConfigController.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
    static final class C01131 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TelemetryEventKey $telemetryEventKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01131(TelemetryEventKey telemetryEventKey, Continuation<? super C01131> continuation) {
            super(2, continuation);
            this.$telemetryEventKey = telemetryEventKey;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SCALPController.this.new C01131(this.$telemetryEventKey, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SCALPController sCALPController = SCALPController.this;
                TelemetryEventKey telemetryEventKey = this.$telemetryEventKey;
                this.label = 1;
                if (sCALPController.fetchSiteConfig(telemetryEventKey, this) == coroutine_suspended) {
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

    public SCALPController(@NotNull Context context, @NotNull LocalStorage localStorage, @NotNull IdentityConfig identityConfig, @NotNull OrchestrationGraphService orchestrationGraphService, @NotNull SiteConfigHolder siteConfigHolder, @NotNull Telemetry telemetry, @NotNull Stumper stumper, @NotNull p0 p0Var, @NotNull ConnectivityMonitor connectivityMonitor) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(localStorage, "unsecureStorage");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(orchestrationGraphService, "graphService");
        Intrinsics.checkNotNullParameter(siteConfigHolder, "siteConfigHolder");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(p0Var, "defaultScope");
        Intrinsics.checkNotNullParameter(connectivityMonitor, "connectivityMonitor");
        this.appContext = context;
        this.unsecureStorage = localStorage;
        this.identityConfig = identityConfig;
        this.graphService = orchestrationGraphService;
        this.siteConfigHolder = siteConfigHolder;
        this.telemetry = telemetry;
        this.stumper = stumper;
        this.defaultScope = p0Var;
        this.connectivityMonitor = connectivityMonitor;
        this.needsRefresh = true;
        cancelPeriodicWorker();
    }

    private final void cancelPeriodicWorker() throws ExecutionException, InterruptedException {
        t0 t0VarA = t0.a.a(this.appContext);
        t0VarA.c("com.oneid.scalpPeriodicWorker");
        Stumper.i$default(this.stumper, TAG, "Cancelled periodic work by name com.oneid.scalpPeriodicWorker", null, null, 12, null);
        Object obj = t0VarA.m("com.oneid.scalpPeriodicWorker").get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            Stumper.i$default(this.stumper, TAG, String.valueOf((s0) it.next()), null, null, 12, null);
        }
    }

    private final String getConfigKey() {
        return "SCALP." + this.identityConfig.getClientId() + APCommerceConstants.POINT + this.identityConfig.getEnvironment() + APCommerceConstants.POINT + this.identityConfig.getLanguage();
    }

    private final SiteConfig parseData(NetworkResponse.Success<OrchestrationResponse<GetSiteConfigResponse>> success, TelemetryEventKey telemetryEventKey) {
        try {
            GetSiteConfigResponse data = success.getBody().getData();
            SiteConfig graphSiteConfig = data != null ? data.getGraphSiteConfig() : null;
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, null, null, "httpstatus(" + success.getCode() + ")", null, null, 54, null);
            if (graphSiteConfig != null) {
                return graphSiteConfig;
            }
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_INVALID_RESPONSE, "httpstatus(" + success.getCode() + "),missing(data)", null, null, 48, null);
            Stumper.error$default(this.stumper, TAG, "Missing data", null, null, 12, null);
            return null;
        } catch (JsonSyntaxException e) {
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "invalid(" + e.getMessage() + ")", null, null, 48, null);
            Stumper.error$default(this.stumper, TAG, "Failed to deserialize data, " + e.getMessage(), null, null, 12, null);
            return null;
        }
    }

    private final f2 refreshSiteConfigAsync(TelemetryEventKey telemetryEventKey) {
        return i.d(this.defaultScope, g1.b(), (r0) null, new C01131(telemetryEventKey, null), 2, (Object) null);
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public void cacheConfig(@NotNull SiteConfig siteConfig, @Nullable TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(siteConfig, "siteConfig");
        this.unsecureStorage.put(getConfigKey(), siteConfig, SiteConfig.class, telemetryEventKey);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x0123  */
    /* JADX WARN: Code duplicated, block: B:27:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:28:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:35:0x0231  */
    /* JADX WARN: Code duplicated, block: B:36:0x0234  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0234 -> B:17:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.core.scalp.SiteConfigController
    @org.jetbrains.annotations.Nullable
    public java.lang.Object fetchSiteConfig(@org.jetbrains.annotations.Nullable com.disney.id.android.telemetry.TelemetryEventKey r36, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.disney.id.android.core.scalp.SiteConfigResult> r37) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.scalp.SCALPController.fetchSiteConfig(com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public boolean getCachedConfigExists() {
        return LocalStorage.contains$default(this.unsecureStorage, getConfigKey(), null, 2, null);
    }

    /* JADX INFO: renamed from: getNeedsRefresh$IdentitySDK_release, reason: from getter */
    public final boolean getNeedsRefresh() {
        return this.needsRefresh;
    }

    @Nullable
    /* JADX INFO: renamed from: getRefreshJob$IdentitySDK_release, reason: from getter */
    public final f2 getRefreshJob() {
        return this.refreshJob;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.id.android.core.scalp.SiteConfigController
    @Nullable
    public Object initializeSiteConfigHolder(@Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super SiteConfigResult> continuation) throws NoWhenBranchMatchedException {
        C01121 c01121;
        SiteConfigResult siteConfigResult;
        if (continuation instanceof C01121) {
            c01121 = (C01121) continuation;
            int i = c01121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01121.label = i - Integer.MIN_VALUE;
            } else {
                c01121 = new C01121(continuation);
            }
        } else {
            c01121 = new C01121(continuation);
        }
        Object objFetchSiteConfig = c01121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01121.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchSiteConfig);
            SiteConfig cachedConfig = readCachedConfig(telemetryEventKey);
            if (cachedConfig != null) {
                if (telemetryEventKey != null) {
                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, null, null, "config(cached)", null, null, 54, null);
                }
                if (this.needsRefresh) {
                    this.refreshJob = refreshSiteConfigAsync(telemetryEventKey);
                    this.needsRefresh = false;
                }
                siteConfigResult = new SiteConfigResult(cachedConfig, null);
            } else {
                c01121.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
                c01121.label = 1;
                objFetchSiteConfig = fetchSiteConfig(telemetryEventKey, c01121);
                if (objFetchSiteConfig == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.siteConfigHolder.setSiteConfig(siteConfigResult.getSiteConfig());
            return siteConfigResult;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objFetchSiteConfig);
        siteConfigResult = (SiteConfigResult) objFetchSiteConfig;
        this.needsRefresh = false;
        this.siteConfigHolder.setSiteConfig(siteConfigResult.getSiteConfig());
        return siteConfigResult;
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public boolean isBiometricEnabledForClient() {
        return SiteConfigExtensionsKt.getBiometricsEnabled(this.siteConfigHolder.getSiteConfig());
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public boolean isRecaptchaEnabled() {
        Security security;
        Recaptcha recaptcha;
        SiteConfig siteConfig = this.siteConfigHolder.getSiteConfig();
        if (siteConfig == null || (security = siteConfig.getSecurity()) == null || (recaptcha = security.getRecaptcha()) == null) {
            return false;
        }
        return Intrinsics.areEqual(recaptcha.getEnabled(), Boolean.TRUE);
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    @Nullable
    public SiteConfig readCachedConfig(@Nullable TelemetryEventKey telemetryEventKey) {
        return (SiteConfig) this.unsecureStorage.getOptional(getConfigKey(), null, SiteConfig.class, telemetryEventKey);
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    @Nullable
    public String recaptchaSiteKey() {
        Security security;
        Recaptcha recaptcha;
        SiteConfig siteConfig = this.siteConfigHolder.getSiteConfig();
        if (siteConfig == null || (security = siteConfig.getSecurity()) == null || (recaptcha = security.getRecaptcha()) == null) {
            return null;
        }
        return recaptcha.getSiteKey();
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public void removeCachedConfig() {
        LocalStorage.remove$default(this.unsecureStorage, getConfigKey(), null, 2, null);
    }

    public final void setNeedsRefresh$IdentitySDK_release(boolean z) {
        this.needsRefresh = z;
    }

    public final void setRefreshJob$IdentitySDK_release(@Nullable f2 f2Var) {
        this.refreshJob = f2Var;
    }
}
