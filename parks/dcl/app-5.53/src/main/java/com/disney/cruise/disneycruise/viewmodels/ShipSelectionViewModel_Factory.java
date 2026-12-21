package com.disney.cruise.disneycruise.viewmodels;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ShipSelectionViewModel_Factory implements Factory<ShipSelectionViewModel> {
    @Override // javax.inject.Provider
    public ShipSelectionViewModel get() {
        return newInstance();
    }

    public static ShipSelectionViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ShipSelectionViewModel newInstance() {
        return new ShipSelectionViewModel();
    }

    private static final class InstanceHolder {
        static final ShipSelectionViewModel_Factory INSTANCE = new ShipSelectionViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
