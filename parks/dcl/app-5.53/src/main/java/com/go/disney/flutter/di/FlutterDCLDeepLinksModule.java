package com.go.disney.flutter.di;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlutterDCLDeepLinksModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0005H\u0007J\b\u0010\u000b\u001a\u00020\u0003H\u0007J\b\u0010\f\u001a\u00020\u0007H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/flutter/di/FlutterDCLDeepLinksModule;", "", "deepLinkNavigationProvider", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkNavigationProvider;", "deepLinkConfig", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkConfig;", "deepLinkManager", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "<init>", "(Lcom/go/disney/disneycruise/deeplink/config/DeepLinkNavigationProvider;Lcom/go/disney/disneycruise/deeplink/config/DeepLinkConfig;Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;)V", "provideDeepLinkConfig", "provideDefaultNavigationProvider", "provideDeepLinkManager", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class FlutterDCLDeepLinksModule {
    private final DeepLinkConfig deepLinkConfig;
    private final DeepLinkManager deepLinkManager;
    private final DeepLinkNavigationProvider deepLinkNavigationProvider;

    public FlutterDCLDeepLinksModule(DeepLinkNavigationProvider deepLinkNavigationProvider, DeepLinkConfig deepLinkConfig, DeepLinkManager deepLinkManager) {
        Intrinsics.checkNotNullParameter(deepLinkNavigationProvider, "deepLinkNavigationProvider");
        Intrinsics.checkNotNullParameter(deepLinkConfig, "deepLinkConfig");
        Intrinsics.checkNotNullParameter(deepLinkManager, "deepLinkManager");
        this.deepLinkNavigationProvider = deepLinkNavigationProvider;
        this.deepLinkConfig = deepLinkConfig;
        this.deepLinkManager = deepLinkManager;
    }

    @Provides
    /* JADX INFO: renamed from: provideDeepLinkConfig, reason: from getter */
    public final DeepLinkConfig getDeepLinkConfig() {
        return this.deepLinkConfig;
    }

    @Provides
    /* JADX INFO: renamed from: provideDefaultNavigationProvider, reason: from getter */
    public final DeepLinkNavigationProvider getDeepLinkNavigationProvider() {
        return this.deepLinkNavigationProvider;
    }

    @Provides
    /* JADX INFO: renamed from: provideDeepLinkManager, reason: from getter */
    public final DeepLinkManager getDeepLinkManager() {
        return this.deepLinkManager;
    }
}
