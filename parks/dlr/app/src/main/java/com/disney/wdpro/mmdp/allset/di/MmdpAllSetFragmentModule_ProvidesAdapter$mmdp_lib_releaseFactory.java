package com.disney.wdpro.mmdp.allset.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.allset.adapter.AllSetAdapter;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAllSetFragmentModule_ProvidesAdapter$mmdp_lib_releaseFactory implements e<AllSetAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final MmdpAllSetFragmentModule module;

    private MmdpAllSetFragmentModule_ProvidesAdapter$mmdp_lib_releaseFactory(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = mmdpAllSetFragmentModule;
        this.mapProvider = jVar;
    }

    public static MmdpAllSetFragmentModule_ProvidesAdapter$mmdp_lib_releaseFactory create(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new MmdpAllSetFragmentModule_ProvidesAdapter$mmdp_lib_releaseFactory(mmdpAllSetFragmentModule, jVar);
    }

    public static AllSetAdapter providesAdapter$mmdp_lib_release(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, Map<Integer, c<?, ?>> map) {
        return (AllSetAdapter) i.e(mmdpAllSetFragmentModule.providesAdapter$mmdp_lib_release(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AllSetAdapter m10get() {
        return providesAdapter$mmdp_lib_release(this.module, (Map) this.mapProvider.get());
    }
}
