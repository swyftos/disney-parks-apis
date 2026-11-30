package com.disney.wdpro.photopasslib.linking;

import android.content.Context;
import com.disney.wdpro.photopasslib.business.PhotoPassLinkManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotopassAccountValidator_Factory implements e<PhotopassAccountValidator> {
    private final j<Context> contextProvider;
    private final j<PhotoPassLinkManager> linkManagerProvider;

    private PhotopassAccountValidator_Factory(j<PhotoPassLinkManager> jVar, j<Context> jVar2) {
        this.linkManagerProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static PhotopassAccountValidator_Factory create(j<PhotoPassLinkManager> jVar, j<Context> jVar2) {
        return new PhotopassAccountValidator_Factory(jVar, jVar2);
    }

    public static PhotopassAccountValidator newInstance(PhotoPassLinkManager photoPassLinkManager, Context context) {
        return new PhotopassAccountValidator(photoPassLinkManager, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotopassAccountValidator m402get() {
        return newInstance((PhotoPassLinkManager) this.linkManagerProvider.get(), (Context) this.contextProvider.get());
    }
}
