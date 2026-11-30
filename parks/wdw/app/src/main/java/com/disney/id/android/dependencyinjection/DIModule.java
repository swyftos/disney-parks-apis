package com.disney.id.android.dependencyinjection;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.room.f0;
import androidx.room.x;
import com.couchbase.lite.internal.core.C4Constants;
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
import com.disney.id.android.core.utilities.AndroidDeviceClock;
import com.disney.id.android.core.utilities.DeviceClock;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.core.utilities.IdentityServerTimeHolder;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.network.AndroidConnectivityMonitor;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.DSLService;
import com.disney.id.android.network.FEETService;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.NetworkResponseAdapterFactory;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor;
import com.disney.id.android.network.interceptors.HttpStatusTelemetryInterceptor;
import com.disney.id.android.network.interceptors.IdentityConfigHeaderOverrideInterceptor;
import com.disney.id.android.network.interceptors.NetworkLoggingInterceptor;
import com.disney.id.android.network.interceptors.OrchestrationInterceptor;
import com.disney.id.android.network.interceptors.SessionProviderHeaderOverrideInterceptor;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u0000 \u0099\u00012\u00020\u0001:\u0002\u0099\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001e\u001a\u00020\u001d2\b\b\u0001\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\fH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b$\u0010%J)\u0010*\u001a\u00020)2\b\b\u0001\u0010&\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H\u0017¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b,\u0010%J)\u0010-\u001a\u00020)2\b\b\u0001\u0010&\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H\u0017¢\u0006\u0004\b-\u0010+J\u000f\u0010/\u001a\u00020.H\u0017¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0017¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020'H\u0017¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0017¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0017¢\u0006\u0004\b:\u0010;JY\u0010H\u001a\u00020G2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010<\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0017¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020?H\u0017¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020L2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\bM\u0010NJ!\u0010Q\u001a\u00020P2\u0006\u0010O\u001a\u00020L2\b\b\u0001\u0010<\u001a\u00020)H\u0017¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020E2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH\u0017¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020X2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020AH\u0017¢\u0006\u0004\b[\u0010\\J+\u0010`\u001a\u00020_2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010]\u001a\u00020C2\b\b\u0001\u0010^\u001a\u00020CH\u0017¢\u0006\u0004\b`\u0010aJ\u000f\u0010c\u001a\u00020bH\u0017¢\u0006\u0004\bc\u0010dJ\u001f\u0010e\u001a\u00020C2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010D\u001a\u00020CH\u0017¢\u0006\u0004\be\u0010fJ\u001f\u0010g\u001a\u00020C2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010D\u001a\u00020CH\u0017¢\u0006\u0004\bg\u0010fJ\u000f\u0010h\u001a\u00020\u0004H\u0017¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH\u0017¢\u0006\u0004\bk\u0010lJ%\u0010o\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010n\u001a\b\u0012\u0004\u0012\u00020U0mH\u0017¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020q2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\br\u0010sJ7\u0010w\u001a\u00020v2\b\b\u0001\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010t\u001a\u00020q2\u0006\u0010\u001c\u001a\u00020\f2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010PH\u0017¢\u0006\u0004\bw\u0010xJ\u0017\u0010y\u001a\u00020C2\u0006\u0010D\u001a\u00020CH\u0017¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020C2\u0006\u0010D\u001a\u00020CH\u0017¢\u0006\u0004\b{\u0010zJ\\\u0010\u007f\u001a\u00020~2\u0006\u0010|\u001a\u00020\u00102\u0006\u0010>\u001a\u00020=2\b\b\u0001\u0010}\u001a\u00020)2\b\b\u0001\u0010<\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010B\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010F\u001a\u00020E2\u0006\u0010u\u001a\u00020PH\u0017¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020q2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0005\b\u0081\u0001\u0010sJ'\u0010\u0082\u0001\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010n\u001a\b\u0012\u0004\u0012\u00020U0mH\u0017¢\u0006\u0005\b\u0082\u0001\u0010pJ:\u0010\u0083\u0001\u001a\u00020=2\b\b\u0001\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010t\u001a\u00020q2\u0006\u0010\u001c\u001a\u00020\f2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010PH\u0017¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001b\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0017¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0017¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0013\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0017¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J'\u0010\u0091\u0001\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010n\u001a\b\u0012\u0004\u0012\u00020U0mH\u0017¢\u0006\u0005\b\u0091\u0001\u0010pJ\u0019\u0010\u0092\u0001\u001a\u00020q2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0005\b\u0092\u0001\u0010sJ;\u0010\u0094\u0001\u001a\u00030\u0093\u00012\b\b\u0001\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010t\u001a\u00020q2\u0006\u0010\u001c\u001a\u00020\f2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010PH\u0017¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J+\u0010\u0097\u0001\u001a\u00030\u0096\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010B\u001a\u00020AH\u0017¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/disney/id/android/dependencyinjection/DIModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lkotlinx/coroutines/m0;", "exceptionHandler", "(Lcom/disney/id/android/core/logging/Stumper;)Lkotlinx/coroutines/m0;", "Lcom/disney/id/android/network/interceptors/HttpStatusTelemetryInterceptor;", "httpStatusTelemetryInterceptor", "()Lcom/disney/id/android/network/interceptors/HttpStatusTelemetryInterceptor;", "Lcom/google/gson/Gson;", "provideGson", "()Lcom/google/gson/Gson;", "provideStandardGson", "Landroid/content/Context;", "appContext", "Lokhttp3/OkHttpClient;", "provideFEETOkHttpClient", "(Landroid/content/Context;)Lokhttp3/OkHttpClient;", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lokhttp3/HttpUrl;", "provideFEETUrl", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)Lokhttp3/HttpUrl;", "okHttpClient", "httpUrl", "gson", "Lcom/disney/id/android/network/FEETService;", "provideFEETService", "(Lokhttp3/OkHttpClient;Lokhttp3/HttpUrl;Lcom/google/gson/Gson;)Lcom/disney/id/android/network/FEETService;", "Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "provideTelemetryDatabase", "(Landroid/content/Context;)Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "Landroid/content/SharedPreferences;", "provideSecureSharedPreferences", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "prefs", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "telemetryHolder", "Lcom/disney/id/android/storage/LocalStorage;", "provideSecureStorage", "(Landroid/content/SharedPreferences;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/TelemetryHolder;)Lcom/disney/id/android/storage/LocalStorage;", "provideUnsecureSharedPreferences", "provideUnsecureStorage", "Lcom/disney/id/android/core/user/UserHolder;", "provideUserHolder", "()Lcom/disney/id/android/core/user/UserHolder;", "Lcom/disney/id/android/core/token/TokenHolder;", "provideTokenHolder", "()Lcom/disney/id/android/core/token/TokenHolder;", "provideTelemetryHolder", "()Lcom/disney/id/android/telemetry/TelemetryHolder;", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "provideRegisteredDeviceHolder", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "provideSessionProviderHolder", "()Lcom/disney/id/android/core/session/SessionProviderHolder;", "unsecureStorage", "Lcom/disney/id/android/network/OrchestrationGraphService;", "graphService", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "siteConfigHolder", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lkotlinx/coroutines/p0;", "defaultScope", "Lcom/disney/id/android/network/ConnectivityMonitor;", "connectivityMonitor", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "provideSiteConfigController", "(Landroid/content/Context;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/core/configuration/IdentityConfig;Lcom/disney/id/android/network/OrchestrationGraphService;Lcom/disney/id/android/core/scalp/SiteConfigHolder;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/logging/Stumper;Lkotlinx/coroutines/p0;Lcom/disney/id/android/network/ConnectivityMonitor;)Lcom/disney/id/android/core/scalp/SiteConfigController;", "provideSiteConfigHolder", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "Lcom/disney/id/android/core/utilities/DeviceClock;", "provideDeviceClock", "(Landroid/content/Context;)Lcom/disney/id/android/core/utilities/DeviceClock;", "deviceClock", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "provideServerTimeHolder", "(Lcom/disney/id/android/core/utilities/DeviceClock;Lcom/disney/id/android/storage/LocalStorage;)Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "provideConnectivityMonitor", "(Landroid/content/Context;)Lcom/disney/id/android/network/ConnectivityMonitor;", "Lcom/disney/id/android/session/Session;", "provideSession", "()Lcom/disney/id/android/session/Session;", "Lcom/disney/id/android/core/swid/SWID;", "provideSWID", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)Lcom/disney/id/android/core/swid/SWID;", "provideTelemetry", "()Lcom/disney/id/android/telemetry/Telemetry;", "telemetryScope", "senderScope", "Lcom/disney/id/android/telemetry/EventQueue;", "provideEventQueue", "(Landroid/content/Context;Lkotlinx/coroutines/p0;Lkotlinx/coroutines/p0;)Lcom/disney/id/android/telemetry/EventQueue;", "Lcom/disney/id/android/telemetry/Sender;", "provideSender", "()Lcom/disney/id/android/telemetry/Sender;", "provideTelemetryScope", "(Lcom/disney/id/android/core/logging/Stumper;Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/p0;", "provideSenderScope", "provideStumper", "()Lcom/disney/id/android/core/logging/Stumper;", "Lcom/disney/id/android/core/logging/NetworkStumper;", "provideNetworkStumper", "()Lcom/disney/id/android/core/logging/NetworkStumper;", "Ljavax/inject/Provider;", "session", "provideIdPOkHttpClient", "(Landroid/content/Context;Ljavax/inject/Provider;)Lokhttp3/OkHttpClient;", C4Constants.LogDomain.DEFAULT, "provideIdPURL", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)Ljava/lang/String;", "baseUrl", "serverTimeHolder", "Lcom/disney/id/android/network/IdentityProviderService;", "provideIdPService", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lcom/google/gson/Gson;Lcom/disney/id/android/core/utilities/ServerTimeHolder;)Lcom/disney/id/android/network/IdentityProviderService;", "provideRefreshTokenScope", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/p0;", "provideEnrichScope", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "secureStorage", "Lcom/disney/id/android/core/migration/MigrationHandler;", "provideMigrationHandler", "(Landroid/content/Context;Lcom/disney/id/android/network/OrchestrationGraphService;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/core/configuration/IdentityConfig;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/network/ConnectivityMonitor;Lcom/disney/id/android/core/utilities/ServerTimeHolder;)Lcom/disney/id/android/core/migration/MigrationHandler;", "provideOrchestrationGraphURL", "provideOrchestrationGraphOkHttpClient", "provideOrchestrationGraphService", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lcom/google/gson/Gson;Lcom/disney/id/android/core/utilities/ServerTimeHolder;)Lcom/disney/id/android/network/OrchestrationGraphService;", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "provideBiometricSupport", "(Landroid/content/Context;)Lcom/disney/id/android/core/biometrics/BiometricSupport;", "Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", "provideLegacyBiometricSupport", "()Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", "Lcom/disney/id/android/uxproxy/DSLProvider;", "provideDSLProvider", "()Lcom/disney/id/android/uxproxy/DSLProvider;", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "provideOIDCLogin", "()Lcom/disney/id/android/core/oidc/OIDCHandler;", "provideDSLOkHttpClient", "provideDSLURL", "Lcom/disney/id/android/network/DSLService;", "provideDSLService", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lcom/google/gson/Gson;Lcom/disney/id/android/core/utilities/ServerTimeHolder;)Lcom/disney/id/android/network/DSLService;", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "provideRecaptchaProvider", "(Landroid/content/Context;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/Telemetry;)Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDIModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DIModule.kt\ncom/disney/id/android/dependencyinjection/DIModule\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,506:1\n47#2,4:507\n*S KotlinDebug\n*F\n+ 1 DIModule.kt\ncom/disney/id/android/dependencyinjection/DIModule\n*L\n298#1:507,4\n*E\n"})
public class DIModule {
    public static final int $stable = 0;
    public static final long CONNECTION_TIMEOUT_SECONDS = 5;

