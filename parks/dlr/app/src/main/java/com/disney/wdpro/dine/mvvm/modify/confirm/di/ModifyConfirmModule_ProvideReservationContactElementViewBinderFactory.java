package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.ReservationContactElementViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvideReservationContactElementViewBinderFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<ReservationContactElementViewBinder, ReservationContactElementViewBinder.Model>> delegateAdapterProvider;
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideReservationContactElementViewBinderFactory(ModifyConfirmModule modifyConfirmModule, j<WiredDelegateAdapter<ReservationContactElementViewBinder, ReservationContactElementViewBinder.Model>> jVar) {
        this.module = modifyConfirmModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ModifyConfirmModule_ProvideReservationContactElementViewBinderFactory create(ModifyConfirmModule modifyConfirmModule, j<WiredDelegateAdapter<ReservationContactElementViewBinder, ReservationContactElementViewBinder.Model>> jVar) {
        return new ModifyConfirmModule_ProvideReservationContactElementViewBinderFactory(modifyConfirmModule, jVar);
    }

    public static c<?, ?> provideReservationContactElementViewBinder(ModifyConfirmModule modifyConfirmModule, WiredDelegateAdapter<ReservationContactElementViewBinder, ReservationContactElementViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(modifyConfirmModule.provideReservationContactElementViewBinder(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m316get() {
        return provideReservationContactElementViewBinder(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
