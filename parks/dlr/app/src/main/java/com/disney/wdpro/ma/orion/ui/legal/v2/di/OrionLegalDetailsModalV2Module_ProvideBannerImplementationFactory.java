package com.disney.wdpro.ma.orion.ui.legal.v2.di;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModalV2Module_ProvideBannerImplementationFactory implements e<MABannerFactory> {
    private final OrionLegalDetailsModalV2Module module;

    private OrionLegalDetailsModalV2Module_ProvideBannerImplementationFactory(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module) {
        this.module = orionLegalDetailsModalV2Module;
    }

    public static OrionLegalDetailsModalV2Module_ProvideBannerImplementationFactory create(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module) {
        return new OrionLegalDetailsModalV2Module_ProvideBannerImplementationFactory(orionLegalDetailsModalV2Module);
    }

    public static MABannerFactory provideBannerImplementation(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module) {
        return (MABannerFactory) i.e(orionLegalDetailsModalV2Module.provideBannerImplementation());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MABannerFactory m469get() {
        return provideBannerImplementation(this.module);
    }
}
