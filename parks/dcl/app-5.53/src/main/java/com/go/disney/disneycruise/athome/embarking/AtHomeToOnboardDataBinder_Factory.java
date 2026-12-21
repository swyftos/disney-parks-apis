package com.go.disney.disneycruise.athome.embarking;

import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeToOnboardDataBinder_Factory implements Factory<AtHomeToOnboardDataBinder> {
    private final Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider;

    private AtHomeToOnboardDataBinder_Factory(Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider) {
        this.atHomeToOnboardDataSourceProvider = atHomeToOnboardDataSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeToOnboardDataBinder m313get() {
        return newInstance((AtHomeToOnboardDataSource) this.atHomeToOnboardDataSourceProvider.get());
    }

    public static AtHomeToOnboardDataBinder_Factory create(Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider) {
        return new AtHomeToOnboardDataBinder_Factory(atHomeToOnboardDataSourceProvider);
    }

    public static AtHomeToOnboardDataBinder newInstance(AtHomeToOnboardDataSource atHomeToOnboardDataSource) {
        return new AtHomeToOnboardDataBinder(atHomeToOnboardDataSource);
    }
}
