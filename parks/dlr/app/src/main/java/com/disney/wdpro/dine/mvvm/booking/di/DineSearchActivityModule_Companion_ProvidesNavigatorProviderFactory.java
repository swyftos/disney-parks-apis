package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineSearchActivityModule_Companion_ProvidesNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<DineSearchActivity> activityProvider;

    private DineSearchActivityModule_Companion_ProvidesNavigatorProviderFactory(j<DineSearchActivity> jVar) {
        this.activityProvider = jVar;
    }

    public static DineSearchActivityModule_Companion_ProvidesNavigatorProviderFactory create(j<DineSearchActivity> jVar) {
        return new DineSearchActivityModule_Companion_ProvidesNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider providesNavigatorProvider(DineSearchActivity dineSearchActivity) {
        return (NavigatorProvider) i.e(DineSearchActivityModule.INSTANCE.providesNavigatorProvider(dineSearchActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m192get() {
        return providesNavigatorProvider((DineSearchActivity) this.activityProvider.get());
    }
}
