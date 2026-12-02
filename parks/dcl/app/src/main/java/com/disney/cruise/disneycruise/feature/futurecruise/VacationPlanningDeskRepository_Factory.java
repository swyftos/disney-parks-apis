package com.disney.cruise.disneycruise.feature.futurecruise;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class VacationPlanningDeskRepository_Factory implements Factory<VacationPlanningDeskRepository> {
    @Override // javax.inject.Provider
    public VacationPlanningDeskRepository get() {
        return newInstance();
    }

    public static VacationPlanningDeskRepository_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static VacationPlanningDeskRepository newInstance() {
        return new VacationPlanningDeskRepository();
    }

    private static final class InstanceHolder {
        static final VacationPlanningDeskRepository_Factory INSTANCE = new VacationPlanningDeskRepository_Factory();

        private InstanceHolder() {
        }
    }
}
