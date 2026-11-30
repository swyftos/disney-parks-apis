package com.disney.wdpro.ma.detail.ui.detail.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes8.dex */
public final class MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final MADetailDeepLinkModule module;

    private MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory(MADetailDeepLinkModule mADetailDeepLinkModule, j<Context> jVar) {
        this.module = mADetailDeepLinkModule;
        this.contextProvider = jVar;
    }

    public static MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory create(MADetailDeepLinkModule mADetailDeepLinkModule, j<Context> jVar) {
        return new MADetailDeepLinkModule_ProvideDetailDeepLinks$ma_detail_ui_releaseFactory(mADetailDeepLinkModule, jVar);
    }

    public static c0 provideDetailDeepLinks$ma_detail_ui_release(MADetailDeepLinkModule mADetailDeepLinkModule, Context context) {
        return (c0) i.e(mADetailDeepLinkModule.provideDetailDeepLinks$ma_detail_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m83get() {
        return provideDetailDeepLinks$ma_detail_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
