package com.disney.hkdlcore.di;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideSampleFacilityEnvironmentFactory implements e<FacilityEnvironment> {
    private final j<HKDLCoreEnvironmentModel> environmentProvider;
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideSampleFacilityEnvironmentFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<HKDLCoreEnvironmentModel> jVar) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.environmentProvider = jVar;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideSampleFacilityEnvironmentFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<HKDLCoreEnvironmentModel> jVar) {
        return new HKDLCoreSampleEnvironmentModule_ProvideSampleFacilityEnvironmentFactory(hKDLCoreSampleEnvironmentModule, jVar);
    }

    public static FacilityEnvironment provideSampleFacilityEnvironment(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, HKDLCoreEnvironmentModel hKDLCoreEnvironmentModel) {
        return (FacilityEnvironment) i.e(hKDLCoreSampleEnvironmentModule.provideSampleFacilityEnvironment(hKDLCoreEnvironmentModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityEnvironment m316get() {
        return provideSampleFacilityEnvironment(this.module, (HKDLCoreEnvironmentModel) this.environmentProvider.get());
    }
}
