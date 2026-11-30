package com.disney.wdpro.dinecheckin.common.di;

import com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInHeaderStackActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<BaseCheckInStackActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private DineCheckInHeaderStackActivityModule_Companion_ProvideHeaderActionsFactory(j<BaseCheckInStackActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static DineCheckInHeaderStackActivityModule_Companion_ProvideHeaderActionsFactory create(j<BaseCheckInStackActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new DineCheckInHeaderStackActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(BaseCheckInStackActivity baseCheckInStackActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(DineCheckInHeaderStackActivityModule.INSTANCE.provideHeaderActions(baseCheckInStackActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m27get() {
        return provideHeaderActions((BaseCheckInStackActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
