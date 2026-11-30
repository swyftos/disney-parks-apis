package com.disney.wdpro.sag.stores.factory;

import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.stores.location.ScanAndGoStoreProximityValidator;
import jm0.e;
import jm0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes27.dex */
public final class LocationAwareStoreListViewFactory_Factory implements e<LocationAwareStoreListViewFactory> {
    private final j<ScanAndGoCopyProvider> copyProvider;
    private final j<l0> dispatcherProvider;
    private final j<ScanAndGoStoreProximityValidator> proximityValidatorProvider;
    private final j<ScanAndGoFeatureToggles> scanAndGoFeatureTogglesProvider;

    private LocationAwareStoreListViewFactory_Factory(j<ScanAndGoStoreProximityValidator> jVar, j<ScanAndGoFeatureToggles> jVar2, j<ScanAndGoCopyProvider> jVar3, j<l0> jVar4) {
        this.proximityValidatorProvider = jVar;
        this.scanAndGoFeatureTogglesProvider = jVar2;
        this.copyProvider = jVar3;
        this.dispatcherProvider = jVar4;
    }

    public static LocationAwareStoreListViewFactory_Factory create(j<ScanAndGoStoreProximityValidator> jVar, j<ScanAndGoFeatureToggles> jVar2, j<ScanAndGoCopyProvider> jVar3, j<l0> jVar4) {
        return new LocationAwareStoreListViewFactory_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static LocationAwareStoreListViewFactory newInstance(ScanAndGoStoreProximityValidator scanAndGoStoreProximityValidator, ScanAndGoFeatureToggles scanAndGoFeatureToggles, ScanAndGoCopyProvider scanAndGoCopyProvider, l0 l0Var) {
        return new LocationAwareStoreListViewFactory(scanAndGoStoreProximityValidator, scanAndGoFeatureToggles, scanAndGoCopyProvider, l0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationAwareStoreListViewFactory m225get() {
        return newInstance((ScanAndGoStoreProximityValidator) this.proximityValidatorProvider.get(), (ScanAndGoFeatureToggles) this.scanAndGoFeatureTogglesProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get(), (l0) this.dispatcherProvider.get());
    }
}
