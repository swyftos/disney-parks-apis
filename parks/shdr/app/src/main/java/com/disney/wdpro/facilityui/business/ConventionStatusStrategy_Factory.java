package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ConventionStatusStrategy_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Time> timeProvider;

    public ConventionStatusStrategy_Factory(Provider<Context> provider, Provider<Time> provider2, Provider<ACPUtils> provider3) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
        this.acpUtilsProvider = provider3;
    }

    public static ConventionStatusStrategy_Factory create(Provider<Context> provider, Provider<Time> provider2, Provider<ACPUtils> provider3) {
        return new ConventionStatusStrategy_Factory(provider, provider2, provider3);
    }

    public static ConventionStatusStrategy newConventionStatusStrategy(Context context, Time time, ACPUtils aCPUtils) {
        return new ConventionStatusStrategy(context, time, aCPUtils);
    }

    public static ConventionStatusStrategy provideInstance(Provider<Context> provider, Provider<Time> provider2, Provider<ACPUtils> provider3) {
        return new ConventionStatusStrategy(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public ConventionStatusStrategy get() {
        return provideInstance(this.contextProvider, this.timeProvider, this.acpUtilsProvider);
    }
}
