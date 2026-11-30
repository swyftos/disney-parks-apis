package com.disney.wdpro.photopasslib.authentication;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassOAuthListener_Factory implements e<PhotoPassOAuthListener> {
    private final j<Context> contextProvider;

    private PhotoPassOAuthListener_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static PhotoPassOAuthListener_Factory create(j<Context> jVar) {
        return new PhotoPassOAuthListener_Factory(jVar);
    }

    public static PhotoPassOAuthListener newInstance(Context context) {
        return new PhotoPassOAuthListener(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassOAuthListener m26get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
