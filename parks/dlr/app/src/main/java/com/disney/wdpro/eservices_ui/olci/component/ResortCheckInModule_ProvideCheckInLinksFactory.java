package com.disney.wdpro.eservices_ui.olci.component;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideCheckInLinksFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final ResortCheckInModule module;
    private final j<ResortConfiguration> resortConfigurationProvider;

    private ResortCheckInModule_ProvideCheckInLinksFactory(ResortCheckInModule resortCheckInModule, j<Context> jVar, j<ResortConfiguration> jVar2) {
        this.module = resortCheckInModule;
        this.contextProvider = jVar;
        this.resortConfigurationProvider = jVar2;
    }

    public static ResortCheckInModule_ProvideCheckInLinksFactory create(ResortCheckInModule resortCheckInModule, j<Context> jVar, j<ResortConfiguration> jVar2) {
        return new ResortCheckInModule_ProvideCheckInLinksFactory(resortCheckInModule, jVar, jVar2);
    }

    public static a0 provideCheckInLinks(ResortCheckInModule resortCheckInModule, Context context, ResortConfiguration resortConfiguration) {
        return (a0) i.e(resortCheckInModule.provideCheckInLinks(context, resortConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m102get() {
        return provideCheckInLinks(this.module, (Context) this.contextProvider.get(), (ResortConfiguration) this.resortConfigurationProvider.get());
    }
}
