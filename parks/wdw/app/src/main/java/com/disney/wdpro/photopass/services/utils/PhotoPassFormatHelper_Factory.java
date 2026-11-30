package com.disney.wdpro.photopass.services.utils;

import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class PhotoPassFormatHelper_Factory implements e<PhotoPassFormatHelper> {
    private final j<PhotoPassServicesConfig> configProvider;

    private PhotoPassFormatHelper_Factory(j<PhotoPassServicesConfig> jVar) {
        this.configProvider = jVar;
    }

    public static PhotoPassFormatHelper_Factory create(j<PhotoPassServicesConfig> jVar) {
        return new PhotoPassFormatHelper_Factory(jVar);
    }

    public static PhotoPassFormatHelper newInstance(PhotoPassServicesConfig photoPassServicesConfig) {
        return new PhotoPassFormatHelper(photoPassServicesConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassFormatHelper m191get() {
        return newInstance((PhotoPassServicesConfig) this.configProvider.get());
    }
}
