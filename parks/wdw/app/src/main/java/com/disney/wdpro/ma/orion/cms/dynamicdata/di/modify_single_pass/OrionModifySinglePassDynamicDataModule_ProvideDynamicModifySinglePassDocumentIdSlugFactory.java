package com.disney.wdpro.ma.orion.cms.dynamicdata.di.modify_single_pass;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionModifySinglePassDynamicDataModule_ProvideDynamicModifySinglePassDocumentIdSlugFactory implements e<String> {
    private final OrionModifySinglePassDynamicDataModule module;

    private OrionModifySinglePassDynamicDataModule_ProvideDynamicModifySinglePassDocumentIdSlugFactory(OrionModifySinglePassDynamicDataModule orionModifySinglePassDynamicDataModule) {
        this.module = orionModifySinglePassDynamicDataModule;
    }

    public static OrionModifySinglePassDynamicDataModule_ProvideDynamicModifySinglePassDocumentIdSlugFactory create(OrionModifySinglePassDynamicDataModule orionModifySinglePassDynamicDataModule) {
        return new OrionModifySinglePassDynamicDataModule_ProvideDynamicModifySinglePassDocumentIdSlugFactory(orionModifySinglePassDynamicDataModule);
    }

    public static String provideDynamicModifySinglePassDocumentIdSlug(OrionModifySinglePassDynamicDataModule orionModifySinglePassDynamicDataModule) {
        return (String) i.e(orionModifySinglePassDynamicDataModule.provideDynamicModifySinglePassDocumentIdSlug());
    }

    public String get() {
        return provideDynamicModifySinglePassDocumentIdSlug(this.module);
    }
}
