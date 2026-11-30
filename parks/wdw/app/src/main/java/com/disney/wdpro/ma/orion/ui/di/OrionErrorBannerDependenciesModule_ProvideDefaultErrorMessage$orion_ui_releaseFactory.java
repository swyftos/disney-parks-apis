package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessage;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionErrorBannerDependenciesModule_ProvideDefaultErrorMessage$orion_ui_releaseFactory implements jm0.e<OrionErrorMessage> {
    private final jm0.j<Context> contextProvider;
    private final OrionErrorBannerDependenciesModule module;

    private OrionErrorBannerDependenciesModule_ProvideDefaultErrorMessage$orion_ui_releaseFactory(OrionErrorBannerDependenciesModule orionErrorBannerDependenciesModule, jm0.j<Context> jVar) {
        this.module = orionErrorBannerDependenciesModule;
        this.contextProvider = jVar;
    }

    public static OrionErrorBannerDependenciesModule_ProvideDefaultErrorMessage$orion_ui_releaseFactory create(OrionErrorBannerDependenciesModule orionErrorBannerDependenciesModule, jm0.j<Context> jVar) {
        return new OrionErrorBannerDependenciesModule_ProvideDefaultErrorMessage$orion_ui_releaseFactory(orionErrorBannerDependenciesModule, jVar);
    }

    public static OrionErrorMessage provideDefaultErrorMessage$orion_ui_release(OrionErrorBannerDependenciesModule orionErrorBannerDependenciesModule, Context context) {
        return (OrionErrorMessage) jm0.i.e(orionErrorBannerDependenciesModule.provideDefaultErrorMessage$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionErrorMessage m202get() {
        return provideDefaultErrorMessage$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
