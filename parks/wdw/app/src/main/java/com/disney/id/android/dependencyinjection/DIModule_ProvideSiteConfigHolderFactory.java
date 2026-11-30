package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.scalp.SiteConfigHolder;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideSiteConfigHolderFactory implements e<SiteConfigHolder> {
    private final DIModule module;

    private DIModule_ProvideSiteConfigHolderFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideSiteConfigHolderFactory create(DIModule dIModule) {
        return new DIModule_ProvideSiteConfigHolderFactory(dIModule);
    }

    public static SiteConfigHolder provideSiteConfigHolder(DIModule dIModule) {
        return (SiteConfigHolder) i.e(dIModule.provideSiteConfigHolder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SiteConfigHolder m97get() {
        return provideSiteConfigHolder(this.module);
    }
}
