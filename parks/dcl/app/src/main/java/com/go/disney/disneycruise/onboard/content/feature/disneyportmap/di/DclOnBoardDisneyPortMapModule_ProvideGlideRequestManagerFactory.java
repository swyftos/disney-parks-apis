package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di;

import android.app.Application;
import com.bumptech.glide.RequestManager;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory implements Factory<RequestManager> {
    private final Provider<Application> applicationProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final DclOnBoardDisneyPortMapModule module;

    private DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory(DclOnBoardDisneyPortMapModule module, Provider<Application> applicationProvider, Provider<GtmConfig> gtmConfigProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
        this.gtmConfigProvider = gtmConfigProvider;
    }

    @Override // javax.inject.Provider
    public RequestManager get() {
        return provideGlideRequestManager(this.module, this.applicationProvider.get(), this.gtmConfigProvider.get());
    }

    public static DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory create(DclOnBoardDisneyPortMapModule module, Provider<Application> applicationProvider, Provider<GtmConfig> gtmConfigProvider) {
        return new DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory(module, applicationProvider, gtmConfigProvider);
    }

    public static RequestManager provideGlideRequestManager(DclOnBoardDisneyPortMapModule instance, Application application, GtmConfig gtmConfig) {
        return (RequestManager) Preconditions.checkNotNullFromProvides(instance.provideGlideRequestManager(application, gtmConfig));
    }
}
