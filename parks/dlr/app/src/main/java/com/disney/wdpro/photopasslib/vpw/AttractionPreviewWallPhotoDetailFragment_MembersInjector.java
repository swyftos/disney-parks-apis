package com.disney.wdpro.photopasslib.vpw;

import androidx.lifecycle.u1;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallPhotoDetailFragment_MembersInjector implements sk0.b<AttractionPreviewWallPhotoDetailFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private AttractionPreviewWallPhotoDetailFragment_MembersInjector(tk0.j<u1.c> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.viewModelFactoryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static sk0.b<AttractionPreviewWallPhotoDetailFragment> create(tk0.j<u1.c> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new AttractionPreviewWallPhotoDetailFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectAnalyticsHelper(AttractionPreviewWallPhotoDetailFragment attractionPreviewWallPhotoDetailFragment, com.disney.wdpro.analytics.k kVar) {
        attractionPreviewWallPhotoDetailFragment.analyticsHelper = kVar;
    }

    public static void injectViewModelFactory(AttractionPreviewWallPhotoDetailFragment attractionPreviewWallPhotoDetailFragment, u1.c cVar) {
        attractionPreviewWallPhotoDetailFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AttractionPreviewWallPhotoDetailFragment attractionPreviewWallPhotoDetailFragment) {
        injectViewModelFactory(attractionPreviewWallPhotoDetailFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectAnalyticsHelper(attractionPreviewWallPhotoDetailFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
