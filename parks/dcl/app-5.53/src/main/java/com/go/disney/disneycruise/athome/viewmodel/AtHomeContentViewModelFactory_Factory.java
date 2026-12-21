package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.contentpage.data.ContentRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeContentViewModelFactory_Factory implements Factory<AtHomeContentViewModelFactory> {
    private final Provider<AtHomeAnalytics> analyticsProvider;
    private final Provider<ContentRepository> contentRepositoryProvider;

    private AtHomeContentViewModelFactory_Factory(Provider<AtHomeAnalytics> analyticsProvider, Provider<ContentRepository> contentRepositoryProvider) {
        this.analyticsProvider = analyticsProvider;
        this.contentRepositoryProvider = contentRepositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeContentViewModelFactory m510get() {
        return newInstance((AtHomeAnalytics) this.analyticsProvider.get(), (ContentRepository) this.contentRepositoryProvider.get());
    }

    public static AtHomeContentViewModelFactory_Factory create(Provider<AtHomeAnalytics> analyticsProvider, Provider<ContentRepository> contentRepositoryProvider) {
        return new AtHomeContentViewModelFactory_Factory(analyticsProvider, contentRepositoryProvider);
    }

    public static AtHomeContentViewModelFactory newInstance(AtHomeAnalytics analytics, ContentRepository contentRepository) {
        return new AtHomeContentViewModelFactory(analytics, contentRepository);
    }
}
