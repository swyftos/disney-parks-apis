package com.disney.wdpro.mmdp.changetheme.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpChangeDesignModule_ProvideElevationWhenChildUnder$mmdp_lib_releaseFactory implements e<Float> {
    private final j<Context> contextProvider;
    private final MmdpChangeDesignModule module;

    private MmdpChangeDesignModule_ProvideElevationWhenChildUnder$mmdp_lib_releaseFactory(MmdpChangeDesignModule mmdpChangeDesignModule, j<Context> jVar) {
        this.module = mmdpChangeDesignModule;
        this.contextProvider = jVar;
    }

    public static MmdpChangeDesignModule_ProvideElevationWhenChildUnder$mmdp_lib_releaseFactory create(MmdpChangeDesignModule mmdpChangeDesignModule, j<Context> jVar) {
        return new MmdpChangeDesignModule_ProvideElevationWhenChildUnder$mmdp_lib_releaseFactory(mmdpChangeDesignModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Float m28get() {
        return Float.valueOf(this.module.provideElevationWhenChildUnder$mmdp_lib_release((Context) this.contextProvider.get()));
    }
}
