package com.disney.wdpro.ma.orion.cms.dynamicdata.di.pre_arrival_common;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPreArrivalCommonDynamicDataModule_ProvideDynamicPreArrivalCommonDocumentIdSlugFactory implements e<String> {
    private final OrionPreArrivalCommonDynamicDataModule module;

    private OrionPreArrivalCommonDynamicDataModule_ProvideDynamicPreArrivalCommonDocumentIdSlugFactory(OrionPreArrivalCommonDynamicDataModule orionPreArrivalCommonDynamicDataModule) {
        this.module = orionPreArrivalCommonDynamicDataModule;
    }

    public static OrionPreArrivalCommonDynamicDataModule_ProvideDynamicPreArrivalCommonDocumentIdSlugFactory create(OrionPreArrivalCommonDynamicDataModule orionPreArrivalCommonDynamicDataModule) {
        return new OrionPreArrivalCommonDynamicDataModule_ProvideDynamicPreArrivalCommonDocumentIdSlugFactory(orionPreArrivalCommonDynamicDataModule);
    }

    public static String provideDynamicPreArrivalCommonDocumentIdSlug(OrionPreArrivalCommonDynamicDataModule orionPreArrivalCommonDynamicDataModule) {
        return (String) i.e(orionPreArrivalCommonDynamicDataModule.provideDynamicPreArrivalCommonDocumentIdSlug());
    }

    public String get() {
        return provideDynamicPreArrivalCommonDocumentIdSlug(this.module);
    }
}
