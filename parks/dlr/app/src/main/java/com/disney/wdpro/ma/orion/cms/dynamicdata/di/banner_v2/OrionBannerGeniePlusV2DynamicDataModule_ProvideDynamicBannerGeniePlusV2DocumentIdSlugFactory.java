package com.disney.wdpro.ma.orion.cms.dynamicdata.di.banner_v2;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionBannerGeniePlusV2DynamicDataModule_ProvideDynamicBannerGeniePlusV2DocumentIdSlugFactory implements e<String> {
    private final OrionBannerGeniePlusV2DynamicDataModule module;

    private OrionBannerGeniePlusV2DynamicDataModule_ProvideDynamicBannerGeniePlusV2DocumentIdSlugFactory(OrionBannerGeniePlusV2DynamicDataModule orionBannerGeniePlusV2DynamicDataModule) {
        this.module = orionBannerGeniePlusV2DynamicDataModule;
    }

    public static OrionBannerGeniePlusV2DynamicDataModule_ProvideDynamicBannerGeniePlusV2DocumentIdSlugFactory create(OrionBannerGeniePlusV2DynamicDataModule orionBannerGeniePlusV2DynamicDataModule) {
        return new OrionBannerGeniePlusV2DynamicDataModule_ProvideDynamicBannerGeniePlusV2DocumentIdSlugFactory(orionBannerGeniePlusV2DynamicDataModule);
    }

    public static String provideDynamicBannerGeniePlusV2DocumentIdSlug(OrionBannerGeniePlusV2DynamicDataModule orionBannerGeniePlusV2DynamicDataModule) {
        return (String) i.e(orionBannerGeniePlusV2DynamicDataModule.provideDynamicBannerGeniePlusV2DocumentIdSlug());
    }

    public String get() {
        return provideDynamicBannerGeniePlusV2DocumentIdSlug(this.module);
    }
}
