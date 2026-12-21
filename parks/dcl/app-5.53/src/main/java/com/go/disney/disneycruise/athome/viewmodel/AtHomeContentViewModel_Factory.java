package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.contentpage.data.ContentRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeContentViewModel_Factory implements Factory<AtHomeContentViewModel> {
    private final Provider<AtHomeAnalytics> analyticsProvider;
    private final Provider<ContentRepository> contentRepositoryProvider;

    private AtHomeContentViewModel_Factory(Provider<AtHomeAnalytics> analyticsProvider, Provider<ContentRepository> contentRepositoryProvider) {
        this.analyticsProvider = analyticsProvider;
        this.contentRepositoryProvider = contentRepositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeContentViewModel m511get() {
        return newInstance((AtHomeAnalytics) this.analyticsProvider.get(), (ContentRepository) this.contentRepositoryProvider.get());
    }

    public static AtHomeContentViewModel_Factory create(Provider<AtHomeAnalytics> analyticsProvider, Provider<ContentRepository> contentRepositoryProvider) {
        return new AtHomeContentViewModel_Factory(analyticsProvider, contentRepositoryProvider);
    }

    public static AtHomeContentViewModel newInstance(AtHomeAnalytics analytics, ContentRepository contentRepository) {
        return new AtHomeContentViewModel(analytics, contentRepository);
    }
}
