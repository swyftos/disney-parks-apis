package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.CommonsMapConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvidesCommonsMapConfigurationFactory implements Factory<CommonsMapConfiguration> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvidesCommonsMapConfigurationFactory(DCLProfileModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public CommonsMapConfiguration get() {
        return providesCommonsMapConfiguration(this.module);
    }

    public static DCLProfileModule_ProvidesCommonsMapConfigurationFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvidesCommonsMapConfigurationFactory(module);
    }

    public static CommonsMapConfiguration providesCommonsMapConfiguration(DCLProfileModule instance) {
        return (CommonsMapConfiguration) Preconditions.checkNotNullFromProvides(instance.providesCommonsMapConfiguration());
    }
}
