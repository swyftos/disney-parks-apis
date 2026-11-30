package com.disney.wdpro.dine.mvvm.booking.confirm;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityNavigator_Factory implements e<BookingConfirmActivityNavigator> {
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<NavigatorProvider> navigatorProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;

    private BookingConfirmActivityNavigator_Factory(j<Context> jVar, j<NavigatorProvider> jVar2, j<ProfileConfiguration> jVar3, j<o> jVar4) {
        this.contextProvider = jVar;
        this.navigatorProvider = jVar2;
        this.profileConfigurationProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static BookingConfirmActivityNavigator_Factory create(j<Context> jVar, j<NavigatorProvider> jVar2, j<ProfileConfiguration> jVar3, j<o> jVar4) {
        return new BookingConfirmActivityNavigator_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static BookingConfirmActivityNavigator newInstance(Context context, NavigatorProvider navigatorProvider, ProfileConfiguration profileConfiguration, o oVar) {
        return new BookingConfirmActivityNavigator(context, navigatorProvider, profileConfiguration, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingConfirmActivityNavigator m99get() {
        return newInstance((Context) this.contextProvider.get(), (NavigatorProvider) this.navigatorProvider.get(), (ProfileConfiguration) this.profileConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
