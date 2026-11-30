package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Identity;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.logging.NetworkStumper;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.LegacyEncryptedSharedPreferences;
import com.disney.id.android.core.migration.crypto.BasicCrypto;
import com.disney.id.android.core.swid.SWIDController;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.id.android.network.interceptors.NetworkLoggingInterceptor;
import com.disney.id.android.network.interceptors.OrchestrationInterceptor;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.storage.SharedPreferencesStorage;
import com.disney.id.android.storage.account.AccountListener;
import com.disney.id.android.storage.account.AccountStorage;
import com.disney.id.android.telemetry.FEETSender;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.TelemetryEventQueue;
import com.disney.id.android.ui.IdentityActivity;
import com.disney.id.android.ui.viewmodel.IdentityViewModel;
import dagger.BindsInstance;
import dagger.Component;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DIComponent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Component(modules = {DIModule.class})
@Singleton
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001:\u0001,J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+H&¨\u0006-À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/dependencyinjection/DIComponent;", "", "inject", "", "identitySDK", "Lcom/disney/id/android/Identity;", "telemetry", "Lcom/disney/id/android/telemetry/IdentityTelemetry;", "swidController", "Lcom/disney/id/android/core/swid/SWIDController;", "sharedPreferencesStorage", "Lcom/disney/id/android/storage/SharedPreferencesStorage;", "accountListener", "Lcom/disney/id/android/storage/account/AccountListener;", "accountStorage", "Lcom/disney/id/android/storage/account/AccountStorage;", "eventQueue", "Lcom/disney/id/android/telemetry/TelemetryEventQueue;", "sender", "Lcom/disney/id/android/telemetry/FEETSender;", "identityActivity", "Lcom/disney/id/android/ui/IdentityActivity;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "networkStumper", "Lcom/disney/id/android/core/logging/NetworkStumper;", "identityOptionsBuilder", "Lcom/disney/id/android/core/configuration/IdentityOptions$IdentityOptionsBuilder;", "identityBridge", "Lcom/disney/id/android/bridge/IdentityBridge;", "identityViewModel", "Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "identitySession", "Lcom/disney/id/android/session/IdentitySession;", "ai", "Lcom/disney/id/android/network/interceptors/AuthorizationInterceptor;", "legacyEncryptedSharedPreferences", "Lcom/disney/id/android/core/migration/LegacyEncryptedSharedPreferences;", "basicCrypto", "Lcom/disney/id/android/core/migration/crypto/BasicCrypto;", "loggingInterceptor", "Lcom/disney/id/android/network/interceptors/NetworkLoggingInterceptor;", "orchestrationInterceptor", "Lcom/disney/id/android/network/interceptors/OrchestrationInterceptor;", "Builder", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface DIComponent {

    /* JADX INFO: compiled from: DIComponent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H'J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/dependencyinjection/DIComponent$Builder;", "", "appContext", "Landroid/content/Context;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "dIModule", "diModule", "Lcom/disney/id/android/dependencyinjection/DIModule;", "build", "Lcom/disney/id/android/dependencyinjection/DIComponent;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @Component.Builder
    public interface Builder {
        @BindsInstance
        Builder appContext(Context appContext);

        DIComponent build();

        Builder dIModule(DIModule diModule);

        @BindsInstance
        Builder defaultScope(CoroutineScope defaultScope);

        @BindsInstance
        Builder identityConfig(IdentityConfig identityConfig);
    }

    void inject(Identity identitySDK);

    void inject(IdentityBridge identityBridge);

    void inject(IdentityOptions.IdentityOptionsBuilder identityOptionsBuilder);

    void inject(NetworkStumper networkStumper);

    void inject(Stumper stumper);

    void inject(LegacyEncryptedSharedPreferences legacyEncryptedSharedPreferences);

    void inject(BasicCrypto basicCrypto);

    void inject(SWIDController swidController);

    void inject(AuthorizationInterceptor ai);

    void inject(NetworkLoggingInterceptor loggingInterceptor);

    void inject(OrchestrationInterceptor orchestrationInterceptor);

    void inject(IdentitySession identitySession);

    void inject(SharedPreferencesStorage sharedPreferencesStorage);

    void inject(AccountListener accountListener);

    void inject(AccountStorage accountStorage);

    void inject(FEETSender sender);

    void inject(IdentityTelemetry telemetry);

    void inject(TelemetryEventQueue eventQueue);

    void inject(IdentityActivity identityActivity);

    void inject(IdentityViewModel identityViewModel);
}
