package com.disney.wdpro.commons.di;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferencesKt;
import androidx.security.crypto.MasterKey;
import androidx.security.crypto.MasterKeyKt;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.config.api.RemoteConfigApiClient;
import com.disney.wdpro.commons.config.api.RemoteConfigApiClientImpl;
import com.disney.wdpro.commons.deeplink.DeepLinkConstants;
import com.disney.wdpro.commons.deeplink.DeepLinkInterceptor;
import com.disney.wdpro.commons.deeplink.DeepLinkInterceptors;
import com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider;
import com.disney.wdpro.commons.deeplink.DeepLinkNavigationProviders;
import com.disney.wdpro.commons.managers.ILocaleManager;
import com.disney.wdpro.commons.managers.LocaleManagerWrapper;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.monitor.ReachabilityUrlProvider;
import com.disney.wdpro.commons.settings.ReachabilityUrlSecretConfig;
import com.disney.wdpro.commons.viewmodels.ViewModelFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.BindsOptionalOf;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.Multibinds;
import java.util.Map;
import java.util.Set;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Module
public abstract class CommonsModule {
    public static final String IO_DISPATCHER = "ioDispatcher";
    public static final String MAIN_DISPATCHER = "mainDispatcher";
    public static final String SHARED_ENCRYPTED_NAME = "disney_shared_prefs";
    public static final String VIEW_MODELS = "view_models";

    @DeepLinkInterceptors
    @Multibinds
    abstract Set<DeepLinkInterceptor> provideDeepLinkInterceptorsSet();

    @DeepLinkNavigationProviders
    @Multibinds
    abstract Set<DeepLinkNavigationProvider> provideDeepLinkNavigationProvidersSet();

    @BindsOptionalOf
    abstract ReachabilityUrlSecretConfig provideReachabilityUrlSecretConfig();

    @Multibinds
    @Named(VIEW_MODELS)
    abstract Map<Class<? extends ViewModel>, ViewModel> provideViewModelMap();

    @Provides
    @Singleton
    static Bus provideBus() {
        return new StickyEventBus();
    }

    @Provides
    @Singleton
    static StickyEventBus provideStickyBus(Bus bus) {
        return (StickyEventBus) bus;
    }

    @Provides
    @Singleton
    static RemoteConfigApiClient provideRemoteConfigApiClient(ProxyFactory proxyFactory, RemoteConfigApiClientImpl remoteConfigApiClientImpl) {
        return (RemoteConfigApiClient) proxyFactory.createProxy(remoteConfigApiClientImpl);
    }

    @Provides
    @Singleton
    static ReachabilityMonitor provideReachabilityMonitor(Context context, Bus bus, CommonsEnvironment commonsEnvironment, ReachabilityUrlProvider reachabilityUrlProvider) {
        return new ReachabilityMonitor(context, bus, reachabilityUrlProvider);
    }

    @Provides
    @Singleton
    static CoroutineDispatcher provideDefaultCoroutineDispatcher() {
        return Dispatchers.getDefault();
    }

    @Provides
    @Singleton
    @Named(MAIN_DISPATCHER)
    static CoroutineDispatcher provideMainCoroutineDispatcher() {
        return Dispatchers.getMain();
    }

    @Provides
    @Singleton
    @Named(IO_DISPATCHER)
    static CoroutineDispatcher provideIOCoroutineDispatcher() {
        return Dispatchers.getIO();
    }

    @Provides
    @Singleton
    static ViewModelProvider.Factory provideViewModelFactory(@Named(VIEW_MODELS) Map<Class<? extends ViewModel>, Provider<ViewModel>> map) {
        return new ViewModelFactory(map);
    }

    @Provides
    static ILocaleManager provideLocaleManager() {
        return new LocaleManagerWrapper();
    }

    @Provides
    @Singleton
    static SharedPreferences providesEncryptedSharedPreferences(Context context) {
        return EncryptedSharedPreferencesKt.EncryptedSharedPreferences(context, SHARED_ENCRYPTED_NAME, MasterKeyKt.MasterKey(context, "_androidx_security_master_key_", MasterKey.KeyScheme.AES256_GCM, false, MasterKey.getDefaultAuthenticationValidityDurationSeconds(), false), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
    }

    @Provides
    @Singleton
    @Named(DeepLinkConstants.MAIN_THREAD_HANDLER)
    static Handler getMainThreadHandler() {
        return new Handler(Looper.getMainLooper());
    }
}
