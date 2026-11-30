package com.disney.wdpro.eservices_ui.key.mobilekeys;

import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ReaderPayloadHelper_Factory implements e<ReaderPayloadHelper> {
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;

    private ReaderPayloadHelper_Factory(j<ResortConfigurationHelper> jVar) {
        this.resortConfigurationHelperProvider = jVar;
    }

    public static ReaderPayloadHelper_Factory create(j<ResortConfigurationHelper> jVar) {
        return new ReaderPayloadHelper_Factory(jVar);
    }

    public static ReaderPayloadHelper newInstance(ResortConfigurationHelper resortConfigurationHelper) {
        return new ReaderPayloadHelper(resortConfigurationHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReaderPayloadHelper m81get() {
        return newInstance((ResortConfigurationHelper) this.resortConfigurationHelperProvider.get());
    }
}
