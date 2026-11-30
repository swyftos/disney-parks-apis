package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EventCloseStrategy_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;

    public EventCloseStrategy_Factory(Provider<Context> provider, Provider<ACPUtils> provider2) {
        this.contextProvider = provider;
        this.acpUtilsProvider = provider2;
    }

    public static EventCloseStrategy_Factory create(Provider<Context> provider, Provider<ACPUtils> provider2) {
        return new EventCloseStrategy_Factory(provider, provider2);
    }

    public static EventCloseStrategy newEventCloseStrategy(Context context, ACPUtils aCPUtils) {
        return new EventCloseStrategy(context, aCPUtils);
    }

    public static EventCloseStrategy provideInstance(Provider<Context> provider, Provider<ACPUtils> provider2) {
        return new EventCloseStrategy(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public EventCloseStrategy get() {
        return provideInstance(this.contextProvider, this.acpUtilsProvider);
    }
}
