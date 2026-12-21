package com.go.disney.disneycruise.athome.profile;

import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;
import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeNavigationListener_Factory implements Factory<AtHomeNavigationListener> {
    private final Provider<DeepLinkDispatcher> deepLinkDispatcherProvider;
    private final Provider<ProfileNavigationListener> profileNavigationListenerProvider;

    private AtHomeNavigationListener_Factory(Provider<DeepLinkDispatcher> deepLinkDispatcherProvider, Provider<ProfileNavigationListener> profileNavigationListenerProvider) {
        this.deepLinkDispatcherProvider = deepLinkDispatcherProvider;
        this.profileNavigationListenerProvider = profileNavigationListenerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeNavigationListener m419get() {
        return newInstance((DeepLinkDispatcher) this.deepLinkDispatcherProvider.get(), (ProfileNavigationListener) this.profileNavigationListenerProvider.get());
    }

    public static AtHomeNavigationListener_Factory create(Provider<DeepLinkDispatcher> deepLinkDispatcherProvider, Provider<ProfileNavigationListener> profileNavigationListenerProvider) {
        return new AtHomeNavigationListener_Factory(deepLinkDispatcherProvider, profileNavigationListenerProvider);
    }

    public static AtHomeNavigationListener newInstance(DeepLinkDispatcher deepLinkDispatcher, ProfileNavigationListener profileNavigationListener) {
        return new AtHomeNavigationListener(deepLinkDispatcher, profileNavigationListener);
    }
}
