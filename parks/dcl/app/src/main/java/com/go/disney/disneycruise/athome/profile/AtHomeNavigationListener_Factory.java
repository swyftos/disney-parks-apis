package com.go.disney.disneycruise.athome.profile;

import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;
import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeNavigationListener_Factory implements Factory<AtHomeNavigationListener> {
    private final Provider<DeepLinkDispatcher> deepLinkDispatcherProvider;
    private final Provider<ProfileNavigationListener> profileNavigationListenerProvider;

    private AtHomeNavigationListener_Factory(Provider<DeepLinkDispatcher> deepLinkDispatcherProvider, Provider<ProfileNavigationListener> profileNavigationListenerProvider) {
        this.deepLinkDispatcherProvider = deepLinkDispatcherProvider;
        this.profileNavigationListenerProvider = profileNavigationListenerProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeNavigationListener get() {
        return newInstance(this.deepLinkDispatcherProvider.get(), this.profileNavigationListenerProvider.get());
    }

    public static AtHomeNavigationListener_Factory create(Provider<DeepLinkDispatcher> deepLinkDispatcherProvider, Provider<ProfileNavigationListener> profileNavigationListenerProvider) {
        return new AtHomeNavigationListener_Factory(deepLinkDispatcherProvider, profileNavigationListenerProvider);
    }

    public static AtHomeNavigationListener newInstance(DeepLinkDispatcher deepLinkDispatcher, ProfileNavigationListener profileNavigationListener) {
        return new AtHomeNavigationListener(deepLinkDispatcher, profileNavigationListener);
    }
}
