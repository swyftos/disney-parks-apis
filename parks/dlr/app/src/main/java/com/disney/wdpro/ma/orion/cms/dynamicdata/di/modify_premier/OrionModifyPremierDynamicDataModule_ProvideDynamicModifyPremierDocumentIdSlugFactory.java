package com.disney.wdpro.ma.orion.cms.dynamicdata.di.modify_premier;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionModifyPremierDynamicDataModule_ProvideDynamicModifyPremierDocumentIdSlugFactory implements e<String> {
    private final OrionModifyPremierDynamicDataModule module;

    private OrionModifyPremierDynamicDataModule_ProvideDynamicModifyPremierDocumentIdSlugFactory(OrionModifyPremierDynamicDataModule orionModifyPremierDynamicDataModule) {
        this.module = orionModifyPremierDynamicDataModule;
    }

    public static OrionModifyPremierDynamicDataModule_ProvideDynamicModifyPremierDocumentIdSlugFactory create(OrionModifyPremierDynamicDataModule orionModifyPremierDynamicDataModule) {
        return new OrionModifyPremierDynamicDataModule_ProvideDynamicModifyPremierDocumentIdSlugFactory(orionModifyPremierDynamicDataModule);
    }

    public static String provideDynamicModifyPremierDocumentIdSlug(OrionModifyPremierDynamicDataModule orionModifyPremierDynamicDataModule) {
        return (String) i.e(orionModifyPremierDynamicDataModule.provideDynamicModifyPremierDocumentIdSlug());
    }

    public String get() {
        return provideDynamicModifyPremierDocumentIdSlug(this.module);
    }
}