    @NotNull
    public static final String COROUTINE_EXCEPTION = "COROUTINE_EXCEPTION";

    @NotNull
    public static final String DSL_SERVICE = "DSLService";

    @NotNull
    public static final String ENRICH_SCOPE = "EnrichScope";

    @NotNull
    public static final String FEET = "FEET";

    @NotNull
    public static final String IDENTITY_PROVIDER = "IdentityProvider";
    public static final long NETWORK_READ_TIMEOUT_SECONDS = 30;

    @NotNull
    public static final String ORCHESTRATION_GRAPHQL = "OrchestrationGraphQL";

    @NotNull
    public static final String REFRESH_TOKEN_SCOPE = "RefreshTokenScope";

    @NotNull
    private static final String SECURE_PREFS_NAME = "identity_sdk_secure_shared_prefs";

    @NotNull
    public static final String SECURE_SHARED_PREFS = "SecureSharedPreferences";

    @NotNull
    public static final String SECURE_STORAGE = "SecureStorage";

    @NotNull
    public static final String SENDER_SCOPE = "SenderScope";

    @NotNull
    public static final String STANDARD_GSON = "StandardGson";

    @NotNull
    private static final String TELEMETRY_DATABASE = "identity_sdk_telemetry_database";

    @NotNull
    public static final String TELEMETRY_SCOPE = "TelemetryScope";

