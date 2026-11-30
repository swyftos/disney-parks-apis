package com.disney.wdpro.ma.orion.cms.dynamicdata.di.genie_plus_v2;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGeniePlusV2DynamicDataModule_ProvideDynamicGeniePlusV2DocumentIdSlugFactory implements e<String> {
    private final OrionGeniePlusV2DynamicDataModule module;

    private OrionGeniePlusV2DynamicDataModule_ProvideDynamicGeniePlusV2DocumentIdSlugFactory(OrionGeniePlusV2DynamicDataModule orionGeniePlusV2DynamicDataModule) {
        this.module = orionGeniePlusV2DynamicDataModule;
    }

    public static OrionGeniePlusV2DynamicDataModule_ProvideDynamicGeniePlusV2DocumentIdSlugFactory create(OrionGeniePlusV2DynamicDataModule orionGeniePlusV2DynamicDataModule) {
        return new OrionGeniePlusV2DynamicDataModule_ProvideDynamicGeniePlusV2DocumentIdSlugFactory(orionGeniePlusV2DynamicDataModule);
    }

    public static String provideDynamicGeniePlusV2DocumentIdSlug(OrionGeniePlusV2DynamicDataModule orionGeniePlusV2DynamicDataModule) {
        return (String) i.e(orionGeniePlusV2DynamicDataModule.provideDynamicGeniePlusV2DocumentIdSlug());
    }

    public String get() {
        return provideDynamicGeniePlusV2DocumentIdSlug(this.module);
    }
}
