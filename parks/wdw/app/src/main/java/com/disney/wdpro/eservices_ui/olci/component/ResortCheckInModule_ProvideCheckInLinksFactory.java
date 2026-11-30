package com.disney.wdpro.eservices_ui.olci.component;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvideCheckInLinksFactory implements e<c0> {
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

    public static c0 provideCheckInLinks(ResortCheckInModule resortCheckInModule, Context context, ResortConfiguration resortConfiguration) {
        return (c0) i.e(resortCheckInModule.provideCheckInLinks(context, resortConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m4get() {
        return provideCheckInLinks(this.module, (Context) this.contextProvider.get(), (ResortConfiguration) this.resortConfigurationProvider.get());
    }
}