    @NotNull
    public static final String UNSECURE_PREFS_NAME = "identity_sdk_unsecure_shared_prefs";

    @NotNull
    public static final String UNSECURE_SHARED_PREFS = "UnsecureSharedPreferences";

    @NotNull
    public static final String UNSECURE_STORAGE = "UnsecureStorage";

    private final m0 exceptionHandler(Stumper stumper) {
        return new DIModule$exceptionHandler$$inlined$CoroutineExceptionHandler$1(m0.e0, stumper);
    }

    private final HttpStatusTelemetryInterceptor httpStatusTelemetryInterceptor() {
        return new HttpStatusTelemetryInterceptor(new Function2() { // from class: com.disney.id.android.dependencyinjection.a
            public final Object invoke(Object obj, Object obj2) {
                return DIModule.httpStatusTelemetryInterceptor$lambda$2(this.a, (String) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit httpStatusTelemetryInterceptor$lambda$2(DIModule dIModule, String str, int i) {
        Intrinsics.checkNotNullParameter(str, "transactionId");
        dIModule.provideTelemetry().recordHttpStatus(str, i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ DSLService provideDSLService$default(DIModule dIModule, OkHttpClient okHttpClient, String str, Gson gson, ServerTimeHolder serverTimeHolder, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideDSLService");
        }
        if ((i & 8) != 0) {
            serverTimeHolder = null;
        }
        return dIModule.provideDSLService(okHttpClient, str, gson, serverTimeHolder);
    }

    public static /* synthetic */ IdentityProviderService provideIdPService$default(DIModule dIModule, OkHttpClient okHttpClient, String str, Gson gson, ServerTimeHolder serverTimeHolder, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideIdPService");
        }
        if ((i & 8) != 0) {
            serverTimeHolder = null;
        }
        return dIModule.provideIdPService(okHttpClient, str, gson, serverTimeHolder);
    }

    public static /* synthetic */ OrchestrationGraphService provideOrchestrationGraphService$default(DIModule dIModule, OkHttpClient okHttpClient, String str, Gson gson, ServerTimeHolder serverTimeHolder, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideOrchestrationGraphService");
        }
        if ((i & 8) != 0) {
            serverTimeHolder = null;
        }
        return dIModule.provideOrchestrationGraphService(okHttpClient, str, gson, serverTimeHolder);
    }

    @Singleton
    @NotNull
    public BiometricSupport provideBiometricSupport(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new IdentityBiometricSupport(appContext);
    }

    @Singleton
    @NotNull
    public ConnectivityMonitor provideConnectivityMonitor(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new AndroidConnectivityMonitor(appContext);
    }

    @Singleton
    @Named(DSL_SERVICE)
    @NotNull
    public OkHttpClient provideDSLOkHttpClient(@NotNull Context appContext, @NotNull Provider<Session> session) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(session, "session");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(httpStatusTelemetryInterceptor()).addInterceptor(new AuthorizationInterceptor(session)).addInterceptor(new IdentityConfigHeaderOverrideInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor(null, 1, null);
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Singleton
    @NotNull
    public DSLProvider provideDSLProvider() {
        return new IdentityDSLProvider();
    }

    @Singleton
    @NotNull
    public DSLService provideDSLService(@Named(DSL_SERVICE) @NotNull OkHttpClient okHttpClient, @Named(DSL_SERVICE) @NotNull String baseUrl, @NotNull Gson gson, @Nullable ServerTimeHolder serverTimeHolder) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new NetworkResponseAdapterFactory(serverTimeHolder)).addConverterFactory(GsonConverterFactory.create(gson)).build().create(DSLService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (DSLService) objCreate;
    }

    @Named(DSL_SERVICE)
    @NotNull
    public String provideDSLURL(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return EnvironmentConfiguration.INSTANCE.dslURL(identityConfig.getEnvironment());
    }

    @Singleton
    @NotNull
    public DeviceClock provideDeviceClock(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new AndroidDeviceClock(appContext);
    }

    @Singleton
    @Named(ENRICH_SCOPE)
    @NotNull
    public p0 provideEnrichScope(@NotNull p0 defaultScope) {
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return q0.a(l0.limitedParallelism$default(g1.a(), 1, (String) null, 2, (Object) null).plus(i2.a(i2.m(defaultScope.getCoroutineContext()))));
    }

    @Singleton
    @NotNull
    public EventQueue provideEventQueue(@NotNull Context appContext, @Named(TELEMETRY_SCOPE) @NotNull p0 telemetryScope, @Named(SENDER_SCOPE) @NotNull p0 senderScope) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(telemetryScope, "telemetryScope");
        Intrinsics.checkNotNullParameter(senderScope, "senderScope");
        return new TelemetryEventQueue(telemetryScope, senderScope);
    }

    @Singleton
    @Named(FEET)
    @NotNull
    public OkHttpClient provideFEETOkHttpClient(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(new UserAgentInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor(LogLevel.TRACE);
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Singleton
    @NotNull
    public FEETService provideFEETService(@Named(FEET) @NotNull OkHttpClient okHttpClient, @Named(FEET) @NotNull HttpUrl httpUrl, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(httpUrl).client(okHttpClient).addConverterFactory(GsonConverterFactory.create(gson)).build().create(FEETService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FEETService) objCreate;
    }

    @Named(FEET)
    @NotNull
    public HttpUrl provideFEETUrl(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return HttpUrl.Companion.get(EnvironmentConfiguration.INSTANCE.feetURL(identityConfig.getEnvironment()));
    }

    @Singleton
    @NotNull
    public Gson provideGson() {
        Gson gsonCreate = new GsonBuilder().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        return gsonCreate;
    }

    @Singleton
    @Named(IDENTITY_PROVIDER)
    @NotNull
    public OkHttpClient provideIdPOkHttpClient(@NotNull Context appContext, @NotNull Provider<Session> session) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(session, "session");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).followRedirects(false).addInterceptor(httpStatusTelemetryInterceptor()).addInterceptor(new UserAgentInterceptor()).addInterceptor(new AuthorizationInterceptor(session)).addInterceptor(new IdentityConfigHeaderOverrideInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor(null, 1, null);
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Singleton
    @NotNull
    public IdentityProviderService provideIdPService(@Named(IDENTITY_PROVIDER) @NotNull OkHttpClient okHttpClient, @Named(IDENTITY_PROVIDER) @NotNull String baseUrl, @NotNull Gson gson, @Nullable ServerTimeHolder serverTimeHolder) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new NetworkResponseAdapterFactory(serverTimeHolder)).addConverterFactory(GsonConverterFactory.create(gson)).build().create(IdentityProviderService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (IdentityProviderService) objCreate;
    }

    @Named(IDENTITY_PROVIDER)
    @NotNull
    public String provideIdPURL(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return EnvironmentConfiguration.INSTANCE.identityURL(identityConfig.getEnvironment());
    }

    @Singleton
    @NotNull
    public V4BiometricSupport provideLegacyBiometricSupport() {
        return new LegacyBiometricSupport();
    }

    @Singleton
    @NotNull
    public MigrationHandler provideMigrationHandler(@NotNull Context context, @NotNull OrchestrationGraphService graphService, @Named(SECURE_STORAGE) @NotNull LocalStorage secureStorage, @Named(UNSECURE_STORAGE) @NotNull LocalStorage unsecureStorage, @NotNull IdentityConfig identityConfig, @NotNull Telemetry telemetry, @NotNull Stumper stumper, @NotNull ConnectivityMonitor connectivityMonitor, @NotNull ServerTimeHolder serverTimeHolder) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(graphService, "graphService");
        Intrinsics.checkNotNullParameter(secureStorage, "secureStorage");
        Intrinsics.checkNotNullParameter(unsecureStorage, "unsecureStorage");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(connectivityMonitor, "connectivityMonitor");
        Intrinsics.checkNotNullParameter(serverTimeHolder, "serverTimeHolder");
        return new IdentityMigrationHandler(context, graphService, secureStorage, unsecureStorage, identityConfig, telemetry, stumper, connectivityMonitor, serverTimeHolder);
    }

    @Singleton
    @NotNull
    public NetworkStumper provideNetworkStumper() {
        return new NetworkStumper();
    }

    @Singleton
    @NotNull
    public OIDCHandler provideOIDCLogin() {
        return new IdentityOIDCHandler();
    }

    @Singleton
    @Named(ORCHESTRATION_GRAPHQL)
    @NotNull
    public OkHttpClient provideOrchestrationGraphOkHttpClient(@NotNull Context appContext, @NotNull Provider<Session> session) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(session, "session");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(httpStatusTelemetryInterceptor()).addInterceptor(new UserAgentInterceptor()).addInterceptor(new GraphAuthorizationInterceptor(session)).addInterceptor(new OrchestrationInterceptor()).addInterceptor(new SessionProviderHeaderOverrideInterceptor()).addInterceptor(new IdentityConfigHeaderOverrideInterceptor());
        NetworkLoggingInterceptor networkLoggingInterceptor = new NetworkLoggingInterceptor(null, 1, null);
        networkLoggingInterceptor.getLogType().set(LogType.BASIC);
        return builderAddInterceptor.addInterceptor(networkLoggingInterceptor).build();
    }

    @Singleton
    @NotNull
    public OrchestrationGraphService provideOrchestrationGraphService(@Named(ORCHESTRATION_GRAPHQL) @NotNull OkHttpClient okHttpClient, @Named(ORCHESTRATION_GRAPHQL) @NotNull String baseUrl, @NotNull Gson gson, @Nullable ServerTimeHolder serverTimeHolder) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new NetworkResponseAdapterFactory(serverTimeHolder)).addConverterFactory(GsonConverterFactory.create(GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null))).build().create(OrchestrationGraphService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (OrchestrationGraphService) objCreate;
    }

