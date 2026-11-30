package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.data.repository.CollectableRepository;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CollectableUseCase_Factory implements dl0.e<CollectableUseCase> {
    private final j<Context> applicationContextProvider;
    private final j<CollectableRepository> collectableRepositoryProvider;
    private final j<HKDLProfileConfiguration> hkdlProfileConfigurationProvider;

    private CollectableUseCase_Factory(j<Context> jVar, j<CollectableRepository> jVar2, j<HKDLProfileConfiguration> jVar3) {
        this.applicationContextProvider = jVar;
        this.collectableRepositoryProvider = jVar2;
        this.hkdlProfileConfigurationProvider = jVar3;
    }

    public static CollectableUseCase_Factory create(j<Context> jVar, j<CollectableRepository> jVar2, j<HKDLProfileConfiguration> jVar3) {
        return new CollectableUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static CollectableUseCase newInstance(Context context, CollectableRepository collectableRepository, HKDLProfileConfiguration hKDLProfileConfiguration) {
        return new CollectableUseCase(context, collectableRepository, hKDLProfileConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CollectableUseCase m106get() {
        return newInstance((Context) this.applicationContextProvider.get(), (CollectableRepository) this.collectableRepositoryProvider.get(), (HKDLProfileConfiguration) this.hkdlProfileConfigurationProvider.get());
    }
}
