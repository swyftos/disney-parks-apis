package com.disney.wdpro.eservices_ui.key.mvp.model;

import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class MultiRoomModel_Factory implements e<MultiRoomModel> {
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;

    private MultiRoomModel_Factory(j<ResortConfigurationHelper> jVar) {
        this.resortConfigurationHelperProvider = jVar;
    }

    public static MultiRoomModel_Factory create(j<ResortConfigurationHelper> jVar) {
        return new MultiRoomModel_Factory(jVar);
    }

    public static MultiRoomModel newInstance(ResortConfigurationHelper resortConfigurationHelper) {
        return new MultiRoomModel(resortConfigurationHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MultiRoomModel m79get() {
        return newInstance((ResortConfigurationHelper) this.resortConfigurationHelperProvider.get());
    }
}