    @Singleton
    @Named(ORCHESTRATION_GRAPHQL)
    @NotNull
    public String provideOrchestrationGraphURL(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return EnvironmentConfiguration.INSTANCE.orchestrationURL(identityConfig.getEnvironment());
    }

    @Singleton
    @NotNull
    public RecaptchaProvider provideRecaptchaProvider(@NotNull Context appContext, @NotNull Stumper stumper, @NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        return new IdentityRecaptchaProvider(appContext, stumper, telemetry);
    }

    @Singleton
    @Named(REFRESH_TOKEN_SCOPE)
    @NotNull
    public p0 provideRefreshTokenScope(@NotNull p0 defaultScope) {
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return q0.a(l0.limitedParallelism$default(g1.a(), 1, (String) null, 2, (Object) null).plus(i2.a(i2.m(defaultScope.getCoroutineContext()))));
    }

    @Singleton
    @NotNull
    public RegisteredDeviceHolder provideRegisteredDeviceHolder() {
        return new IdentityRegisteredDeviceHolder();
    }

    @Singleton
    @NotNull
    public SWID provideSWID(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        return new SWIDController(identityConfig);
    }

    @Singleton
    @Named(SECURE_SHARED_PREFS)
    @NotNull
    public SharedPreferences provideSecureSharedPreferences(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new TinkEncryptedStorageWrapper(appContext, SECURE_PREFS_NAME);
    }

