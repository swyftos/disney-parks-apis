package com.disney.wdpro.sag.store_list_uplift.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftModule_ProvideStoreProximityRangeFactory implements e<Float> {
    private final j<Context> contextProvider;
    private final StoreListUpliftModule module;

    private StoreListUpliftModule_ProvideStoreProximityRangeFactory(StoreListUpliftModule storeListUpliftModule, j<Context> jVar) {
        this.module = storeListUpliftModule;
        this.contextProvider = jVar;
    }

    public static StoreListUpliftModule_ProvideStoreProximityRangeFactory create(StoreListUpliftModule storeListUpliftModule, j<Context> jVar) {
        return new StoreListUpliftModule_ProvideStoreProximityRangeFactory(storeListUpliftModule, jVar);
    }

    public static float provideStoreProximityRange(StoreListUpliftModule storeListUpliftModule, Context context) {
        return storeListUpliftModule.provideStoreProximityRange(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Float m299get() {
        return Float.valueOf(provideStoreProximityRange(this.module, (Context) this.contextProvider.get()));
    }
}
