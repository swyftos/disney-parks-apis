package com.disney.wdpro.ma.orion.cms.dynamicdata.di.premier_media;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionPremierMediaDynamicDataModule_ProvideDynamicPremierMediaDocumentIdSlugFactory implements e<String> {
    private final OrionPremierMediaDynamicDataModule module;

    private OrionPremierMediaDynamicDataModule_ProvideDynamicPremierMediaDocumentIdSlugFactory(OrionPremierMediaDynamicDataModule orionPremierMediaDynamicDataModule) {
        this.module = orionPremierMediaDynamicDataModule;
    }

    public static OrionPremierMediaDynamicDataModule_ProvideDynamicPremierMediaDocumentIdSlugFactory create(OrionPremierMediaDynamicDataModule orionPremierMediaDynamicDataModule) {
        return new OrionPremierMediaDynamicDataModule_ProvideDynamicPremierMediaDocumentIdSlugFactory(orionPremierMediaDynamicDataModule);
    }

    public static String provideDynamicPremierMediaDocumentIdSlug(OrionPremierMediaDynamicDataModule orionPremierMediaDynamicDataModule) {
        return (String) i.e(orionPremierMediaDynamicDataModule.provideDynamicPremierMediaDocumentIdSlug());
    }

    public String get() {
        return provideDynamicPremierMediaDocumentIdSlug(this.module);
    }
}
