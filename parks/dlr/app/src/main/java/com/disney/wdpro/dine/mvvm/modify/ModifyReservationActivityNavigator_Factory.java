package com.disney.wdpro.dine.mvvm.modify;

import android.content.Context;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityNavigator_Factory implements e<ModifyReservationActivityNavigator> {
    private final j<Context> contextProvider;
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<NavigatorProvider> navigatorProvider;

    private ModifyReservationActivityNavigator_Factory(j<Context> jVar, j<NavigatorProvider> jVar2, j<DineConfiguration> jVar3) {
        this.contextProvider = jVar;
        this.navigatorProvider = jVar2;
        this.dineConfigurationProvider = jVar3;
    }

    public static ModifyReservationActivityNavigator_Factory create(j<Context> jVar, j<NavigatorProvider> jVar2, j<DineConfiguration> jVar3) {
        return new ModifyReservationActivityNavigator_Factory(jVar, jVar2, jVar3);
    }

    public static ModifyReservationActivityNavigator newInstance(Context context, NavigatorProvider navigatorProvider, DineConfiguration dineConfiguration) {
        return new ModifyReservationActivityNavigator(context, navigatorProvider, dineConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyReservationActivityNavigator m287get() {
        return newInstance((Context) this.contextProvider.get(), (NavigatorProvider) this.navigatorProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get());
    }
}
