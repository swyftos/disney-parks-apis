package com.go.disney.disneycruise.deeplink.manager;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ActionManager_Factory implements Factory<ActionManager> {
    private final Provider<DeepLinkActionManager> deepLinkActionManagerProvider;
    private final Provider<LocalActionManager> localActionManagerProvider;

    private ActionManager_Factory(Provider<DeepLinkActionManager> provider, Provider<LocalActionManager> provider2) {
        this.deepLinkActionManagerProvider = provider;
        this.localActionManagerProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActionManager m1048get() {
        return newInstance((DeepLinkActionManager) this.deepLinkActionManagerProvider.get(), (LocalActionManager) this.localActionManagerProvider.get());
    }

    public static ActionManager_Factory create(Provider<DeepLinkActionManager> provider, Provider<LocalActionManager> provider2) {
        return new ActionManager_Factory(provider, provider2);
    }

    public static ActionManager newInstance(DeepLinkActionManager deepLinkActionManager, LocalActionManager localActionManager) {
        return new ActionManager(deepLinkActionManager, localActionManager);
    }
}
