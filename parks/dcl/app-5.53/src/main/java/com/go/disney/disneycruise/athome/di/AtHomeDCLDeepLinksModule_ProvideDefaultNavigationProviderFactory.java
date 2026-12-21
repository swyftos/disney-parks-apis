package com.go.disney.disneycruise.athome.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory implements Factory<DeepLinkNavigationProvider> {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;

    private AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory(Provider<Context> contextProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        this.contextProvider = contextProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkNavigationProvider m268get() {
        return provideDefaultNavigationProvider((Context) this.contextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }

    public static AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory create(Provider<Context> contextProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory(contextProvider, authenticationManagerProvider);
    }

    public static DeepLinkNavigationProvider provideDefaultNavigationProvider(Context context, AuthenticationManager authenticationManager) {
        return (DeepLinkNavigationProvider) Preconditions.checkNotNullFromProvides(AtHomeDCLDeepLinksModule.provideDefaultNavigationProvider(context, authenticationManager));
    }
}
