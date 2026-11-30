package com.disney.wdpro.eservices_ui.resort.self_encode.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class SelfEncodeModule_ProvideSelfEncodeLinkFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final SelfEncodeModule module;
    private final j<ResortConfiguration> resortConfigurationProvider;

    private SelfEncodeModule_ProvideSelfEncodeLinkFactory(SelfEncodeModule selfEncodeModule, j<Context> jVar, j<ResortConfiguration> jVar2) {
        this.module = selfEncodeModule;
        this.contextProvider = jVar;
        this.resortConfigurationProvider = jVar2;
    }

    public static SelfEncodeModule_ProvideSelfEncodeLinkFactory create(SelfEncodeModule selfEncodeModule, j<Context> jVar, j<ResortConfiguration> jVar2) {
        return new SelfEncodeModule_ProvideSelfEncodeLinkFactory(selfEncodeModule, jVar, jVar2);
    }

    public static c0 provideSelfEncodeLink(SelfEncodeModule selfEncodeModule, Context context, ResortConfiguration resortConfiguration) {
        return (c0) i.e(selfEncodeModule.provideSelfEncodeLink(context, resortConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m356get() {
        return provideSelfEncodeLink(this.module, (Context) this.contextProvider.get(), (ResortConfiguration) this.resortConfigurationProvider.get());
    }
}
