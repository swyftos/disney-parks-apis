package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyActivity;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class UpdatePartyActivityModule_Companion_ProvideNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<UpdatePartyActivity> activityProvider;

    private UpdatePartyActivityModule_Companion_ProvideNavigatorProviderFactory(j<UpdatePartyActivity> jVar) {
        this.activityProvider = jVar;
    }

    public static UpdatePartyActivityModule_Companion_ProvideNavigatorProviderFactory create(j<UpdatePartyActivity> jVar) {
        return new UpdatePartyActivityModule_Companion_ProvideNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider provideNavigatorProvider(UpdatePartyActivity updatePartyActivity) {
        return (NavigatorProvider) i.e(UpdatePartyActivityModule.INSTANCE.provideNavigatorProvider(updatePartyActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m408get() {
        return provideNavigatorProvider((UpdatePartyActivity) this.activityProvider.get());
    }
}
