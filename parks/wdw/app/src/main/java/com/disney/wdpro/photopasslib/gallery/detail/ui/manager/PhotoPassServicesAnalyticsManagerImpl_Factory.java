package com.disney.wdpro.photopasslib.gallery.detail.ui.manager;

import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassServicesAnalyticsManagerImpl_Factory implements e<PhotoPassServicesAnalyticsManagerImpl> {
    private final j<x> httpApiClientProvider;

    private PhotoPassServicesAnalyticsManagerImpl_Factory(j<x> jVar) {
        this.httpApiClientProvider = jVar;
    }

    public static PhotoPassServicesAnalyticsManagerImpl_Factory create(j<x> jVar) {
        return new PhotoPassServicesAnalyticsManagerImpl_Factory(jVar);
    }

    public static PhotoPassServicesAnalyticsManagerImpl newInstance(x xVar) {
        return new PhotoPassServicesAnalyticsManagerImpl(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassServicesAnalyticsManagerImpl m306get() {
        return newInstance((x) this.httpApiClientProvider.get());
    }
}
