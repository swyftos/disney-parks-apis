package com.disney.id.android.dependencyinjection;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.room.f0;
import androidx.room.x;
import com.disney.id.android.core.biometrics.BiometricSupport;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.biometrics.LegacyBiometricSupport;
import com.disney.id.android.core.biometrics.V4BiometricSupport;
import com.disney.id.android.core.configuration.EnvironmentConfiguration;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.IdentityRegisteredDeviceHolder;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.LogLevel;
import com.disney.id.android.core.logging.LogType;
import com.disney.id.android.core.logging.NetworkStumper;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.id.android.core.migration.MigrationHandler;
import com.disney.id.android.core.oidc.IdentityOIDCHandler;
import com.disney.id.android.core.oidc.OIDCHandler;
import com.disney.id.android.core.recaptcha.IdentityRecaptchaProvider;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.core.scalp.IdentitySiteConfigHolder;
import com.disney.id.android.core.scalp.SCALPController;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.IdentitySessionProviderHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.swid.SWIDController;
import com.disney.id.android.core.token.IdentityTokenHolder;
import com.disney.id.android.core.token.TokenHolder;
import com.disney.id.android.core.user.IdentityUserHolder;
import com.disney.id.android.core.user.UserHolder;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.network.AndroidConnectivityMonitor;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.DSLService;
import com.disney.id.android.network.FEETService;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.NetworkResponseAdapterFactory;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor;
import com.disney.id.android.network.interceptors.IdentityConfigHeaderOverrideInterceptor;
import com.disney.id.android.network.interceptors.NetworkLoggingInterceptor;
import com.disney.id.android.network.interceptors.OrchestrationInterceptor;
import com.disney.id.android.network.interceptors.UserAgentInterceptor;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.storage.SharedPreferencesStorage;
import com.disney.id.android.storage.TinkEncryptedStorageWrapper;
import com.disney.id.android.telemetry.EventQueue;
import com.disney.id.android.telemetry.FEETSender;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.IdentityTelemetryHolder;
import com.disney.id.android.telemetry.Sender;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventQueue;
import com.disney.id.android.telemetry.TelemetryHolder;
import com.disney.id.android.telemetry.persistence.TelemetryDatabase;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.DSLProvider;
import com.disney.id.android.uxproxy.IdentityDSLProvider;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.concurrent.TimeUnit;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u0000 \u008e\u00012\u00020\u0001:\u0002\u008e\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u001a2\b\b\u0001\u0010\u0017\u001a\u00020\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\tH\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b!\u0010\"J)\u0010'\u001a\u00020&2\b\b\u0001\u0010#\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b)\u0010\"J)\u0010*\u001a\u00020&2\b\b\u0001\u0010#\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b*\u0010(J\u000f\u0010,\u001a\u00020+H\u0017¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0017¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020$H\u0017¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0017¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0017¢\u0006\u0004\b7\u00108JY\u0010E\u001a\u00020D2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0001\u00109\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0017¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020<H\u0017¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020B2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0017¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020N2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020>H\u0017¢\u0006\u0004\bQ\u0010RJ+\u0010V\u001a\u00020U2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010S\u001a\u00020@2\b\b\u0001\u0010T\u001a\u00020@H\u0017¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH\u0017¢\u0006\u0004\bY\u0010ZJ\u001f\u0010[\u001a\u00020@2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010A\u001a\u00020@H\u0017¢\u0006\u0004\b[\u0010\\J\u001f\u0010]\u001a\u00020@2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010A\u001a\u00020@H\u0017¢\u0006\u0004\b]\u0010\\J\u000f\u0010^\u001a\u00020\u0004H\u0017¢\u0006\u0004\b^\u0010_J\u000f\u0010a\u001a\u00020`H\u0017¢\u0006\u0004\ba\u0010bJ%\u0010e\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020K0cH\u0017¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020g2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\bh\u0010iJ+\u0010l\u001a\u00020k2\b\b\u0001\u0010\u0017\u001a\u00020\u000f2\b\b\u0001\u0010j\u001a\u00020g2\u0006\u0010\u0019\u001a\u00020\tH\u0017¢\u0006\u0004\bl\u0010mJ\u0017\u0010n\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0017¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0017¢\u0006\u0004\bp\u0010oJS\u0010t\u001a\u00020s2\u0006\u0010q\u001a\u00020\r2\u0006\u0010;\u001a\u00020:2\b\b\u0001\u0010r\u001a\u00020&2\b\b\u0001\u00109\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010C\u001a\u00020BH\u0017¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u00020g2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\bv\u0010iJ\u0017\u0010w\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\bw\u0010\u0011J+\u0010x\u001a\u00020:2\b\b\u0001\u0010\u0017\u001a\u00020\u000f2\b\b\u0001\u0010j\u001a\u00020g2\u0006\u0010\u0019\u001a\u00020\tH\u0017¢\u0006\u0004\bx\u0010yJ\u0017\u0010{\u001a\u00020z2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b{\u0010|J\u000f\u0010~\u001a\u00020}H\u0017¢\u0006\u0004\b~\u0010\u007fJ\u0013\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0013\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0017¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0005\b\u0086\u0001\u0010\u0011J\u0019\u0010\u0087\u0001\u001a\u00020g2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0087\u0001\u0010iJ/\u0010\u0089\u0001\u001a\u00030\u0088\u00012\b\b\u0001\u0010\u0017\u001a\u00020\u000f2\b\b\u0001\u0010j\u001a\u00020g2\u0006\u0010\u0019\u001a\u00020\tH\u0017¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J+\u0010\u008c\u0001\u001a\u00030\u008b\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0017¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/disney/id/android/dependencyinjection/DIModule;", "", "<init>", "()V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lkotlinx/coroutines/m0;", "exceptionHandler", "(Lcom/disney/id/android/core/logging/Stumper;)Lkotlinx/coroutines/m0;", "Lcom/google/gson/Gson;", "provideGson", "()Lcom/google/gson/Gson;", "provideStandardGson", "Landroid/content/Context;", "appContext", "Lokhttp3/OkHttpClient;", "provideFEETOkHttpClient", "(Landroid/content/Context;)Lokhttp3/OkHttpClient;", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lokhttp3/HttpUrl;", "provideFEETUrl", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)Lokhttp3/HttpUrl;", "okHttpClient", "httpUrl", "gson", "Lcom/disney/id/android/network/FEETService;", "provideFEETService", "(Lokhttp3/OkHttpClient;Lokhttp3/HttpUrl;Lcom/google/gson/Gson;)Lcom/disney/id/android/network/FEETService;", "Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "provideTelemetryDatabase", "(Landroid/content/Context;)Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "Landroid/content/SharedPreferences;", "provideSecureSharedPreferences", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "prefs", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "telemetryHolder", "Lcom/disney/id/android/storage/LocalStorage;", "provideSecureStorage", "(Landroid/content/SharedPreferences;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/TelemetryHolder;)Lcom/disney/id/android/storage/LocalStorage;", "provideUnsecureSharedPreferences", "provideUnsecureStorage", "Lcom/disney/id/android/core/user/UserHolder;", "provideUserHolder", "()Lcom/disney/id/android/core/user/UserHolder;", "Lcom/disney/id/android/core/token/TokenHolder;", "provideTokenHolder", "()Lcom/disney/id/android/core/token/TokenHolder;", "provideTelemetryHolder", "()Lcom/disney/id/android/telemetry/TelemetryHolder;", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "provideRegisteredDeviceHolder", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "provideSessionProviderHolder", "()Lcom/disney/id/android/core/session/SessionProviderHolder;", "unsecureStorage", "Lcom/disney/id/android/network/OrchestrationGraphService;", "graphService", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "siteConfigHolder", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lkotlinx/coroutines/p0;", "defaultScope", "Lcom/disney/id/android/network/ConnectivityMonitor;", "connectivityMonitor", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "provideSiteConfigController", "(Landroid/content/Context;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/core/configuration/IdentityConfig;Lcom/disney/id/android/network/OrchestrationGraphService;Lcom/disney/id/android/core/scalp/SiteConfigHolder;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/logging/Stumper;Lkotlinx/coroutines/p0;Lcom/disney/id/android/network/ConnectivityMonitor;)Lcom/disney/id/android/core/scalp/SiteConfigController;", "provideSiteConfigHolder", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "provideConnectivityMonitor", "(Landroid/content/Context;)Lcom/disney/id/android/network/ConnectivityMonitor;", "Lcom/disney/id/android/session/Session;", "provideSession", "()Lcom/disney/id/android/session/Session;", "Lcom/disney/id/android/core/swid/SWID;", "provideSWID", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)Lcom/disney/id/android/core/swid/SWID;", "provideTelemetry", "()Lcom/disney/id/android/telemetry/Telemetry;", "telemetryScope", "senderScope", "Lcom/disney/id/android/telemetry/EventQueue;", "provideEventQueue", "(Landroid/content/Context;Lkotlinx/coroutines/p0;Lkotlinx/coroutines/p0;)Lcom/disney/id/android/telemetry/EventQueue;", "Lcom/disney/id/android/telemetry/Sender;", "provideSender", "()Lcom/disney/id/android/telemetry/Sender;", "provideTelemetryScope", "(Lcom/disney/id/android/core/logging/Stumper;Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/p0;", "provideSenderScope", "provideStumper", "()Lcom/disney/id/android/core/logging/Stumper;", "Lcom/disney/id/android/core/logging/NetworkStumper;", "provideNetworkStumper", "()Lcom/disney/id/android/core/logging/NetworkStumper;", "Ljavax/inject/Provider;", "session", "provideIdPOkHttpClient", "(Landroid/content/Context;Ljavax/inject/Provider;)Lokhttp3/OkHttpClient;", "", "provideIdPURL", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)Ljava/lang/String;", "baseUrl", "Lcom/disney/id/android/network/IdentityProviderService;", "provideIdPService", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/disney/id/android/network/IdentityProviderService;", "provideRefreshTokenScope", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/p0;", "provideEnrichScope", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "secureStorage", "Lcom/disney/id/android/core/migration/MigrationHandler;", "provideMigrationHandler", "(Landroid/content/Context;Lcom/disney/id/android/network/OrchestrationGraphService;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/core/configuration/IdentityConfig;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/network/ConnectivityMonitor;)Lcom/disney/id/android/core/migration/MigrationHandler;", "provideOrchestrationGraphURL", "provideOrchestrationGraphOkHttpClient", "provideOrchestrationGraphService", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/disney/id/android/network/OrchestrationGraphService;", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "provideBiometricSupport", "(Landroid/content/Context;)Lcom/disney/id/android/core/biometrics/BiometricSupport;", "Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", "provideLegacyBiometricSupport", "()Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", "Lcom/disney/id/android/uxproxy/DSLProvider;", "provideDSLProvider", "()Lcom/disney/id/android/uxproxy/DSLProvider;", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "provideOIDCLogin", "()Lcom/disney/id/android/core/oidc/OIDCHandler;", "provideDSLOkHttpClient", "provideDSLURL", "Lcom/disney/id/android/network/DSLService;", "provideDSLService", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/disney/id/android/network/DSLService;", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "provideRecaptchaProvider", "(Landroid/content/Context;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/Telemetry;)Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDIModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DIModule.kt\ncom/disney/id/android/dependencyinjection/DIModule\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,465:1\n47#2,4:466\n*S KotlinDebug\n*F\n+ 1 DIModule.kt\ncom/disney/id/android/dependencyinjection/DIModule\n*L\n283#1:466,4\n*E\n"})
public class DIModule {
    public static final int $stable = 0;
    public static final long CONNECTION_TIMEOUT_SECONDS = 5;
    public static final String COROUTINE_EXCEPTION = "COROUTINE_EXCEPTION";
    public static final String DSL_SERVICE = "DSLService";
    public static final String ENRICH_SCOPE = "EnrichScope";
    public static final String FEET = "FEET";
    public static final String IDENTITY_PROVIDER = "IdentityProvider";
    public static final long NETWORK_READ_TIMEOUT_SECONDS = 30;
    public static final String ORCHESTRATION_GRAPHQL = "OrchestrationGraphQL";
    public static final String REFRESH_TOKEN_SCOPE = "RefreshTokenScope";
    private static final String SECURE_PREFS_NAME = "identity_sdk_secure_shared_prefs";
    public static final String SECURE_SHARED_PREFS = "SecureSharedPreferences";
    public static final String SECURE_STORAGE = "SecureStorage";
    public static final String SENDER_SCOPE = "SenderScope";
    public static final String STANDARD_GSON = "StandardGson";
    private static final String TELEMETRY_DATABASE = "identity_sdk_telemetry_database";
    public static final String TELEMETRY_SCOPE = "TelemetryScope";
    public static final String UNSECURE_PREFS_NAME = "identity_sdk_unsecure_shared_prefs";
    public static final String UNSECURE_SHARED_PREFS = "UnsecureSharedPreferences";
    public static final String UNSECURE_STORAGE = "UnsecureStorage";

