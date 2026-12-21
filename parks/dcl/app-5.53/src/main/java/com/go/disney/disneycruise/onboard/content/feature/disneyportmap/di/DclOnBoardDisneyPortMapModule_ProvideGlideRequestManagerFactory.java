package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di;

import android.app.Application;
import com.bumptech.glide.RequestManager;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory implements Factory<RequestManager> {
    private final Provider<Application> applicationProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final DclOnBoardDisneyPortMapModule module;

    private DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory(DclOnBoardDisneyPortMapModule module, Provider<Application> applicationProvider, Provider<GtmConfig> gtmConfigProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
        this.gtmConfigProvider = gtmConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequestManager m1293get() {
        return provideGlideRequestManager(this.module, (Application) this.applicationProvider.get(), (GtmConfig) this.gtmConfigProvider.get());
    }

    public static DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory create(DclOnBoardDisneyPortMapModule module, Provider<Application> applicationProvider, Provider<GtmConfig> gtmConfigProvider) {
        return new DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory(module, applicationProvider, gtmConfigProvider);
    }

    public static RequestManager provideGlideRequestManager(DclOnBoardDisneyPortMapModule instance, Application application, GtmConfig gtmConfig) {
        return (RequestManager) Preconditions.checkNotNullFromProvides(instance.provideGlideRequestManager(application, gtmConfig));
    }
}
