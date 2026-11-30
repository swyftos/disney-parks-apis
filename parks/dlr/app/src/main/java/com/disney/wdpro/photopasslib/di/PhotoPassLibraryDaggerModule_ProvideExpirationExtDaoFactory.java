package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.photopasslib.cb.CBExpirationExtensionDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideExpirationExtDaoFactory implements e<CBExpirationExtensionDAO> {
    private final j<w> finderDBProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideExpirationExtDaoFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<w> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.finderDBProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideExpirationExtDaoFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<w> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideExpirationExtDaoFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBExpirationExtensionDAO provideExpirationExtDao(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, w wVar) {
        return (CBExpirationExtensionDAO) i.e(photoPassLibraryDaggerModule.provideExpirationExtDao(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBExpirationExtensionDAO m148get() {
        return provideExpirationExtDao(this.module, (w) this.finderDBProvider.get());
    }
}
