package com.disney.wdpro.mmdp.allset.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.BulletPointItemDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAllSetFragmentModule_ProvideBulletPointsItemDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<BulletPointItemDA> bulletPointItemDAProvider;
    private final MmdpAllSetFragmentModule module;

    private MmdpAllSetFragmentModule_ProvideBulletPointsItemDA$mmdp_lib_releaseFactory(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<BulletPointItemDA> jVar) {
        this.module = mmdpAllSetFragmentModule;
        this.bulletPointItemDAProvider = jVar;
    }

    public static MmdpAllSetFragmentModule_ProvideBulletPointsItemDA$mmdp_lib_releaseFactory create(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<BulletPointItemDA> jVar) {
        return new MmdpAllSetFragmentModule_ProvideBulletPointsItemDA$mmdp_lib_releaseFactory(mmdpAllSetFragmentModule, jVar);
    }

    public static c<?, ?> provideBulletPointsItemDA$mmdp_lib_release(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, BulletPointItemDA bulletPointItemDA) {
        return (c) i.e(mmdpAllSetFragmentModule.provideBulletPointsItemDA$mmdp_lib_release(bulletPointItemDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m8get() {
        return provideBulletPointsItemDA$mmdp_lib_release(this.module, (BulletPointItemDA) this.bulletPointItemDAProvider.get());
    }
}
