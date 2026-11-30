package com.disney.wdpro.mmdp.learnmore.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.BulletPointItemDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLearnMoreModule_ProvideBulletPointsItemDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<BulletPointItemDA> bulletPointItemDAProvider;
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideBulletPointsItemDA$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule, j<BulletPointItemDA> jVar) {
        this.module = mmdpLearnMoreModule;
        this.bulletPointItemDAProvider = jVar;
    }

    public static MmdpLearnMoreModule_ProvideBulletPointsItemDA$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule, j<BulletPointItemDA> jVar) {
        return new MmdpLearnMoreModule_ProvideBulletPointsItemDA$mmdp_lib_releaseFactory(mmdpLearnMoreModule, jVar);
    }

    public static c<?, ?> provideBulletPointsItemDA$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule, BulletPointItemDA bulletPointItemDA) {
        return (c) i.e(mmdpLearnMoreModule.provideBulletPointsItemDA$mmdp_lib_release(bulletPointItemDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m212get() {
        return provideBulletPointsItemDA$mmdp_lib_release(this.module, (BulletPointItemDA) this.bulletPointItemDAProvider.get());
    }
}
