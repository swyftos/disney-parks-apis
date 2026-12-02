package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DclAtHomeModule_ProvideAtHomeToOnboardDataSourceFactory implements Factory<AtHomeToOnboardDataSource> {
    public static AtHomeToOnboardDataSource provideAtHomeToOnboardDataSource(DclAtHomeModule instance) {
        return (AtHomeToOnboardDataSource) Preconditions.checkNotNullFromProvides(instance.getAtHomeToOnboardDataSource());
    }
}
