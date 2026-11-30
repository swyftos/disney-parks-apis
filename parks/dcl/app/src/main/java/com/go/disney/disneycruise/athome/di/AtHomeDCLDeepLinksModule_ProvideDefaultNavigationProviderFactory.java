package com.go.disney.disneycruise.athome.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory implements Factory<DeepLinkNavigationProvider> {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;

    private AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory(Provider<Context> contextProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        this.contextProvider = contextProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
    }

    @Override // javax.inject.Provider
    public DeepLinkNavigationProvider get() {
        return provideDefaultNavigationProvider(this.contextProvider.get(), this.authenticationManagerProvider.get());
    }

    public static AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory create(Provider<Context> contextProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory(contextProvider, authenticationManagerProvider);
    }

    public static DeepLinkNavigationProvider provideDefaultNavigationProvider(Context context, AuthenticationManager authenticationManager) {
        return (DeepLinkNavigationProvider) Preconditions.checkNotNullFromProvides(AtHomeDCLDeepLinksModule.provideDefaultNavigationProvider(context, authenticationManager));
    }
}
