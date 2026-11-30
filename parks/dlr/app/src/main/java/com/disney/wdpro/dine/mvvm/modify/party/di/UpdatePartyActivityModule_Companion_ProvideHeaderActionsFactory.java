package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<UpdatePartyActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private UpdatePartyActivityModule_Companion_ProvideHeaderActionsFactory(j<UpdatePartyActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static UpdatePartyActivityModule_Companion_ProvideHeaderActionsFactory create(j<UpdatePartyActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new UpdatePartyActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(UpdatePartyActivity updatePartyActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(UpdatePartyActivityModule.INSTANCE.provideHeaderActions(updatePartyActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m340get() {
        return provideHeaderActions((UpdatePartyActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
