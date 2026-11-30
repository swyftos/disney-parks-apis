package com.disney.wdpro.dine.mvvm.modify.confirm;

import android.content.Context;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmNavigatorImpl_Factory implements tk0.e<ModifyConfirmNavigatorImpl> {
    private final j<Context> contextProvider;
    private final j<NavigatorProvider> navigatorProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;

    private ModifyConfirmNavigatorImpl_Factory(j<Context> jVar, j<NavigatorProvider> jVar2, j<ProfileConfiguration> jVar3) {
        this.contextProvider = jVar;
        this.navigatorProvider = jVar2;
        this.profileConfigurationProvider = jVar3;
    }

    public static ModifyConfirmNavigatorImpl_Factory create(j<Context> jVar, j<NavigatorProvider> jVar2, j<ProfileConfiguration> jVar3) {
        return new ModifyConfirmNavigatorImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ModifyConfirmNavigatorImpl newInstance(Context context, NavigatorProvider navigatorProvider, ProfileConfiguration profileConfiguration) {
        return new ModifyConfirmNavigatorImpl(context, navigatorProvider, profileConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyConfirmNavigatorImpl m299get() {
        return newInstance((Context) this.contextProvider.get(), (NavigatorProvider) this.navigatorProvider.get(), (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
