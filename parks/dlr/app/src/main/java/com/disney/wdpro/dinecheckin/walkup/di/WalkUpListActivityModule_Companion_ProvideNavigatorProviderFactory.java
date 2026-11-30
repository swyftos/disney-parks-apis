package com.disney.wdpro.dinecheckin.walkup.di;

import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListActivityModule_Companion_ProvideNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<WalkUpListActivity> navigatorProvider;

    private WalkUpListActivityModule_Companion_ProvideNavigatorProviderFactory(j<WalkUpListActivity> jVar) {
        this.navigatorProvider = jVar;
    }

    public static WalkUpListActivityModule_Companion_ProvideNavigatorProviderFactory create(j<WalkUpListActivity> jVar) {
        return new WalkUpListActivityModule_Companion_ProvideNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider provideNavigatorProvider(WalkUpListActivity walkUpListActivity) {
        return (NavigatorProvider) i.e(WalkUpListActivityModule.INSTANCE.provideNavigatorProvider(walkUpListActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m178get() {
        return provideNavigatorProvider((WalkUpListActivity) this.navigatorProvider.get());
    }
}
