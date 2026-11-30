package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManager;
import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesLalSaveFileManagerFactory implements e<FileManager> {
    private final j<FileManagerImpl> lalSaveFileManagerProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesLalSaveFileManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<FileManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.lalSaveFileManagerProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesLalSaveFileManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<FileManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesLalSaveFileManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static FileManager providesLalSaveFileManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, FileManagerImpl fileManagerImpl) {
        return (FileManager) i.e(photoPassLibraryDaggerModule.providesLalSaveFileManager(fileManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FileManager m200get() {
        return providesLalSaveFileManager(this.module, (FileManagerImpl) this.lalSaveFileManagerProvider.get());
    }
}
