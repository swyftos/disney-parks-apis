package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import com.disney.wdpro.ma.das.ui.errors.DasErrorMessage;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasErrorBannerDependenciesModule_ProvideDefaultErrorMessage$ma_das_ui_releaseFactory implements e<DasErrorMessage> {
    private final j<Context> contextProvider;
    private final DasErrorBannerDependenciesModule module;

    private DasErrorBannerDependenciesModule_ProvideDefaultErrorMessage$ma_das_ui_releaseFactory(DasErrorBannerDependenciesModule dasErrorBannerDependenciesModule, j<Context> jVar) {
        this.module = dasErrorBannerDependenciesModule;
        this.contextProvider = jVar;
    }

    public static DasErrorBannerDependenciesModule_ProvideDefaultErrorMessage$ma_das_ui_releaseFactory create(DasErrorBannerDependenciesModule dasErrorBannerDependenciesModule, j<Context> jVar) {
        return new DasErrorBannerDependenciesModule_ProvideDefaultErrorMessage$ma_das_ui_releaseFactory(dasErrorBannerDependenciesModule, jVar);
    }

    public static DasErrorMessage provideDefaultErrorMessage$ma_das_ui_release(DasErrorBannerDependenciesModule dasErrorBannerDependenciesModule, Context context) {
        return (DasErrorMessage) i.e(dasErrorBannerDependenciesModule.provideDefaultErrorMessage$ma_das_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasErrorMessage m212get() {
        return provideDefaultErrorMessage$ma_das_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
