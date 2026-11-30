package com.disney.wdpro.facility.dao;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.database.DisneySqliteOpenHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ScheduleDAO_Factory implements Factory {
    private final Provider<DisneySqliteOpenHelper> helperProvider;
    private final Provider<Time> timeProvider;

    public ScheduleDAO_Factory(Provider<DisneySqliteOpenHelper> provider, Provider<Time> provider2) {
        this.helperProvider = provider;
        this.timeProvider = provider2;
    }

    public static ScheduleDAO_Factory create(Provider<DisneySqliteOpenHelper> provider, Provider<Time> provider2) {
        return new ScheduleDAO_Factory(provider, provider2);
    }

    public static ScheduleDAO newScheduleDAO(DisneySqliteOpenHelper disneySqliteOpenHelper, Time time) {
        return new ScheduleDAO(disneySqliteOpenHelper, time);
    }

    public static ScheduleDAO provideInstance(Provider<DisneySqliteOpenHelper> provider, Provider<Time> provider2) {
        return new ScheduleDAO(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public ScheduleDAO get() {
        return provideInstance(this.helperProvider, this.timeProvider);
    }
}
