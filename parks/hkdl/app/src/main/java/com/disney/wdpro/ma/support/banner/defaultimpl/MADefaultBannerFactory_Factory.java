package com.disney.wdpro.ma.support.banner.defaultimpl;

import androidx.fragment.app.r;
import androidx.lifecycle.u;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class MADefaultBannerFactory_Factory implements e<MADefaultBannerFactory> {
    private final j<r> activityProvider;
    private final j<u> lifecycleProvider;

    private MADefaultBannerFactory_Factory(j<r> jVar, j<u> jVar2) {
        this.activityProvider = jVar;
        this.lifecycleProvider = jVar2;
    }

    public static MADefaultBannerFactory_Factory create(j<r> jVar, j<u> jVar2) {
        return new MADefaultBannerFactory_Factory(jVar, jVar2);
    }

    public static MADefaultBannerFactory newInstance(r rVar, u uVar) {
        return new MADefaultBannerFactory(rVar, uVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultBannerFactory m8get() {
        return newInstance((r) this.activityProvider.get(), (u) this.lifecycleProvider.get());
    }
}