    private final m0 exceptionHandler(Stumper stumper) {
        return new DIModule$exceptionHandler$$inlined$CoroutineExceptionHandler$1(m0.w0, stumper);
    }

    @Singleton
    public BiometricSupport provideBiometricSupport(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new IdentityBiometricSupport(appContext);
    }

    @Singleton
    public ConnectivityMonitor provideConnectivityMonitor(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new AndroidConnectivityMonitor(appContext);
    }

    @Singleton
    @Named(DSL_SERVICE)
    public OkHttpClient provideDSLOkHttpClient(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(new AuthorizationInterceptor(new Provider() { // from class: com.disney.id.android.dependencyinjection.b
            public final Object get() {
                return this.a.provideSession();
            }
        })).addInterceptor(new IdentityConfigHeaderOverrideInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor(null, 1, null);
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Singleton
    public DSLProvider provideDSLProvider() {
        return new IdentityDSLProvider();
    }

    @Singleton
    public DSLService provideDSLService(@Named(DSL_SERVICE) OkHttpClient okHttpClient, @Named(DSL_SERVICE) String baseUrl, Gson gson) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new NetworkResponseAdapterFactory()).addConverterFactory(GsonConverterFactory.create(gson)).build().create(DSLService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (DSLService) objCreate;
    }

    @Named(DSL_SERVICE)
    public String provideDSLURL(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return EnvironmentConfiguration.INSTANCE.dslURL(identityConfig.getEnvironment());
    }

    @Singleton
    @Named(ENRICH_SCOPE)
    public p0 provideEnrichScope(p0 defaultScope) {
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return q0.a(l0.limitedParallelism$default(g1.a(), 1, (String) null, 2, (Object) null).plus(i2.a(i2.m(defaultScope.getCoroutineContext()))));
    }

    @Singleton
    public EventQueue provideEventQueue(Context appContext, @Named(TELEMETRY_SCOPE) p0 telemetryScope, @Named(SENDER_SCOPE) p0 senderScope) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(telemetryScope, "telemetryScope");
        Intrinsics.checkNotNullParameter(senderScope, "senderScope");
        return new TelemetryEventQueue(telemetryScope, senderScope);
    }

