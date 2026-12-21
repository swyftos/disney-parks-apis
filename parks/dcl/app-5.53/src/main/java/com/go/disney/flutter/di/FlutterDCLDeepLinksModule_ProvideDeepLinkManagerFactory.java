package com.go.disney.flutter.di;

import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterDCLDeepLinksModule_ProvideDeepLinkManagerFactory implements Factory<DeepLinkManager> {
    private final FlutterDCLDeepLinksModule module;

    private FlutterDCLDeepLinksModule_ProvideDeepLinkManagerFactory(FlutterDCLDeepLinksModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkManager m1850get() {
        return provideDeepLinkManager(this.module);
    }

    public static FlutterDCLDeepLinksModule_ProvideDeepLinkManagerFactory create(FlutterDCLDeepLinksModule module) {
        return new FlutterDCLDeepLinksModule_ProvideDeepLinkManagerFactory(module);
    }

    public static DeepLinkManager provideDeepLinkManager(FlutterDCLDeepLinksModule instance) {
        return (DeepLinkManager) Preconditions.checkNotNullFromProvides(instance.getDeepLinkManager());
    }
}
