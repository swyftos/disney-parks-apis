package com.disney.wdpro.sag.stores.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListFragmentModule_ProvideStoreProximityRangeFactory implements e<Float> {
    private final j<Context> contextProvider;
    private final StoreListFragmentModule module;

    private StoreListFragmentModule_ProvideStoreProximityRangeFactory(StoreListFragmentModule storeListFragmentModule, j<Context> jVar) {
        this.module = storeListFragmentModule;
        this.contextProvider = jVar;
    }

    public static StoreListFragmentModule_ProvideStoreProximityRangeFactory create(StoreListFragmentModule storeListFragmentModule, j<Context> jVar) {
        return new StoreListFragmentModule_ProvideStoreProximityRangeFactory(storeListFragmentModule, jVar);
    }

    public static float provideStoreProximityRange(StoreListFragmentModule storeListFragmentModule, Context context) {
        return storeListFragmentModule.provideStoreProximityRange(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Float m322get() {
        return Float.valueOf(provideStoreProximityRange(this.module, (Context) this.contextProvider.get()));
    }
}
