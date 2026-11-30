package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.photopasslib.cb.CBPhotopassDAO;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePhotopassDaoFactory implements e<CBPhotopassDAO> {
    private final j<w> finderDBProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidePhotopassDaoFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<w> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.finderDBProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePhotopassDaoFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<w> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidePhotopassDaoFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotopassDAO providePhotopassDao(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, w wVar) {
        return (CBPhotopassDAO) i.e(photoPassLibraryDaggerModule.providePhotopassDao(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotopassDAO m167get() {
        return providePhotopassDao(this.module, (w) this.finderDBProvider.get());
    }
}
