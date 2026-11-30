package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;

/* JADX INFO: loaded from: classes30.dex */
public final class PicassoUtils_Factory implements jm0.e<PicassoUtils> {
    private final jm0.j<Context> contextProvider;

    private PicassoUtils_Factory(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static PicassoUtils_Factory create(jm0.j<Context> jVar) {
        return new PicassoUtils_Factory(jVar);
    }

    public static PicassoUtils newInstance(Context context) {
        return new PicassoUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PicassoUtils m136get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
