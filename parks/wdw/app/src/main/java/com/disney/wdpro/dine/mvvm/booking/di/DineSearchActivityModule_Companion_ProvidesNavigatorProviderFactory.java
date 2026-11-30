package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public NavigatorProvider m237get() {
        return providesNavigatorProvider((DineSearchActivity) this.activityProvider.get());
    }
}
