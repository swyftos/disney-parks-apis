package com.go.disney.disneycruise.di;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.security.keystore.KeyGenParameterSpec;
import androidx.core.app.NotificationManagerCompat;
import androidx.work.WorkManager;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.security.AESDecryptionHandler;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OptionalTypeAdapterFactory;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.biometrics.CryptographyManager;
import com.go.disney.disneycruise.biometrics.CryptographyManagerImpl;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.data.repository.ShipNetworkServiceRepository;
import com.go.disney.disneycruise.data.shipnetworkservice.ShipNetworkServiceApiClient;
import com.go.disney.disneycruise.di.modules.DclDataModule;
import com.go.disney.disneycruise.navigation.CommonDclRouter;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.network.interceptors.AddStateroomHeaderInterceptor;
import com.go.disney.disneycruise.network.interceptors.RequestIdentifiersInterceptor;
import com.go.disney.disneycruise.network.interceptors.UnauthorizedInterceptor;
import com.go.disney.disneycruise.network.interceptors.VoyageNumberHeaderInterceptor;
import com.go.disney.disneycruise.sdui.analytics.GenericServiceDrivenAnalytics;
import com.go.disney.disneycruise.sdui.analytics.GenericServiceDrivenAnalyticsImpl;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.DebugProxyInstaller;
import com.go.disney.disneycruise.util.KeyStoreHelper;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.OneTrustListener;
import com.go.disney.disneycruise.util.OneTrustProfileSyncDelegateHolder;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ResourceProviderImpl;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import com.go.disney.disneycruise.util.badge.BadgeHelperImpl;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl;
import com.google.android.gms.stats.CodePackage;
import com.google.android.gms.tagmanager.TagManager;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import dagger.Module;
import dagger.Provides;
import dagger.Reusable;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Cache;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
@Module(includes = {ApplicationModule.class, DclDataModule.class})
public class DclCommonsModule {
    private OneTrustHelper cachedOneTrustHelper;
    private OneTrustProfileSyncDelegateHolder cachedProfileSyncDelegateHolder;

    public static /* synthetic */ void $r8$lambda$9Uzg9LMpLrxhWNw5kcfRRX1QzjY(String str) {
    }

    @Provides
    AppMetricsHelper provideAppMetricsHelper(NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        return newRelicAnalyticsHelper;
    }

    @Provides
    @Singleton
    CryptoSecurityUtils provideCryptoSecurityUtils(CryptoSecurityUtilsImpl cryptoSecurityUtilsImpl) {
        return cryptoSecurityUtilsImpl;
    }

    @Provides
    DecryptionHandler provideDecryptionHandler(AESDecryptionHandler aESDecryptionHandler) {
        return aESDecryptionHandler;
    }

    @Provides
    ResourceProvider provideResourceProvider(ResourceProviderImpl resourceProviderImpl) {
        return resourceProviderImpl;
    }

    @Provides
    @Reusable
    @Named("dclDataStoragePrefs")
    SharedPreferences provideDclDataStoragePreferences(Context context) {
        return context.getSharedPreferences("dclDataStoragePrefs", 0);
    }

    @Provides
    @Singleton
    @Named("dclSettings")
    SharedPreferences provideDclSettingsPreferences(Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return cryptoSecurityUtils.getEncryptedSharedPreferences(context, "dclSettings");
    }

    @Provides
    @Named("performancePreferences")
    SharedPreferences providePerformancePreferences(Application application) {
        return application.getSharedPreferences("performancePreferences", 0);
    }

    @Provides
    @Named("entryPointPreferences")
    SharedPreferences provideEntryPointPreferences(Application application) {
        return application.getSharedPreferences("entryPointPreferences", 0);
    }

    @Provides
    @Named("networkPreferences")
    SharedPreferences provideNetworkPreferences(Application application) {
        return application.getSharedPreferences("networkPreferences", 0);
    }

    @Provides
    TagManager provideTagManager(Application application) {
        return TagManager.getInstance(application);
    }

    @Provides
    @Singleton
    GtmConfig provideGtmConfig(TagManager tagManager, DclSettings dclSettings, Context context, DecryptionHandler decryptionHandler, AppMetricsHelper appMetricsHelper, RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore) {
        return new GtmConfig(tagManager, dclSettings, context, decryptionHandler, appMetricsHelper, remoteGtmKeysRepeatingStore);
    }

    @Provides
    LocationManager provideLocationManager(Application application) {
        return (LocationManager) application.getSystemService("location");
    }

