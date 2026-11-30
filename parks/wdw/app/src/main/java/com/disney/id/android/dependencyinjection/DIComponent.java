package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.biometrics.LegacyBiometricSupport;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.logging.NetworkStumper;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.LegacyEncryptedSharedPreferences;
import com.disney.id.android.core.migration.crypto.BasicCrypto;
import com.disney.id.android.core.oidc.IdentityOIDCHandler;
import com.disney.id.android.core.swid.SWIDController;
import com.disney.id.android.core.token.ClaimAnomalyReporter;
import com.disney.id.android.core.token.JWTBuilder;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor;
import com.disney.id.android.network.interceptors.IdentityConfigHeaderOverrideInterceptor;
import com.disney.id.android.network.interceptors.NetworkLoggingInterceptor;
import com.disney.id.android.network.interceptors.OrchestrationInterceptor;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.storage.SharedPreferencesStorage;
import com.disney.id.android.streaminginterface.IdentityTokenProvider;
import com.disney.id.android.telemetry.FEETSender;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.TelemetryEventQueue;
import com.disney.id.android.ui.IdentityActivity;
import com.disney.id.android.ui.viewmodel.IdentityViewModel;
import com.disney.id.android.uxproxy.IdentityDSLProvider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001:\u0001:J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00100\u001a\u000201H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00102\u001a\u000203H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00104\u001a\u000205H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00106\u001a\u000207H&J\b\u00108\u001a\u000209H&¨\u0006;À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/dependencyinjection/DIComponent;", C4Constants.LogDomain.DEFAULT, "inject", C4Constants.LogDomain.DEFAULT, "identitySDK", "Lcom/disney/id/android/Identity;", "telemetry", "Lcom/disney/id/android/telemetry/IdentityTelemetry;", "swidController", "Lcom/disney/id/android/core/swid/SWIDController;", "sharedPreferencesStorage", "Lcom/disney/id/android/storage/SharedPreferencesStorage;", "eventQueue", "Lcom/disney/id/android/telemetry/TelemetryEventQueue;", "sender", "Lcom/disney/id/android/telemetry/FEETSender;", "identityActivity", "Lcom/disney/id/android/ui/IdentityActivity;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "networkStumper", "Lcom/disney/id/android/core/logging/NetworkStumper;", "identityOptionsBuilder", "Lcom/disney/id/android/core/configuration/IdentityOptions$IdentityOptionsBuilder;", "identityBridge", "Lcom/disney/id/android/bridge/IdentityBridge;", "identityViewModel", "Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "identitySession", "Lcom/disney/id/android/session/IdentitySession;", "ai", "Lcom/disney/id/android/network/interceptors/AuthorizationInterceptor;", "legacyEncryptedSharedPreferences", "Lcom/disney/id/android/core/migration/LegacyEncryptedSharedPreferences;", "basicCrypto", "Lcom/disney/id/android/core/migration/crypto/BasicCrypto;", "loggingInterceptor", "Lcom/disney/id/android/network/interceptors/NetworkLoggingInterceptor;", "orchestrationInterceptor", "Lcom/disney/id/android/network/interceptors/OrchestrationInterceptor;", "graphQLAuthorizationInterceptor", "Lcom/disney/id/android/network/interceptors/GraphAuthorizationInterceptor;", "headerOverrideInterceptor", "Lcom/disney/id/android/network/interceptors/IdentityConfigHeaderOverrideInterceptor;", "biometricSupport", "Lcom/disney/id/android/core/biometrics/IdentityBiometricSupport;", "legacyBiometricSupport", "Lcom/disney/id/android/core/biometrics/LegacyBiometricSupport;", "identityTokenProvider", "Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;", "jwtBuilder", "Lcom/disney/id/android/core/token/JWTBuilder;", "identityDSLProvider", "Lcom/disney/id/android/uxproxy/IdentityDSLProvider;", "oidcHandler", "Lcom/disney/id/android/core/oidc/IdentityOIDCHandler;", "claimAnomalyReporter", "Lcom/disney/id/android/core/token/ClaimAnomalyReporter;", "Builder", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DIComponent {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/dependencyinjection/DIComponent$Builder;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "appContext", "(Landroid/content/Context;)Lcom/disney/id/android/dependencyinjection/DIComponent$Builder;", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)Lcom/disney/id/android/dependencyinjection/DIComponent$Builder;", "Lkotlinx/coroutines/p0;", "defaultScope", "(Lkotlinx/coroutines/p0;)Lcom/disney/id/android/dependencyinjection/DIComponent$Builder;", "Lcom/disney/id/android/dependencyinjection/DIModule;", "diModule", "dIModule", "(Lcom/disney/id/android/dependencyinjection/DIModule;)Lcom/disney/id/android/dependencyinjection/DIComponent$Builder;", "Lcom/disney/id/android/dependencyinjection/DIComponent;", "build", "()Lcom/disney/id/android/dependencyinjection/DIComponent;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface Builder {
        @NotNull
        Builder appContext(@NotNull Context appContext);

        @NotNull
        DIComponent build();

        @NotNull
        Builder dIModule(@NotNull DIModule diModule);

        @NotNull
        Builder defaultScope(@NotNull p0 defaultScope);

        @NotNull
        Builder identityConfig(@NotNull IdentityConfig identityConfig);
    }

    @NotNull
    ClaimAnomalyReporter claimAnomalyReporter();

    void inject(@NotNull Identity identitySDK);

    void inject(@NotNull IdentityBridge identityBridge);

    void inject(@NotNull IdentityBiometricSupport biometricSupport);

    void inject(@NotNull LegacyBiometricSupport legacyBiometricSupport);

    void inject(@NotNull IdentityOptions.IdentityOptionsBuilder identityOptionsBuilder);

    void inject(@NotNull NetworkStumper networkStumper);

    void inject(@NotNull Stumper stumper);

    void inject(@NotNull LegacyEncryptedSharedPreferences legacyEncryptedSharedPreferences);

    void inject(@NotNull BasicCrypto basicCrypto);

    void inject(@NotNull IdentityOIDCHandler oidcHandler);

    void inject(@NotNull SWIDController swidController);

    void inject(@NotNull JWTBuilder jwtBuilder);

    void inject(@NotNull AuthorizationInterceptor ai);

    void inject(@NotNull GraphAuthorizationInterceptor graphQLAuthorizationInterceptor);

    void inject(@NotNull IdentityConfigHeaderOverrideInterceptor headerOverrideInterceptor);

    void inject(@NotNull NetworkLoggingInterceptor loggingInterceptor);

    void inject(@NotNull OrchestrationInterceptor orchestrationInterceptor);

    void inject(@NotNull IdentitySession identitySession);

    void inject(@NotNull SharedPreferencesStorage sharedPreferencesStorage);

    void inject(@NotNull IdentityTokenProvider identityTokenProvider);

    void inject(@NotNull FEETSender sender);

    void inject(@NotNull IdentityTelemetry telemetry);

    void inject(@NotNull TelemetryEventQueue eventQueue);

    void inject(@NotNull IdentityActivity identityActivity);

    void inject(@NotNull IdentityViewModel identityViewModel);

    void inject(@NotNull IdentityDSLProvider identityDSLProvider);
}
