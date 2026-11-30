package com.disney.wdpro.mmdp.data.utils;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class AssetUrlHelperImpl_Factory implements e<AssetUrlHelperImpl> {
    private final j<Context> contextProvider;

    private AssetUrlHelperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static AssetUrlHelperImpl_Factory create(j<Context> jVar) {
        return new AssetUrlHelperImpl_Factory(jVar);
    }

    public static AssetUrlHelperImpl newInstance(Context context) {
        return new AssetUrlHelperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AssetUrlHelperImpl m130get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