    @Provides
    ConnectivityManager provideConnectivityManager(Application application) {
        return (ConnectivityManager) application.getSystemService(AnalyticsConstants.CONNECTIVITY);
    }

    @Provides
    WifiManager provideWifiManager(Application application) {
        return (WifiManager) application.getSystemService("wifi");
    }

    @Provides
    NotificationManagerCompat provideNotificationManagerCompat(Application application) {
        return NotificationManagerCompat.from(application);
    }

    @Provides
    @Named("notificationsPermissionHelper")
    SharedPreferences provideNotificationPermissionPreferences(Application application) {
        return application.getSharedPreferences("notificationsPermissionHelper", 0);
    }

    @Provides
    KeyStore provideKeyStore() {
        KeyStore keyStore;
        Throwable e;
        try {
            keyStore = KeyStore.getInstance("AndroidKeyStore");
            try {
                keyStore.load(null);
                return keyStore;
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e2) {
                e = e2;
                LogInstrumentation.e(KeyStoreHelper.TAG, "initKeyStore failed with error: " + e.getMessage());
                return keyStore;
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e3) {
            keyStore = null;
            e = e3;
        }
    }

    @Provides
    KeyGenParameterSpec provideKeyGenParameterSpec() {
        return new KeyGenParameterSpec.Builder("DCL-V3", 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(false).setKeySize(256).build();
    }

    @Provides
    @Named("proxySecretSettings")
    SharedPreferences provideProxyConfigurationsPreferences(Application application) {
        return application.getSharedPreferences("proxySecretSettings", 0);
    }

    @Provides
    @Named("retrofitCache")
    Cache provideOkHttpCache(Application application) {
        return RetrofitHelper.getCache(application);
    }

    @Provides
    @Named("dclRequestInterceptors")
    List<Interceptor> provideRequestInterceptors(RequestIdentifiersInterceptor requestIdentifiersInterceptor, AddStateroomHeaderInterceptor addStateroomHeaderInterceptor, VoyageNumberHeaderInterceptor voyageNumberHeaderInterceptor, UnauthorizedInterceptor unauthorizedInterceptor) {
        return Lists.newArrayList(new Interceptor[]{requestIdentifiersInterceptor, addStateroomHeaderInterceptor, voyageNumberHeaderInterceptor, unauthorizedInterceptor});
    }

    @Provides
    @Named("authenticatedGuest")
    SharedPreferences provideGuestDataPreferences(Context context) {
        return context.getSharedPreferences("authenticatedGuest", 0);
    }

    @Provides
    @Named("consentTokenData")
    SharedPreferences provideConsentTokenStoragePreferences(Context context) {
        return context.getSharedPreferences("consentTokenData", 0);
    }

    @Provides
    @Named("oneTrustContext")
    SharedPreferences provideOneTrustContextStoragePreferences(Context context) {
        return context.getSharedPreferences("oneTrustContext", 0);
    }

    @Provides
    @Named("tokenManager")
    SharedPreferences provideGcmTokenPreferences(Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return cryptoSecurityUtils.getEncryptedSharedPreferences(context, "tokenManager");
    }

    @Provides
    @Named("FCM_TOKEN_PREFERENCES_NAME")
    SharedPreferences provideSharedPreferences(Context context) {
        return context.getSharedPreferences("tokenManager", 0);
    }

    @Provides
    @Named("mainHandler")
    Handler provideMainHandler() {
        return new Handler(Looper.getMainLooper());
    }

    @Provides
    Executor provideExecutor() {
        return Executors.newSingleThreadExecutor();
    }

    @Provides
    @Named("conversationId")
    SharedPreferences provideApiHeaderProviderPreferences(Application application) {
        return application.getSharedPreferences("conversationId", 0);
    }

    @Provides
    GsonBuilder provideGsonBuilder() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
        return gsonBuilder;
    }

    @Provides
    Decoder.GsonDecoder provideGsonDecoder(GsonBuilder gsonBuilder) {
        return new Decoder.GsonDecoder(gsonBuilder);
    }

    @Provides
    Gson provideGson(GsonBuilder gsonBuilder) {
        return gsonBuilder.create();
    }

    @Provides
    WorkManager provideWorkManager(Application application) {
        return WorkManager.getInstance(application);
    }

    @Provides
    @Singleton
    @Named("RemoteGtmKeysRepeatingStore")
    SharedPreferences provideGtmConfigSharedPreferences(Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return cryptoSecurityUtils.getEncryptedSharedPreferences(context, "RemoteGtmKeysRepeatingStore");
    }

    @Provides
    @Singleton
    BadgeHelper provideBadgeHelper() {
        return new BadgeHelperImpl();
    }

    @Provides
    @Singleton
    CoroutineDispatcherProvider provideCoroutineDispatcherProvider() {
        return new CoroutineDispatcherProvider() { // from class: com.go.disney.disneycruise.di.DclCommonsModule.1
            @Override // com.go.disney.disneycruise.util.CoroutineDispatcherProvider
            public CoroutineDispatcher getIo() {
                return Dispatchers.getIO();
            }

            @Override // com.go.disney.disneycruise.util.CoroutineDispatcherProvider
            public CoroutineDispatcher getMain() {
                return Dispatchers.getMain();
            }
        };
    }

    @Provides
    @Singleton
    GenericServiceDrivenAnalytics provideGenericServiceDrivenAnalytics(AdobeAnalyticsHelper adobeAnalyticsHelper) {
        return new GenericServiceDrivenAnalyticsImpl(adobeAnalyticsHelper);
    }

    @Provides
    @Named("generalInfo")
    SharedPreferences provideVoyageShipDataPreferences(Context context) {
        return context.getSharedPreferences("generalInfo", 0);
    }

    @Provides
    @Named("CarryOverPrefs")
    SharedPreferences provideAtHomeToOnboardPreferences(Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return cryptoSecurityUtils.getEncryptedSharedPreferences(context, "CarryOverPrefs");
    }

    @Provides
    @Singleton
    ShipNetworkServiceApiClient provideNetworkVoyageServiceApiClient(RetrofitHelper retrofitHelper, GuestData guestData, Context context) {
        return new ShipNetworkServiceApiClient(retrofitHelper, guestData, context);
    }

    @Provides
    @Singleton
    ShipNetworkServiceRepository provideShipNetworkServiceRepository(ShipNetworkServiceApiClient shipNetworkServiceApiClient) {
        return new ShipNetworkServiceRepository(shipNetworkServiceApiClient);
    }

    @Provides
    @Named("shipTimeSettings")
    SharedPreferences provideShipTimeCache(Context context) {
        return context.getSharedPreferences("shipTimeSettings", 0);
    }

    @Provides
    CryptographyManager provideCryptographyManager() {
        return new CryptographyManagerImpl();
    }

    @Provides
    BiometricsManager provideBiometricManager(CryptographyManager cryptographyManager) {
        return new BiometricsManager(cryptographyManager);
    }

    @Provides
    @Singleton
    CommonDclRouter provideCommonDclRouter(GuestData guestData, NewRelicDeepLinkHandler newRelicDeepLinkHandler) {
        return new CommonDclRouter(new HashMap(), Long.valueOf(guestData.getStateroom()), newRelicDeepLinkHandler);
    }

    @Provides
    SecretConfig provideSecretConfig(Context context) {
        return new SecretConfig(context);
    }

    @Provides
    @Singleton
    DebugProxyInstaller provideDebugProxyInstaller(ParkAppConfiguration parkAppConfiguration, ProxyConfigurations proxyConfigurations) {
        return new DebugProxyInstaller(parkAppConfiguration, proxyConfigurations);
    }

    @Provides
    @Singleton
    synchronized OneTrustProfileSyncDelegateHolder provideOneTrustProfileSyncDelegateHolder() {
        try {
            if (this.cachedProfileSyncDelegateHolder == null) {
                this.cachedProfileSyncDelegateHolder = new OneTrustProfileSyncDelegateHolder();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.cachedProfileSyncDelegateHolder;
    }

    @Provides
    @Singleton
    synchronized OneTrustHelper provideOneTrustHelper(Context context, ParkAppConfiguration parkAppConfiguration, DebugProxyInstaller debugProxyInstaller, OneTrustProfileSyncDelegateHolder oneTrustProfileSyncDelegateHolder) {
        try {
            if (this.cachedOneTrustHelper == null) {
                this.cachedOneTrustHelper = new OneTrustHelper(context, new OneTrustListener() { // from class: com.go.disney.disneycruise.di.DclCommonsModule$$ExternalSyntheticLambda0
                    @Override // com.go.disney.disneycruise.util.OneTrustListener
                    public final void onMessage(String str) {
                        DclCommonsModule.$r8$lambda$9Uzg9LMpLrxhWNw5kcfRRX1QzjY(str);
                    }
                }, new OTPublishersHeadlessSDK(context), parkAppConfiguration, debugProxyInstaller, oneTrustProfileSyncDelegateHolder);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.cachedOneTrustHelper;
    }
}
