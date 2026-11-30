package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class PicassoUtils_Factory implements tk0.e<PicassoUtils> {
    private final tk0.j<Context> contextProvider;

    private PicassoUtils_Factory(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static PicassoUtils_Factory create(tk0.j<Context> jVar) {
        return new PicassoUtils_Factory(jVar);
    }

    public static PicassoUtils newInstance(Context context) {
        return new PicassoUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PicassoUtils m233get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
