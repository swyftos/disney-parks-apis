package com.go.disney.disneycruise.di;

import com.disney.wdpro.commons.Time;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvidesTimeFactory implements Factory<Time> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvidesTimeFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Time m1113get() {
        return providesTime(this.module);
    }

    public static DclPaymentsModule_ProvidesTimeFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvidesTimeFactory(dclPaymentsModule);
    }

    public static Time providesTime(DclPaymentsModule dclPaymentsModule) {
        return (Time) Preconditions.checkNotNullFromProvides(dclPaymentsModule.providesTime());
    }
}
