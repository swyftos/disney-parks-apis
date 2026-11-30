package com.go.disney.disneycruise.athome.embarking;

import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeToOnboardDataBinder_Factory implements Factory<AtHomeToOnboardDataBinder> {
    private final Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider;

    private AtHomeToOnboardDataBinder_Factory(Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider) {
        this.atHomeToOnboardDataSourceProvider = atHomeToOnboardDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeToOnboardDataBinder get() {
        return newInstance(this.atHomeToOnboardDataSourceProvider.get());
    }

    public static AtHomeToOnboardDataBinder_Factory create(Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider) {
        return new AtHomeToOnboardDataBinder_Factory(atHomeToOnboardDataSourceProvider);
    }

    public static AtHomeToOnboardDataBinder newInstance(AtHomeToOnboardDataSource atHomeToOnboardDataSource) {
        return new AtHomeToOnboardDataBinder(atHomeToOnboardDataSource);
    }
}
