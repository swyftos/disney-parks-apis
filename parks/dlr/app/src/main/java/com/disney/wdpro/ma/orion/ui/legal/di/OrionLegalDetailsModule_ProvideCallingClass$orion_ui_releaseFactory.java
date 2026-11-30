package com.disney.wdpro.ma.orion.ui.legal.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModule_ProvideCallingClass$orion_ui_releaseFactory implements e<String> {
    private final OrionLegalDetailsModule module;

    private OrionLegalDetailsModule_ProvideCallingClass$orion_ui_releaseFactory(OrionLegalDetailsModule orionLegalDetailsModule) {
        this.module = orionLegalDetailsModule;
    }

    public static OrionLegalDetailsModule_ProvideCallingClass$orion_ui_releaseFactory create(OrionLegalDetailsModule orionLegalDetailsModule) {
        return new OrionLegalDetailsModule_ProvideCallingClass$orion_ui_releaseFactory(orionLegalDetailsModule);
    }

    public static String provideCallingClass$orion_ui_release(OrionLegalDetailsModule orionLegalDetailsModule) {
        return (String) i.e(orionLegalDetailsModule.provideCallingClass$orion_ui_release());
    }

    public String get() {
        return provideCallingClass$orion_ui_release(this.module);
    }
}
