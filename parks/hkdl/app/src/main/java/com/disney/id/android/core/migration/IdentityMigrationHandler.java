package com.disney.id.android.core.migration;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.id.android.Identity;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.GuestWrapper;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.core.version.LibraryVersion;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.model.ExchangeLegacyTokenResponse;
import com.disney.id.android.model.LegacyTokenResponse;
import com.disney.id.android.model.MigrateTokenResult;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.NetworkResponse;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.network.OrchestrationResponse;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 A2\u00020\u0001:\u0001ABG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J\u001e\u0010/\u001a\u00020-2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020'H\u0082@¢\u0006\u0002\u00103J \u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000101H\u0082@¢\u0006\u0002\u00109J,\u0010:\u001a\u0004\u0018\u00010;*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0=0<2\u0006\u0010?\u001a\u0002012\b\u0010@\u001a\u0004\u0018\u000101H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/disney/id/android/core/migration/IdentityMigrationHandler;", "Lcom/disney/id/android/core/migration/MigrationHandler;", "appContext", "Landroid/content/Context;", "graphService", "Lcom/disney/id/android/network/OrchestrationGraphService;", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "unsecureStorage", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "connectivityMonitor", "Lcom/disney/id/android/network/ConnectivityMonitor;", "<init>", "(Landroid/content/Context;Lcom/disney/id/android/network/OrchestrationGraphService;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/core/configuration/IdentityConfig;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/network/ConnectivityMonitor;)V", "getAppContext", "()Landroid/content/Context;", "getGraphService", "()Lcom/disney/id/android/network/OrchestrationGraphService;", "getSecureStorage", "()Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage", "getIdentityConfig", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "getTelemetry", "()Lcom/disney/id/android/telemetry/Telemetry;", "getStumper", "()Lcom/disney/id/android/core/logging/Stumper;", "getConnectivityMonitor", "()Lcom/disney/id/android/network/ConnectivityMonitor;", "legacyLocalStorage", "Landroid/content/SharedPreferences;", "legacyExposedStorage", "legacyTrackerStorage", "swidKey", "", "guestKey", "biometricsOptOutKey", "gson", "Lcom/google/gson/Gson;", "migrate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v4tov5Migration", "eventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "migrationInfo", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateToken", "Lcom/disney/id/android/model/MigrateTokenResult;", "migrationGuest", "Lcom/disney/id/android/core/guest/Guest;", "telemetryEventKey", "(Lcom/disney/id/android/core/guest/Guest;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseData", "Lcom/disney/id/android/core/token/TokenResponse;", "Lcom/disney/id/android/network/NetworkResponse$Success;", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/ExchangeLegacyTokenResponse;", "serviceEventKey", "apiEventKey", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMigrationHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrationHandler.kt\ncom/disney/id/android/core/migration/IdentityMigrationHandler\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 7 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 8 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n*L\n1#1,328:1\n91#2:329\n91#2:330\n111#2:331\n91#2:338\n91#2:339\n91#2:340\n91#2:341\n91#2:342\n91#2:343\n91#2:344\n91#2:345\n91#2:347\n91#2:368\n1#3:332\n774#4:333\n865#4,2:334\n1869#4,2:336\n216#5:346\n217#5:348\n220#6,9:349\n15#7,3:358\n18#7,6:362\n225#8:361\n*S KotlinDebug\n*F\n+ 1 MigrationHandler.kt\ncom/disney/id/android/core/migration/IdentityMigrationHandler\n*L\n85#1:329\n86#1:330\n91#1:331\n120#1:338\n121#1:339\n131#1:340\n140#1:341\n152#1:342\n161#1:343\n171#1:344\n182#1:345\n204#1:347\n291#1:368\n108#1:333\n108#1:334,2\n110#1:336,2\n200#1:346\n200#1:348\n270#1:349,9\n270#1:358,3\n270#1:362,6\n270#1:361\n*E\n"})
public final class IdentityMigrationHandler implements MigrationHandler {
    private static final String DEVICE_REGEX = "^device_[A-Za-z0-9+/]+={0,2}$";
    public static final String LAST_UPDATED_VERSION_KEY = "lastUpdatedVersion";
    public static final String LEGACY_BIOMETRIC_OPT_OUT_KEY = "biometricsOptOut";
    public static final String LEGACY_EXPOSED_STORAGE = "oneid_shared_prefs";
    public static final String LEGACY_INSTALL_ID_KEY = "install_id_key";
    public static final String LEGACY_LOCAL_STORAGE = "oneid_storage";
    public static final String LEGACY_PASSWORD_KEY = "password";
    public static final String LEGACY_PASSWORD_STAGING_KEY = "stagingPassword";
    public static final String LEGACY_SWID_KEY = "com.oneid.swid";
    public static final String LEGACY_TRACKER_STORAGE = "OneIDTracker";
    public static final String LEGACY_USERNAME_KEY = "username";
    private static final String TAG = "MigrationHandler";
    private final Context appContext;
    private final String biometricsOptOutKey;
    private final ConnectivityMonitor connectivityMonitor;
    private final OrchestrationGraphService graphService;
    private final Gson gson;
    private final String guestKey;
    private final IdentityConfig identityConfig;
    private final SharedPreferences legacyExposedStorage;
    private final SharedPreferences legacyLocalStorage;
    private final SharedPreferences legacyTrackerStorage;
    private final LocalStorage secureStorage;
    private final Stumper stumper;
    private final String swidKey;
    private final Telemetry telemetry;
    private final LocalStorage unsecureStorage;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.core.migration.IdentityMigrationHandler$migrate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.migration.IdentityMigrationHandler", f = "MigrationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {114}, m = "migrate", n = {"legacyVersionString", "currentVersionString", "currentVersion", "legacyVersion", "identityTSKey", "migrationInfo", "migrationEventKey", "lastIdentityTimestamp", "legacyTimestamp", "isMigrationNeeded"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "J$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityMigrationHandler.this.migrate(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.migration.IdentityMigrationHandler$migrateToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.migration.IdentityMigrationHandler", f = "MigrationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {271, 342, 271}, m = "migrateToken", n = {"migrationGuest", "telemetryEventKey", "serviceEventKey", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "accessToken", "swid", "query", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityMigrationHandler$migrateToken$response$1", "migrationGuest", "telemetryEventKey", "serviceEventKey", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "accessToken", "swid", "query", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "migrationGuest", "telemetryEventKey", "serviceEventKey", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "accessToken", "swid", "query", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityMigrationHandler$migrateToken$response$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C02151 extends ContinuationImpl {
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
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02151(Continuation<? super C02151> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityMigrationHandler.this.migrateToken(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.migration.IdentityMigrationHandler$v4tov5Migration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.migration.IdentityMigrationHandler", f = "MigrationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {181}, m = "v4tov5Migration", n = {"eventKey", "migrationInfo", UXProxyConstants.Telemetry.RESULT_KEY, "error", "guest", "migratedGuest", "$i$a$-let-IdentityMigrationHandler$v4tov5Migration$12"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"})
    static final class C02161 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C02161(Continuation<? super C02161> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityMigrationHandler.this.v4tov5Migration(null, null, this);
        }
    }

    public IdentityMigrationHandler(Context context, OrchestrationGraphService orchestrationGraphService, LocalStorage localStorage, LocalStorage localStorage2, IdentityConfig identityConfig, Telemetry telemetry, Stumper stumper, ConnectivityMonitor connectivityMonitor) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(orchestrationGraphService, "graphService");
        Intrinsics.checkNotNullParameter(localStorage, "secureStorage");
        Intrinsics.checkNotNullParameter(localStorage2, "unsecureStorage");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(connectivityMonitor, "connectivityMonitor");
        this.appContext = context;
        this.graphService = orchestrationGraphService;
        this.secureStorage = localStorage;
        this.unsecureStorage = localStorage2;
        this.identityConfig = identityConfig;
        this.telemetry = telemetry;
        this.stumper = stumper;
        this.connectivityMonitor = connectivityMonitor;
        this.legacyLocalStorage = LegacyEncryptedSharedPreferences.INSTANCE.getSharedPreferences(context, LEGACY_LOCAL_STORAGE);
        SharedPreferences sharedPreferences = context.getSharedPreferences(LEGACY_EXPOSED_STORAGE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.legacyExposedStorage = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("OneIDTracker", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
        this.legacyTrackerStorage = sharedPreferences2;
        this.swidKey = identityConfig.getClientId() + ".swid";
        this.guestKey = identityConfig.getClientId() + ".guest";
        this.biometricsOptOutKey = identityConfig.getClientId() + ".biometricsOptOut";
        this.gson = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x024a  */
    /* JADX WARN: Code duplicated, block: B:53:0x024d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0270  */
    /* JADX WARN: Code duplicated, block: B:58:0x0283  */
    /* JADX WARN: Code duplicated, block: B:60:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x02ef -> B:17:0x00b5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object migrateToken(com.disney.id.android.core.guest.Guest r31, com.disney.id.android.telemetry.TelemetryEventKey r32, kotlin.coroutines.Continuation<? super com.disney.id.android.model.MigrateTokenResult> r33) {
        /*
            Method dump skipped, instruction units count: 1206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.migration.IdentityMigrationHandler.migrateToken(com.disney.id.android.core.guest.Guest, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final TokenResponse parseData(NetworkResponse.Success<OrchestrationResponse<ExchangeLegacyTokenResponse>> success, TelemetryEventKey telemetryEventKey, TelemetryEventKey telemetryEventKey2) {
        LegacyTokenResponse exchangeLegacyToken;
        TokenResponse token;
        ExchangeLegacyTokenResponse data = success.getBody().getData();
        if (data != null && (exchangeLegacyToken = data.getExchangeLegacyToken()) != null && (token = exchangeLegacyToken.getToken()) != null) {
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, null, null, "httpstatus(" + success.getCode() + ")", null, null, 54, null);
            return token;
        }
        Telemetry telemetry = this.telemetry;
        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR;
        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_MISSING_TOKEN;
        Telemetry.appendCodes$default(telemetry, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "httpstatus(" + success.getCode() + "),missing(token)", null, null, 48, null);
        if (telemetryEventKey2 != null) {
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, telemetryErrorCategory, telemetryErrorCode, "missing(token)", null, null, 48, null);
        }
        Stumper.e$default(this.stumper, TAG, "Missing migrated token data", null, null, 12, null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x024b A[Catch: all -> 0x029e, TryCatch #2 {all -> 0x029e, blocks: (B:47:0x0232, B:49:0x024b, B:51:0x0286, B:50:0x0261), top: B:74:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0261 A[Catch: all -> 0x029e, TryCatch #2 {all -> 0x029e, blocks: (B:47:0x0232, B:49:0x024b, B:51:0x0286, B:50:0x0261), top: B:74:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0340  */
    /* JADX WARN: Code duplicated, block: B:66:0x0355  */
    /* JADX WARN: Code duplicated, block: B:77:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x02f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x024b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0261, please report this as an issue */
    public final Object v4tov5Migration(TelemetryEventKey telemetryEventKey, String str, Continuation<? super Unit> continuation) {
        C02161 c02161;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        Guest guest;
        TelemetryEventKey telemetryEventKey2;
        Regex regex;
        String key;
        Object value;
        MigrateTokenResult migrateTokenResult;
        TelemetryEventKey telemetryEventKey3 = telemetryEventKey;
        if (continuation instanceof C02161) {
            c02161 = (C02161) continuation;
            int i = c02161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02161.label = i - Integer.MIN_VALUE;
            } else {
                c02161 = new C02161(continuation);
            }
        } else {
            c02161 = new C02161(continuation);
        }
        Object objMigrateToken = c02161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02161.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objMigrateToken);
            objectRef = new Ref.ObjectRef();
            objectRef.element = str;
            booleanRef = new Ref.BooleanRef();
            String string = this.legacyTrackerStorage.getString("install_id_key", null);
            if (string != null) {
                this.unsecureStorage.put(IdentityTelemetry.INSTALL_ID_KEY, string, String.class, telemetryEventKey3);
                objectRef.element = objectRef.element + ",sdkinstallid(success)";
            } else {
                Stumper.e$default(this.stumper, TAG, "migration missing install Id", null, null, 12, null);
                booleanRef.element = true;
                objectRef.element = objectRef.element + ",sdkinstallid(missing)";
            }
            String string2 = this.legacyLocalStorage.getString(LEGACY_SWID_KEY, null);
            if (string2 != null) {
                this.unsecureStorage.put(this.swidKey, string2, String.class, telemetryEventKey3);
                objectRef.element = objectRef.element + ",swid(success)";
            } else {
                Stumper.e$default(this.stumper, TAG, "migration missing swid", null, null, 12, null);
                booleanRef.element = true;
                objectRef.element = objectRef.element + ",swid(missing)";
            }
            String string3 = this.legacyLocalStorage.getString("password", null);
            if (string3 != null) {
                this.secureStorage.put(LEGACY_PASSWORD_STAGING_KEY, string3, String.class, telemetryEventKey3);
                objectRef.element = objectRef.element + ",password(success)";
            } else {
                Stumper.d$default(this.stumper, TAG, "migration missing password", null, null, 12, null);
                objectRef.element = objectRef.element + ",password(missing)";
            }
            String string4 = this.legacyLocalStorage.getString(LEGACY_USERNAME_KEY, null);
            if (string4 != null) {
                this.secureStorage.put(IdentityBiometricSupport.LOGIN_VALUE, string4, String.class, telemetryEventKey3);
                objectRef.element = objectRef.element + ",username(success)";
            } else {
                Stumper.d$default(this.stumper, TAG, "migration missing username", null, null, 12, null);
                objectRef.element = objectRef.element + ",username(missing)";
            }
            String string5 = this.legacyLocalStorage.getString("biometricsOptOut", null);
            if (string5 != null) {
                LocalStorage localStorage = this.secureStorage;
                String str2 = this.biometricsOptOutKey;
                Gson gson = this.gson;
                localStorage.put(str2, gson == null ? gson.toJson(string5) : GsonInstrumentation.toJson(gson, string5), String.class, telemetryEventKey3);
                objectRef.element = objectRef.element + ",biometricOptOut(success)";
            } else {
                Stumper.e$default(this.stumper, TAG, "migration missing biometricOptOut", null, null, 12, null);
                objectRef.element = objectRef.element + ",biometricOptOut(missing)";
            }
            String string6 = this.legacyLocalStorage.getString(this.guestKey, null);
            if (string6 != null) {
                try {
                    guest = (Guest) GsonInstrumentation.fromJson(new Gson(), string6, Guest.class);
                    Intrinsics.checkNotNull(guest);
                    c02161.L$0 = telemetryEventKey3;
                    c02161.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    c02161.L$2 = objectRef;
                    c02161.L$3 = booleanRef;
                    c02161.L$4 = SpillingKt.nullOutSpilledVariable(string6);
                    c02161.L$5 = guest;
                    c02161.I$0 = 0;
                    c02161.label = 1;
                    objMigrateToken = migrateToken(guest, telemetryEventKey3, c02161);
                    if (objMigrateToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef2 = booleanRef;
                    migrateTokenResult = (MigrateTokenResult) objMigrateToken;
                    LocalStorage localStorage2 = this.secureStorage;
                    String str3 = this.guestKey;
                    Intrinsics.checkNotNull(guest);
                    localStorage2.put(str3, new GuestWrapper(guest), GuestWrapper.class, telemetryEventKey3);
                    if (migrateTokenResult.getError() == null) {
                        objectRef.element = objectRef.element + ",token(success)";
                    } else {
                        String code = migrateTokenResult.getError().getCode();
                        objectRef.element = objectRef.element + ",token(failedToMigrate(" + code + "))";
                    }
                    objectRef.element = objectRef.element + ",guest(success)";
                    booleanRef = booleanRef2;
                } catch (Throwable unused) {
                    booleanRef2 = booleanRef;
                    objectRef.element = objectRef.element + ",guest(error)";
                    booleanRef = booleanRef2;
                    telemetryEventKey2 = telemetryEventKey3;
                    regex = new Regex(DEVICE_REGEX);
                    Map<String, ?> all = this.legacyLocalStorage.getAll();
                    Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        key = entry.getKey();
                        value = entry.getValue();
                        Intrinsics.checkNotNull(key);
                        if (regex.matches(key)) {
                            this.secureStorage.put(IdentitySession.LEGACY_DEVICEID_KEY, String.valueOf(value), String.class, telemetryEventKey2);
                            objectRef.element = objectRef.element + "," + key + "(success)";
                        }
                    }
                    if (booleanRef.element) {
                        Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, (String) objectRef.element, null, null, 48, null);
                    } else {
                        Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, null, null, (String) objectRef.element, null, null, 54, null);
                    }
                    return Unit.INSTANCE;
                }
            } else {
                Stumper.e$default(this.stumper, TAG, "migration missing guest", null, null, 12, null);
                objectRef.element = objectRef.element + ",guest(missing)";
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Guest guest2 = (Guest) c02161.L$5;
            booleanRef2 = (Ref.BooleanRef) c02161.L$3;
            objectRef = (Ref.ObjectRef) c02161.L$2;
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c02161.L$0;
            try {
                ResultKt.throwOnFailure(objMigrateToken);
                guest = guest2;
                telemetryEventKey3 = telemetryEventKey4;
                try {
                    migrateTokenResult = (MigrateTokenResult) objMigrateToken;
                    LocalStorage localStorage3 = this.secureStorage;
                    String str4 = this.guestKey;
                    Intrinsics.checkNotNull(guest);
                    localStorage3.put(str4, new GuestWrapper(guest), GuestWrapper.class, telemetryEventKey3);
                    if (migrateTokenResult.getError() == null) {
                        objectRef.element = objectRef.element + ",token(success)";
                    } else {
                        String code2 = migrateTokenResult.getError().getCode();
                        objectRef.element = objectRef.element + ",token(failedToMigrate(" + code2 + "))";
                    }
                    objectRef.element = objectRef.element + ",guest(success)";
                } catch (Throwable unused2) {
                    objectRef.element = objectRef.element + ",guest(error)";
                }
            } catch (Throwable unused3) {
                telemetryEventKey3 = telemetryEventKey4;
                objectRef.element = objectRef.element + ",guest(error)";
                booleanRef = booleanRef2;
                telemetryEventKey2 = telemetryEventKey3;
                regex = new Regex(DEVICE_REGEX);
                Map<String, ?> all2 = this.legacyLocalStorage.getAll();
                Intrinsics.checkNotNullExpressionValue(all2, "getAll(...)");
                while (r2.hasNext()) {
                    key = entry.getKey();
                    value = entry.getValue();
                    Intrinsics.checkNotNull(key);
                    if (regex.matches(key)) {
                        this.secureStorage.put(IdentitySession.LEGACY_DEVICEID_KEY, String.valueOf(value), String.class, telemetryEventKey2);
                        objectRef.element = objectRef.element + "," + key + "(success)";
                    }
                }
                if (booleanRef.element) {
                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, (String) objectRef.element, null, null, 48, null);
                } else {
                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, null, null, (String) objectRef.element, null, null, 54, null);
                }
                return Unit.INSTANCE;
            }
            booleanRef = booleanRef2;
        }
        telemetryEventKey2 = telemetryEventKey3;
        regex = new Regex(DEVICE_REGEX);
        Map<String, ?> all3 = this.legacyLocalStorage.getAll();
        Intrinsics.checkNotNullExpressionValue(all3, "getAll(...)");
        while (r2.hasNext()) {
            key = entry.getKey();
            value = entry.getValue();
            Intrinsics.checkNotNull(key);
            if (regex.matches(key)) {
                this.secureStorage.put(IdentitySession.LEGACY_DEVICEID_KEY, String.valueOf(value), String.class, telemetryEventKey2);
                objectRef.element = objectRef.element + "," + key + "(success)";
            }
        }
        if (booleanRef.element) {
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, (String) objectRef.element, null, null, 48, null);
        } else {
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, null, null, (String) objectRef.element, null, null, 54, null);
        }
        return Unit.INSTANCE;
    }

    public final Context getAppContext() {
        return this.appContext;
    }

    public final ConnectivityMonitor getConnectivityMonitor() {
        return this.connectivityMonitor;
    }

    public final OrchestrationGraphService getGraphService() {
        return this.graphService;
    }

    public final IdentityConfig getIdentityConfig() {
        return this.identityConfig;
    }

    public final LocalStorage getSecureStorage() {
        return this.secureStorage;
    }

    public final Stumper getStumper() {
        return this.stumper;
    }

    public final Telemetry getTelemetry() {
        return this.telemetry;
    }

    public final LocalStorage getUnsecureStorage() {
        return this.unsecureStorage;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.core.migration.MigrationHandler
    public Object migrate(Continuation<? super Unit> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        String str;
        String str2;
        String str3;
        LibraryVersion libraryVersion;
        LibraryVersion libraryVersion2;
        Object next;
        long j;
        TelemetryEventKey telemetryEventKeyStartEvent$default;
        String str4;
        Class<Long> cls;
        TelemetryEventKey telemetryEventKey;
        String str5;
        String str6;
        IdentityMigrationHandler identityMigrationHandler = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = identityMigrationHandler.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = identityMigrationHandler.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        Class<String> cls2 = String.class;
        Class<Long> cls3 = Long.class;
        String str7 = LAST_UPDATED_VERSION_KEY;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String string = identityMigrationHandler.legacyLocalStorage.getString(LAST_UPDATED_VERSION_KEY, null);
            LibraryVersion.Companion companion = LibraryVersion.INSTANCE;
            str = Identity.SDK_VERSION;
            LibraryVersion libraryVersionVersionFromString = companion.versionFromString(Identity.SDK_VERSION);
            LibraryVersion libraryVersionVersionFromString2 = companion.versionFromString(string == null ? "" : string);
            str2 = "mobileConfig:v5:" + identityMigrationHandler.identityConfig.getClientId() + ":" + identityMigrationHandler.identityConfig.getEnvironment().getEnv() + ":" + identityMigrationHandler.identityConfig.getLanguage() + ":ts";
            if (libraryVersionVersionFromString2 == null || libraryVersionVersionFromString == null) {
                identityMigrationHandler.secureStorage.put(LAST_UPDATED_VERSION_KEY, Identity.SDK_VERSION, cls2, null);
                identityMigrationHandler.unsecureStorage.put(str2, Boxing.boxLong(new Date().getTime()), cls3, null);
                return Unit.INSTANCE;
            }
            String str8 = "lastupdatedversion(" + libraryVersionVersionFromString2.getRawVersion() + "to" + libraryVersionVersionFromString.getRawVersion() + ")";
            long j2 = 0;
            Long l = (Long) identityMigrationHandler.unsecureStorage.getOptional(str2, Boxing.boxLong(0L), cls3, null);
            long jLongValue = l != null ? l.longValue() : 0L;
            Iterator it = identityMigrationHandler.legacyExposedStorage.getAll().keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str3 = string;
                    libraryVersion = libraryVersionVersionFromString2;
                    libraryVersion2 = libraryVersionVersionFromString;
                    next = null;
                    break;
                }
                next = it.next();
                String str9 = (String) next;
                Intrinsics.checkNotNull(str9);
                str3 = string;
                libraryVersion = libraryVersionVersionFromString2;
                libraryVersion2 = libraryVersionVersionFromString;
                Iterator it2 = it;
                if (StringsKt.endsWith$default(str9, "ts", false, 2, (Object) null)) {
                    break;
                }
                string = str3;
                libraryVersionVersionFromString2 = libraryVersion;
                libraryVersionVersionFromString = libraryVersion2;
                it = it2;
            }
            String str10 = (String) next;
            if (str10 != null) {
                j2 = 0;
                j = identityMigrationHandler.legacyExposedStorage.getLong(str10, 0L);
            } else {
                j = 0;
            }
            int i3 = (jLongValue == j2 || j >= jLongValue) ? 1 : 0;
            telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identityMigrationHandler.telemetry, null, EventAction.LOG_MIGRATE, null, null, null, false, null, null, 253, null);
            if (i3 != 0) {
                SharedPreferences.Editor editorEdit = identityMigrationHandler.legacyExposedStorage.edit();
                Set<String> setKeySet = identityMigrationHandler.legacyExposedStorage.getAll().keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : setKeySet) {
                    Class<Long> cls4 = cls3;
                    String str11 = str7;
                    String str12 = (String) obj2;
                    Intrinsics.checkNotNull(str12);
                    Object obj3 = coroutine_suspended;
                    int i4 = i3;
                    String str13 = str8;
                    if (StringsKt.startsWith$default(str12, "mobileConfig", false, 2, (Object) null)) {
                        arrayList.add(obj2);
                    }
                    coroutine_suspended = obj3;
                    i3 = i4;
                    str8 = str13;
                    cls3 = cls4;
                    str7 = str11;
                }
                int i5 = i3;
                Object obj4 = coroutine_suspended;
                str4 = str7;
                cls = cls3;
                String str14 = str8;
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    editorEdit.remove((String) it3.next());
                }
                editorEdit.apply();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                anonymousClass1.L$1 = Identity.SDK_VERSION;
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(libraryVersion2);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(libraryVersion);
                anonymousClass1.L$4 = str2;
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str14);
                anonymousClass1.L$6 = telemetryEventKeyStartEvent$default;
                anonymousClass1.J$0 = jLongValue;
                anonymousClass1.J$1 = j;
                anonymousClass1.I$0 = i5;
                anonymousClass1.label = 1;
                identityMigrationHandler = this;
                if (identityMigrationHandler.v4tov5Migration(telemetryEventKeyStartEvent$default, str14, anonymousClass1) == obj4) {
                    return obj4;
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                str5 = str2;
                str6 = Identity.SDK_VERSION;
            } else {
                str4 = LAST_UPDATED_VERSION_KEY;
                cls2 = cls2;
                cls = cls3;
                Telemetry.appendCodes$default(identityMigrationHandler.telemetry, telemetryEventKeyStartEvent$default, null, null, str8, null, null, 54, null);
            }
            identityMigrationHandler.secureStorage.put(str4, str, cls2, telemetryEventKeyStartEvent$default);
            identityMigrationHandler.unsecureStorage.put(str2, Boxing.boxLong(new Date().getTime()), cls, null);
            Telemetry.finishEvent$default(identityMigrationHandler.telemetry, telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        telemetryEventKey = (TelemetryEventKey) anonymousClass1.L$6;
        str5 = (String) anonymousClass1.L$4;
        str6 = (String) anonymousClass1.L$1;
        ResultKt.throwOnFailure(obj);
        cls = cls3;
        str4 = LAST_UPDATED_VERSION_KEY;
        str = str6;
        str2 = str5;
        telemetryEventKeyStartEvent$default = telemetryEventKey;
        identityMigrationHandler.secureStorage.put(str4, str, cls2, telemetryEventKeyStartEvent$default);
        identityMigrationHandler.unsecureStorage.put(str2, Boxing.boxLong(new Date().getTime()), cls, null);
        Telemetry.finishEvent$default(identityMigrationHandler.telemetry, telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
        return Unit.INSTANCE;
    }
}
