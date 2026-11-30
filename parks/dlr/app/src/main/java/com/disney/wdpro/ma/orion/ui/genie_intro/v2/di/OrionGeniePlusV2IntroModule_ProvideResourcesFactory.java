package com.disney.wdpro.ma.orion.ui.genie_intro.v2.di;

import android.content.res.Resources;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2IntroModule_ProvideResourcesFactory implements e<Resources> {
    private final OrionGeniePlusV2IntroModule module;

    private OrionGeniePlusV2IntroModule_ProvideResourcesFactory(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule) {
        this.module = orionGeniePlusV2IntroModule;
    }

    public static OrionGeniePlusV2IntroModule_ProvideResourcesFactory create(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule) {
        return new OrionGeniePlusV2IntroModule_ProvideResourcesFactory(orionGeniePlusV2IntroModule);
    }

    public static Resources provideResources(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule) {
        return (Resources) i.e(orionGeniePlusV2IntroModule.provideResources());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Resources m427get() {
        return provideResources(this.module);
    }
}
