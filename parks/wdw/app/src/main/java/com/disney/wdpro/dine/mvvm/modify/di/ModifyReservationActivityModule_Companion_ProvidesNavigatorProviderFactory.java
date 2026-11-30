package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationFlowActivity;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationActivityModule_Companion_ProvidesNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<ModifyReservationFlowActivity> activityProvider;

    private ModifyReservationActivityModule_Companion_ProvidesNavigatorProviderFactory(j<ModifyReservationFlowActivity> jVar) {
        this.activityProvider = jVar;
    }

    public static ModifyReservationActivityModule_Companion_ProvidesNavigatorProviderFactory create(j<ModifyReservationFlowActivity> jVar) {
        return new ModifyReservationActivityModule_Companion_ProvidesNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider providesNavigatorProvider(ModifyReservationFlowActivity modifyReservationFlowActivity) {
        return (NavigatorProvider) i.e(ModifyReservationActivityModule.INSTANCE.providesNavigatorProvider(modifyReservationFlowActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m386get() {
        return providesNavigatorProvider((ModifyReservationFlowActivity) this.activityProvider.get());
    }
}
