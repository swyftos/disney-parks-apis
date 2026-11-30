package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.cancel.DasCancelActivity;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final j<DasCancelActivity> activityProvider;
    private final DasCancelActivityModule module;

    private DasCancelActivityModule_ProvideMAHeaderHelperFactory(DasCancelActivityModule dasCancelActivityModule, j<DasCancelActivity> jVar) {
        this.module = dasCancelActivityModule;
        this.activityProvider = jVar;
    }

    public static DasCancelActivityModule_ProvideMAHeaderHelperFactory create(DasCancelActivityModule dasCancelActivityModule, j<DasCancelActivity> jVar) {
        return new DasCancelActivityModule_ProvideMAHeaderHelperFactory(dasCancelActivityModule, jVar);
    }

    public static MAHeaderHelper provideMAHeaderHelper(DasCancelActivityModule dasCancelActivityModule, DasCancelActivity dasCancelActivity) {
        return (MAHeaderHelper) i.e(dasCancelActivityModule.provideMAHeaderHelper(dasCancelActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m207get() {
        return provideMAHeaderHelper(this.module, (DasCancelActivity) this.activityProvider.get());
    }
}
