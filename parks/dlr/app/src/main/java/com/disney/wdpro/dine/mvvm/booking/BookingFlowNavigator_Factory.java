package com.disney.wdpro.dine.mvvm.booking;

import android.content.Context;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingFlowNavigator_Factory implements tk0.e<BookingFlowNavigator> {
    private final j<ConfirmSessionProvider> confirmSessionProvider;
    private final j<Context> contextProvider;
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<NavigatorProvider> navigatorProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;

    private BookingFlowNavigator_Factory(j<Context> jVar, j<NavigatorProvider> jVar2, j<ConfirmSessionProvider> jVar3, j<DineConfiguration> jVar4, j<ProfileConfiguration> jVar5) {
        this.contextProvider = jVar;
        this.navigatorProvider = jVar2;
        this.confirmSessionProvider = jVar3;
        this.dineConfigurationProvider = jVar4;
        this.profileConfigurationProvider = jVar5;
    }

    public static BookingFlowNavigator_Factory create(j<Context> jVar, j<NavigatorProvider> jVar2, j<ConfirmSessionProvider> jVar3, j<DineConfiguration> jVar4, j<ProfileConfiguration> jVar5) {
        return new BookingFlowNavigator_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static BookingFlowNavigator newInstance(Context context, NavigatorProvider navigatorProvider, ConfirmSessionProvider confirmSessionProvider, DineConfiguration dineConfiguration, ProfileConfiguration profileConfiguration) {
        return new BookingFlowNavigator(context, navigatorProvider, confirmSessionProvider, dineConfiguration, profileConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingFlowNavigator m93get() {
        return newInstance((Context) this.contextProvider.get(), (NavigatorProvider) this.navigatorProvider.get(), (ConfirmSessionProvider) this.confirmSessionProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get(), (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
