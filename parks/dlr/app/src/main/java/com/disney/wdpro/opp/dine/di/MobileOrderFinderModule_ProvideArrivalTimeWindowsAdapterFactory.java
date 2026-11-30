package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter.MobileOrderDiningArrivalTimeWindowDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderFinderModule_ProvideArrivalTimeWindowsAdapterFactory implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<MobileOrderDiningArrivalTimeWindowDelegateAdapter> diningArrivalTimeWindowDelegateAdapterProvider;
    private final MobileOrderFinderModule module;

    private MobileOrderFinderModule_ProvideArrivalTimeWindowsAdapterFactory(MobileOrderFinderModule mobileOrderFinderModule, tk0.j<MobileOrderDiningArrivalTimeWindowDelegateAdapter> jVar) {
        this.module = mobileOrderFinderModule;
        this.diningArrivalTimeWindowDelegateAdapterProvider = jVar;
    }

    public static MobileOrderFinderModule_ProvideArrivalTimeWindowsAdapterFactory create(MobileOrderFinderModule mobileOrderFinderModule, tk0.j<MobileOrderDiningArrivalTimeWindowDelegateAdapter> jVar) {
        return new MobileOrderFinderModule_ProvideArrivalTimeWindowsAdapterFactory(mobileOrderFinderModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideArrivalTimeWindowsAdapter(MobileOrderFinderModule mobileOrderFinderModule, MobileOrderDiningArrivalTimeWindowDelegateAdapter mobileOrderDiningArrivalTimeWindowDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(mobileOrderFinderModule.provideArrivalTimeWindowsAdapter(mobileOrderDiningArrivalTimeWindowDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m1248get() {
        return provideArrivalTimeWindowsAdapter(this.module, (MobileOrderDiningArrivalTimeWindowDelegateAdapter) this.diningArrivalTimeWindowDelegateAdapterProvider.get());
    }
}
