package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public final class ParkPassDelegateAdapter_Factory implements jm0.e<ParkPassDelegateAdapter> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration> parkPassConfigProvider;

    private ParkPassDelegateAdapter_Factory(jm0.j<Context> jVar, jm0.j<ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration> jVar2) {
        this.contextProvider = jVar;
        this.parkPassConfigProvider = jVar2;
    }

    public static ParkPassDelegateAdapter_Factory create(jm0.j<Context> jVar, jm0.j<ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration> jVar2) {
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
