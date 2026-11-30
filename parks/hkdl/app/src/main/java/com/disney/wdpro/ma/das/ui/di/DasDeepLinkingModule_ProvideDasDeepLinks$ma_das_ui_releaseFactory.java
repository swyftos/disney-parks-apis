package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.x;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory implements e<x> {
    private final j<Context> contextProvider;
    private final DasDeepLinkingModule module;

    private DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory(DasDeepLinkingModule dasDeepLinkingModule, j<Context> jVar) {
        this.module = dasDeepLinkingModule;
        this.contextProvider = jVar;
    }

    public static DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory create(DasDeepLinkingModule dasDeepLinkingModule, j<Context> jVar) {
        return new DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory(dasDeepLinkingModule, jVar);
    }

    public static x provideDasDeepLinks$ma_das_ui_release(DasDeepLinkingModule dasDeepLinkingModule, Context context) {
        return (x) i.e(dasDeepLinkingModule.provideDasDeepLinks$ma_das_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public x m208get() {
        return provideDasDeepLinks$ma_das_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
