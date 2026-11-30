package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsModule_ProvideCallingClass$orion_ui_releaseFactory implements e<String> {
    private final OrionFlexModsReviewDetailsModule module;

    private OrionFlexModsReviewDetailsModule_ProvideCallingClass$orion_ui_releaseFactory(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        this.module = orionFlexModsReviewDetailsModule;
    }

    public static OrionFlexModsReviewDetailsModule_ProvideCallingClass$orion_ui_releaseFactory create(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        return new OrionFlexModsReviewDetailsModule_ProvideCallingClass$orion_ui_releaseFactory(orionFlexModsReviewDetailsModule);
    }

    public static String provideCallingClass$orion_ui_release(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        return (String) i.e(orionFlexModsReviewDetailsModule.provideCallingClass$orion_ui_release());
    }

    public String get() {
        return provideCallingClass$orion_ui_release(this.module);
    }
}
