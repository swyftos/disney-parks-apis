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
import com.disney.wdpro.commons.managers.ILocaleManager;
import com.disney.wdpro.commons.managers.LocaleManagerWrapper;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.monitor.ReachabilityUrlProvider;
import com.disney.wdpro.commons.screenreporter.ScreenReporter;
import com.disney.wdpro.commons.settings.ReachabilityUrlSecretConfig;
import com.disney.wdpro.commons.viewmodels.ViewModelFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.BindsOptionalOf;
import dagger.Module;
import dagger.Provides;
import java.util.Map;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Module(includes = {CommonsEdgeActivitiesModule.class})
public abstract class CommonsModule {
    @BindsOptionalOf
    abstract ReachabilityUrlSecretConfig provideReachabilityUrlSecretConfig();

    @Named("view_models")
    abstract Map<Class<? extends ViewModel>, ViewModel> provideViewModelMap();

    @BindsOptionalOf
    abstract ScreenReporter screenReporter();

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
    @Named("mainDispatcher")
    static CoroutineDispatcher provideMainCoroutineDispatcher() {
        return Dispatchers.getMain();
    }

    @Provides
    @Singleton
    @Named("ioDispatcher")
    static CoroutineDispatcher provideIOCoroutineDispatcher() {
        return Dispatchers.getIO();
    }

    @Provides
    @Singleton
    static ViewModelProvider.Factory provideViewModelFactory(@Named("view_models") Map<Class<? extends ViewModel>, Provider<ViewModel>> map) {
        return new ViewModelFactory(map);
    }

    @Provides
    static ILocaleManager provideLocaleManager() {
        return new LocaleManagerWrapper();
    }

    @Provides
    @Singleton
    static SharedPreferences providesEncryptedSharedPreferences(Context context) {
        return EncryptedSharedPreferencesKt.EncryptedSharedPreferences(context, "disney_shared_prefs", MasterKeyKt.MasterKey(context, "_androidx_security_master_key_", MasterKey.KeyScheme.AES256_GCM, false, MasterKey.getDefaultAuthenticationValidityDurationSeconds(), false), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
    }

    @Provides
    @Singleton
    @Named("MainThreadHandler")
    static Handler getMainThreadHandler() {
        return new Handler(Looper.getMainLooper());
    }
}
