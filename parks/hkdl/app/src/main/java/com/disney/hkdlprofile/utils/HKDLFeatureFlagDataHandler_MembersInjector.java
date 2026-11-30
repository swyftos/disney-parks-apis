package com.disney.hkdlprofile.utils;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLFeatureFlagDataHandler_MembersInjector implements bl0.b<HKDLFeatureFlagDataHandler> {
    private final dl0.j<qo.a> featureFlagDataHandlerProvider;

    private HKDLFeatureFlagDataHandler_MembersInjector(dl0.j<qo.a> jVar) {
        this.featureFlagDataHandlerProvider = jVar;
    }

    public static bl0.b<HKDLFeatureFlagDataHandler> create(dl0.j<qo.a> jVar) {
        return new HKDLFeatureFlagDataHandler_MembersInjector(jVar);
    }

    public static void injectFeatureFlagDataHandler(HKDLFeatureFlagDataHandler hKDLFeatureFlagDataHandler, qo.a aVar) {
        hKDLFeatureFlagDataHandler.featureFlagDataHandler = aVar;
    }

    public void injectMembers(HKDLFeatureFlagDataHandler hKDLFeatureFlagDataHandler) {
        injectFeatureFlagDataHandler(hKDLFeatureFlagDataHandler, (qo.a) this.featureFlagDataHandlerProvider.get());
    }
}
