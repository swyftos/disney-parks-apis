package com.disney.wdpro.facility.dao;

import com.disney.wdpro.database.DisneySqliteOpenHelperWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ScheduleUpdateDAO_Factory implements Factory {
    private final Provider<DisneySqliteOpenHelperWrapper> helperProvider;

    public ScheduleUpdateDAO_Factory(Provider<DisneySqliteOpenHelperWrapper> provider) {
        this.helperProvider = provider;
    }

    public static ScheduleUpdateDAO_Factory create(Provider<DisneySqliteOpenHelperWrapper> provider) {
        return new ScheduleUpdateDAO_Factory(provider);
    }

    public static ScheduleUpdateDAO newScheduleUpdateDAO(DisneySqliteOpenHelperWrapper disneySqliteOpenHelperWrapper) {
        return new ScheduleUpdateDAO(disneySqliteOpenHelperWrapper);
    }

    public static ScheduleUpdateDAO provideInstance(Provider<DisneySqliteOpenHelperWrapper> provider) {
        return new ScheduleUpdateDAO(provider.get());
    }

    @Override // javax.inject.Provider
    public ScheduleUpdateDAO get() {
        return provideInstance(this.helperProvider);
    }
}
