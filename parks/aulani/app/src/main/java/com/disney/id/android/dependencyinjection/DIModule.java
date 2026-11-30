package com.disney.id.android.dependencyinjection;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.room.Room;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.configuration.EnvironmentConfiguration;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.IdentityRegisteredDeviceHolder;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.guest.IdentityGuestHolder;
import com.disney.id.android.core.logging.LogType;
import com.disney.id.android.core.logging.NetworkStumper;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.id.android.core.migration.MigrationHandler;
import com.disney.id.android.core.scalp.IdentitySiteConfigHolder;
import com.disney.id.android.core.scalp.SCALPController;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.swid.SWIDController;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.network.FEETService;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.MigrationService;
import com.disney.id.android.network.NetworkResponseAdapterFactory;
import com.disney.id.android.network.OrchestrationService;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.id.android.network.interceptors.NetworkLoggingInterceptor;
import com.disney.id.android.network.interceptors.OrchestrationInterceptor;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.storage.SharedPreferencesStorage;
import com.disney.id.android.storage.SharedStorage;
import com.disney.id.android.storage.account.AccountAccess;
import com.disney.id.android.storage.account.AccountStorage;
import com.disney.id.android.storage.account.IdentityAccountAccess;
import com.disney.id.android.telemetry.EventQueue;
import com.disney.id.android.telemetry.FEETSender;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.IdentityTelemetryHolder;
import com.disney.id.android.telemetry.Sender;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventQueue;
import com.disney.id.android.telemetry.TelemetryHolder;
import com.disney.id.android.telemetry.persistence.TelemetryDatabase;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dagger.Module;
import dagger.Provides;
import java.util.concurrent.TimeUnit;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: DIModule.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u0000 Y2\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0017J\u001c\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\u0011\u001a\u00020\u000bH\u0017J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\tH\u0017J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH\u0017J\"\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0017J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH\u0017J\"\u0010\u001e\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0017J\b\u0010\u001f\u001a\u00020 H\u0017J\b\u0010!\u001a\u00020\u001cH\u0017J\b\u0010\"\u001a\u00020#H\u0017JJ\u0010$\u001a\u00020%2\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010&\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.H\u0017J\b\u0010/\u001a\u00020*H\u0017J\b\u00100\u001a\u000201H\u0017J\u0010\u00102\u001a\u0002032\u0006\u0010\f\u001a\u00020\rH\u0017J\b\u00104\u001a\u00020,H\u0017J\u0010\u00105\u001a\u0002062\u0006\u0010\b\u001a\u00020\tH\u0017J\b\u00107\u001a\u000208H\u0017J$\u00109\u001a\u00020:2\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010;\u001a\u00020.2\b\b\u0001\u0010<\u001a\u00020.H\u0017J\b\u0010=\u001a\u00020>H\u0017J\u0018\u0010?\u001a\u00020.2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.H\u0017J\u0018\u0010@\u001a\u00020.2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.H\u0017J\u0010\u0010A\u001a\u00020B2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010C\u001a\u00020\u001aH\u0017J\b\u0010D\u001a\u00020EH\u0017J\u0010\u0010F\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017J\u0010\u0010G\u001a\u00020H2\u0006\u0010\f\u001a\u00020\rH\u0017J$\u0010I\u001a\u00020J2\b\b\u0001\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020\u0005H\u0017J\u0010\u0010M\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017J\u0010\u0010N\u001a\u00020H2\u0006\u0010\f\u001a\u00020\rH\u0017J$\u0010O\u001a\u00020(2\b\b\u0001\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020\u0005H\u0017J\u0010\u0010P\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017J$\u0010Q\u001a\u00020R2\b\b\u0001\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020\u0005H\u0017J\u0010\u0010S\u001a\u00020.2\u0006\u0010-\u001a\u00020.H\u0017JD\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\t2\u0006\u0010W\u001a\u00020R2\b\b\u0001\u0010X\u001a\u00020\u00172\b\b\u0001\u0010&\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020\u001aH\u0017¨\u0006Z"}, d2 = {"Lcom/disney/id/android/dependencyinjection/DIModule;", "", "<init>", "()V", "provideGson", "Lcom/google/gson/Gson;", "provideFEETOkHttpClient", "Lokhttp3/OkHttpClient;", "appContext", "Landroid/content/Context;", "provideFEETUrl", "Lokhttp3/HttpUrl;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "provideFEETService", "Lcom/disney/id/android/network/FEETService;", "okHttpClient", "httpUrl", "provideTelemetryDatabase", "Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "provideSecureSharedPreferences", "Landroid/content/SharedPreferences;", "provideSecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "prefs", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "telemetryHolder", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "provideUnsecureSharedPreferences", "provideUnsecureStorage", "provideGuestHolder", "Lcom/disney/id/android/core/guest/GuestHolder;", "provideTelemetryHolder", "provideRegisteredDeviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "provideSiteConfigController", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "unsecureStorage", "orchestrationService", "Lcom/disney/id/android/network/OrchestrationService;", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "provideSiteConfigHolder", "provideSession", "Lcom/disney/id/android/session/Session;", "provideSWID", "Lcom/disney/id/android/core/swid/SWID;", "provideTelemetry", "provideAccountAccess", "Lcom/disney/id/android/storage/account/AccountAccess;", "provideSharedStorage", "Lcom/disney/id/android/storage/SharedStorage;", "provideEventQueue", "Lcom/disney/id/android/telemetry/EventQueue;", "telemetryScope", "senderScope", "provideSender", "Lcom/disney/id/android/telemetry/Sender;", "provideTelemetryScope", "provideSenderScope", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "provideStumper", "provideNetworkStumper", "Lcom/disney/id/android/core/logging/NetworkStumper;", "provideIdPOkHttpClient", "provideIdPURL", "", "provideIdPService", "Lcom/disney/id/android/network/IdentityProviderService;", "baseUrl", "gson", "provideOPOkHttpClient", "provideOPURL", "provideOPService", "provideMigrationOkHttpClient", "provideMigrationService", "Lcom/disney/id/android/network/MigrationService;", "provideRefreshTokenScope", "provideMigrationHandler", "Lcom/disney/id/android/core/migration/MigrationHandler;", "context", "migrationService", "secureStorage", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@Module
public class DIModule {
    public static final int $stable = 0;
    public static final long CONNECTION_TIMEOUT_SECONDS = 5;
    public static final String COROUTINE_EXCEPTION = "COROUTINE_EXCEPTION";
    public static final String FEET = "FEET";
    public static final String IP = "IP";
    public static final String MIGRATION = "migration";
    public static final long NETWORK_READ_TIMEOUT_SECONDS = 30;
    public static final String OP = "OP";
    public static final String REFRESH_TOKEN_SCOPE = "RefreshTokenScope";
    private static final String SECURE_PREFS_NAME = "identity_sdk_secure_shared_prefs";
    public static final String SECURE_SHARED_PREFS = "SecureSharedPreferences";
    public static final String SECURE_STORAGE = "SecureStorage";
    public static final String SENDER_SCOPE = "SenderScope";
    private static final String TELEMETRY_DATABASE = "identity_sdk_telemetry_database";
    public static final String TELEMETRY_SCOPE = "TelemetryScope";
    public static final String UNSECURE_PREFS_NAME = "identity_sdk_unsecure_shared_prefs";
    public static final String UNSECURE_SHARED_PREFS = "UnsecureSharedPreferences";
    public static final String UNSECURE_STORAGE = "UnsecureStorage";

    @Provides
    @Singleton
    public Gson provideGson() {
        Gson gsonCreate = new GsonBuilder().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        return gsonCreate;
    }

    @Provides
    @Singleton
    @Named(FEET)
    public OkHttpClient provideFEETOkHttpClient(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        OkHttpClient.Builder timeout = new OkHttpClient.Builder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS);
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor();
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return timeout.addInterceptor(networkLoggingInterceptor).build();
    }

    @Provides
    @Named(FEET)
    public HttpUrl provideFEETUrl(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return HttpUrl.Companion.get(EnvironmentConfiguration.INSTANCE.feetURL(identityConfig.getEnvironment()));
    }

    @Provides
    @Singleton
    public FEETService provideFEETService(@Named(FEET) OkHttpClient okHttpClient, @Named(FEET) HttpUrl httpUrl) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        Object objCreate = new Retrofit.Builder().baseUrl(httpUrl).client(okHttpClient).build().create(FEETService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FEETService) objCreate;
    }

    @Provides
    @Singleton
    public TelemetryDatabase provideTelemetryDatabase(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return (TelemetryDatabase) Room.databaseBuilder(appContext, TelemetryDatabase.class, TELEMETRY_DATABASE).fallbackToDestructiveMigration(true).build();
    }

    @Provides
    @Singleton
    @Named(SECURE_SHARED_PREFS)
    public SharedPreferences provideSecureSharedPreferences(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(SECURE_PREFS_NAME, MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC), appContext, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesCreate, "create(...)");
        return sharedPreferencesCreate;
    }

    @Provides
    @Singleton
    @Named(SECURE_STORAGE)
    public LocalStorage provideSecureStorage(@Named(SECURE_SHARED_PREFS) SharedPreferences prefs, Stumper stumper, TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetryHolder, "telemetryHolder");
        return new SharedPreferencesStorage(prefs, stumper, telemetryHolder);
    }

    @Provides
    @Singleton
    @Named(UNSECURE_SHARED_PREFS)
    public SharedPreferences provideUnsecureSharedPreferences(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SharedPreferences sharedPreferences = appContext.getSharedPreferences(UNSECURE_PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Provides
    @Singleton
    @Named(UNSECURE_STORAGE)
    public LocalStorage provideUnsecureStorage(@Named(UNSECURE_SHARED_PREFS) SharedPreferences prefs, Stumper stumper, TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetryHolder, "telemetryHolder");
        return new SharedPreferencesStorage(prefs, stumper, telemetryHolder);
    }

    @Provides
    @Singleton
    public GuestHolder provideGuestHolder() {
        return new IdentityGuestHolder();
    }

    @Provides
    @Singleton
    public TelemetryHolder provideTelemetryHolder() {
        return new IdentityTelemetryHolder();
    }

    @Provides
    @Singleton
    public RegisteredDeviceHolder provideRegisteredDeviceHolder() {
        return new IdentityRegisteredDeviceHolder();
    }

    @Provides
    @Singleton
    public SiteConfigController provideSiteConfigController(Context appContext, @Named(UNSECURE_STORAGE) LocalStorage unsecureStorage, IdentityConfig identityConfig, OrchestrationService orchestrationService, SiteConfigHolder siteConfigHolder, Telemetry telemetry, Stumper stumper, CoroutineScope defaultScope) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(unsecureStorage, "unsecureStorage");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(orchestrationService, "orchestrationService");
        Intrinsics.checkNotNullParameter(siteConfigHolder, "siteConfigHolder");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return new SCALPController(appContext, unsecureStorage, identityConfig, orchestrationService, siteConfigHolder, telemetry, stumper, defaultScope);
    }

    @Provides
    @Singleton
    public SiteConfigHolder provideSiteConfigHolder() {
        return new IdentitySiteConfigHolder();
    }

    @Provides
    @Singleton
    public Session provideSession() {
        return new IdentitySession();
    }

    @Provides
    @Singleton
    public SWID provideSWID(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return new SWIDController(identityConfig);
    }

    @Provides
    @Singleton
    public Telemetry provideTelemetry() {
        return new IdentityTelemetry();
    }

    @Provides
    @Singleton
    public AccountAccess provideAccountAccess(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new IdentityAccountAccess(appContext);
    }

    @Provides
    @Singleton
    public SharedStorage provideSharedStorage() {
        return new AccountStorage();
    }

    @Provides
    @Singleton
    public EventQueue provideEventQueue(Context appContext, @Named(TELEMETRY_SCOPE) CoroutineScope telemetryScope, @Named(SENDER_SCOPE) CoroutineScope senderScope) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(telemetryScope, "telemetryScope");
        Intrinsics.checkNotNullParameter(senderScope, "senderScope");
        return new TelemetryEventQueue(telemetryScope, senderScope);
    }

    @Provides
    public Sender provideSender() {
        return new FEETSender();
    }

    @Provides
    @Singleton
    @Named(TELEMETRY_SCOPE)
    public CoroutineScope provideTelemetryScope(Stumper stumper, CoroutineScope defaultScope) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return CoroutineScopeKt.CoroutineScope(CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), 1, (String) null, 2, (Object) null).plus(SupervisorKt.SupervisorJob(JobKt.getJob(defaultScope.getCoroutineContext()))).plus(exceptionHandler(stumper)));
    }

    @Provides
    @Singleton
    @Named(SENDER_SCOPE)
    public CoroutineScope provideSenderScope(Stumper stumper, CoroutineScope defaultScope) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return CoroutineScopeKt.CoroutineScope(CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), 1, (String) null, 2, (Object) null).plus(SupervisorKt.SupervisorJob(JobKt.getJob(defaultScope.getCoroutineContext()))).plus(exceptionHandler(stumper)));
    }

    @Provides
    @Singleton
    public Stumper provideStumper() {
        return new Stumper();
    }

    @Provides
    @Singleton
    public NetworkStumper provideNetworkStumper() {
        return new NetworkStumper();
    }

    @Provides
    @Singleton
    @Named(IP)
    public OkHttpClient provideIdPOkHttpClient(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).addInterceptor(new AuthorizationInterceptor(new Provider() { // from class: com.disney.id.android.dependencyinjection.DIModule$$ExternalSyntheticLambda1
            public final Object get() {
                return this.f$0.provideSession();
            }
        }));
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor();
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Provides
    @Named(IP)
    public String provideIdPURL(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return EnvironmentConfiguration.INSTANCE.identityURL(identityConfig.getEnvironment());
    }

    @Provides
    @Singleton
    public IdentityProviderService provideIdPService(@Named(IP) OkHttpClient okHttpClient, @Named(IP) String baseUrl, Gson gson) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new NetworkResponseAdapterFactory()).addConverterFactory(GsonConverterFactory.create(gson)).build().create(IdentityProviderService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (IdentityProviderService) objCreate;
    }

    @Provides
    @Singleton
    @Named(OP)
    public OkHttpClient provideOPOkHttpClient(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).addInterceptor(new AuthorizationInterceptor(new Provider() { // from class: com.disney.id.android.dependencyinjection.DIModule$$ExternalSyntheticLambda0
            public final Object get() {
                return this.f$0.provideSession();
            }
        })).addInterceptor(new OrchestrationInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor();
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Provides
    @Named(OP)
    public String provideOPURL(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return EnvironmentConfiguration.INSTANCE.orchestrationURL(identityConfig.getEnvironment());
    }

    @Provides
    @Singleton
    public OrchestrationService provideOPService(@Named(OP) OkHttpClient okHttpClient, @Named(OP) String baseUrl, Gson gson) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new NetworkResponseAdapterFactory()).addConverterFactory(GsonConverterFactory.create(GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null))).build().create(OrchestrationService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (OrchestrationService) objCreate;
    }

    @Provides
    @Singleton
    @Named(MIGRATION)
    public OkHttpClient provideMigrationOkHttpClient(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).addInterceptor(new OrchestrationInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor();
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Provides
    @Singleton
    public MigrationService provideMigrationService(@Named(MIGRATION) OkHttpClient okHttpClient, @Named(OP) String baseUrl, Gson gson) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new NetworkResponseAdapterFactory()).addConverterFactory(GsonConverterFactory.create(GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null))).build().create(MigrationService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (MigrationService) objCreate;
    }

    @Provides
    @Singleton
    @Named(REFRESH_TOKEN_SCOPE)
    public CoroutineScope provideRefreshTokenScope(CoroutineScope defaultScope) {
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return CoroutineScopeKt.CoroutineScope(CoroutineDispatcher.limitedParallelism$default(Dispatchers.getDefault(), 1, (String) null, 2, (Object) null).plus(JobKt.Job(JobKt.getJob(defaultScope.getCoroutineContext()))));
    }

    @Provides
    @Singleton
    public MigrationHandler provideMigrationHandler(Context context, MigrationService migrationService, @Named(SECURE_STORAGE) LocalStorage secureStorage, @Named(UNSECURE_STORAGE) LocalStorage unsecureStorage, IdentityConfig identityConfig, Telemetry telemetry, Stumper stumper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(migrationService, "migrationService");
        Intrinsics.checkNotNullParameter(secureStorage, "secureStorage");
        Intrinsics.checkNotNullParameter(unsecureStorage, "unsecureStorage");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        return new IdentityMigrationHandler(context, migrationService, secureStorage, unsecureStorage, identityConfig, telemetry, stumper);
    }

    private final CoroutineExceptionHandler exceptionHandler(Stumper stumper) {
        return new DIModule$exceptionHandler$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, stumper);
    }
}
