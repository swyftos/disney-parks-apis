package com.go.disney.flutter.di;

import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterDCLDeepLinksModule_ProvideDeepLinkManagerFactory implements Factory<DeepLinkManager> {
    private final FlutterDCLDeepLinksModule module;

    private FlutterDCLDeepLinksModule_ProvideDeepLinkManagerFactory(FlutterDCLDeepLinksModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public DeepLinkManager get() {
        return provideDeepLinkManager(this.module);
    }

    public static FlutterDCLDeepLinksModule_ProvideDeepLinkManagerFactory create(FlutterDCLDeepLinksModule module) {
        return new FlutterDCLDeepLinksModule_ProvideDeepLinkManagerFactory(module);
    }

    public static DeepLinkManager provideDeepLinkManager(FlutterDCLDeepLinksModule instance) {
        return (DeepLinkManager) Preconditions.checkNotNullFromProvides(instance.getDeepLinkManager());
    }
}
