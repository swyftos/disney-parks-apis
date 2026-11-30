package com.disney.wdpro.ma.orion.cms.dynamicdata.di.prearrival_media;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionPreArrivalMediaDynamicDataModule_ProvideDynamicPreArrivalMediaDocumentIdSlugFactory implements e<String> {
    private final OrionPreArrivalMediaDynamicDataModule module;

    private OrionPreArrivalMediaDynamicDataModule_ProvideDynamicPreArrivalMediaDocumentIdSlugFactory(OrionPreArrivalMediaDynamicDataModule orionPreArrivalMediaDynamicDataModule) {
        this.module = orionPreArrivalMediaDynamicDataModule;
    }

    public static OrionPreArrivalMediaDynamicDataModule_ProvideDynamicPreArrivalMediaDocumentIdSlugFactory create(OrionPreArrivalMediaDynamicDataModule orionPreArrivalMediaDynamicDataModule) {
        return new OrionPreArrivalMediaDynamicDataModule_ProvideDynamicPreArrivalMediaDocumentIdSlugFactory(orionPreArrivalMediaDynamicDataModule);
    }

    public static String provideDynamicPreArrivalMediaDocumentIdSlug(OrionPreArrivalMediaDynamicDataModule orionPreArrivalMediaDynamicDataModule) {
        return (String) i.e(orionPreArrivalMediaDynamicDataModule.provideDynamicPreArrivalMediaDocumentIdSlug());
    }

    public String get() {
        return provideDynamicPreArrivalMediaDocumentIdSlug(this.module);
    }
}
