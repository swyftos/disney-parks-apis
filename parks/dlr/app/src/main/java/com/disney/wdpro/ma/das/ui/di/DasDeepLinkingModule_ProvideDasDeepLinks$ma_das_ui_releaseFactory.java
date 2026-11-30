package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final DasDeepLinkingModule module;

    private DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory(DasDeepLinkingModule dasDeepLinkingModule, j<Context> jVar) {
        this.module = dasDeepLinkingModule;
        this.contextProvider = jVar;
    }

    public static DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory create(DasDeepLinkingModule dasDeepLinkingModule, j<Context> jVar) {
        return new DasDeepLinkingModule_ProvideDasDeepLinks$ma_das_ui_releaseFactory(dasDeepLinkingModule, jVar);
    }

    public static a0 provideDasDeepLinks$ma_das_ui_release(DasDeepLinkingModule dasDeepLinkingModule, Context context) {
        return (a0) i.e(dasDeepLinkingModule.provideDasDeepLinks$ma_das_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m170get() {
        return provideDasDeepLinks$ma_das_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
