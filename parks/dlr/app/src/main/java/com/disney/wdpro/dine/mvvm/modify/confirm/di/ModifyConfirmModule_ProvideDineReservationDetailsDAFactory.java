package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvideDineReservationDetailsDAFactory implements e<c<?, ?>> {
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideDineReservationDetailsDAFactory(ModifyConfirmModule modifyConfirmModule) {
        this.module = modifyConfirmModule;
    }

    public static ModifyConfirmModule_ProvideDineReservationDetailsDAFactory create(ModifyConfirmModule modifyConfirmModule) {
        return new ModifyConfirmModule_ProvideDineReservationDetailsDAFactory(modifyConfirmModule);
    }

    public static c<?, ?> provideDineReservationDetailsDA(ModifyConfirmModule modifyConfirmModule) {
        return (c) i.e(modifyConfirmModule.provideDineReservationDetailsDA());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m312get() {
        return provideDineReservationDetailsDA(this.module);
    }
}
