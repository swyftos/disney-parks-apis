package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.athome.analytics.AtHomeShipSelectionAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclAtHomeModule_ProvideShipSelectionAnalyticsFactory implements Factory<AtHomeShipSelectionAnalytics> {
    public static AtHomeShipSelectionAnalytics provideShipSelectionAnalytics(DclAtHomeModule instance) {
        return (AtHomeShipSelectionAnalytics) Preconditions.checkNotNullFromProvides(instance.getShipSelectionAnalytics());
    }
}
