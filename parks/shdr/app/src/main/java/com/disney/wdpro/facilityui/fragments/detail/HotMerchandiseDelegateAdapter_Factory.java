package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HotMerchandiseDelegateAdapter_Factory implements Factory {
    private final Provider<FacilityUIManager> facilityUIManagerProvider;

    public HotMerchandiseDelegateAdapter_Factory(Provider<FacilityUIManager> provider) {
        this.facilityUIManagerProvider = provider;
    }

    public static HotMerchandiseDelegateAdapter_Factory create(Provider<FacilityUIManager> provider) {
        return new HotMerchandiseDelegateAdapter_Factory(provider);
    }

    public static HotMerchandiseDelegateAdapter newHotMerchandiseDelegateAdapter(FacilityUIManager facilityUIManager) {
        return new HotMerchandiseDelegateAdapter(facilityUIManager);
    }

    public static HotMerchandiseDelegateAdapter provideInstance(Provider<FacilityUIManager> provider) {
        return new HotMerchandiseDelegateAdapter(provider.get());
    }

    @Override // javax.inject.Provider
    public HotMerchandiseDelegateAdapter get() {
        return provideInstance(this.facilityUIManagerProvider);
    }
}
