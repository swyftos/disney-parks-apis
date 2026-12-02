package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.athome.analytics.AtHomeShipSelectionAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DclAtHomeModule_ProvideShipSelectionAnalyticsFactory implements Factory<AtHomeShipSelectionAnalytics> {
    public static AtHomeShipSelectionAnalytics provideShipSelectionAnalytics(DclAtHomeModule instance) {
        return (AtHomeShipSelectionAnalytics) Preconditions.checkNotNullFromProvides(instance.getShipSelectionAnalytics());
    }
}
