package com.disney.wdpro.ma.detail.ui.detail.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.x;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory implements e<x> {
    private final j<Context> contextProvider;
    private final MADetailDeepLinkModule module;

    private MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory(MADetailDeepLinkModule mADetailDeepLinkModule, j<Context> jVar) {
        this.module = mADetailDeepLinkModule;
        this.contextProvider = jVar;
    }

    public static MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory create(MADetailDeepLinkModule mADetailDeepLinkModule, j<Context> jVar) {
        return new MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory(mADetailDeepLinkModule, jVar);
    }

    public static x provideDetailDeepLinks$ma_detail_ui_release(MADetailDeepLinkModule mADetailDeepLinkModule, Context context) {
        return (x) i.e(mADetailDeepLinkModule.provideDetailDeepLinks$ma_detail_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public x m83get() {
        return provideDetailDeepLinks$ma_detail_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
