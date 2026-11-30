package com.disney.wdpro.dinecheckin.walkup.di;

import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<WalkUpListActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private WalkUpListActivityModule_Companion_ProvideHeaderActionsFactory(j<WalkUpListActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WalkUpListActivityModule_Companion_ProvideHeaderActionsFactory create(j<WalkUpListActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new WalkUpListActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(WalkUpListActivity walkUpListActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(WalkUpListActivityModule.INSTANCE.provideHeaderActions(walkUpListActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m177get() {
        return provideHeaderActions((WalkUpListActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
