package com.disney.cruise.disneycruise.repositories;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DiningMenuListRepository_Factory implements Factory<DiningMenuListRepository> {
    @Override // javax.inject.Provider
    public DiningMenuListRepository get() {
        return newInstance();
    }

    public static DiningMenuListRepository_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DiningMenuListRepository newInstance() {
        return new DiningMenuListRepository();
    }

    private static final class InstanceHolder {
        static final DiningMenuListRepository_Factory INSTANCE = new DiningMenuListRepository_Factory();

        private InstanceHolder() {
        }
    }
}
