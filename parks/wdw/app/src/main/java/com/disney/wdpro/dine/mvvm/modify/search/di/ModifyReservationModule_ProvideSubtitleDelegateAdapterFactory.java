package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.SubtitleViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationModule_ProvideSubtitleDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<SubtitleViewBinder, SubtitleViewBinder.Model>> delegateAdapterProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideSubtitleDelegateAdapterFactory(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<SubtitleViewBinder, SubtitleViewBinder.Model>> jVar) {
        this.module = modifyReservationModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ModifyReservationModule_ProvideSubtitleDelegateAdapterFactory create(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<SubtitleViewBinder, SubtitleViewBinder.Model>> jVar) {
        return new ModifyReservationModule_ProvideSubtitleDelegateAdapterFactory(modifyReservationModule, jVar);
    }

    public static c<?, ?> provideSubtitleDelegateAdapter(ModifyReservationModule modifyReservationModule, WiredDelegateAdapter<SubtitleViewBinder, SubtitleViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(modifyReservationModule.provideSubtitleDelegateAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m434get() {
        return provideSubtitleDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
