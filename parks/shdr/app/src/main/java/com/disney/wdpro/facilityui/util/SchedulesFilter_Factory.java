package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.commons.Time;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SchedulesFilter_Factory implements Factory {
    private final Provider<Time> timeProvider;

    public SchedulesFilter_Factory(Provider<Time> provider) {
        this.timeProvider = provider;
    }

    public static SchedulesFilter_Factory create(Provider<Time> provider) {
        return new SchedulesFilter_Factory(provider);
    }

    public static SchedulesFilter newSchedulesFilter(Time time) {
        return new SchedulesFilter(time);
    }

    public static SchedulesFilter provideInstance(Provider<Time> provider) {
        return new SchedulesFilter(provider.get());
    }

    @Override // javax.inject.Provider
    public SchedulesFilter get() {
        return provideInstance(this.timeProvider);
    }
}
