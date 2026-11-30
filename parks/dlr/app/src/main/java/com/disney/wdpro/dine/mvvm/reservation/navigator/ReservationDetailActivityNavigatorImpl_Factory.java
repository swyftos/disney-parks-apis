package com.disney.wdpro.dine.mvvm.reservation.navigator;

import android.content.Context;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailActivityNavigatorImpl_Factory implements e<ReservationDetailActivityNavigatorImpl> {
    private final j<Context> contextProvider;
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<NavigatorProvider> navigatorProvider;

    private ReservationDetailActivityNavigatorImpl_Factory(j<Context> jVar, j<NavigatorProvider> jVar2, j<DineConfiguration> jVar3) {
        this.contextProvider = jVar;
        this.navigatorProvider = jVar2;
        this.dineConfigurationProvider = jVar3;
    }

    public static ReservationDetailActivityNavigatorImpl_Factory create(j<Context> jVar, j<NavigatorProvider> jVar2, j<DineConfiguration> jVar3) {
        return new ReservationDetailActivityNavigatorImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ReservationDetailActivityNavigatorImpl newInstance(Context context, NavigatorProvider navigatorProvider, DineConfiguration dineConfiguration) {
        return new ReservationDetailActivityNavigatorImpl(context, navigatorProvider, dineConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailActivityNavigatorImpl m437get() {
        return newInstance((Context) this.contextProvider.get(), (NavigatorProvider) this.navigatorProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get());
    }
}
