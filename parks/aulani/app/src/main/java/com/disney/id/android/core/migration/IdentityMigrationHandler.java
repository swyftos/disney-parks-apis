package com.disney.id.android.core.migration;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.GuestWrapper;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.version.LibraryVersion;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.network.MigrateTokenResult;
import com.disney.id.android.network.MigrationService;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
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
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MigrationHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 52\u00020\u0001:\u00015B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010'\u001a\u00020(H\u0096@¢\u0006\u0002\u0010)J\u001e\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020#H\u0082@¢\u0006\u0002\u0010.J \u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010,H\u0082@¢\u0006\u0002\u00104R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020#X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020#X\u0082D¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/disney/id/android/core/migration/IdentityMigrationHandler;", "Lcom/disney/id/android/core/migration/MigrationHandler;", "appContext", "Landroid/content/Context;", "migrationService", "Lcom/disney/id/android/network/MigrationService;", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "unsecureStorage", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "<init>", "(Landroid/content/Context;Lcom/disney/id/android/network/MigrationService;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/core/configuration/IdentityConfig;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/logging/Stumper;)V", "getAppContext", "()Landroid/content/Context;", "getMigrationService", "()Lcom/disney/id/android/network/MigrationService;", "getSecureStorage", "()Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage", "getIdentityConfig", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "getTelemetry", "()Lcom/disney/id/android/telemetry/Telemetry;", "getStumper", "()Lcom/disney/id/android/core/logging/Stumper;", "legacyLocalStorage", "Landroid/content/SharedPreferences;", "legacyExposedStorage", "legacyTrackerStorage", "swidKey", "", "guestKey", "passwordKey", "usernameKey", "migrate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v4tov5Migration", "eventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "migrationInfo", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateToken", "Lcom/disney/id/android/network/MigrateTokenResult;", "migrationGuest", "Lcom/disney/id/android/core/guest/Guest;", "telemetryEventKey", "(Lcom/disney/id/android/core/guest/Guest;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityMigrationHandler implements MigrationHandler {
    private static final String DEVICE_REGEX = "^device_[A-Za-z0-9+/]+={0,2}$";
    public static final String LAST_UPDATED_VERSION_KEY = "lastUpdatedVersion";
    public static final String LEGACY_EXPOSED_STORAGE = "oneid_shared_prefs";
    public static final String LEGACY_INSTALL_ID_KEY = "install_id_key";
    public static final String LEGACY_LOCAL_STORAGE = "oneid_storage";
    public static final String LEGACY_PASSWORD_KEY = "password";
    public static final String LEGACY_SWID_KEY = "com.oneid.swid";
    public static final String LEGACY_TRACKER_STORAGE = "OneIDTracker";
    public static final String LEGACY_USERNAME_KEY = "username";
    private static final String TAG = "MigrationHandler";
    private final Context appContext;
    private final String guestKey;
    private final IdentityConfig identityConfig;
    private final SharedPreferences legacyExposedStorage;
    private final SharedPreferences legacyLocalStorage;
    private final SharedPreferences legacyTrackerStorage;
    private final MigrationService migrationService;
    private final String passwordKey;
    private final LocalStorage secureStorage;
    private final Stumper stumper;
    private final String swidKey;
    private final Telemetry telemetry;
    private final LocalStorage unsecureStorage;
    private final String usernameKey;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.core.migration.IdentityMigrationHandler$migrate$1, reason: invalid class name */
    /* JADX INFO: compiled from: MigrationHandler.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.core.migration.IdentityMigrationHandler", f = "MigrationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {101}, m = "migrate", n = {"legacyVersionString", "currentVersionString", "currentVersion", "legacyVersion", "identityTSKey", "migrationInfo", "migrationEventKey", "lastIdentityTimestamp", "legacyTimestamp", "isMigrationNeeded"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "J$1", "I$0"})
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
            return IdentityMigrationHandler.this.migrate((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.migration.IdentityMigrationHandler$migrateToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MigrationHandler.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.core.migration.IdentityMigrationHandler", f = "MigrationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {254, 319, 254}, m = "migrateToken", n = {"migrationGuest", "telemetryEventKey", "serviceEventKey", "refreshToken", OneIDRecoveryContext.ACCESS_TOKEN, "swid", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityMigrationHandler$migrateToken$response$1", "migrationGuest", "telemetryEventKey", "serviceEventKey", "refreshToken", OneIDRecoveryContext.ACCESS_TOKEN, "swid", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "migrationGuest", "telemetryEventKey", "serviceEventKey", "refreshToken", OneIDRecoveryContext.ACCESS_TOKEN, "swid", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityMigrationHandler$migrateToken$response$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C01111 extends ContinuationImpl {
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
        int label;
        /* synthetic */ Object result;

        C01111(Continuation<? super C01111> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityMigrationHandler.this.migrateToken(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.migration.IdentityMigrationHandler$v4tov5Migration$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MigrationHandler.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.core.migration.IdentityMigrationHandler", f = "MigrationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {154}, m = "v4tov5Migration", n = {"eventKey", "migrationInfo", "result", "error", "guest", "migratedGuest", "$i$a$-let-IdentityMigrationHandler$v4tov5Migration$10"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"})
    static final class C01121 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C01121(Continuation<? super C01121> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityMigrationHandler.this.v4tov5Migration(null, null, (Continuation) this);
        }
    }

    public IdentityMigrationHandler(Context context, MigrationService migrationService, LocalStorage localStorage, LocalStorage localStorage2, IdentityConfig identityConfig, Telemetry telemetry, Stumper stumper) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(migrationService, "migrationService");
        Intrinsics.checkNotNullParameter(localStorage, "secureStorage");
        Intrinsics.checkNotNullParameter(localStorage2, "unsecureStorage");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        this.appContext = context;
        this.migrationService = migrationService;
        this.secureStorage = localStorage;
        this.unsecureStorage = localStorage2;
        this.identityConfig = identityConfig;
        this.telemetry = telemetry;
        this.stumper = stumper;
        this.legacyLocalStorage = LegacyEncryptedSharedPreferences.INSTANCE.getSharedPreferences(context, LEGACY_LOCAL_STORAGE);
        SharedPreferences sharedPreferences = context.getSharedPreferences(LEGACY_EXPOSED_STORAGE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.legacyExposedStorage = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("OneIDTracker", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
        this.legacyTrackerStorage = sharedPreferences2;
        this.swidKey = identityConfig.getClientId() + ".swid";
        this.guestKey = identityConfig.getClientId() + ".guest";
        this.passwordKey = "password";
        this.usernameKey = "username";
    }

    public final Context getAppContext() {
        return this.appContext;
    }

    public final IdentityConfig getIdentityConfig() {
        return this.identityConfig;
    }

    public final MigrationService getMigrationService() {
        return this.migrationService;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.disney.id.android.core.migration.MigrationHandler
    public Object migrate(Continuation<? super Unit> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        String str;
        String str2;
        Object next;
        long j;
        long j2;
        IdentityMigrationHandler identityMigrationHandler;
        String str3;
        String str4;
        TelemetryEventKey telemetryEventKey;
        String str5;
        String str6;
        TelemetryEventKey telemetryEventKey2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        String str7 = LAST_UPDATED_VERSION_KEY;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String string = this.legacyLocalStorage.getString(LAST_UPDATED_VERSION_KEY, null);
            LibraryVersion libraryVersionVersionFromString = LibraryVersion.INSTANCE.versionFromString("5.0.1");
            LibraryVersion libraryVersionVersionFromString2 = LibraryVersion.INSTANCE.versionFromString(string == null ? "" : string);
            str = "mobileConfig:v5:" + this.identityConfig.getClientId() + ":" + this.identityConfig.getEnvironment().getEnv() + ":" + this.identityConfig.getLanguage() + ":ts";
            if (libraryVersionVersionFromString2 != null && libraryVersionVersionFromString != null) {
                String str8 = "lastupdatedversion(" + libraryVersionVersionFromString2.getRawVersion() + "to" + libraryVersionVersionFromString.getRawVersion() + ")";
                Long l = (Long) this.unsecureStorage.getOptional(str, Boxing.boxLong(0L), Long.class, null);
                long jLongValue = l != null ? l.longValue() : 0L;
                Iterator<T> it = this.legacyExposedStorage.getAll().keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str2 = string;
                        next = null;
                        break;
                    }
                    next = it.next();
                    String str9 = (String) next;
                    Intrinsics.checkNotNull(str9);
                    str2 = string;
                    if (StringsKt.endsWith$default(str9, AnalyticsConstants.ANALYTICS_REQUEST_STRING_TIMESTAMP_KEY, false, 2, (Object) null)) {
                        break;
                    }
                    string = str2;
                }
                String str10 = (String) next;
                if (str10 != null) {
                    j = 0;
                    j2 = this.legacyExposedStorage.getLong(str10, 0L);
                } else {
                    j = 0;
                    j2 = 0;
                }
                AnonymousClass1 anonymousClass2 = anonymousClass1;
                long j3 = jLongValue;
                int i2 = (j3 == j || j2 >= j3) ? 1 : 0;
                TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, null, EventAction.LOG_MIGRATE, null, null, null, false, null, 125, null);
                if (i2 != 0) {
                    SharedPreferences.Editor editorEdit = this.legacyExposedStorage.edit();
                    Set<String> setKeySet = this.legacyExposedStorage.getAll().keySet();
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = setKeySet.iterator();
                    while (it2.hasNext()) {
                        AnonymousClass1 anonymousClass3 = anonymousClass2;
                        Object next2 = it2.next();
                        LibraryVersion libraryVersion = libraryVersionVersionFromString2;
                        String str11 = (String) next2;
                        Intrinsics.checkNotNull(str11);
                        Iterator it3 = it2;
                        Object obj2 = coroutine_suspended;
                        String str12 = str7;
                        if (StringsKt.startsWith$default(str11, "mobileConfig", false, 2, (Object) null)) {
                            arrayList.add(next2);
                        }
                        coroutine_suspended = obj2;
                        anonymousClass2 = anonymousClass3;
                        libraryVersionVersionFromString2 = libraryVersion;
                        it2 = it3;
                        str7 = str12;
                    }
                    Object obj3 = coroutine_suspended;
                    str3 = str7;
                    AnonymousClass1 anonymousClass4 = anonymousClass2;
                    LibraryVersion libraryVersion2 = libraryVersionVersionFromString2;
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        editorEdit.remove((String) it4.next());
                    }
                    editorEdit.apply();
                    anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    anonymousClass4.L$1 = "5.0.1";
                    anonymousClass4.L$2 = SpillingKt.nullOutSpilledVariable(libraryVersionVersionFromString);
                    anonymousClass4.L$3 = SpillingKt.nullOutSpilledVariable(libraryVersion2);
                    anonymousClass4.L$4 = str;
                    anonymousClass4.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                    anonymousClass4.L$6 = telemetryEventKeyStartEvent$default;
                    anonymousClass4.J$0 = j3;
                    anonymousClass4.J$1 = j2;
                    anonymousClass4.I$0 = i2;
                    anonymousClass4.label = 1;
                    identityMigrationHandler = this;
                    if (identityMigrationHandler.v4tov5Migration(telemetryEventKeyStartEvent$default, str8, anonymousClass4) == obj3) {
                        return obj3;
                    }
                    str5 = "5.0.1";
                    str6 = str;
                    telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                } else {
                    identityMigrationHandler = this;
                    str3 = LAST_UPDATED_VERSION_KEY;
                    Telemetry.appendCodes$default(identityMigrationHandler.telemetry, telemetryEventKeyStartEvent$default, null, null, str8, 6, null);
                    str4 = "5.0.1";
                    telemetryEventKey = telemetryEventKeyStartEvent$default;
                }
                identityMigrationHandler.secureStorage.put(str3, str4, String.class, telemetryEventKey);
                identityMigrationHandler.unsecureStorage.put(str, Boxing.boxLong(new Date().getTime()), Long.class, null);
                Telemetry.finishEvent$default(identityMigrationHandler.telemetry, telemetryEventKey, null, null, null, false, 30, null);
                return Unit.INSTANCE;
            }
            this.secureStorage.put(LAST_UPDATED_VERSION_KEY, "5.0.1", String.class, null);
            this.unsecureStorage.put(str, Boxing.boxLong(new Date().getTime()), Long.class, null);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i3 = anonymousClass1.I$0;
        long j4 = anonymousClass1.J$1;
        long j5 = anonymousClass1.J$0;
        telemetryEventKey2 = (TelemetryEventKey) anonymousClass1.L$6;
        str6 = (String) anonymousClass1.L$4;
        str5 = (String) anonymousClass1.L$1;
        ResultKt.throwOnFailure(obj);
        identityMigrationHandler = this;
        str3 = LAST_UPDATED_VERSION_KEY;
        telemetryEventKey = telemetryEventKey2;
        str = str6;
        str4 = str5;
        identityMigrationHandler.secureStorage.put(str3, str4, String.class, telemetryEventKey);
        identityMigrationHandler.unsecureStorage.put(str, Boxing.boxLong(new Date().getTime()), Long.class, null);
        Telemetry.finishEvent$default(identityMigrationHandler.telemetry, telemetryEventKey, null, null, null, false, 30, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x0225 A[Catch: all -> 0x02a0, TryCatch #0 {all -> 0x02a0, blocks: (B:43:0x020c, B:45:0x0225, B:50:0x0287, B:46:0x023d, B:48:0x024b, B:49:0x0266), top: B:70:0x020c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x023d A[Catch: all -> 0x02a0, TryCatch #0 {all -> 0x02a0, blocks: (B:43:0x020c, B:45:0x0225, B:50:0x0287, B:46:0x023d, B:48:0x024b, B:49:0x0266), top: B:70:0x020c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x024b A[Catch: all -> 0x02a0, TryCatch #0 {all -> 0x02a0, blocks: (B:43:0x020c, B:45:0x0225, B:50:0x0287, B:46:0x023d, B:48:0x024b, B:49:0x0266), top: B:70:0x020c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0304  */
    /* JADX WARN: Code duplicated, block: B:65:0x0353  */
    /* JADX WARN: Code duplicated, block: B:66:0x0361  */
    /* JADX WARN: Code duplicated, block: B:77:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object v4tov5Migration(TelemetryEventKey telemetryEventKey, String str, Continuation<? super Unit> continuation) {
        C01121 c01121;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        Object objFromJson;
        Guest guest;
        TelemetryEventKey telemetryEventKey2;
        Regex regex;
        String key;
        Object value;
        MigrateTokenResult migrateTokenResult;
        String code;
        TelemetryEventKey telemetryEventKey3 = telemetryEventKey;
        if (continuation instanceof C01121) {
            c01121 = (C01121) continuation;
            if ((c01121.label & Integer.MIN_VALUE) != 0) {
                c01121.label -= Integer.MIN_VALUE;
            } else {
                c01121 = new C01121(continuation);
            }
        } else {
            c01121 = new C01121(continuation);
        }
        Object objMigrateToken = c01121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01121.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c01121.I$0;
            Guest guest2 = (Guest) c01121.L$5;
            booleanRef2 = (Ref.BooleanRef) c01121.L$3;
            objectRef = (Ref.ObjectRef) c01121.L$2;
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c01121.L$0;
            try {
                ResultKt.throwOnFailure(objMigrateToken);
                guest = guest2;
                telemetryEventKey3 = telemetryEventKey4;
                try {
                    migrateTokenResult = (MigrateTokenResult) objMigrateToken;
                    LocalStorage localStorage = this.secureStorage;
                    String str2 = this.guestKey;
                    Intrinsics.checkNotNull(guest);
                    localStorage.put(str2, new GuestWrapper(guest), GuestWrapper.class, telemetryEventKey3);
                    if (migrateTokenResult.getError() == null) {
                        objectRef.element += ",token(success)";
                    } else {
                        code = migrateTokenResult.getError().getCode();
                        if (migrateTokenResult.getErrorHttpCode() != null) {
                            code = code + ", " + migrateTokenResult.getErrorHttpCode();
                        }
                        objectRef.element += ",token(failedToMigrate(" + code + "))";
                    }
                    objectRef.element += ",guest(success)";
                } catch (Throwable unused) {
                    objectRef.element += ",guest(error)";
                }
            } catch (Throwable unused2) {
                telemetryEventKey3 = telemetryEventKey4;
                objectRef.element += ",guest(error)";
                booleanRef = booleanRef2;
                telemetryEventKey2 = telemetryEventKey3;
                regex = new Regex(DEVICE_REGEX);
                Map<String, ?> all = this.legacyLocalStorage.getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                while (r2.hasNext()) {
                    key = entry.getKey();
                    value = entry.getValue();
                    Intrinsics.checkNotNull(key);
                    if (regex.matches(key)) {
                        this.secureStorage.put(IdentitySession.LEGACY_DEVICEID_KEY, String.valueOf(value), String.class, telemetryEventKey2);
                        objectRef.element += "," + key + "(success)";
                    }
                }
                if (booleanRef.element) {
                    this.telemetry.appendCodes(telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, (String) objectRef.element);
                } else {
                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, null, null, (String) objectRef.element, 6, null);
                }
                return Unit.INSTANCE;
            }
            booleanRef = booleanRef2;
        } else {
            ResultKt.throwOnFailure(objMigrateToken);
            objectRef = new Ref.ObjectRef();
            objectRef.element = str;
            booleanRef = new Ref.BooleanRef();
            String string = this.legacyTrackerStorage.getString("install_id_key", null);
            if (string == null) {
                Stumper.e$default(this.stumper, TAG, "migration missing install Id", null, null, 12, null);
                booleanRef.element = true;
                objectRef.element += ",sdkinstallid(missing)";
            } else {
                this.unsecureStorage.put(IdentityTelemetry.INSTALL_ID_KEY, string, String.class, telemetryEventKey3);
                objectRef.element += ",sdkinstallid(success)";
            }
            String string2 = this.legacyLocalStorage.getString(LEGACY_SWID_KEY, null);
            if (string2 == null) {
                Stumper.e$default(this.stumper, TAG, "migration missing swid", null, null, 12, null);
                booleanRef.element = true;
                objectRef.element += ",swid(missing)";
            } else {
                this.unsecureStorage.put(this.swidKey, string2, String.class, telemetryEventKey3);
                objectRef.element += ",swid(success)";
            }
            String string3 = this.legacyLocalStorage.getString("password", null);
            if (string3 == null) {
                Stumper.e$default(this.stumper, TAG, "migration missing password", null, null, 12, null);
                objectRef.element += ",password(missing)";
            } else {
                this.secureStorage.put(this.passwordKey, string3, String.class, telemetryEventKey3);
                objectRef.element += ",password(success)";
            }
            String string4 = this.legacyLocalStorage.getString("username", null);
            if (string4 == null) {
                Stumper.e$default(this.stumper, TAG, "migration missing username", null, null, 12, null);
                objectRef.element += ",username(missing)";
            } else {
                this.secureStorage.put(this.usernameKey, string4, String.class, telemetryEventKey3);
                objectRef.element += ",username(success)";
            }
            String string5 = this.legacyLocalStorage.getString(this.guestKey, null);
            if (string5 != null) {
                try {
                    Gson gson = new Gson();
                    if (gson instanceof Gson) {
                        objFromJson = GsonInstrumentation.fromJson(gson, string5, Guest.class);
                    } else {
                        objFromJson = gson.fromJson(string5, Guest.class);
                    }
                    guest = (Guest) objFromJson;
                    Intrinsics.checkNotNull(guest);
                    c01121.L$0 = telemetryEventKey3;
                    c01121.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    c01121.L$2 = objectRef;
                    c01121.L$3 = booleanRef;
                    c01121.L$4 = SpillingKt.nullOutSpilledVariable(string5);
                    c01121.L$5 = guest;
                    c01121.I$0 = 0;
                    c01121.label = 1;
                    objMigrateToken = migrateToken(guest, telemetryEventKey3, c01121);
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
                        objectRef.element += ",token(success)";
                    } else {
                        code = migrateTokenResult.getError().getCode();
                        if (migrateTokenResult.getErrorHttpCode() != null) {
                            code = code + ", " + migrateTokenResult.getErrorHttpCode();
                        }
                        objectRef.element += ",token(failedToMigrate(" + code + "))";
                    }
                    objectRef.element += ",guest(success)";
                    booleanRef = booleanRef2;
                } catch (Throwable unused3) {
                    booleanRef2 = booleanRef;
                    objectRef.element += ",guest(error)";
                    booleanRef = booleanRef2;
                    telemetryEventKey2 = telemetryEventKey3;
                    regex = new Regex(DEVICE_REGEX);
                    Map<String, ?> all2 = this.legacyLocalStorage.getAll();
                    Intrinsics.checkNotNullExpressionValue(all2, "getAll(...)");
                    for (Map.Entry<String, ?> entry : all2.entrySet()) {
                        key = entry.getKey();
                        value = entry.getValue();
                        Intrinsics.checkNotNull(key);
                        if (regex.matches(key)) {
                            this.secureStorage.put(IdentitySession.LEGACY_DEVICEID_KEY, String.valueOf(value), String.class, telemetryEventKey2);
                            objectRef.element += "," + key + "(success)";
                        }
                    }
                    if (booleanRef.element) {
                        this.telemetry.appendCodes(telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, (String) objectRef.element);
                    } else {
                        Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, null, null, (String) objectRef.element, 6, null);
                    }
                    return Unit.INSTANCE;
                }
            } else {
                Stumper.e$default(this.stumper, TAG, "migration missing guest", null, null, 12, null);
                objectRef.element += ",guest(missing)";
            }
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
                objectRef.element += "," + key + "(success)";
            }
        }
        if (booleanRef.element) {
            this.telemetry.appendCodes(telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, (String) objectRef.element);
        } else {
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, null, null, (String) objectRef.element, 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x020c  */
    /* JADX WARN: Code duplicated, block: B:56:0x020f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0231  */
    /* JADX WARN: Code duplicated, block: B:61:0x0242  */
    /* JADX WARN: Code duplicated, block: B:63:0x0299  */
    /* JADX WARN: Code duplicated, block: B:64:0x029c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x029c -> B:17:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object migrateToken(com.disney.id.android.core.guest.Guest r28, com.disney.id.android.telemetry.TelemetryEventKey r29, kotlin.coroutines.Continuation<? super com.disney.id.android.network.MigrateTokenResult> r30) {
        /*
            Method dump skipped, instruction units count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.migration.IdentityMigrationHandler.migrateToken(com.disney.id.android.core.guest.Guest, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
