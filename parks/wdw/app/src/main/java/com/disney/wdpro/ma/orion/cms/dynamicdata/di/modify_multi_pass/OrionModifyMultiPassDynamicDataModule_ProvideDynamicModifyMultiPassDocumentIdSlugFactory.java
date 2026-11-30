package com.disney.wdpro.ma.orion.cms.dynamicdata.di.modify_multi_pass;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionModifyMultiPassDynamicDataModule_ProvideDynamicModifyMultiPassDocumentIdSlugFactory implements e<String> {
    private final OrionModifyMultiPassDynamicDataModule module;

    private OrionModifyMultiPassDynamicDataModule_ProvideDynamicModifyMultiPassDocumentIdSlugFactory(OrionModifyMultiPassDynamicDataModule orionModifyMultiPassDynamicDataModule) {
        this.module = orionModifyMultiPassDynamicDataModule;
    }

    public static OrionModifyMultiPassDynamicDataModule_ProvideDynamicModifyMultiPassDocumentIdSlugFactory create(OrionModifyMultiPassDynamicDataModule orionModifyMultiPassDynamicDataModule) {
        return new OrionModifyMultiPassDynamicDataModule_ProvideDynamicModifyMultiPassDocumentIdSlugFactory(orionModifyMultiPassDynamicDataModule);
    }

    public static String provideDynamicModifyMultiPassDocumentIdSlug(OrionModifyMultiPassDynamicDataModule orionModifyMultiPassDynamicDataModule) {
        return (String) i.e(orionModifyMultiPassDynamicDataModule.provideDynamicModifyMultiPassDocumentIdSlug());
    }

    public String get() {
        return provideDynamicModifyMultiPassDocumentIdSlug(this.module);
    }
}
