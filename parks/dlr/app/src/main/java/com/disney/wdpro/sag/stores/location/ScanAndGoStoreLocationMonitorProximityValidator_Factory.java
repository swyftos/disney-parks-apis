package com.disney.wdpro.sag.stores.location;

import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoStoreLocationMonitorProximityValidator_Factory implements e<ScanAndGoStoreLocationMonitorProximityValidator> {
    private final j<Float> proximityRangeProvider;
    private final j<ScanAndGoRepository> repositoryProvider;

    private ScanAndGoStoreLocationMonitorProximityValidator_Factory(j<Float> jVar, j<ScanAndGoRepository> jVar2) {
        this.proximityRangeProvider = jVar;
        this.repositoryProvider = jVar2;
    }

    public static ScanAndGoStoreLocationMonitorProximityValidator_Factory create(j<Float> jVar, j<ScanAndGoRepository> jVar2) {
        return new ScanAndGoStoreLocationMonitorProximityValidator_Factory(jVar, jVar2);
    }

    public static ScanAndGoStoreLocationMonitorProximityValidator newInstance(float f, ScanAndGoRepository scanAndGoRepository) {
        return new ScanAndGoStoreLocationMonitorProximityValidator(f, scanAndGoRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoStoreLocationMonitorProximityValidator m325get() {
        return newInstance(((Float) this.proximityRangeProvider.get()).floatValue(), (ScanAndGoRepository) this.repositoryProvider.get());
    }
}
