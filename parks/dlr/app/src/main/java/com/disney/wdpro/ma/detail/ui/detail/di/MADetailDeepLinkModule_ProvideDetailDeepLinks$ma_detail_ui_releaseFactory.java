package com.disney.wdpro.ma.detail.ui.detail.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final MADetailDeepLinkModule module;

    private MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory(MADetailDeepLinkModule mADetailDeepLinkModule, j<Context> jVar) {
        this.module = mADetailDeepLinkModule;
        this.contextProvider = jVar;
    }

    public static MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory create(MADetailDeepLinkModule mADetailDeepLinkModule, j<Context> jVar) {
        return new MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory(mADetailDeepLinkModule, jVar);
    }

    public static a0 provideDetailDeepLinks$ma_detail_ui_release(MADetailDeepLinkModule mADetailDeepLinkModule, Context context) {
        return (a0) i.e(mADetailDeepLinkModule.provideDetailDeepLinks$ma_detail_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m83get() {
        return provideDetailDeepLinks$ma_detail_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
