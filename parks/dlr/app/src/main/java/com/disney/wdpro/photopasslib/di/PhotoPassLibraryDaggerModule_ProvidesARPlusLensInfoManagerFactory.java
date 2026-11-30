package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.ARPlusLensInfoManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.ARPlusLensInfoManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesARPlusLensInfoManagerFactory implements e<ARPlusLensInfoManager> {
    private final j<ARPlusLensInfoManagerImpl> arPlusLensInfoManagerProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesARPlusLensInfoManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusLensInfoManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.arPlusLensInfoManagerProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesARPlusLensInfoManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusLensInfoManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesARPlusLensInfoManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static ARPlusLensInfoManager providesARPlusLensInfoManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ARPlusLensInfoManagerImpl aRPlusLensInfoManagerImpl) {
        return (ARPlusLensInfoManager) i.e(photoPassLibraryDaggerModule.providesARPlusLensInfoManager(aRPlusLensInfoManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusLensInfoManager m176get() {
        return providesARPlusLensInfoManager(this.module, (ARPlusLensInfoManagerImpl) this.arPlusLensInfoManagerProvider.get());
    }
}