    @Singleton
    @Named(SECURE_STORAGE)
    @NotNull
    public LocalStorage provideSecureStorage(@Named(SECURE_SHARED_PREFS) @NotNull SharedPreferences prefs, @NotNull Stumper stumper, @NotNull TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetryHolder, "telemetryHolder");
        return new SharedPreferencesStorage(prefs, stumper, telemetryHolder);
    }

    @NotNull
    public Sender provideSender() {
        return new FEETSender();
    }

    @Singleton
    @Named(SENDER_SCOPE)
    @NotNull
    public p0 provideSenderScope(@NotNull Stumper stumper, @NotNull p0 defaultScope) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return q0.a(l0.limitedParallelism$default(g1.b(), 1, (String) null, 2, (Object) null).plus(b3.a(i2.m(defaultScope.getCoroutineContext()))).plus(exceptionHandler(stumper)));
    }

    @Singleton
    @NotNull
    public ServerTimeHolder provideServerTimeHolder(@NotNull DeviceClock deviceClock, @Named(UNSECURE_STORAGE) @NotNull LocalStorage unsecureStorage) {
        Intrinsics.checkNotNullParameter(deviceClock, "deviceClock");
        Intrinsics.checkNotNullParameter(unsecureStorage, "unsecureStorage");
        return new IdentityServerTimeHolder(deviceClock, unsecureStorage);
    }

    @Singleton
    @NotNull
    public Session provideSession() {
        return new IdentitySession();
    }

    @Singleton
    @NotNull
    public SessionProviderHolder provideSessionProviderHolder() {
        return new IdentitySessionProviderHolder();
    }

    @Singleton
    @NotNull
    public SiteConfigController provideSiteConfigController(@NotNull Context appContext, @Named(UNSECURE_STORAGE) @NotNull LocalStorage unsecureStorage, @NotNull IdentityConfig identityConfig, @NotNull OrchestrationGraphService graphService, @NotNull SiteConfigHolder siteConfigHolder, @NotNull Telemetry telemetry, @NotNull Stumper stumper, @NotNull p0 defaultScope, @NotNull ConnectivityMonitor connectivityMonitor) {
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
    @NotNull
    public SiteConfigHolder provideSiteConfigHolder() {
        return new IdentitySiteConfigHolder();
    }

    @Singleton
    @Named(STANDARD_GSON)
    @NotNull
    public Gson provideStandardGson() {
        return GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
    }

    @Singleton
    @NotNull
    public Stumper provideStumper() {
        return new Stumper();
    }

    @Singleton
    @NotNull
    public Telemetry provideTelemetry() {
        return new IdentityTelemetry();
    }

    @Singleton
    @NotNull
    public TelemetryDatabase provideTelemetryDatabase(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        f0.a aVarA = x.a(appContext, TelemetryDatabase.class, TELEMETRY_DATABASE);
        TelemetryDatabase.Companion companion = TelemetryDatabase.INSTANCE;
        return (TelemetryDatabase) aVarA.b(new i9.b[]{companion.getMIGRATION_1_2()}).b(new i9.b[]{companion.getMIGRATION_2_3()}).b(new i9.b[]{companion.getMIGRATION_3_4()}).b(new i9.b[]{companion.getMIGRATION_5_6()}).g(true).e();
    }

    @Singleton
    @NotNull
    public TelemetryHolder provideTelemetryHolder() {
        return new IdentityTelemetryHolder();
    }

    @Singleton
    @Named(TELEMETRY_SCOPE)
    @NotNull
    public p0 provideTelemetryScope(@NotNull Stumper stumper, @NotNull p0 defaultScope) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        return q0.a(l0.limitedParallelism$default(g1.b(), 1, (String) null, 2, (Object) null).plus(b3.a(i2.m(defaultScope.getCoroutineContext()))).plus(exceptionHandler(stumper)));
    }

    @Singleton
    @NotNull
    public TokenHolder provideTokenHolder() {
        return new IdentityTokenHolder();
    }

    @Singleton
    @Named(UNSECURE_SHARED_PREFS)
    @NotNull
    public SharedPreferences provideUnsecureSharedPreferences(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SharedPreferences sharedPreferences = appContext.getSharedPreferences(UNSECURE_PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Singleton
    @Named(UNSECURE_STORAGE)
    @NotNull
    public LocalStorage provideUnsecureStorage(@Named(UNSECURE_SHARED_PREFS) @NotNull SharedPreferences prefs, @NotNull Stumper stumper, @NotNull TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetryHolder, "telemetryHolder");
        return new SharedPreferencesStorage(prefs, stumper, telemetryHolder);
    }

    @Singleton
    @NotNull
    public UserHolder provideUserHolder() {
        return new IdentityUserHolder();
    }
}
