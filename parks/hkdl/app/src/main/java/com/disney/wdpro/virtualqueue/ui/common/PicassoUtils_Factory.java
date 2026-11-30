package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class PicassoUtils_Factory implements dl0.e<PicassoUtils> {
    private final dl0.j<Context> contextProvider;

    private PicassoUtils_Factory(dl0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static PicassoUtils_Factory create(dl0.j<Context> jVar) {
        return new PicassoUtils_Factory(jVar);
    }

    public static PicassoUtils newInstance(Context context) {
        return new PicassoUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PicassoUtils m250get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
