package com.disney.id.android.core.scalp;

import android.content.Context;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.network.OrchestrationService;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.google.gson.JsonSyntaxException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: SiteConfigController.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u0000 42\u00020\u0001:\u00014BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0096@¢\u0006\u0002\u0010*J\u001a\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00152\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0014\u0010.\u001a\u0004\u0018\u00010\u00152\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010/\u001a\u00020,H\u0016J\u0012\u00100\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0018\u00101\u001a\u00020'2\b\u00102\u001a\u0004\u0018\u00010)H\u0096@¢\u0006\u0002\u0010*J\b\u00103\u001a\u00020,H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001b\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00065"}, d2 = {"Lcom/disney/id/android/core/scalp/SCALPController;", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "appContext", "Landroid/content/Context;", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "orchestrationService", "Lcom/disney/id/android/network/OrchestrationService;", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/content/Context;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/core/configuration/IdentityConfig;Lcom/disney/id/android/network/OrchestrationService;Lcom/disney/id/android/core/scalp/SiteConfigHolder;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/logging/Stumper;Lkotlinx/coroutines/CoroutineScope;)V", "configKey", "", "getConfigKey", "()Ljava/lang/String;", "cachedConfigExists", "", "getCachedConfigExists", "()Z", "needsRefresh", "getNeedsRefresh$IdentitySDK_release", "setNeedsRefresh$IdentitySDK_release", "(Z)V", "refreshJob", "Lkotlinx/coroutines/Job;", "getRefreshJob$IdentitySDK_release", "()Lkotlinx/coroutines/Job;", "setRefreshJob$IdentitySDK_release", "(Lkotlinx/coroutines/Job;)V", "initializeSiteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigResult;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheConfig", "", "configJSON", "readCachedConfig", "removeCachedConfig", "refreshSiteConfigAsync", "fetchSiteConfig", "passedInTelemetryEventKey", "cancelPeriodicWorker", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SCALPController implements SiteConfigController {
    private static final String CONFIG_PREFIX = "SCALP";
    private static final String TAG = "SiteConfigController";
    private final Context appContext;
    private final CoroutineScope defaultScope;
    private final IdentityConfig identityConfig;
    private boolean needsRefresh;
    private final OrchestrationService orchestrationService;
    private Job refreshJob;
    private final SiteConfigHolder siteConfigHolder;
    private final Stumper stumper;
    private final Telemetry telemetry;
    private final LocalStorage unsecureStorage;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.core.scalp.SCALPController$fetchSiteConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: SiteConfigController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.core.scalp.SCALPController", f = "SiteConfigController.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {168, 284, 168}, m = "fetchSiteConfig", n = {"passedInTelemetryEventKey", "serviceTelemetryEventKey", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-SCALPController$fetchSiteConfig$siteConfigResponse$1", "passedInTelemetryEventKey", "serviceTelemetryEventKey", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "passedInTelemetryEventKey", "serviceTelemetryEventKey", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-SCALPController$fetchSiteConfig$siteConfigResponse$1"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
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
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SCALPController.this.fetchSiteConfig(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.scalp.SCALPController$initializeSiteConfigHolder$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SiteConfigController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.core.scalp.SCALPController", f = "SiteConfigController.kt", i = {0}, l = {124}, m = "initializeSiteConfigHolder", n = {"telemetryEventKey"}, s = {"L$0"})
    static final class C01131 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01131(Continuation<? super C01131> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SCALPController.this.initializeSiteConfigHolder(null, (Continuation) this);
        }
    }

    public SCALPController(Context context, LocalStorage localStorage, IdentityConfig identityConfig, OrchestrationService orchestrationService, SiteConfigHolder siteConfigHolder, Telemetry telemetry, Stumper stumper, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(localStorage, "unsecureStorage");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(orchestrationService, "orchestrationService");
        Intrinsics.checkNotNullParameter(siteConfigHolder, "siteConfigHolder");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(coroutineScope, "defaultScope");
        this.appContext = context;
        this.unsecureStorage = localStorage;
        this.identityConfig = identityConfig;
        this.orchestrationService = orchestrationService;
        this.siteConfigHolder = siteConfigHolder;
        this.telemetry = telemetry;
        this.stumper = stumper;
        this.defaultScope = coroutineScope;
        this.needsRefresh = true;
        cancelPeriodicWorker();
    }

    private final String getConfigKey() {
        return "SCALP." + this.identityConfig.getClientId() + "." + this.identityConfig.getEnvironment() + "." + this.identityConfig.getLanguage();
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public boolean getCachedConfigExists() {
        return LocalStorage.contains$default(this.unsecureStorage, getConfigKey(), null, 2, null);
    }

    /* JADX INFO: renamed from: getNeedsRefresh$IdentitySDK_release, reason: from getter */
    public final boolean getNeedsRefresh() {
        return this.needsRefresh;
    }

    public final void setNeedsRefresh$IdentitySDK_release(boolean z) {
        this.needsRefresh = z;
    }

    /* JADX INFO: renamed from: getRefreshJob$IdentitySDK_release, reason: from getter */
    public final Job getRefreshJob() {
        return this.refreshJob;
    }

    public final void setRefreshJob$IdentitySDK_release(Job job) {
        this.refreshJob = job;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public Object initializeSiteConfigHolder(TelemetryEventKey telemetryEventKey, Continuation<? super SiteConfigResult> continuation) throws NoWhenBranchMatchedException {
        C01131 c01131;
        TelemetryEventKey telemetryEventKey2;
        TelemetryEventKey telemetryEventKey3;
        SiteConfigResult siteConfigResult;
        if (continuation instanceof C01131) {
            c01131 = (C01131) continuation;
            if ((c01131.label & Integer.MIN_VALUE) != 0) {
                c01131.label -= Integer.MIN_VALUE;
            } else {
                c01131 = new C01131(continuation);
            }
        } else {
            c01131 = new C01131(continuation);
        }
        Object objFetchSiteConfig = c01131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01131.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objFetchSiteConfig);
                String cachedConfig = readCachedConfig(telemetryEventKey);
                if (cachedConfig != null) {
                    if (telemetryEventKey != null) {
                        telemetryEventKey3 = telemetryEventKey;
                        Telemetry.appendCodes$default(this.telemetry, telemetryEventKey3, null, null, "config(cached)", 6, null);
                    } else {
                        telemetryEventKey3 = telemetryEventKey;
                    }
                    if (this.needsRefresh) {
                        this.refreshJob = refreshSiteConfigAsync(telemetryEventKey3);
                        this.needsRefresh = false;
                    }
                    siteConfigResult = new SiteConfigResult(cachedConfig, null);
                } else {
                    c01131.L$0 = telemetryEventKey;
                    c01131.label = 1;
                    objFetchSiteConfig = fetchSiteConfig(telemetryEventKey, c01131);
                    if (objFetchSiteConfig == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    telemetryEventKey2 = telemetryEventKey;
                }
                this.siteConfigHolder.setRawSiteConfig(siteConfigResult.getSiteConfig());
                return siteConfigResult;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            telemetryEventKey2 = (TelemetryEventKey) c01131.L$0;
            ResultKt.throwOnFailure(objFetchSiteConfig);
            this.siteConfigHolder.setRawSiteConfig(siteConfigResult.getSiteConfig());
            return siteConfigResult;
        } catch (JsonSyntaxException e) {
            if (telemetryEventKey3 != null) {
                this.telemetry.appendCodes(telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e + ")");
            }
            return siteConfigResult;
        }
        this.needsRefresh = false;
        telemetryEventKey3 = telemetryEventKey2;
        siteConfigResult = (SiteConfigResult) objFetchSiteConfig;
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public void cacheConfig(String configJSON, TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(configJSON, "configJSON");
        this.unsecureStorage.put(getConfigKey(), configJSON, String.class, telemetryEventKey);
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public String readCachedConfig(TelemetryEventKey telemetryEventKey) {
        return (String) this.unsecureStorage.getOptional(getConfigKey(), null, String.class, telemetryEventKey);
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public void removeCachedConfig() {
        LocalStorage.remove$default(this.unsecureStorage, getConfigKey(), null, 2, null);
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.scalp.SCALPController$refreshSiteConfigAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SiteConfigController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.core.scalp.SCALPController$refreshSiteConfigAsync$1", f = "SiteConfigController.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
    static final class C01141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TelemetryEventKey $telemetryEventKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01141(TelemetryEventKey telemetryEventKey, Continuation<? super C01141> continuation) {
            super(2, continuation);
            this.$telemetryEventKey = telemetryEventKey;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SCALPController.this.new C01141(this.$telemetryEventKey, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (SCALPController.this.fetchSiteConfig(this.$telemetryEventKey, (Continuation) this) == coroutine_suspended) {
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

    private final Job refreshSiteConfigAsync(TelemetryEventKey telemetryEventKey) {
        return BuildersKt.launch$default(this.defaultScope, Dispatchers.getIO(), (CoroutineStart) null, new C01141(telemetryEventKey, null), 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:24:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:27:0x0150  */
    /* JADX WARN: Code duplicated, block: B:30:0x016b  */
    /* JADX WARN: Code duplicated, block: B:32:0x017c  */
    /* JADX WARN: Code duplicated, block: B:35:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x01c1 -> B:36:0x01cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.core.scalp.SiteConfigController
    public java.lang.Object fetchSiteConfig(com.disney.id.android.telemetry.TelemetryEventKey r31, kotlin.coroutines.Continuation<? super com.disney.id.android.core.scalp.SiteConfigResult> r32) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.scalp.SCALPController.fetchSiteConfig(com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void cancelPeriodicWorker() {
        WorkManager companion = WorkManager.Companion.getInstance(this.appContext);
        companion.cancelUniqueWork("com.oneid.scalpPeriodicWorker");
        Stumper.i$default(this.stumper, TAG, "Cancelled periodic work by name com.oneid.scalpPeriodicWorker", null, null, 12, null);
        Object obj = companion.getWorkInfosForUniqueWork("com.oneid.scalpPeriodicWorker").get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            Stumper.i$default(this.stumper, TAG, String.valueOf((WorkInfo) it.next()), null, null, 12, null);
        }
    }
}
