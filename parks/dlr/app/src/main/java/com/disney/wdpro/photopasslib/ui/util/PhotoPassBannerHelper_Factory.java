package com.disney.wdpro.photopasslib.ui.util;

import android.content.Context;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassBannerHelper_Factory implements tk0.e<PhotoPassBannerHelper> {
    private final j<Context> contextProvider;

    private PhotoPassBannerHelper_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static PhotoPassBannerHelper_Factory create(j<Context> jVar) {
        return new PhotoPassBannerHelper_Factory(jVar);
    }

    public static PhotoPassBannerHelper newInstance(Context context) {
        return new PhotoPassBannerHelper(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassBannerHelper m474get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