    @Singleton
    @Named(FEET)
    public OkHttpClient provideFEETOkHttpClient(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(new UserAgentInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor(LogLevel.TRACE);
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Singleton
    public FEETService provideFEETService(@Named(FEET) OkHttpClient okHttpClient, @Named(FEET) HttpUrl httpUrl, Gson gson) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(httpUrl).client(okHttpClient).addConverterFactory(GsonConverterFactory.create(gson)).build().create(FEETService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FEETService) objCreate;
    }

    @Named(FEET)
    public HttpUrl provideFEETUrl(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return HttpUrl.Companion.get(EnvironmentConfiguration.INSTANCE.feetURL(identityConfig.getEnvironment()));
    }

    @Singleton
    public Gson provideGson() {
        Gson gsonCreate = new GsonBuilder().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        return gsonCreate;
    }

    @Singleton
    @Named(IDENTITY_PROVIDER)
    public OkHttpClient provideIdPOkHttpClient(Context appContext, Provider<Session> session) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(session, "session");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).followRedirects(false).addInterceptor(new UserAgentInterceptor()).addInterceptor(new AuthorizationInterceptor(session)).addInterceptor(new IdentityConfigHeaderOverrideInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor(null, 1, null);
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Singleton
    public IdentityProviderService provideIdPService(@Named(IDENTITY_PROVIDER) OkHttpClient okHttpClient, @Named(IDENTITY_PROVIDER) String baseUrl, Gson gson) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new NetworkResponseAdapterFactory()).addConverterFactory(GsonConverterFactory.create(gson)).build().create(IdentityProviderService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (IdentityProviderService) objCreate;
    }

