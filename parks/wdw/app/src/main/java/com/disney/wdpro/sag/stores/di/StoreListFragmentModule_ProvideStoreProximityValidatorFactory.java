package com.disney.wdpro.sag.stores.di;

import com.disney.wdpro.sag.stores.location.ScanAndGoStoreLocationMonitorProximityValidator;
import com.disney.wdpro.sag.stores.location.ScanAndGoStoreProximityValidator;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class StoreListFragmentModule_ProvideStoreProximityValidatorFactory implements e<ScanAndGoStoreProximityValidator> {
    private final StoreListFragmentModule module;
    private final j<ScanAndGoStoreLocationMonitorProximityValidator> proximityValidatorProvider;

    private StoreListFragmentModule_ProvideStoreProximityValidatorFactory(StoreListFragmentModule storeListFragmentModule, j<ScanAndGoStoreLocationMonitorProximityValidator> jVar) {
        this.module = storeListFragmentModule;
        this.proximityValidatorProvider = jVar;
    }

    public static StoreListFragmentModule_ProvideStoreProximityValidatorFactory create(StoreListFragmentModule storeListFragmentModule, j<ScanAndGoStoreLocationMonitorProximityValidator> jVar) {
        return new StoreListFragmentModule_ProvideStoreProximityValidatorFactory(storeListFragmentModule, jVar);
    }

    public static ScanAndGoStoreProximityValidator provideStoreProximityValidator(StoreListFragmentModule storeListFragmentModule, ScanAndGoStoreLocationMonitorProximityValidator scanAndGoStoreLocationMonitorProximityValidator) {
        return (ScanAndGoStoreProximityValidator) i.e(storeListFragmentModule.provideStoreProximityValidator(scanAndGoStoreLocationMonitorProximityValidator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoStoreProximityValidator m224get() {
        return provideStoreProximityValidator(this.module, (ScanAndGoStoreLocationMonitorProximityValidator) this.proximityValidatorProvider.get());
    }
}
