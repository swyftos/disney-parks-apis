package com.go.disney.disneycruise.deeplink.manager;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ActionManager_Factory implements Factory<ActionManager> {
    private final Provider<DeepLinkActionManager> deepLinkActionManagerProvider;
    private final Provider<LocalActionManager> localActionManagerProvider;

    private ActionManager_Factory(Provider<DeepLinkActionManager> provider, Provider<LocalActionManager> provider2) {
        this.deepLinkActionManagerProvider = provider;
        this.localActionManagerProvider = provider2;
    }

    @Override // javax.inject.Provider
    public ActionManager get() {
        return newInstance(this.deepLinkActionManagerProvider.get(), this.localActionManagerProvider.get());
    }

    public static ActionManager_Factory create(Provider<DeepLinkActionManager> provider, Provider<LocalActionManager> provider2) {
        return new ActionManager_Factory(provider, provider2);
    }

    public static ActionManager newInstance(DeepLinkActionManager deepLinkActionManager, LocalActionManager localActionManager) {
        return new ActionManager(deepLinkActionManager, localActionManager);
    }
}
