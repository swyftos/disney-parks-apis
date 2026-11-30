package com.disney.wdpro.ma.orion.ui.pam.jam.factory;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamPurchaseViewTypeFactory_Factory implements e<OrionPamJamPurchaseViewTypeFactory> {
    private final j<MAParkAppConfiguration> maParkAppConfigurationProvider;

    private OrionPamJamPurchaseViewTypeFactory_Factory(j<MAParkAppConfiguration> jVar) {
        this.maParkAppConfigurationProvider = jVar;
    }

    public static OrionPamJamPurchaseViewTypeFactory_Factory create(j<MAParkAppConfiguration> jVar) {
        return new OrionPamJamPurchaseViewTypeFactory_Factory(jVar);
    }

    public static OrionPamJamPurchaseViewTypeFactory newInstance(MAParkAppConfiguration mAParkAppConfiguration) {
        return new OrionPamJamPurchaseViewTypeFactory(mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamJamPurchaseViewTypeFactory m564get() {
        return newInstance((MAParkAppConfiguration) this.maParkAppConfigurationProvider.get());
    }
}
