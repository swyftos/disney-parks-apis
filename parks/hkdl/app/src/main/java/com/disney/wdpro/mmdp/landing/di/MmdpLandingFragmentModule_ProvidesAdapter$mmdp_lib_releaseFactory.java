package com.disney.wdpro.mmdp.landing.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import dl0.e;
import dl0.i;
import dl0.j;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLandingFragmentModule_ProvidesAdapter$mmdp_lib_releaseFactory implements e<com.disney.wdpro.commons.adapter.e<g>> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvidesAdapter$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = mmdpLandingFragmentModule;
        this.mapProvider = jVar;
    }

    public static MmdpLandingFragmentModule_ProvidesAdapter$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new MmdpLandingFragmentModule_ProvidesAdapter$mmdp_lib_releaseFactory(mmdpLandingFragmentModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.e<g> providesAdapter$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule, Map<Integer, c<?, ?>> map) {
        return (com.disney.wdpro.commons.adapter.e) i.e(mmdpLandingFragmentModule.providesAdapter$mmdp_lib_release(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.e<g> m203get() {
        return providesAdapter$mmdp_lib_release(this.module, (Map) this.mapProvider.get());
    }
}
