package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.repository.LexVASManager;
import com.disney.wdpro.photopasslib.repository.LexVASManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesLexVasManagerFactory implements e<LexVASManager> {
    private final j<LexVASManagerImpl> lexVASManagerProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesLexVasManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<LexVASManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.lexVASManagerProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesLexVasManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<LexVASManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesLexVasManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static LexVASManager providesLexVasManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, LexVASManagerImpl lexVASManagerImpl) {
        return (LexVASManager) i.e(photoPassLibraryDaggerModule.providesLexVasManager(lexVASManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LexVASManager m203get() {
        return providesLexVasManager(this.module, (LexVASManagerImpl) this.lexVASManagerProvider.get());
    }
}
