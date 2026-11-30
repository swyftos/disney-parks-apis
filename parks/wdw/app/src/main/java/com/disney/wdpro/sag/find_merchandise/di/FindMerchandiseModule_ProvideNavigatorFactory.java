package com.disney.wdpro.sag.find_merchandise.di;

import com.disney.wdpro.aligator.c;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes27.dex */
public final class FindMerchandiseModule_ProvideNavigatorFactory implements e<c> {
    private final FindMerchandiseModule module;

    private FindMerchandiseModule_ProvideNavigatorFactory(FindMerchandiseModule findMerchandiseModule) {
        this.module = findMerchandiseModule;
    }

    public static FindMerchandiseModule_ProvideNavigatorFactory create(FindMerchandiseModule findMerchandiseModule) {
        return new FindMerchandiseModule_ProvideNavigatorFactory(findMerchandiseModule);
    }

    public static c provideNavigator(FindMerchandiseModule findMerchandiseModule) {
        return (c) i.e(findMerchandiseModule.provideNavigator());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c m142get() {
        return provideNavigator(this.module);
    }
}
