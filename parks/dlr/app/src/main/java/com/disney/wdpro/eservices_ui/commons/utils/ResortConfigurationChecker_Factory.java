package com.disney.wdpro.eservices_ui.commons.utils;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortConfigurationChecker_Factory implements e<ResortConfigurationChecker> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;

    private ResortConfigurationChecker_Factory(j<ResortConfigurationHelper> jVar, j<com.disney.wdpro.commons.utils.a> jVar2) {
        this.resortConfigurationHelperProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static ResortConfigurationChecker_Factory create(j<ResortConfigurationHelper> jVar, j<com.disney.wdpro.commons.utils.a> jVar2) {
        return new ResortConfigurationChecker_Factory(jVar, jVar2);
    }

    public static ResortConfigurationChecker newInstance(ResortConfigurationHelper resortConfigurationHelper, com.disney.wdpro.commons.utils.a aVar) {
        return new ResortConfigurationChecker(resortConfigurationHelper, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortConfigurationChecker m47get() {
        return newInstance((ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
