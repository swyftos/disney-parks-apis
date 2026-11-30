package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes7.dex */
public final class DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final DasDeepLinkingModule module;

    private DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory(DasDeepLinkingModule dasDeepLinkingModule, j<Context> jVar) {
        this.module = dasDeepLinkingModule;
        this.contextProvider = jVar;
    }

    public static DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory create(DasDeepLinkingModule dasDeepLinkingModule, j<Context> jVar) {
        return new DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory(dasDeepLinkingModule, jVar);
    }

    public static c0 provideDasDeepLinks$ma_das_ui_release(DasDeepLinkingModule dasDeepLinkingModule, Context context) {
        return (c0) i.e(dasDeepLinkingModule.provideDasDeepLinks$ma_das_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m170get() {
        return provideDasDeepLinks$ma_das_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
