package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.photopass_plus.cb.CBPhotopassCommerceDAO;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class PhotoPassCommerceLibraryDaggerModule_ProvidePhotoPassCommerceDAOFactory implements e<CBPhotopassCommerceDAO> {
    private final j<w> finderDBProvider;
    private final PhotoPassCommerceLibraryDaggerModule module;

    private PhotoPassCommerceLibraryDaggerModule_ProvidePhotoPassCommerceDAOFactory(PhotoPassCommerceLibraryDaggerModule photoPassCommerceLibraryDaggerModule, j<w> jVar) {
        this.module = photoPassCommerceLibraryDaggerModule;
        this.finderDBProvider = jVar;
    }

    public static PhotoPassCommerceLibraryDaggerModule_ProvidePhotoPassCommerceDAOFactory create(PhotoPassCommerceLibraryDaggerModule photoPassCommerceLibraryDaggerModule, j<w> jVar) {
        return new PhotoPassCommerceLibraryDaggerModule_ProvidePhotoPassCommerceDAOFactory(photoPassCommerceLibraryDaggerModule, jVar);
    }

    public static CBPhotopassCommerceDAO providePhotoPassCommerceDAO(PhotoPassCommerceLibraryDaggerModule photoPassCommerceLibraryDaggerModule, w wVar) {
        return (CBPhotopassCommerceDAO) i.e(photoPassCommerceLibraryDaggerModule.providePhotoPassCommerceDAO(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotopassCommerceDAO m31get() {
        return providePhotoPassCommerceDAO(this.module, (w) this.finderDBProvider.get());
    }
}
