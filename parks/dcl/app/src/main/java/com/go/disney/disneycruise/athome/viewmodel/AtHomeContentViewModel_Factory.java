package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.contentpage.data.ContentRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeContentViewModel_Factory implements Factory<AtHomeContentViewModel> {
    private final Provider<AtHomeAnalytics> analyticsProvider;
    private final Provider<ContentRepository> contentRepositoryProvider;

    private AtHomeContentViewModel_Factory(Provider<AtHomeAnalytics> analyticsProvider, Provider<ContentRepository> contentRepositoryProvider) {
        this.analyticsProvider = analyticsProvider;
        this.contentRepositoryProvider = contentRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeContentViewModel get() {
        return newInstance(this.analyticsProvider.get(), this.contentRepositoryProvider.get());
    }

    public static AtHomeContentViewModel_Factory create(Provider<AtHomeAnalytics> analyticsProvider, Provider<ContentRepository> contentRepositoryProvider) {
        return new AtHomeContentViewModel_Factory(analyticsProvider, contentRepositoryProvider);
    }

    public static AtHomeContentViewModel newInstance(AtHomeAnalytics analytics, ContentRepository contentRepository) {
        return new AtHomeContentViewModel(analytics, contentRepository);
    }
}
