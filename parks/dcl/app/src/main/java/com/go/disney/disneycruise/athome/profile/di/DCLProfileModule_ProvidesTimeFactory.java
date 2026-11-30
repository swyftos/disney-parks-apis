package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.Time;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvidesTimeFactory implements Factory<Time> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvidesTimeFactory(DCLProfileModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public Time get() {
        return providesTime(this.module);
    }

    public static DCLProfileModule_ProvidesTimeFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvidesTimeFactory(module);
    }

    public static Time providesTime(DCLProfileModule instance) {
        return (Time) Preconditions.checkNotNullFromProvides(instance.providesTime());
    }
}
