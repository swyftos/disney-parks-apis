package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.contentpage.data.ContentRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeContentViewModelFactory_Factory implements Factory<AtHomeContentViewModelFactory> {
    private final Provider<AtHomeAnalytics> analyticsProvider;
    private final Provider<ContentRepository> contentRepositoryProvider;

    private AtHomeContentViewModelFactory_Factory(Provider<AtHomeAnalytics> analyticsProvider, Provider<ContentRepository> contentRepositoryProvider) {
        this.analyticsProvider = analyticsProvider;
        this.contentRepositoryProvider = contentRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeContentViewModelFactory get() {
        return newInstance(this.analyticsProvider.get(), this.contentRepositoryProvider.get());
    }

    public static AtHomeContentViewModelFactory_Factory create(Provider<AtHomeAnalytics> analyticsProvider, Provider<ContentRepository> contentRepositoryProvider) {
        return new AtHomeContentViewModelFactory_Factory(analyticsProvider, contentRepositoryProvider);
    }

    public static AtHomeContentViewModelFactory newInstance(AtHomeAnalytics analytics, ContentRepository contentRepository) {
        return new AtHomeContentViewModelFactory(analytics, contentRepository);
    }
}
