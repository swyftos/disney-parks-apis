package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ezprint.manager.EZPrintsUrlManager;
import com.disney.wdpro.photopasslib.ezprint.manager.EZPrintsUrlManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesEZPrintsUrlManagerFactory implements e<EZPrintsUrlManager> {
    private final j<EZPrintsUrlManagerImpl> ezPrintsUrlManagerProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesEZPrintsUrlManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<EZPrintsUrlManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.ezPrintsUrlManagerProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesEZPrintsUrlManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<EZPrintsUrlManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesEZPrintsUrlManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static EZPrintsUrlManager providesEZPrintsUrlManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, EZPrintsUrlManagerImpl eZPrintsUrlManagerImpl) {
        return (EZPrintsUrlManager) i.e(photoPassLibraryDaggerModule.providesEZPrintsUrlManager(eZPrintsUrlManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EZPrintsUrlManager m189get() {
        return providesEZPrintsUrlManager(this.module, (EZPrintsUrlManagerImpl) this.ezPrintsUrlManagerProvider.get());
    }
}
