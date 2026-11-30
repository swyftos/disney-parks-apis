package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.scalp.SiteConfigHolder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideSiteConfigHolderFactory implements Factory<SiteConfigHolder> {
    private final DIModule module;

    private DIModule_ProvideSiteConfigHolderFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SiteConfigHolder m372get() {
        return provideSiteConfigHolder(this.module);
    }

    public static DIModule_ProvideSiteConfigHolderFactory create(DIModule module) {
        return new DIModule_ProvideSiteConfigHolderFactory(module);
    }

    public static SiteConfigHolder provideSiteConfigHolder(DIModule instance) {
        return (SiteConfigHolder) Preconditions.checkNotNullFromProvides(instance.provideSiteConfigHolder());
    }
}