    @Named(IDENTITY_PROVIDER)
    public String provideIdPURL(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return EnvironmentConfiguration.INSTANCE.identityURL(identityConfig.getEnvironment());
    }

    @Singleton
    public V4BiometricSupport provideLegacyBiometricSupport() {
        return new LegacyBiometricSupport();
    }

    @Singleton
    public MigrationHandler provideMigrationHandler(Context context, OrchestrationGraphService graphService, @Named(SECURE_STORAGE) LocalStorage secureStorage, @Named(UNSECURE_STORAGE) LocalStorage unsecureStorage, IdentityConfig identityConfig, Telemetry telemetry, Stumper stumper, ConnectivityMonitor connectivityMonitor) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(graphService, "graphService");
        Intrinsics.checkNotNullParameter(secureStorage, "secureStorage");
        Intrinsics.checkNotNullParameter(unsecureStorage, "unsecureStorage");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(connectivityMonitor, "connectivityMonitor");
        return new IdentityMigrationHandler(context, graphService, secureStorage, unsecureStorage, identityConfig, telemetry, stumper, connectivityMonitor);
    }

    @Singleton
    public NetworkStumper provideNetworkStumper() {
        return new NetworkStumper();
    }

    @Singleton
    public OIDCHandler provideOIDCLogin() {
        return new IdentityOIDCHandler();
    }

    @Singleton
    @Named(ORCHESTRATION_GRAPHQL)
    public OkHttpClient provideOrchestrationGraphOkHttpClient(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(new UserAgentInterceptor()).addInterceptor(new GraphAuthorizationInterceptor(new Provider() { // from class: com.disney.id.android.dependencyinjection.a
            public final Object get() {
                return this.a.provideSession();
            }
        })).addInterceptor(new OrchestrationInterceptor()).addInterceptor(new IdentityConfigHeaderOverrideInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor(null, 1, null);
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Singleton
    public OrchestrationGraphService provideOrchestrationGraphService(@Named(ORCHESTRATION_GRAPHQL) OkHttpClient okHttpClient, @Named(ORCHESTRATION_GRAPHQL) String baseUrl, Gson gson) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new NetworkResponseAdapterFactory()).addConverterFactory(GsonConverterFactory.create(GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null))).build().create(OrchestrationGraphService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (OrchestrationGraphService) objCreate;
    }

    @Singleton
    @Named(ORCHESTRATION_GRAPHQL)
    public String provideOrchestrationGraphURL(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return EnvironmentConfiguration.INSTANCE.orchestrationURL(identityConfig.getEnvironment());
    }

    @Singleton
    public RecaptchaProvider provideRecaptchaProvider(Context appContext, Stumper stumper, Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        return new IdentityRecaptchaProvider(appContext, stumper, telemetry);
    }

    @Singleton
    @Named(REFRESH_TOKEN_SCOPE)
    public p0 provideRefreshTokenScope(p0 defaultScope) {
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return q0.a(l0.limitedParallelism$default(g1.a(), 1, (String) null, 2, (Object) null).plus(i2.a(i2.m(defaultScope.getCoroutineContext()))));
    }

    @Singleton
    public RegisteredDeviceHolder provideRegisteredDeviceHolder() {
        return new IdentityRegisteredDeviceHolder();
    }

    @Singleton
    public SWID provideSWID(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return new SWIDController(identityConfig);
    }

    @Singleton
    @Named(SECURE_SHARED_PREFS)
    public SharedPreferences provideSecureSharedPreferences(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new TinkEncryptedStorageWrapper(appContext, SECURE_PREFS_NAME);
    }

    @Singleton
    @Named(SECURE_STORAGE)
    public LocalStorage provideSecureStorage(@Named(SECURE_SHARED_PREFS) SharedPreferences prefs, Stumper stumper, TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetryHolder, "telemetryHolder");
        return new SharedPreferencesStorage(prefs, stumper, telemetryHolder);
    }

    public Sender provideSender() {
        return new FEETSender();
    }

    @Singleton
    @Named(SENDER_SCOPE)
    public p0 provideSenderScope(Stumper stumper, p0 defaultScope) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return q0.a(l0.limitedParallelism$default(g1.b(), 1, (String) null, 2, (Object) null).plus(b3.a(i2.m(defaultScope.getCoroutineContext()))).plus(exceptionHandler(stumper)));
    }

    @Singleton
    public Session provideSession() {
        return new IdentitySession();
    }

    @Singleton
    public SessionProviderHolder provideSessionProviderHolder() {
        return new IdentitySessionProviderHolder();
    }

    @Singleton
    public SiteConfigController provideSiteConfigController(Context appContext, @Named(UNSECURE_STORAGE) LocalStorage unsecureStorage, IdentityConfig identityConfig, OrchestrationGraphService graphService, SiteConfigHolder siteConfigHolder, Telemetry telemetry, Stumper stumper, p0 defaultScope, ConnectivityMonitor connectivityMonitor) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(unsecureStorage, "unsecureStorage");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(graphService, "graphService");
        Intrinsics.checkNotNullParameter(siteConfigHolder, "siteConfigHolder");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        Intrinsics.checkNotNullParameter(connectivityMonitor, "connectivityMonitor");
        return new SCALPController(appContext, unsecureStorage, identityConfig, graphService, siteConfigHolder, telemetry, stumper, defaultScope, connectivityMonitor);
    }

    @Singleton
    public SiteConfigHolder provideSiteConfigHolder() {
        return new IdentitySiteConfigHolder();
    }

    @Singleton
    @Named(STANDARD_GSON)
    public Gson provideStandardGson() {
        return GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
    }

    @Singleton
    public Stumper provideStumper() {
        return new Stumper();
    }

    @Singleton
    public Telemetry provideTelemetry() {
        return new IdentityTelemetry();
    }

    @Singleton
    public TelemetryDatabase provideTelemetryDatabase(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        f0.a aVarA = x.a(appContext, TelemetryDatabase.class, TELEMETRY_DATABASE);
        TelemetryDatabase.Companion companion = TelemetryDatabase.INSTANCE;
        return (TelemetryDatabase) aVarA.b(new b9.b[]{companion.getMIGRATION_1_2()}).b(new b9.b[]{companion.getMIGRATION_2_3()}).b(new b9.b[]{companion.getMIGRATION_3_4()}).f(true).d();
    }

    @Singleton
    public TelemetryHolder provideTelemetryHolder() {
        return new IdentityTelemetryHolder();
    }

    @Singleton
    @Named(TELEMETRY_SCOPE)
    public p0 provideTelemetryScope(Stumper stumper, p0 defaultScope) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return q0.a(l0.limitedParallelism$default(g1.b(), 1, (String) null, 2, (Object) null).plus(b3.a(i2.m(defaultScope.getCoroutineContext()))).plus(exceptionHandler(stumper)));
    }

    @Singleton
    public TokenHolder provideTokenHolder() {
        return new IdentityTokenHolder();
    }

    @Singleton
    @Named(UNSECURE_SHARED_PREFS)
    public SharedPreferences provideUnsecureSharedPreferences(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SharedPreferences sharedPreferences = appContext.getSharedPreferences(UNSECURE_PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Singleton
    @Named(UNSECURE_STORAGE)
    public LocalStorage provideUnsecureStorage(@Named(UNSECURE_SHARED_PREFS) SharedPreferences prefs, Stumper stumper, TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetryHolder, "telemetryHolder");
        return new SharedPreferencesStorage(prefs, stumper, telemetryHolder);
    }

    @Singleton
    public UserHolder provideUserHolder() {
        return new IdentityUserHolder();
    }
}
