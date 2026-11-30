package com.disney.hkdlcore.domain;

import com.disney.hkdlcore.data.repository.PoiLocationConfigRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class StoreTypeUseCase_Factory implements e<StoreTypeUseCase> {
    private final j<PoiLocationConfigRepository> poiLocationConfigRepositoryProvider;

    private StoreTypeUseCase_Factory(j<PoiLocationConfigRepository> jVar) {
        this.poiLocationConfigRepositoryProvider = jVar;
    }

    public static StoreTypeUseCase_Factory create(j<PoiLocationConfigRepository> jVar) {
        return new StoreTypeUseCase_Factory(jVar);
    }

    public static StoreTypeUseCase newInstance(PoiLocationConfigRepository poiLocationConfigRepository) {
        return new StoreTypeUseCase(poiLocationConfigRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreTypeUseCase m327get() {
        return newInstance((PoiLocationConfigRepository) this.poiLocationConfigRepositoryProvider.get());
    }
}
