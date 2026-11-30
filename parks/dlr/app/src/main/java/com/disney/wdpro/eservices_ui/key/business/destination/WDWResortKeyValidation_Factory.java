package com.disney.wdpro.eservices_ui.key.business.destination;

import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class WDWResortKeyValidation_Factory implements e<WDWResortKeyValidation> {
    private final j<CommonsManager> commonsManagerProvider;
    private final j<ResortKeyManager> resortKeyManagerProvider;

    private WDWResortKeyValidation_Factory(j<CommonsManager> jVar, j<ResortKeyManager> jVar2) {
        this.commonsManagerProvider = jVar;
        this.resortKeyManagerProvider = jVar2;
    }

    public static WDWResortKeyValidation_Factory create(j<CommonsManager> jVar, j<ResortKeyManager> jVar2) {
        return new WDWResortKeyValidation_Factory(jVar, jVar2);
    }

    public static WDWResortKeyValidation newInstance(CommonsManager commonsManager, ResortKeyManager resortKeyManager) {
        return new WDWResortKeyValidation(commonsManager, resortKeyManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WDWResortKeyValidation m52get() {
        return newInstance((CommonsManager) this.commonsManagerProvider.get(), (ResortKeyManager) this.resortKeyManagerProvider.get());
    }
}
