package com.disney.wdpro.dinecheckin.checkin.di;

import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInActivityModule_Companion_ProvideNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<CheckInActivity> navigatorProvider;

    private CheckInActivityModule_Companion_ProvideNavigatorProviderFactory(j<CheckInActivity> jVar) {
        this.navigatorProvider = jVar;
    }

    public static CheckInActivityModule_Companion_ProvideNavigatorProviderFactory create(j<CheckInActivity> jVar) {
        return new CheckInActivityModule_Companion_ProvideNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider provideNavigatorProvider(CheckInActivity checkInActivity) {
        return (NavigatorProvider) i.e(CheckInActivityModule.INSTANCE.provideNavigatorProvider(checkInActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m15get() {
        return provideNavigatorProvider((CheckInActivity) this.navigatorProvider.get());
    }
}
