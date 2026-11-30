package com.disney.wdpro.photopasslib.gallery.manager;

import com.disney.wdpro.photopass.services.apiclient.GalleryApiClient;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class GalleryManagerImpl_Factory implements e<GalleryManagerImpl> {
    private final j<PhotoPassFormatHelper> formatHelperProvider;
    private final j<GalleryApiClient> galleryApiClientProvider;
    private final j<GalleryDataHolder> galleryDataHolderProvider;

    private GalleryManagerImpl_Factory(j<GalleryApiClient> jVar, j<PhotoPassFormatHelper> jVar2, j<GalleryDataHolder> jVar3) {
        this.galleryApiClientProvider = jVar;
        this.formatHelperProvider = jVar2;
        this.galleryDataHolderProvider = jVar3;
    }

    public static GalleryManagerImpl_Factory create(j<GalleryApiClient> jVar, j<PhotoPassFormatHelper> jVar2, j<GalleryDataHolder> jVar3) {
        return new GalleryManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static GalleryManagerImpl newInstance(GalleryApiClient galleryApiClient, PhotoPassFormatHelper photoPassFormatHelper, GalleryDataHolder galleryDataHolder) {
        return new GalleryManagerImpl(galleryApiClient, photoPassFormatHelper, galleryDataHolder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GalleryManagerImpl m307get() {
        return newInstance((GalleryApiClient) this.galleryApiClientProvider.get(), (PhotoPassFormatHelper) this.formatHelperProvider.get(), (GalleryDataHolder) this.galleryDataHolderProvider.get());
    }
}
