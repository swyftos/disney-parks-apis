package com.disney.wdpro.dinecheckin.precheckin.common.di;

import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreCheckInActivityModule_Companion_ProvideNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<DinePreCheckInActivity> activityProvider;

    private PreCheckInActivityModule_Companion_ProvideNavigatorProviderFactory(j<DinePreCheckInActivity> jVar) {
        this.activityProvider = jVar;
    }

    public static PreCheckInActivityModule_Companion_ProvideNavigatorProviderFactory create(j<DinePreCheckInActivity> jVar) {
        return new PreCheckInActivityModule_Companion_ProvideNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider provideNavigatorProvider(DinePreCheckInActivity dinePreCheckInActivity) {
        return (NavigatorProvider) i.e(PreCheckInActivityModule.INSTANCE.provideNavigatorProvider(dinePreCheckInActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m154get() {
        return provideNavigatorProvider((DinePreCheckInActivity) this.activityProvider.get());
    }
}
