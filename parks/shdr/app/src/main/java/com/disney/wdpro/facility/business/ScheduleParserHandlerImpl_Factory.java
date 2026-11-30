package com.disney.wdpro.facility.business;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.ScheduleUpdateDAO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ScheduleParserHandlerImpl_Factory implements Factory {
    private final Provider<ScheduleUpdateDAO> daoProvider;
    private final Provider<Time> timeProvider;

    public ScheduleParserHandlerImpl_Factory(Provider<ScheduleUpdateDAO> provider, Provider<Time> provider2) {
        this.daoProvider = provider;
        this.timeProvider = provider2;
    }

    public static ScheduleParserHandlerImpl_Factory create(Provider<ScheduleUpdateDAO> provider, Provider<Time> provider2) {
        return new ScheduleParserHandlerImpl_Factory(provider, provider2);
    }

    public static ScheduleParserHandlerImpl newScheduleParserHandlerImpl(ScheduleUpdateDAO scheduleUpdateDAO, Time time) {
        return new ScheduleParserHandlerImpl(scheduleUpdateDAO, time);
    }

    public static ScheduleParserHandlerImpl provideInstance(Provider<ScheduleUpdateDAO> provider, Provider<Time> provider2) {
        return new ScheduleParserHandlerImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public ScheduleParserHandlerImpl get() {
        return provideInstance(this.daoProvider, this.timeProvider);
    }
}
