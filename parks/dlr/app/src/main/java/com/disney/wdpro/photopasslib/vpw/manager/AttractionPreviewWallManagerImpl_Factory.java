package com.disney.wdpro.photopasslib.vpw.manager;

import com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClient;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallManagerImpl_Factory implements e<AttractionPreviewWallManagerImpl> {
    private final j<PreviewWallApiClient> attractionPreviewWallApiClientProvider;
    private final j<PhotoPassFormatHelper> photoPassFormatHelperProvider;

    private AttractionPreviewWallManagerImpl_Factory(j<PreviewWallApiClient> jVar, j<PhotoPassFormatHelper> jVar2) {
        this.attractionPreviewWallApiClientProvider = jVar;
        this.photoPassFormatHelperProvider = jVar2;
    }

    public static AttractionPreviewWallManagerImpl_Factory create(j<PreviewWallApiClient> jVar, j<PhotoPassFormatHelper> jVar2) {
        return new AttractionPreviewWallManagerImpl_Factory(jVar, jVar2);
    }

    public static AttractionPreviewWallManagerImpl newInstance(PreviewWallApiClient previewWallApiClient, PhotoPassFormatHelper photoPassFormatHelper) {
        return new AttractionPreviewWallManagerImpl(previewWallApiClient, photoPassFormatHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AttractionPreviewWallManagerImpl m485get() {
        return newInstance((PreviewWallApiClient) this.attractionPreviewWallApiClientProvider.get(), (PhotoPassFormatHelper) this.photoPassFormatHelperProvider.get());
    }
}
