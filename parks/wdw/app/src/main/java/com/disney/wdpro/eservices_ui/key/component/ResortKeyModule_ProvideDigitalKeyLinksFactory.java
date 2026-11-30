package com.disney.wdpro.eservices_ui.key.component;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortKeyModule_ProvideDigitalKeyLinksFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final ResortKeyModule module;

    private ResortKeyModule_ProvideDigitalKeyLinksFactory(ResortKeyModule resortKeyModule, j<Context> jVar) {
        this.module = resortKeyModule;
        this.contextProvider = jVar;
    }

    public static ResortKeyModule_ProvideDigitalKeyLinksFactory create(ResortKeyModule resortKeyModule, j<Context> jVar) {
        return new ResortKeyModule_ProvideDigitalKeyLinksFactory(resortKeyModule, jVar);
    }

    public static c0 provideDigitalKeyLinks(ResortKeyModule resortKeyModule, Context context) {
        return (c0) i.e(resortKeyModule.provideDigitalKeyLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m59get() {
        return provideDigitalKeyLinks(this.module, (Context) this.contextProvider.get());
    }
}
