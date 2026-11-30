package com.disney.wdpro.eservices_ui.key.component;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvideDigitalKeyLinksFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final ResortKeyModule module;

    private ResortKeyModule_ProvideDigitalKeyLinksFactory(ResortKeyModule resortKeyModule, j<Context> jVar) {
        this.module = resortKeyModule;
        this.contextProvider = jVar;
    }

    public static ResortKeyModule_ProvideDigitalKeyLinksFactory create(ResortKeyModule resortKeyModule, j<Context> jVar) {
        return new ResortKeyModule_ProvideDigitalKeyLinksFactory(resortKeyModule, jVar);
    }

    public static a0 provideDigitalKeyLinks(ResortKeyModule resortKeyModule, Context context) {
        return (a0) i.e(resortKeyModule.provideDigitalKeyLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m55get() {
        return provideDigitalKeyLinks(this.module, (Context) this.contextProvider.get());
    }
}
