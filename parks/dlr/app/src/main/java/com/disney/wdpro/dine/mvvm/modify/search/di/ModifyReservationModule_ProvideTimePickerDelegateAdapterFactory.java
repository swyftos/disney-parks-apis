package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.TimePickerViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationModule_ProvideTimePickerDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<TimePickerViewBinder, TimePickerViewBinder.Model>> delegateAdapterProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideTimePickerDelegateAdapterFactory(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<TimePickerViewBinder, TimePickerViewBinder.Model>> jVar) {
        this.module = modifyReservationModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ModifyReservationModule_ProvideTimePickerDelegateAdapterFactory create(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<TimePickerViewBinder, TimePickerViewBinder.Model>> jVar) {
        return new ModifyReservationModule_ProvideTimePickerDelegateAdapterFactory(modifyReservationModule, jVar);
    }

    public static c<?, ?> provideTimePickerDelegateAdapter(ModifyReservationModule modifyReservationModule, WiredDelegateAdapter<TimePickerViewBinder, TimePickerViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(modifyReservationModule.provideTimePickerDelegateAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m368get() {
        return provideTimePickerDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
