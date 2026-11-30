package com.disney.wdpro.photopasslib.gallery.detail.ui.manager;

import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassServicesAnalyticsManagerImpl_Factory implements e<PhotoPassServicesAnalyticsManagerImpl> {
    private final j<y> httpApiClientProvider;

    private PhotoPassServicesAnalyticsManagerImpl_Factory(j<y> jVar) {
        this.httpApiClientProvider = jVar;
    }

    public static PhotoPassServicesAnalyticsManagerImpl_Factory create(j<y> jVar) {
        return new PhotoPassServicesAnalyticsManagerImpl_Factory(jVar);
    }

    public static PhotoPassServicesAnalyticsManagerImpl newInstance(y yVar) {
        return new PhotoPassServicesAnalyticsManagerImpl(yVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassServicesAnalyticsManagerImpl m306get() {
        return newInstance((y) this.httpApiClientProvider.get());
    }
}
