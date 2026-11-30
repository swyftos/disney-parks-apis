package com.disney.wdpro.eservices_ui.resort.config;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideResortUILinksFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideResortUILinksFactory(ResortDetailModule resortDetailModule, j<Context> jVar) {
        this.module = resortDetailModule;
        this.contextProvider = jVar;
    }

    public static ResortDetailModule_ProvideResortUILinksFactory create(ResortDetailModule resortDetailModule, j<Context> jVar) {
        return new ResortDetailModule_ProvideResortUILinksFactory(resortDetailModule, jVar);
    }

    public static c0 provideResortUILinks(ResortDetailModule resortDetailModule, Context context) {
        return (c0) i.e(resortDetailModule.provideResortUILinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m306get() {
        return provideResortUILinks(this.module, (Context) this.contextProvider.get());
    }
}
