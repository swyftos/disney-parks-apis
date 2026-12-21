package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclAtHomeModule_ProvideAtHomeToOnboardDataSourceFactory implements Factory<AtHomeToOnboardDataSource> {
    public static AtHomeToOnboardDataSource provideAtHomeToOnboardDataSource(DclAtHomeModule instance) {
        return (AtHomeToOnboardDataSource) Preconditions.checkNotNullFromProvides(instance.getAtHomeToOnboardDataSource());
    }
}
