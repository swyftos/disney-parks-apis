package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import android.content.Context;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaNavigatorImpl_Factory implements e<SeatingAreaNavigatorImpl> {
    private final j<Context> contextProvider;
    private final j<NavigatorProvider> navigatorProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;

    private SeatingAreaNavigatorImpl_Factory(j<Context> jVar, j<NavigatorProvider> jVar2, j<ProfileConfiguration> jVar3) {
        this.contextProvider = jVar;
        this.navigatorProvider = jVar2;
        this.profileConfigurationProvider = jVar3;
    }

    public static SeatingAreaNavigatorImpl_Factory create(j<Context> jVar, j<NavigatorProvider> jVar2, j<ProfileConfiguration> jVar3) {
        return new SeatingAreaNavigatorImpl_Factory(jVar, jVar2, jVar3);
    }

    public static SeatingAreaNavigatorImpl newInstance(Context context, NavigatorProvider navigatorProvider, ProfileConfiguration profileConfiguration) {
        return new SeatingAreaNavigatorImpl(context, navigatorProvider, profileConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaNavigatorImpl m176get() {
        return newInstance((Context) this.contextProvider.get(), (NavigatorProvider) this.navigatorProvider.get(), (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
