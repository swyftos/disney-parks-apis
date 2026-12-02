package com.disney.cruise.disneycruise.viewmodels;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
