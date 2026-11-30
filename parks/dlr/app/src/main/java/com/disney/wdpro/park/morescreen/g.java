package com.disney.wdpro.park.morescreen;

import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g implements tk0.e<f> {
    private final j<PhotoPassDashboardManager> photoPassDashboardManagerProvider;

    private g(j<PhotoPassDashboardManager> jVar) {
        this.photoPassDashboardManagerProvider = jVar;
    }

    public static g a(j<PhotoPassDashboardManager> jVar) {
        return new g(jVar);
    }

    public static f c(PhotoPassDashboardManager photoPassDashboardManager) {
        return new f(photoPassDashboardManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((PhotoPassDashboardManager) this.photoPassDashboardManagerProvider.get());
    }
}
