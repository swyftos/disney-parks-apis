package com.disney.wdpro.ma.orion.ui.genie_intro.v2.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2IntroModule_ProvideCallingClassFactory implements e<String> {
    private final OrionGeniePlusV2IntroModule module;

    private OrionGeniePlusV2IntroModule_ProvideCallingClassFactory(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule) {
        this.module = orionGeniePlusV2IntroModule;
    }

    public static OrionGeniePlusV2IntroModule_ProvideCallingClassFactory create(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule) {
        return new OrionGeniePlusV2IntroModule_ProvideCallingClassFactory(orionGeniePlusV2IntroModule);
    }

    public static String provideCallingClass(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule) {
        return (String) i.e(orionGeniePlusV2IntroModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
