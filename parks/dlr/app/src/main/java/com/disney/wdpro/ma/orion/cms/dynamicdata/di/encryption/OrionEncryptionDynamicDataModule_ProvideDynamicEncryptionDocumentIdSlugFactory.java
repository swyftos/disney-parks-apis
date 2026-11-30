package com.disney.wdpro.ma.orion.cms.dynamicdata.di.encryption;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionEncryptionDynamicDataModule_ProvideDynamicEncryptionDocumentIdSlugFactory implements e<String> {
    private final OrionEncryptionDynamicDataModule module;

    private OrionEncryptionDynamicDataModule_ProvideDynamicEncryptionDocumentIdSlugFactory(OrionEncryptionDynamicDataModule orionEncryptionDynamicDataModule) {
        this.module = orionEncryptionDynamicDataModule;
    }

    public static OrionEncryptionDynamicDataModule_ProvideDynamicEncryptionDocumentIdSlugFactory create(OrionEncryptionDynamicDataModule orionEncryptionDynamicDataModule) {
        return new OrionEncryptionDynamicDataModule_ProvideDynamicEncryptionDocumentIdSlugFactory(orionEncryptionDynamicDataModule);
    }

    public static String provideDynamicEncryptionDocumentIdSlug(OrionEncryptionDynamicDataModule orionEncryptionDynamicDataModule) {
        return (String) i.e(orionEncryptionDynamicDataModule.provideDynamicEncryptionDocumentIdSlug());
    }

    public String get() {
        return provideDynamicEncryptionDocumentIdSlug(this.module);
    }
}
