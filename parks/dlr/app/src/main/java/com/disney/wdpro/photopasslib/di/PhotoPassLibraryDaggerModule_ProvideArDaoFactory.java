package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.photopasslib.cb.CBARPlusDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideArDaoFactory implements e<CBARPlusDAO> {
    private final j<w> finderDBProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideArDaoFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<w> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.finderDBProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideArDaoFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<w> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideArDaoFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBARPlusDAO provideArDao(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, w wVar) {
        return (CBARPlusDAO) i.e(photoPassLibraryDaggerModule.provideArDao(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBARPlusDAO m140get() {
        return provideArDao(this.module, (w) this.finderDBProvider.get());
    }
}
