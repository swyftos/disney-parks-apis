package com.go.disney.disneycruise.di;

import com.disney.wdpro.commons.Time;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvidesTimeFactory implements Factory<Time> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvidesTimeFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    @Override // javax.inject.Provider
    public Time get() {
        return providesTime(this.module);
    }

    public static DclPaymentsModule_ProvidesTimeFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvidesTimeFactory(dclPaymentsModule);
    }

    public static Time providesTime(DclPaymentsModule dclPaymentsModule) {
        return (Time) Preconditions.checkNotNullFromProvides(dclPaymentsModule.providesTime());
    }
}
