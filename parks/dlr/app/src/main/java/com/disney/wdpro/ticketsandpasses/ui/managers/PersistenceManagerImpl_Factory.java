package com.disney.wdpro.ticketsandpasses.ui.managers;

import android.content.Context;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class PersistenceManagerImpl_Factory implements tk0.e<PersistenceManagerImpl> {
    private final j<CalendarDataManager> calendarDataManagerProvider;
    private final j<Context> contextProvider;

    private PersistenceManagerImpl_Factory(j<Context> jVar, j<CalendarDataManager> jVar2) {
        this.contextProvider = jVar;
        this.calendarDataManagerProvider = jVar2;
    }

    public static PersistenceManagerImpl_Factory create(j<Context> jVar, j<CalendarDataManager> jVar2) {
        return new PersistenceManagerImpl_Factory(jVar, jVar2);
    }

    public static PersistenceManagerImpl newInstance(Context context, CalendarDataManager calendarDataManager) {
        return new PersistenceManagerImpl(context, calendarDataManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PersistenceManagerImpl m57get() {
        return newInstance((Context) this.contextProvider.get(), (CalendarDataManager) this.calendarDataManagerProvider.get());
    }
}
