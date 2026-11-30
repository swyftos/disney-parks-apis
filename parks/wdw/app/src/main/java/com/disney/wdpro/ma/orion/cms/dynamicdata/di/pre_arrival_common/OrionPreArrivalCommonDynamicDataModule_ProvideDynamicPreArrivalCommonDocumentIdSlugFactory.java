package com.disney.wdpro.ma.orion.cms.dynamicdata.di.pre_arrival_common;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes9.dex */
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
