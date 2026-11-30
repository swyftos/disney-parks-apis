package com.disney.wdpro.park;

import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideClickEventsSupportFactory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvideClickEventsSupportFactory(ParkLibModule parkLibModule, Provider<ACPUtils> provider) {
        this.module = parkLibModule;
        this.acpUtilsProvider = provider;
    }

    public static ParkLibModule_ProvideClickEventsSupportFactory create(ParkLibModule parkLibModule, Provider<ACPUtils> provider) {
        return new ParkLibModule_ProvideClickEventsSupportFactory(parkLibModule, provider);
    }

    public static ClickEventsSupport provideInstance(ParkLibModule parkLibModule, Provider<ACPUtils> provider) {
        return proxyProvideClickEventsSupport(parkLibModule, provider.get());
    }

    public static ClickEventsSupport proxyProvideClickEventsSupport(ParkLibModule parkLibModule, ACPUtils aCPUtils) {
        return (ClickEventsSupport) Preconditions.checkNotNull(parkLibModule.provideClickEventsSupport(aCPUtils), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ClickEventsSupport get() {
        return provideInstance(this.module, this.acpUtilsProvider);
    }
}
