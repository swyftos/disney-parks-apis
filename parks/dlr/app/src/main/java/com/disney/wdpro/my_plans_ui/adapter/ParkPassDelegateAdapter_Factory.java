package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ParkPassDelegateAdapter_Factory implements tk0.e<ParkPassDelegateAdapter> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration> parkPassConfigProvider;

    private ParkPassDelegateAdapter_Factory(tk0.j<Context> jVar, tk0.j<ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration> jVar2) {
        this.contextProvider = jVar;
        this.parkPassConfigProvider = jVar2;
    }

    public static ParkPassDelegateAdapter_Factory create(tk0.j<Context> jVar, tk0.j<ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration> jVar2) {
        return new ParkPassDelegateAdapter_Factory(jVar, jVar2);
    }

    public static ParkPassDelegateAdapter newInstance(Context context, ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration parkPassDelegateAdapterConfiguration) {
        return new ParkPassDelegateAdapter(context, parkPassDelegateAdapterConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkPassDelegateAdapter m200get() {
        return newInstance((Context) this.contextProvider.get(), (ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration) this.parkPassConfigProvider.get());
    }
}
