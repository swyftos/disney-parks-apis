package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.detail.DasDetailActivity;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasDetailActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final j<DasDetailActivity> activityProvider;
    private final DasDetailActivityModule module;

    private DasDetailActivityModule_ProvideMAHeaderHelperFactory(DasDetailActivityModule dasDetailActivityModule, j<DasDetailActivity> jVar) {
        this.module = dasDetailActivityModule;
        this.activityProvider = jVar;
    }

    public static DasDetailActivityModule_ProvideMAHeaderHelperFactory create(DasDetailActivityModule dasDetailActivityModule, j<DasDetailActivity> jVar) {
        return new DasDetailActivityModule_ProvideMAHeaderHelperFactory(dasDetailActivityModule, jVar);
    }

    public static MAHeaderHelper provideMAHeaderHelper(DasDetailActivityModule dasDetailActivityModule, DasDetailActivity dasDetailActivity) {
        return (MAHeaderHelper) i.e(dasDetailActivityModule.provideMAHeaderHelper(dasDetailActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m210get() {
        return provideMAHeaderHelper(this.module, (DasDetailActivity) this.activityProvider.get());
    }
}
