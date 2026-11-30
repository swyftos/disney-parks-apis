package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.photopasslib.cb.CBLalDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideLalDaoFactory implements e<CBLalDAO> {
    private final j<w> finderDBProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideLalDaoFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<w> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.finderDBProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideLalDaoFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<w> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideLalDaoFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBLalDAO provideLalDao(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, w wVar) {
        return (CBLalDAO) i.e(photoPassLibraryDaggerModule.provideLalDao(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBLalDAO m152get() {
        return provideLalDao(this.module, (w) this.finderDBProvider.get());
    }
}
